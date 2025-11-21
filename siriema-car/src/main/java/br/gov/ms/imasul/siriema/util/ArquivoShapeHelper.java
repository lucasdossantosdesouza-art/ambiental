package br.gov.ms.imasul.siriema.util;

import org.geotools.data.DefaultTransaction;
import org.geotools.data.Transaction;
import org.geotools.data.collection.ListFeatureCollection;
import org.geotools.data.shapefile.ShapefileDataStore;
import org.geotools.data.shapefile.ShapefileDataStoreFactory;
import org.geotools.data.simple.SimpleFeatureSource;
import org.geotools.data.simple.SimpleFeatureStore;
import org.geotools.feature.FeatureIterator;
import org.geotools.feature.simple.SimpleFeatureBuilder;
import org.geotools.feature.simple.SimpleFeatureTypeBuilder;
import org.geotools.referencing.CRS;
import org.opengis.feature.simple.SimpleFeature;
import org.opengis.feature.simple.SimpleFeatureType;
import org.opengis.feature.type.AttributeDescriptor;
import org.opengis.referencing.crs.CoordinateReferenceSystem;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/**
 * Mescla conteúdo de vários ZIPs (byte[]) em um único ZIP contendo apenas arquivos de shapefile.
 * Você escolhe se tudo vai para a RAIZ ou se cria SUBPASTAS por ZIP.
 */
public final class ArquivoShapeHelper {

    private ArquivoShapeHelper() {
    }

    /**
     * Define o modo de destino no ZIP final.
     */
    public enum ModoDestino {
        RAIZ, SUBPASTAS
    }

    /**
     * Gerador de prefixo de subpasta (1..N) -> "pasta/".
     */
    public interface PrefixoGerador {
        String gerar(int indice);
    }

    // extensões aceitas (case-insensitive)
    private static final Set<String> EXTENSOES_PERMITIDAS = new HashSet<String>(Arrays.asList(
            "shp", "dbf", "dbx", "shx", "prj", "cpg", "qpj", "sbn", "sbx", "xml" // inclui shp.xml
    ));

    /**
     * Versão simples: RAIZ ou SUBPASTAS com prefixo padrão "item_###/".
     */
    public static byte[] mesclarComponentesShape(Iterable<byte[]> zips, ModoDestino modo) throws IOException {
        return mesclarComponentesShape(zips, modo, new PrefixoGerador() {
            @Override
            public String gerar(int i) {
                return String.format("item_%03d/", i);
            }
        });
        // Em Java 8 você também poderia usar lambda: i -> String.format("item_%03d/", i)
    }

    /**
     * Versão completa: permite personalizar o nome da subpasta de cada ZIP.
     * Para RAIZ, o gerador é ignorado.
     *
     * @param zips           coleção de arrays de bytes, cada um representando um arquivo .zip
     * @param modo           RAIZ (tudo na raiz, com renomeação se houver colisões) ou SUBPASTAS
     * @param geradorPrefixo recebe o índice (1..N) e retorna o prefixo da subpasta (ex.: "car_123/")
     * @return byte[] do ZIP final
     */
    public static byte[] mesclarComponentesShape(Iterable<byte[]> zips,
                                                 ModoDestino modo,
                                                 PrefixoGerador geradorPrefixo) throws IOException {
        byte[] buffer = new byte[8192];
        Set<String> nomesUsados = new HashSet<String>(); // evita colisões quando modo == RAIZ

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ZipOutputStream zipSaida = new ZipOutputStream(baos);
        try {
            int indice = 1;
            for (byte[] zipBytes : zips) {
                if (zipBytes == null || zipBytes.length == 0) {
                    indice++;
                    continue;
                }

                String prefixo = "";
                if (modo == ModoDestino.SUBPASTAS) {
                    String p = (geradorPrefixo != null) ? geradorPrefixo.gerar(indice)
                            : String.format("item_%03d/", indice);
                    prefixo = sanitizarPrefixoPasta(p);
                }

                ZipInputStream zipEntrada = new ZipInputStream(new ByteArrayInputStream(zipBytes));
                try {
                    ZipEntry entrada;
                    while ((entrada = zipEntrada.getNextEntry()) != null) {
                        try {
                            if (entrada.isDirectory()) continue;

                            String nomeBruto = entrada.getName();
                            String caminhoSeguro = sanitizarCaminho(nomeBruto);
                            if (caminhoSeguro == null || caminhoSeguro.length() == 0) continue;

                            // Mantém apenas o nome do arquivo (sem subpastas internas do ZIP original)
                            String apenasNomeArquivo = nomeArquivoDe(caminhoSeguro);

                            // filtra por extensão
                            if (!extensaoPermitida(apenasNomeArquivo)) continue;

                            String nomeAlvo = prefixo + apenasNomeArquivo;
                            if (modo == ModoDestino.RAIZ) {
                                nomeAlvo = nomeUnico(nomeAlvo, nomesUsados);
                            }

                            ZipEntry novaEntrada = new ZipEntry(nomeAlvo);
                            if (entrada.getTime() > 0) {
                                novaEntrada.setTime(entrada.getTime());
                            }

                            zipSaida.putNextEntry(novaEntrada);
                            int lidos;
                            while ((lidos = zipEntrada.read(buffer)) != -1) {
                                zipSaida.write(buffer, 0, lidos);
                            }
                            zipSaida.closeEntry();
                        } finally {
                            zipEntrada.closeEntry();
                        }
                    }
                } finally {
                    try {
                        zipEntrada.close();
                    } catch (IOException ignore) {
                    }
                }

                indice++;
            }

            zipSaida.finish();
            return baos.toByteArray();
        } finally {
            try {
                zipSaida.close();
            } catch (IOException ignore) {
            }
            try {
                baos.close();
            } catch (IOException ignore) {
            }
        }
    }

    // --- auxiliares ---

    private static boolean extensaoPermitida(String nome) {
        int ponto = nome.lastIndexOf('.');
        if (ponto < 0 || ponto == nome.length() - 1) return false;
        String ext = nome.substring(ponto + 1).toLowerCase(Locale.ROOT);
        return EXTENSOES_PERMITIDAS.contains(ext);
    }

    private static String nomeArquivoDe(String caminho) {
        int barra = Math.max(caminho.lastIndexOf('/'), caminho.lastIndexOf('\\'));
        return (barra >= 0) ? caminho.substring(barra + 1) : caminho;
    }

    /**
     * Normaliza caminho de entrada do ZIP; bloqueia Zip Slip e caminhos absolutos.
     */
    private static String sanitizarCaminho(String nome) {
        if (nome == null) return null;

        nome = nome.replace('\\', '/');
        while (nome.startsWith("/")) nome = nome.substring(1);

        Path normalizado = Paths.get(nome).normalize();
        String norm = normalizado.toString().replace('\\', '/');

        if (norm.startsWith("..") || norm.contains(":/") || norm.contains(":\\"))
            return null;

        return norm;
    }

    /**
     * Garante que o prefixo termina com "/" e é seguro como nome de pasta no ZIP.
     */
    private static String sanitizarPrefixoPasta(String prefixo) {
        if (prefixo == null) prefixo = "";
        prefixo = prefixo.replace('\\', '/');

        // remove barras iniciais (evita caminho absoluto)
        while (prefixo.startsWith("/")) prefixo = prefixo.substring(1);

        // normaliza e bloqueia subidas de diretório
        Path p = Paths.get(prefixo).normalize();
        String norm = p.toString().replace('\\', '/');
        if (norm.startsWith("..") || norm.contains(":/") || norm.contains(":\\"))
            norm = "";

        if (!norm.isEmpty() && !norm.endsWith("/")) norm = norm + "/";
        return norm;
    }

    /**
     * Evita colisão de nomes (apenas quando modo == RAIZ).
     * Se já existir, vira "base (2).ext", "base (3).ext", ...
     */
    private static String nomeUnico(String nome, Set<String> usados) {
        if (!usados.contains(nome)) {
            usados.add(nome);
            return nome;
        }

        String caminhoBase = "";
        String arquivo = nome;

        int barra = nome.lastIndexOf('/');
        if (barra >= 0) {
            caminhoBase = nome.substring(0, barra + 1);
            arquivo = nome.substring(barra + 1);
        }

        String base = arquivo;
        String ext = "";
        int ponto = arquivo.lastIndexOf('.');
        if (ponto > 0) {
            base = arquivo.substring(0, ponto);
            ext = arquivo.substring(ponto);
        }

        int i = 2;
        String candidato;
        do {
            candidato = caminhoBase + base + " (" + i + ")" + ext;
            i++;
        } while (usados.contains(candidato));

        usados.add(candidato);
        return candidato;
    }

    // --- exemplo de uso (remova se não precisar) ---
    public static void main(String[] args) throws Exception {
        List<byte[]> entradas = new ArrayList<byte[]>();
        // entradas.add(...); // preencha com seus byte[] de ZIP

        // 1) Tudo na raiz (renomeia se houver colisão)
        byte[] zipRaiz = mesclarComponentesShape(entradas, ModoDestino.RAIZ);

        // 2) Subpastas "item_001/", "item_002/", ...
        byte[] zipSubpastas = mesclarComponentesShape(entradas, ModoDestino.SUBPASTAS);

        // 3) Subpastas com nome personalizado
        byte[] zipSubpastasCustom = mesclarComponentesShape(
                entradas,
                ModoDestino.SUBPASTAS,
                new PrefixoGerador() {
                    @Override
                    public String gerar(int i) {
                        return "zip_" + String.format("%03d", i) + "/";
                    }
                }
        );

        // salvar só para testar
        FileOutputStream fos = new FileOutputStream("/tmp/shape_mesclado.zip");
        try {
            fos.write(zipSubpastasCustom);
        } finally {
            try {
                fos.close();
            } catch (IOException ignore) {
            }
        }
    }

    public static Path normalizarShapefileComClasse(
            Path shpOriginal,
            int codigoClasse,
            double largura,
            Charset dbfCharset,
            int sridDestino
    ) throws IOException {

        Map<String, Serializable> inParams = new HashMap<String, Serializable>();
        inParams.put("url", shpOriginal.toUri().toURL());
        ShapefileDataStore dsIn = (ShapefileDataStore) new ShapefileDataStoreFactory().createDataStore(inParams);
        if (dbfCharset != null) dsIn.setCharset(dbfCharset);

        String typeName = dsIn.getTypeNames()[0];
        SimpleFeatureSource src = dsIn.getFeatureSource(typeName);
        SimpleFeatureType schemaOrig = src.getSchema();

        // === schema: garantir 'classe' (Integer) e 'largura' (Double)
        SimpleFeatureTypeBuilder tb = new SimpleFeatureTypeBuilder();
        tb.setName(schemaOrig.getName());
        tb.setCRS(schemaOrig.getCoordinateReferenceSystem());

        boolean tinhaClasse = false;
        boolean tinhaLargura = false;

        for (AttributeDescriptor ad : schemaOrig.getAttributeDescriptors()) {
            String name = ad.getLocalName();
            if ("classe".equalsIgnoreCase(name)) {
                tinhaClasse = true;
                tb.add("classe", Integer.class);
            } else if ("largura".equalsIgnoreCase(name) && largura > 0) {
                tinhaLargura = true;
                tb.add("largura", Double.class);
            } else {
                tb.add(ad);
            }
        }
        if (!tinhaClasse)  tb.add("classe",  Integer.class);
        if (!tinhaLargura) tb.add("largura", Double.class);

        SimpleFeatureType schemaOut = tb.buildFeatureType();

        Path outDir = Files.createTempDirectory("shp_norm_");
        Path shpOut = outDir.resolve(shpOriginal.getFileName().toString());
        Map<String, Serializable> outParams = new HashMap<String, Serializable>();
        outParams.put("url", shpOut.toUri().toURL());
        ShapefileDataStore dsOut = (ShapefileDataStore) new ShapefileDataStoreFactory().createDataStore(outParams);
        dsOut.createSchema(schemaOut);
        if (dbfCharset != null) dsOut.setCharset(dbfCharset);

        try {
            CoordinateReferenceSystem targetCRS = CRS.decode("EPSG:" + sridDestino, true);
            dsOut.forceSchemaCRS(targetCRS);
        } catch (Exception ignore) {}

        Transaction tx = new DefaultTransaction("write");
        SimpleFeatureStore store = (SimpleFeatureStore) dsOut.getFeatureSource(dsOut.getTypeNames()[0]);
        store.setTransaction(tx);

        FeatureIterator<SimpleFeature> it = null;
        try {
            it = src.getFeatures().features();
            java.util.List<SimpleFeature> buffer = new java.util.ArrayList<SimpleFeature>();
            SimpleFeatureBuilder fb = new SimpleFeatureBuilder(schemaOut);

            while (it.hasNext()) {
                SimpleFeature f = it.next();

                for (AttributeDescriptor ad : schemaOut.getAttributeDescriptors()) {
                    String name = ad.getLocalName();
                    if ("classe".equalsIgnoreCase(name)) {
                        // ===== [PATCH] força inteiro puro SEMPRE =====
                        fb.set(name, Integer.valueOf(codigoClasse));
                    } else if ("largura".equalsIgnoreCase(name) && largura > 0) {
                        // copia do atributo existente (se houver), convertendo para Double
                        fb.set(name, largura);
                    } else {

                        // cópia case-insensitive do atributo original (evita Null por diferença de caixa)
                        fb.set(name, getAttrCaseInsensitive(f, name));
                    }
                }

                buffer.add(fb.buildFeature(f.getID()));
                fb.reset();
            }

            store.addFeatures(new ListFeatureCollection(schemaOut, buffer));
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            if (it != null) try { it.close(); } catch (Exception ignore) {}
            tx.close();
            dsIn.dispose();
            dsOut.dispose();
        }

        // garante PRJ (opcional)
        Path prjOrig = Paths.get(shpOriginal.toString().replaceAll("\\.shp$", ".prj"));
        if (Files.exists(prjOrig)) {
            Files.copy(prjOrig, outDir.resolve(prjOrig.getFileName().toString()), StandardCopyOption.REPLACE_EXISTING);
        }
        return shpOut;
    }

    private static Object getAttrCaseInsensitive(SimpleFeature f, String name) {
        try {
            if (f.getFeatureType().getDescriptor(name) != null) {
                return f.getAttribute(name);
            }
            for (AttributeDescriptor ad : f.getFeatureType().getAttributeDescriptors()) {
                if (ad.getLocalName().equalsIgnoreCase(name)) {
                    return f.getAttribute(ad.getLocalName());
                }
            }
        } catch (Exception ignore) {}
        return null;
    }


    private static void substituirConjuntoShapefile(Path shpOriginal, Path shpNormalizado) throws IOException {
        if (shpOriginal == null || shpNormalizado == null) return;

        // pasta do original
        Path dir = shpOriginal.getParent();
        if (dir == null) dir = shpOriginal.toAbsolutePath().getParent();

        // base name (sem .shp)
        String base = shpOriginal.getFileName().toString().replaceFirst("(?i)\\.shp$", "");

        // extensões a tratar (adicione/remova conforme seu caso)
        final java.util.List<String> exts = Arrays.asList(".shp", ".dbf", ".shx", ".prj", ".cpg");

        // apaga o conjunto original
        for (String ext : exts) {
            Path p = dir.resolve(base + ext);
            if (Files.exists(p)) {
                Files.delete(p); // pode usar deleteIfExists(p) também
            }
        }

        // pasta do normalizado
        Path normDir = shpNormalizado.getParent();
        if (normDir == null) normDir = shpNormalizado.toAbsolutePath().getParent();

        String baseNorm = shpNormalizado.getFileName().toString().replaceFirst("(?i)\\.shp$", "");

        // copia do normalizado para o local do original (mantendo o basename antigo)
        for (String ext : exts) {
            Path src = normDir.resolve(baseNorm + ext);
            if (Files.exists(src)) {
                Files.copy(src, dir.resolve(base + ext), StandardCopyOption.REPLACE_EXISTING);
            }
        }
    }


    /**
     * Remove recursivamente um diretório (ignora erros).
     */
    private static void apagarDiretorioSilencioso(final Path root) {
        if (root == null) return;
        try {
            Files.walkFileTree(root, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    try {
                        Files.deleteIfExists(file);
                    } catch (Exception ignore) {
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                    try {
                        Files.deleteIfExists(dir);
                    } catch (Exception ignore) {
                    }
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (Exception ignore) {
        }
    }

    /**
     * Abre o ZIP em memória, injeta/força a coluna 'classe' em todos os SHPs e recompacta.
     * Compatível com Java 7 (sem Stream API).
     */
    public static byte[] normalizarZipComClasse(
            byte[] zipOriginal,
            final int codigoClasse,
            final double largura,
            final Charset dbfCharset,
            final int sridDestino
    ) throws IOException {

        Path tmp = Files.createTempDirectory("zip_norm_");
        try {
            // descompacta
            ZipInputStream zin = new ZipInputStream(new ByteArrayInputStream(zipOriginal));
            try {
                ZipEntry e;
                while ((e = zin.getNextEntry()) != null) {
                    try {
                        if (e.isDirectory()) continue;
                        Path out = tmp.resolve(e.getName()).normalize();
                        if (!out.startsWith(tmp)) continue; // zip slip
                        Path parent = out.getParent();
                        if (parent != null) Files.createDirectories(parent);
                        Files.copy(zin, out, StandardCopyOption.REPLACE_EXISTING);
                    } finally {
                        try { zin.closeEntry(); } catch (Exception ignore) {}
                    }
                }
            } finally {
                try { zin.close(); } catch (Exception ignore) {}
            }

            // encontra todos .shp e normaliza (classe + largura)
            final java.util.List<Path> shapefiles = new java.util.ArrayList<Path>();
            Files.walkFileTree(tmp, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    if (attrs.isRegularFile() && file.toString().toLowerCase(Locale.ROOT).endsWith(".shp")) {
                        shapefiles.add(file);
                    }
                    return FileVisitResult.CONTINUE;
                }
            });

            for (Path shp : shapefiles) {
                Path shpNorm = normalizarShapefileComClasse(shp, codigoClasse, largura, dbfCharset, sridDestino);
                substituirConjuntoShapefile(shp, shpNorm);
            }

            // recompacta
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ZipOutputStream zout = new ZipOutputStream(baos);
            try {
                final java.util.List<Path> todosArquivos = new java.util.ArrayList<Path>();
                Files.walkFileTree(tmp, new SimpleFileVisitor<Path>() {
                    @Override
                    public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                        if (attrs.isRegularFile()) todosArquivos.add(file);
                        return FileVisitResult.CONTINUE;
                    }
                });

                for (Path p : todosArquivos) {
                    String entryName = tmp.relativize(p).toString().replace("\\", "/");
                    ZipEntry ze = new ZipEntry(entryName);
                    try { ze.setTime(Files.getLastModifiedTime(p).toMillis()); } catch (Exception ignore) {}
                    zout.putNextEntry(ze);
                    Files.copy(p, zout);
                    zout.closeEntry();
                }
                zout.finish();
                return baos.toByteArray();
            } finally {
                try { zout.close(); } catch (Exception ignore) {}
                try { baos.close(); } catch (Exception ignore) {}
            }
        } finally {
            apagarDiretorioSilencioso(tmp);
        }
    }
}

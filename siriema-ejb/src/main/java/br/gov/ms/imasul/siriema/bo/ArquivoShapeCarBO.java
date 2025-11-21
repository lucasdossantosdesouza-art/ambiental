package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.entity.ArquivoShapeCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import org.opengis.feature.Feature;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.List;

@Default
@Stateless(name = "ArquivoShapeCarBO")
@Local(IArquivoShapeCarBO.class)
public class ArquivoShapeCarBO extends BaseBO<ArquivoShapeCar> implements IArquivoShapeCarBO {

    private final GeoUtil geoUtil = new GeoUtil();

    /**
     * Salva um novo arquivo shape no banco.
     */
    public ArquivoShapeCar salvar(CAR car, ClasseAreaImovel classe, byte[] zip, String nomeArquivo, Integer srid, Double largura) {
        ArquivoShapeCar arquivo = new ArquivoShapeCar();
        arquivo.setCar(car);
        arquivo.setClasse(classe);
        arquivo.setConteudoZip(zip);
        arquivo.setNomeArquivo(nomeArquivo);
        arquivo.setSrid(srid);
        arquivo.setDataUpload(new Date());
        arquivo.setLargura(largura);

        return super.save(arquivo);
    }

    /**
     * Atualiza um arquivo existente.
     */
    public ArquivoShapeCar atualizar(ArquivoShapeCar arquivo) {
        return super.save(arquivo);
    }

    /**
     * Remove pelo ID.
     */
    public void remover(Integer id) {
        ArquivoShapeCar arquivo = buscarPorId(id);
        if (arquivo != null) {
            dao.delete(arquivo);
        }
    }

    /**
     * Busca pelo ID.
     */
    public ArquivoShapeCar buscarPorId(Integer id) {
        return dao.findById(ArquivoShapeCar.class, id);
    }

    /**
     * Lista arquivos vinculados a um CAR.
     */
    public List<ArquivoShapeCar> listarPorCar(CAR car) {
        return dao.<ArquivoShapeCar> runNamedQuery("ArquivoShapeCar.findByCAR")
                .setParam("car", car)
                .getResultList();
    }

    /**
     * Carrega as feições a partir do ZIP salvo no banco.
     */
    private List<Feature> getFeicoesFromArquivo(ArquivoShapeCar arquivo) {
        File tempZip = null;
        FileOutputStream fos = null;
        try {
            tempZip = File.createTempFile("shape_", ".zip");
            fos = new FileOutputStream(tempZip);
            fos.write(arquivo.getConteudoZip());
            fos.flush();

            return geoUtil.listFeatures(geoUtil.getZipDataStore(tempZip));

        } catch (IOException e) {
            throw new SGIErrorException("Erro ao carregar ou processar o arquivo shape.");
        } catch (Exception e) {
            throw new SGIErrorException("Erro inesperado ao processar o shapefile.");
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException ignore) {}
            }
        }
    }

    /**
     * Extrai a geometria em formato WKT da primeira feição.
     */
    public String extrairWKT(ArquivoShapeCar arquivo) {
        List<Feature> features = getFeicoesFromArquivo(arquivo);
        if (features.isEmpty()) {
            return null;
        }
        try {
            return geoUtil.getGeometryText(features.get(0));
        } catch (Exception e) {
            throw new SGIErrorException("Erro ao extrair WKT da feição.");
        }
    }

    /**
     * Calcula a área da primeira feição.
     */
    public Double calcularArea(ArquivoShapeCar arquivo) {
        List<Feature> features = getFeicoesFromArquivo(arquivo);
        if (features.isEmpty()) {
            return 0.0;
        }
        try {
            return geoUtil.getArea(features.get(0), String.valueOf(arquivo.getSrid()));
        } catch (Exception e) {
            throw new SGIErrorException("Erro ao calcular a área do shapefile.");
        }
    }

    /**
     * Obtém a classe da primeira feição, caso possua atributo CLASSE.
     */
    public ClasseAreaImovel obterClasseFeicao(ArquivoShapeCar arquivo) {
        List<Feature> features = getFeicoesFromArquivo(arquivo);
        if (features.isEmpty()) {
            return null;
        }
        try {
            Integer codigoClasse = geoUtil.getClasseProperty(features.get(0));
            if (codigoClasse != null) {
                return ClasseAreaImovel.findByCodigo(codigoClasse);
            }
        } catch (Exception e) {
            logger.warn("Erro ao obter a classe da feição.", e);
        }
        return null;
    }
}

package br.gov.ms.imasul.siriema.util;

import org.apache.commons.io.FilenameUtils;
import org.apache.log4j.Logger;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ProcessoDigitalUtil {

    private static final int TAMANHO_BUFFER = 2048;

    private static final Logger log = Logger.getLogger(ProcessoDigitalUtil.class);

    public static boolean zip(String arqEntrada, String arqSaida) {
        String dirInterno = "";
        boolean retorno = true;
        File file;
        try {
            file = new File(arqEntrada);
            if (!file.exists()) {
                return false;
            }

            ZipOutputStream zipDestino = new ZipOutputStream(new FileOutputStream(arqSaida));
            if (file.isFile()) {
                zipFile(file, dirInterno, zipDestino);
            } else {
                dirInterno = file.getName();
                File[] files = file.listFiles();
                for (int i = 0; i < files.length; i++) {
                    zipFile(files[i], dirInterno, zipDestino);
                }
            }
            zipDestino.close();
        } catch (IOException ex) {
            log.error("Erro ao executar método de compactação para arquivos .zip.", ex);
            ex.printStackTrace();
            retorno = false;
        }
        return retorno;
    }

    private static void zipFile(File file, String dirInterno, ZipOutputStream zipDestino) throws IOException {
        byte data[] = new byte[TAMANHO_BUFFER];
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            for (int i = 0; i < files.length; i++) {
                zipFile(files[i], dirInterno + File.separator + file.getName(), zipDestino);
            }
            return;
        }
        FileInputStream fi = new FileInputStream(file.getAbsolutePath());
        ZipEntry entry = new ZipEntry(dirInterno + File.separator + file.getName());
        zipDestino.putNextEntry(entry);
        int count;
        while ((count = fi.read(data)) > 0) {
            zipDestino.write(data, 0, count);
        }
        zipDestino.closeEntry();
        fi.close();
    }

    public static void criaDiretorioComImagens(String pathDiretorio, String pathTemp, List<String> arquivos) {
        try {
            File dir = new File(pathDiretorio);
            boolean dirCriado = verificaECriaDiretorios(dir);

            if (dirCriado) {
                for (String arquivo: arquivos) {
                    String pathSave = pathDiretorio + arquivo;
                    File arq = new File(pathTemp + arquivo);
                    byte[] imageCompress;
                    if (arq.exists()) {
                         imageCompress = FilenameUtils.getExtension(arquivo).equalsIgnoreCase("jpg")
                                || FilenameUtils.getExtension(arquivo).equalsIgnoreCase("jpeg")
                                || FilenameUtils.getExtension(arquivo).equalsIgnoreCase("png") ?
                                    resizeImage(Files.readAllBytes(Paths.get(pathTemp + arquivo))) : Files.readAllBytes(Paths.get(pathTemp + arquivo));
                        saveFileCompress(imageCompress, pathSave);
                    } else {
                        imageCompress = criaImagemEmBranco(pathSave);
                        saveFileCompress(imageCompress, pathSave);
                    }
                }
            }
        } catch (IOException e) {
            log.error("Erro ao executar método de criação de diretório com imagens para compactação.", e);
            e.printStackTrace();
        }
    }

    private static boolean saveFileCompress(byte[] fileCompress, String pathname) throws IOException {
        File file = new File(pathname);
        FileOutputStream in = null;
        try {
            if (!file.exists() && fileCompress != null) {
                new File(file.getParent()).mkdirs();
                in = new FileOutputStream(file);
                in.write(fileCompress);
                in.flush();
                return true;
            }
        } finally {
            if (in != null) in.close();
        }
        return file.exists();
    }

    private static byte[] resizeImage(byte[] imageByte) throws IOException {
        InputStream inputImage = new ByteArrayInputStream(imageByte);
        BufferedImage image = ImageIO.read(inputImage);
        BufferedImage imgResized = new BufferedImage(image.getWidth(), image.getHeight(),
                BufferedImage.TYPE_INT_RGB);
        try {
            imgResized.getGraphics().drawImage(image, 0, 0, image.getWidth(),
                    image.getHeight(), null);
            imgResized.flush();
            return imageToByte(imgResized);
        } finally {
            inputImage.close();
        }
    }

    private static byte[] imageToByte(BufferedImage img) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            ImageIO.write(img, "JPG", baos);
            baos.flush();
            baos.close();
            return baos.toByteArray();
        } finally {
            baos.close();
        }
    }

    private static boolean verificaECriaDiretorios(File dir) {
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir.exists();
    }

    public static void removeDir(File file) {
        if (file.exists() && file.isDirectory()) {
            try {
                File[] files = file.listFiles();
                for (File fileToDelete : files) {
                    if (fileToDelete.isDirectory()) {
                        removeDir(fileToDelete);
                    }
                    fileToDelete.delete();
                }
                file.delete();
            } catch (Exception e) {
                log.error("Erro ao remover diretório: " + file.getPath(), e);
                e.printStackTrace();
            }
        }
    }

    private static byte[] criaImagemEmBranco(String pathFileSaveBlank) throws IOException {
        if (pathFileSaveBlank != null && !pathFileSaveBlank.isEmpty()) {
            int width=200, height=200;
            BufferedImage buffer = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            Graphics g = buffer.createGraphics();
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, width, height);
            buffer.flush();
            return imageToByte(buffer);
        }
        return new byte[0];
    }
}

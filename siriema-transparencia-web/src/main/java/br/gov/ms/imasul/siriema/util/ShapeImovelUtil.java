package br.gov.ms.imasul.siriema.util;


import br.gov.ms.imasul.siriema.entity.Licenca;
import br.gov.ms.sgi.crud.exception.SGIErrorException;

import java.io.*;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ShapeImovelUtil{

    private Licenca model = null;
    private String pathLocation = null;
    private File directoryFileImovel = null;
    private String folderLocationName = null;
    private File zip = null;
    private String zipName = null;
    private String folderLocationMapa = null;
    private List<String> shapesImovel;
    private final static String SERVER_PROPERTIES = "META-INF/server.properties";
    private final static String TEMP_DIR = getSiriemaBaseDir()+"/temp";
    private final static String BASE_DIR = getSiriemaBaseDir();

    public ShapeImovelUtil() {
    }

    public ShapeImovelUtil(Licenca model, String pathLocation){
        this.model = model;
        this.pathLocation = pathLocation;
        this.createDirectoryToSaveMapa();
    }

    public static String getSiriemaBaseDir() {
        Properties properties = new Properties();
        try {
            InputStream inputStream = ShapeImovelUtil.class.getClassLoader().getResourceAsStream(SERVER_PROPERTIES);

            if (inputStream == null) {
                System.out.println("Arquivo de propriedades não encontrado: "+ SERVER_PROPERTIES);
                return null;
            }
            properties.load(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return properties.getProperty("siriemaBaseDir");

    }

    public void createDirectoryToSaveMapa() {
        folderLocationMapa = model.getId()+"MAPAIMOVEL";
        directoryFileImovel = new File(pathLocation, folderLocationMapa);
        directoryFileImovel.mkdir();
    }

    private String buildNameMapa(String nameFile) {
        StringBuilder name = new StringBuilder();
        name.append("MAPAIMOVEL");
        name.append(nameFile.toUpperCase().replace(" ", "_"));
        name.append(".shp");

        String normalizedName  = Normalizer.normalize(name.toString(), Normalizer.Form.NFD);
        normalizedName = normalizedName.replaceAll("[^\\p{ASCII}]", "");
        return normalizedName;
    }

    public void zipShape(Licenca licenca, String path){

        try {
            FileOutputStream fileOutputStream = new FileOutputStream(path +"/"+buildZipName(licenca, path));
            ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
            List<File> shapeList = new ArrayList<>();

            shapeList.addAll(getShapes(licenca));

            for(File arq : shapeList){
                zipOutputStream.putNextEntry( new ZipEntry( arq.getName().toString() ) );

                FileInputStream fileInputStream = new FileInputStream( BASE_DIR + arq );

                int content;
                while ((content = fileInputStream.read()) != -1) {
                    zipOutputStream.write( content );
                }

                zipOutputStream.closeEntry();

            }
            zipOutputStream.closeEntry();
            zipOutputStream.close();

            zip = new File(path +"/"+zipName);

        } catch (IOException e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro durante a criação do arquivo .zip");
        }

    }

    private List<File> getShapes(Licenca model) {
        List<File> shapeList = new ArrayList<>();
        for (String arq : addNamesShape(model)) {
            shapeList.add(new File(arq));
        }
        return shapeList;
    }


    public List<String> addNamesShape(Licenca model){
        List<String> shapesImovel = new ArrayList<>();
        shapesImovel.add(model.getProcesso().getEmpreendimento().getShapeFileDBF());
        shapesImovel.add(model.getProcesso().getEmpreendimento().getShapeFileSHP());
        shapesImovel.add(model.getProcesso().getEmpreendimento().getShapeFileSHX());
        return shapesImovel;
    }

    private String buildZipName(Licenca model, String path) {
        zipName = "MAPA";

        if(model.getNumero() != null){
            zipName = model.getNumero()+"_INSCRITO";
        }else{
            zipName += "_INCOMPLETO";
        }

        zipName += ".zip";

        return zipName;
    }

    public Licenca getModel() {
        return model;
    }

    public void setModel(Licenca model) {
        this.model = model;
    }

    public String getPathLocation() {
        return pathLocation;
    }

    public void setPathLocation(String pathLocation) {
        this.pathLocation = pathLocation;
    }

    public File getDirectoryFileImovel() {
        return directoryFileImovel;
    }

    public void setDirectoryFileImovel(File directoryFileImovel) {
        this.directoryFileImovel = directoryFileImovel;
    }

    public String getFolderLocationName() {
        return folderLocationName;
    }

    public void setFolderLocationName(String folderLocationName) {
        this.folderLocationName = folderLocationName;
    }

    public File getZip() {
        return zip;
    }

    public void setZip(File zip) {
        this.zip = zip;
    }

    public String getZipName() {
        return zipName;
    }

    public File getZipFile() {
        return zip();
    }

    private File zip() {
        return zip;
    }


    public void setZipName(String zipName) {
        this.zipName = zipName;
    }
}

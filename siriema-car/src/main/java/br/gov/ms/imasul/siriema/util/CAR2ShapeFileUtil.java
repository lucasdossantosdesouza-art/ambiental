package br.gov.ms.imasul.siriema.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.text.Normalizer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelClient;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelRecomposicaoClient;
import br.gov.ms.imasul.siriema.domain.CarAreaImovel;
import br.gov.ms.imasul.siriema.domain.CarAreaImovelRecomposicao;
import org.apache.commons.collections.CollectionUtils;
import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.geotools.data.DefaultTransaction;
import org.geotools.data.Transaction;
import org.geotools.data.shapefile.ShapefileDataStore;
import org.geotools.data.shapefile.ShapefileDataStoreFactory;
import org.geotools.data.simple.SimpleFeatureSource;
import org.geotools.data.simple.SimpleFeatureStore;
import org.geotools.feature.DefaultFeatureCollection;
import org.geotools.feature.simple.SimpleFeatureBuilder;
import org.geotools.feature.simple.SimpleFeatureTypeBuilder;
import org.opengis.feature.simple.SimpleFeature;
import org.opengis.feature.simple.SimpleFeatureType;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.exception.SGIErrorException;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.Lineal;
import com.vividsolutions.jts.geom.Polygonal;
import com.vividsolutions.jts.geom.Puntal;
import com.vividsolutions.jts.io.ParseException;
import com.vividsolutions.jts.io.WKTReader;

public class CAR2ShapeFileUtil{

	private static final int AREA_APP_DEGRADADA = -1;

	private static final int AREA_RECOMPOSICAO_AUC_SOBRE_APP = -2;

	private Logger logger = Logger.getLogger(getClass());

	private final static String namePoint = "-PONTO";

	private final static String namePolygon = "-POLIGONO";

	private final static String nameLinestring = "-LINHA";

	private DefaultFeatureCollection collectionOfPoint  = new DefaultFeatureCollection();

	private DefaultFeatureCollection collectionOfPolygon  = new DefaultFeatureCollection();

	private DefaultFeatureCollection collectionOfLinestring  = new DefaultFeatureCollection();

	private Map<String, DefaultFeatureCollection> groupFeatures = new HashMap<>();

	//Variável criada para incrementar no nome da chave do objeto "groupFeatures", pois este não aceita chaves duplicadas
	private int groupFeatures_index;

	private CAR model = null;

	private String pathLocation = null;

	private File directoryFileAreasImovel = null;

	private String folderLocationName = null;

	private File zip = null;

	private String zipName = null;

	public CAR2ShapeFileUtil(CAR model, String pathLocation){
		this.model = model;
		this.pathLocation = pathLocation;
		this.createDirectoryToSave();
		this.buildAreasImovel();
		this.buildAreasDeRecomposicao();
		this.buildShapeFile();
		this.createZipFile();
	}

	private void buildAreasImovel(){
		try{
			List<CarAreaImovel> areas = new MicroServiceGeoCarAreaImovelClient().getAreasImovel(model.getId());
			if(CollectionUtils.isNotEmpty(areas)){
				for(CarAreaImovel carAreaImovel : areas){
					String the_geom = carAreaImovel.getWkt();
					Integer classe = carAreaImovel.getCl();
					Double largura = carAreaImovel.getLargura() == null ? 0.00 : carAreaImovel.getLargura();
					Double larguraapp = carAreaImovel.getLarguraApp() == null ? 0.00 : carAreaImovel.getLarguraApp();
					if(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL.getCodigo() == classe){
						collectionOfPolygon = new DefaultFeatureCollection();
						this.buildFeatureCollection(the_geom, classe, largura,larguraapp);
						collectionOfPolygon = new DefaultFeatureCollection();
					}else{
						this.buildFeatureCollection(the_geom, classe, largura, larguraapp);
					}
				}
			}
		}catch(JSONException | ParseException e){
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a geração das feições. Tente novamente ou entre em contato com nosso suporte.");
		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro durante a geração das feições. Tente novamente ou entre em contato com nosso suporte.");
		}
	}

	private void setCollectionInMap(String name) {
		if(collectionOfPoint.size() > 0){
			name = name.concat(namePoint);
			if(groupFeatures.containsKey(name)){
				groupFeatures.get(name).add((SimpleFeature) collectionOfPoint);
			}
			else{
				groupFeatures.put(name.concat(namePoint), collectionOfPoint);
			}
			collectionOfPoint = new DefaultFeatureCollection();
		}

		if(collectionOfLinestring.size() > 0){
			name = name.concat(nameLinestring);
			if(groupFeatures.containsKey(name)){
				groupFeatures.get(name).add((SimpleFeature) collectionOfLinestring);
			}else{
				groupFeatures.put(name.concat(nameLinestring), collectionOfLinestring);
			}

			collectionOfLinestring = new DefaultFeatureCollection();
		}

		if(collectionOfPolygon.size() > 0){
			name = name.concat(namePolygon);
			if(groupFeatures.containsKey(name)){
				groupFeatures.get(name).add((SimpleFeature) collectionOfPolygon);
			}else{
				name = name.concat(namePolygon);
				while(groupFeatures.containsKey(name)){
					name = name + (++groupFeatures_index);
				}
				groupFeatures.put(name, collectionOfPolygon);
			}

			collectionOfPolygon = new DefaultFeatureCollection();
		}
	}

	private void buildAreasDeRecomposicao(){
		try{

			JSONObject json = new JSONObject();
			json.accumulate("car", model.getId());
			List<CarAreaImovelRecomposicao> areasDeRecomposicaoParaGeracaoDeFeicoes = new MicroServiceGeoCarAreaImovelRecomposicaoClient().getAreasDeRecomposicaoParaGeracaoDeFeicoes(model.getId());
			if(CollectionUtils.isNotEmpty(areasDeRecomposicaoParaGeracaoDeFeicoes)){
				for(CarAreaImovelRecomposicao carAreaImovelRecomposicao: areasDeRecomposicaoParaGeracaoDeFeicoes){
					String the_geom = carAreaImovelRecomposicao.getWkt();
					String tipo = carAreaImovelRecomposicao.getTipo();
					if(tipo.equalsIgnoreCase("APP_DEGRADADA")){
						this.buildFeatureCollection(the_geom, AREA_APP_DEGRADADA, 0.00, 0.00);
					}else{
						this.buildFeatureCollection(the_geom, AREA_RECOMPOSICAO_AUC_SOBRE_APP, 0.00, 0.00);
					}
				}
			}
		} catch(JSONException | ParseException e){
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a geração das feições. Tente novamente ou entre em contato com nosso suporte.");
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a geração das feições. Tente novamente ou entre em contato com nosso suporte.");
		}
	}

	private void buildFeatureCollection(String the_geom, Integer classe, Double largura, Double larguraapp) throws ParseException{

		Geometry geometry = new WKTReader().read(the_geom);

		SimpleFeatureBuilder featureBuilder = new SimpleFeatureBuilder(createFeatureType(geometry.getClass()));
		featureBuilder.add(geometry);
		featureBuilder.add(classe);
		featureBuilder.add(largura);
		featureBuilder.add(larguraapp);
		if(ObjectUtil.isMemberClass(geometry.getClass(), Puntal.class)){
			collectionOfPoint.add(featureBuilder.buildFeature(null));
		}else if (ObjectUtil.isMemberClass(geometry.getClass(), Lineal.class)){
			collectionOfLinestring.add(featureBuilder.buildFeature(null));
		}else if (ObjectUtil.isMemberClass(geometry.getClass(), Polygonal.class)){
			collectionOfPolygon.add(featureBuilder.buildFeature(null));
		}

		String nome = "";
		if(classe == AREA_APP_DEGRADADA){
			nome = "AREA_DE_RECOMPOSICAO_DE_APP_DEGRADADA";
		}else if(classe == AREA_RECOMPOSICAO_AUC_SOBRE_APP){
			nome = "AREA_DE_RECOMPOSICAO_DE_AREA_DE_USO_CONSOLIDADA_SOBRE_APP";
		}else{
			nome = ClasseAreaImovel.findByCodigo(classe).toString()+"_"+classe;
		}
		setCollectionInMap(nome);
	}

	private void buildShapeFile(){
		try {
			for(Map.Entry<String, DefaultFeatureCollection> entry: groupFeatures.entrySet()){
				File file = null;
				file = createFile(entry.getKey());
				writeFeatureCollectionInShapeFile(file, entry.getValue(), entry.getValue().getSchema());
			}
		} catch (IOException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro na geração do arquivo ShapeFile. Tente novamente ou entre em contato com nosso suporte.");
		}
	}


	public void writeFeatureCollectionInShapeFile(File shapeFile, DefaultFeatureCollection collection, SimpleFeatureType schema) throws IOException{
		Transaction transaction = null;
		try{
			transaction = new DefaultTransaction("create");
			ShapefileDataStore newDataStore = getShapefileDataStore(shapeFile, schema);
			String typeName = newDataStore.getTypeNames()[0];
			SimpleFeatureSource featureSource = newDataStore.getFeatureSource(typeName);
			//se acontecer algum problema na geração dos arquivos shapes esse trecho de código não será executado
			if (featureSource instanceof SimpleFeatureStore) {
				SimpleFeatureStore featureStore = (SimpleFeatureStore) featureSource;
				featureStore.setTransaction(transaction);
				featureStore.addFeatures(collection);
				transaction.commit();
			} else {
				throw new SGIErrorException(" Ocorreu um erro na geração do arquivo ShapeFile. Tente novamente ou entre em contato com nosso suporte.");
			}
		}catch (IOException e) {
			e.printStackTrace();
			transaction.rollback();
			throw new SGIErrorException("Ocorreu um erro na geração do arquivo ShapeFile. Tente novamente ou entre em contato com nosso suporte.");
		} finally {
			transaction.close();
		}
	}

	/**
	 * Cria os arquivos necessários: .shp, .dbf, .shx, .prj, .fix.
	 *
	 *
	 * @param file arquivo shp
	 * @param schema descreve a estrutura do conteudo dos arquivos.
	 * @return
	 * @throws IOException
	 */
	private ShapefileDataStore getShapefileDataStore(File file, SimpleFeatureType schema) throws IOException{
		ShapefileDataStoreFactory dataStoreFactory = new ShapefileDataStoreFactory();
		ShapefileDataStore newDataStore = null;
		try {
			Map<String, Serializable> params = new HashMap<String, Serializable>();
			params.put("url", file.toURI().toURL());
			params.put("create spatial index", Boolean.TRUE);
			newDataStore = (ShapefileDataStore) dataStoreFactory.createNewDataStore(params);
			newDataStore.createSchema(schema);
			newDataStore.forceSchemaCRS(CRSUtil.getSirgas2000());//Caso encontre problemas na geração do arquivo .prj
		} catch (IOException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a geração do arquivo ShapeFile. Tente novamente ou entre em contato com nosso suporte.");
		}

		return newDataStore;
	}

	/**
	 * Descreve a estrutura do arquivo shape, mais especificamente seus atributos.
	 *
	 * @param tipo de geometria
	 * @return
	 */
	private static SimpleFeatureType createFeatureType(Class<? extends Geometry> geometry) {
		SimpleFeatureTypeBuilder builder = new SimpleFeatureTypeBuilder();
		builder.setName("dbf File");
		builder.setCRS(CRSUtil.getSirgas2000()); // <- Coordinate reference system
		builder.add("the_geom", geometry);
		builder.add("classe", Integer.class);
		builder.add("lagura", Double.class);
		builder.add("larguraapp", Double.class);

		final SimpleFeatureType simpleFeatureType = builder.buildFeatureType();

		return simpleFeatureType;
	}

	private File createFile(String nameFile) throws IOException {
		String originalName = buildNameShapeFile(nameFile);
		File file = new File(directoryFileAreasImovel, originalName);
		file.createNewFile();
		return file;
	}

	private String buildNameShapeFile(String nameFile) {
		StringBuilder name = new StringBuilder();
		name.append("CAR-RO_");
		name.append(nameFile.toUpperCase().replace(" ", "_"));
		name.append(".shp");

		String normalizedName  = Normalizer.normalize(name.toString(), Normalizer.Form.NFD);
		normalizedName = normalizedName.replaceAll("[^\\p{ASCII}]", "");
		return normalizedName;
	}

	public void createDirectoryToSave(){
		folderLocationName = model.getId()+"_CAR-RO_AREAS_GERADAS";
		directoryFileAreasImovel = new File(pathLocation, folderLocationName);
		directoryFileAreasImovel.mkdirs();
	}

	private void createZipFile() {
		try {
			zipName = "CAR-RO";
			if(model.getNumero() != null){
				zipName = model.getNumero()+"_INSCRITO";
			}else{
				zipName += "_INCOMPLETO";
			}

			zipName += ".zip";

			zip = new File(directoryFileAreasImovel, zipName);

			byte[] buffer = new byte[1024];
			FileOutputStream outputStream = new FileOutputStream(zip);
			ZipOutputStream zipOutputStream = new ZipOutputStream(outputStream);
			logger.debug("Iniciando compactação do diretório ["+directoryFileAreasImovel.getPath()+"]");
			for(String file: directoryFileAreasImovel.list()){

				File temp = new File(directoryFileAreasImovel, file);

				if(!zip.equals(temp)){//evita compactar uma cópia do arquivo zip
					logger.debug("compactando ["+file+"]");
					ZipEntry zipEntry = new ZipEntry(file);
					zipOutputStream.putNextEntry(zipEntry);
					FileInputStream fileInputStream = new FileInputStream(new File(directoryFileAreasImovel, file));
					int len;
					while((len = fileInputStream.read(buffer)) > 0){
						zipOutputStream.write(buffer, 0, len);
					}
					fileInputStream.close();
					temp.delete();
				}
			}
			logger.debug("Finalizado com sucesso. Size["+(zip.getUsableSpace()/1024)+" Kb]");
			zipOutputStream.closeEntry();
			zipOutputStream.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a criação do arquivo .zip.");
		} catch (IOException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a escrita de dados no arquivo .zip.");
		}
	}

	public String getZipPath(){
		return zip.getPath();
	}

	public File getZipFile(){
		return zip;
	}

	public String getZipWithFolderLocation() {
		return folderLocationName.concat("/").concat(getZipName());
	}

	public String getZipName() {
		return zipName;
	}

	public static String getZipWithFolderLocation(CAR model, String pathLocation){
		return new CAR2ShapeFileUtil(model, pathLocation).getZipWithFolderLocation();
	}

	public static String getZipName(CAR model, String pathLocation){
		return new CAR2ShapeFileUtil(model, pathLocation).getZipName();
	}

	public static String getZipPath(CAR model, String pathLocation){
		return new CAR2ShapeFileUtil(model, pathLocation).getZipPath();
	}

	public static File getZipFile(CAR model, String pathLocation){
		return new CAR2ShapeFileUtil(model, pathLocation).getZipFile();
	}
}
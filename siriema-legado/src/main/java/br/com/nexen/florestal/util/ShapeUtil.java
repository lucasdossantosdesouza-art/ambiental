package br.com.nexen.florestal.util;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

import org.apache.commons.io.FilenameUtils;
import org.apache.log4j.Logger;
import org.geotools.data.DataStore;
import org.geotools.data.DataStoreFinder;
import org.geotools.data.FeatureSource;
import org.geotools.data.FileDataStore;
import org.geotools.data.FileDataStoreFinder;
import org.geotools.feature.FeatureCollection;
import org.geotools.feature.FeatureIterator;
import org.geotools.filter.AreaFunction;
import org.opengis.feature.Feature;
import org.opengis.feature.simple.SimpleFeature;
import org.opengis.feature.simple.SimpleFeatureType;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;
import br.com.nexen.xfweb.util.XContext;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.io.WKTReader;

/**
 * Essa classe é um utilitário para transformação do arquivo shape para string, assim como recuperação
 * de dados como área, perímetro..<br>
 * 
 * @author Isis do Val
 */

public class ShapeUtil { 

	private static final Logger logger = Logger.getLogger(ShapeUtil.class);
	
	/**
	 * Converte o shapeFile informado em string.
	 * 
	 * @return String 
	 */
	
	@SuppressWarnings("deprecation")
	public String shapeFileToString(String shapeFileSHP) {
		String the_geom = ""; 

		
		try {

			File file = new File(shapeFileSHP);

			Map<String, URL> connect = new HashMap<String, URL>();
			connect.put("url", file.toURL());
			DataStore dataStore = DataStoreFinder.getDataStore(connect);
			String[] typeNames = dataStore.getTypeNames();
			String typeName = typeNames[0];
			FeatureSource<?, ?> featureSource = dataStore.getFeatureSource(typeName);
			FeatureCollection<?, ?> collection = featureSource.getFeatures();
			FeatureIterator<?> iterator = collection.features();
			
			while (iterator.hasNext()) {
				Feature feature = iterator.next();
				the_geom = the_geom + feature.getProperty("the_geom").getValue();
			}
						
		} catch (Exception e) {
			e.printStackTrace();
		}
		return the_geom;
	}
	
	@SuppressWarnings("deprecation")
	public String municipiosFromShapeFile(String shapeFileSHP) {
		String the_geom = ""; 
		
		try {
			File file = new File(shapeFileSHP);

			Map<String, URL> connect = new HashMap<String, URL>();
			connect.put("url", file.toURL());

			DataStore dataStore = DataStoreFinder.getDataStore(connect);
			String[] typeNames = dataStore.getTypeNames();
			String typeName = typeNames[0];

			FeatureSource<?, ?> featureSource = dataStore.getFeatureSource(typeName);
			FeatureCollection<?, ?> collection = featureSource.getFeatures();
			FeatureIterator<?> iterator = collection.features();

			
			while (iterator.hasNext()) {
				Feature feature = iterator.next();
				the_geom = the_geom + feature.getProperty("the_geom").getValue();
			}
			iterator.close();
			dataStore.dispose();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return the_geom;
	}	
	
	public Double getAreaFromShapeFile(String shapeFile) {
		Double area = 0.0;
		try{	
			Geometry geo = new WKTReader().read(shapeFile);
			area = new AreaFunction().getArea(geo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return area;
	}
	
	public Double getPerimeterFromShapeFile(String shapeFile) {
		Double perimetro = 0.0;
		try{	
			Geometry geo = new WKTReader().read(shapeFile);
			perimetro = new AreaFunction().getPerimeter(geo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return perimetro;
	}	
	
	public String getFileName(String file){
		if(file.indexOf("{")!=-1){
			StringTokenizer tk1 = new StringTokenizer(file, "{");
			tk1.nextToken();
			StringTokenizer nome = new StringTokenizer(tk1.nextToken(), "}");
			return nome.nextToken();
		} else {
			return file;
		}
	}
	
	
	@SuppressWarnings("deprecation")
	public String shapeFileToWKT(String shapeFile) throws IOException{
		File file = new File(shapeFile);
		
		Map<String, URL> connect = new HashMap<String, URL>();
		logger.debug("FILE EXISTS: "+file.exists());
		connect.put("url", file.toURL());
		DataStore dataStore = DataStoreFinder.getDataStore(connect);
		logger.debug("DATASTORE EXISTS: "+dataStore);
		String[] typeNames = dataStore.getTypeNames();
		String typeName = typeNames[0];

		FeatureSource<SimpleFeatureType, SimpleFeature> featureSource = dataStore.getFeatureSource(typeName);
		FeatureCollection<SimpleFeatureType, SimpleFeature> collection = featureSource.getFeatures();
		FeatureIterator<SimpleFeature> iterator = collection.features();
		
		String the_geom = "";
		if (iterator.hasNext()){
			Feature feature = iterator.next();
			the_geom = feature.getProperty("the_geom").getValue().toString();
			the_geom = normalizaWKT(the_geom);
		}
		iterator.close();
		dataStore.dispose();

		return the_geom;
		
	}
	
	/**
	 * Mï¿½todo utilitï¿½rio que retira o espaï¿½o entre o tipo do the_geom e as suas coordenadas,
	 * se isso não for feito o web service do SISLA retorna erro.
	 * 
	 * @param the_geom
	 * @return
	 * 
	 * @author jkuhnen
	 */
	public String normalizaWKT(String the_geom){
		StringBuilder sb = new StringBuilder(the_geom);
		sb.deleteCharAt(the_geom.indexOf(" ("));
		return sb.toString();
	}
	
	/**
	 * Valida se os shapefiles está com a extensão passada no parametro.
	 * @param extensao -  "dbf", "shp" ou "shx"
	 * @param shapefiles - arquivos recebidos por upload
	 * @return
	 * 
	 * @author jkuhnen
	 */
	public Boolean ehShapeValido(String extensao, String... shapefiles){
		for(String item : shapefiles){
			StringTokenizer tk = new StringTokenizer(this.getFileName(item), ".");
			tk.nextToken();
			if (!tk.nextToken().equals(extensao)){
				return false;
			}
		}
		return true;
	}
	

	
	@SuppressWarnings("deprecation")
	public FeatureIterator<SimpleFeature> getFeatureIterator(File file) throws IOException{
		FileDataStore store = null;
		try {
			store = FileDataStoreFinder.getDataStore(file.toURL());
		} catch (Exception e) {
			logger.error("Ocorreu um erro no arquivo shape file.",e);
		}
		FeatureSource<SimpleFeatureType, SimpleFeature> featureSource = store.getFeatureSource();
		FeatureCollection<SimpleFeatureType, SimpleFeature> collection = featureSource.getFeatures();
		FeatureIterator<SimpleFeature> features = collection.features();
		store.dispose();
		return features;
	}
	
	public String treatShapeURL(String commonName, String fileURL){
		int lastIndexOfSeparator = fileURL.lastIndexOf("/");
		String extension = FilenameUtils.getExtension(fileURL);
		
		return fileURL.substring(0, lastIndexOfSeparator)+"/"+commonName+"."+extension;
	}

	public void treatShapeFile(String commonName, File file){
		String extension = FilenameUtils.getExtension(file.getName());
		
		file.renameTo(new File(file.getParentFile(),commonName+"."+extension));
	}
	
	
	public void treatShape(XFacadeContext facadeContext, String shp, String dbf, String shx) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		String commonName = String.valueOf(new Date().getTime());

		String arquivoSHP = (String) facadeContext.getFields().get(shp);
		File fileSHP = null;
		if (arquivoSHP != null) {
			fileSHP = new File(XContext.getRealUploadedPath(arquivoSHP));
		}

		String arquivoDBF = (String) facadeContext.getFields().get(dbf);
		File fileDBF = null;
		if (arquivoDBF != null) {
			fileDBF = new File(XContext.getRealUploadedPath(arquivoDBF));
		}

		String arquivoSHX = (String) facadeContext.getFields().get(shx);
		File fileSHX = null;
		if (arquivoSHX != null) {
			fileSHX = new File(XContext.getRealUploadedPath(arquivoSHX));
		}

		/** valida as extensoes do shape **/
		validateShapeExtension(arquivoSHP, arquivoDBF, arquivoSHX);

		/** trata o SHP **/
		doRename(facadeContext, commonName, shp, arquivoSHP, fileSHP);
		/** trata do shx **/
		doRename(facadeContext, commonName, shx, arquivoSHX, fileSHX);
		/** trata do dbf **/
		doRename(facadeContext, commonName, dbf, arquivoDBF, fileDBF);

	}

	private void validateShapeExtension(String arquivoSHP, String arquivoDBF, String arquivoSHX) throws FacadeException, FacadeErrorException,
			FacadeWarnException, FacadeInfoException {

		if (arquivoSHP != null) {
			/** Valida a extensao dos arquivos do shape **/
			Validator.assertEquals("No campo Arquivo Shape .shp, informe o arquivo shape com extensão .shp.", FilenameUtils.getExtension(arquivoSHP)
					.toLowerCase(), "shp");
		}
		if (arquivoDBF != null) {
			Validator.assertEquals("No campo Arquivo Shape .dbf, informe o arquivo shape com extensão .dbf.", FilenameUtils.getExtension(arquivoDBF)
					.toLowerCase(), "dbf");
		}
		if (arquivoSHX != null) {
			Validator.assertEquals("No campo Arquivo Shape .shx, informe o arquivo shape com extensão .shx.", FilenameUtils.getExtension(arquivoSHX)
					.toLowerCase(), "shx");
		}

	}

	private void doRename(XFacadeContext facadeContext, String commonName, String fieldName, String fileURL, File file) {
		if (facadeContext != null && commonName != null && fieldName != null && fileURL != null && file != null) {
			facadeContext.getFields().remove(fieldName);
			facadeContext.getFields().put(fieldName, this.treatShapeURL(commonName, fileURL));
			this.treatShapeFile(commonName, file);
		}
	}

}

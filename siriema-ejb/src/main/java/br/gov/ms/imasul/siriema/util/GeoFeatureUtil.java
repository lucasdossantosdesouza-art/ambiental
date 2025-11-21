package br.gov.ms.imasul.siriema.util;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Named;

import org.apache.log4j.Logger;
import org.geotools.data.DataStore;
import org.geotools.data.DataStoreFinder;
import org.geotools.data.FeatureSource;
import org.geotools.feature.FeatureCollection;
import org.geotools.feature.FeatureIterator;
import org.geotools.geometry.jts.JTS;
import org.geotools.referencing.CRS;
import org.opengis.feature.Feature;
import org.opengis.feature.Property;
import org.opengis.feature.simple.SimpleFeature;
import org.opengis.feature.simple.SimpleFeatureType;
import org.opengis.geometry.MismatchedDimensionException;
import org.opengis.referencing.FactoryException;
import org.opengis.referencing.crs.CoordinateReferenceSystem;
import org.opengis.referencing.operation.MathTransform;
import org.opengis.referencing.operation.TransformException;

import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.MultiPolygon;

/**
 *
 * @author Rayner Correa
 */

@Named
public class GeoFeatureUtil implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	private Logger log = Logger.getLogger(GeoFeatureUtil.class);
	
	private String shp;
	
	public GeoFeatureUtil() {

	}

	@SuppressWarnings("deprecation")
	public FeatureIterator<SimpleFeature> getFeatureIterator(File file) throws IOException{
		Map<String, Serializable> connect = new HashMap<String, Serializable>();
		connect.put("url", file.toURL());
		
		DataStore dataStore = DataStoreFinder.getDataStore(connect);
		String[] typeNames = dataStore.getTypeNames();
		String typeName = typeNames[0];
		FeatureSource<SimpleFeatureType, SimpleFeature> featureSource = dataStore.getFeatureSource(typeName);
		FeatureCollection<SimpleFeatureType, SimpleFeature> collection = featureSource.getFeatures();

		return collection.features();
	}

	public List<Feature> getFeaturesByProperty(String shapeFile, String property, String[] values) throws SGIException {
		List<Feature> features = new ArrayList<Feature>();
		if (shapeFile != null && !shapeFile.isEmpty()) {
			try {
				File file = FileSystemUtil.getFileFromURL(shapeFile);

				FeatureIterator<SimpleFeature>  iterator = getFeatureIterator(file);
				while (iterator.hasNext()) {
					Feature feature = iterator.next();
					Collection<Property> properties = feature.getProperties();
					for (Property p : properties) {
						if (p.getName().toString().matches("(?i)"+property)) {
							if (Arrays.asList(values).contains(p.getValue().toString())) {
								features.add(feature);
							}
						}
					}
				}
				iterator.close();
				
			} catch (IOException e) {
				throw new SGIErrorException(e.getMessage());
			} catch (Exception e) {
				throw new SGIErrorException("Ocorreu um erro ao processar o arquivo ShapeFile. Tente novamente ou entre em contato com nosso suporte.");
			}
		}
		
		return features;
	}
	
	public Double getArea(Feature feature, String projecaoWKT) throws SGIErrorException{
		Geometry geometry = (Geometry) feature.getDefaultGeometryProperty().getValue();
		
		try {
			CoordinateReferenceSystem crs = CRS.parseWKT(projecaoWKT);
			MathTransform transform = 
					CRS.findMathTransform(crs, CRSUtil.getConicaAlbers(), true);
			Geometry transformedPolygon = JTS.transform(geometry, transform);
			// retorna a area na unidade HA
	        return transformedPolygon.getArea()/10000; 
		} catch (FactoryException e) {
			// falha geral no geotools esse sera o menor dos probelmas
			return null;
		} catch (MismatchedDimensionException e) {
			throw new SGIErrorException("Ocorreu uma falha de transformação da projeção informada para a projeção padrão. Favor verificar se a projeção escolhida está correta.");
		} catch (TransformException e) {
			throw new SGIErrorException("Ocorreu uma falha de transformação da projeção informada para a projeção padrão. Favor verificar se a projeção escolhida está correta.");
		} 
	}
	
	public Double getSomaAreasFromFeatures(List<Feature> features, String projecaoWKT){
		Double areaTotal = 0.0d;
		for(Feature obj : features){
			areaTotal += getArea(obj, projecaoWKT);
			
			log.debug("Área Total: " + areaTotal);
		}
		return areaTotal;
	}
	
	public Double getAreaFromFeatures(SimpleFeature feature){
		Double areaTotal = 0.0;
		MultiPolygon multiPolygon = (MultiPolygon) feature.getAttribute(0);
		areaTotal = (Double) multiPolygon.getArea();
			
		return areaTotal/10000;
	}
	
	public String featureToWKT(Feature feature) throws IOException{
			String wkt;
			wkt = (feature.getProperty("the_geom").getValue().toString());
		
		return wkt;
	}
	
	public String getShp() {
		return shp;
	}
	public void setShp(String shp) {
		this.shp = shp;
	}
}
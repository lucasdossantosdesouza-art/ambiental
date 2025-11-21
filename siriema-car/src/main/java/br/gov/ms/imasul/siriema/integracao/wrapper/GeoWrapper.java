package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;

import org.codehaus.jettison.json.JSONException;

import br.gov.ms.imasul.siriema.model.GeoJSONObject;
import br.gov.ms.imasul.siriema.util.CRSUtil;
import br.gov.ms.imasul.siriema.util.GeoUtil;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.MultiPoint;
import com.vividsolutions.jts.geom.MultiPolygon;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geom.Polygon;
import com.vividsolutions.jts.io.ParseException;

public class GeoWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public GeoWrapper(String tipo, Double area, Double largura,
			String wkt) {
		super();
		this.tipo = tipo;
		this.area = area;
		this.largura = largura;
		this.geoJson = buildGeoJson(wkt);
	}

	public GeoWrapper() {
	}

	private String tipo;
	
	private Double area;
	
	private Double largura;
	
	private String geoJson;

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Double getArea() {
		return area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	public Double getLargura() {
		return largura;
	}

	public void setLargura(Double largura) {
		this.largura = largura;
	}
	
	public String getGeoJson() {
		return geoJson;
	}
	
	public void setGeoJson(String wkt) {
		this.geoJson = buildGeoJson(wkt);
	}

	private String buildGeoJson(String wkt) {
		try {

			if(this.tipo != null && this.tipo.contains("APP")){
				Geometry g = new GeoUtil().getGeometry(wkt);
				if(g != null && (g instanceof Point || g instanceof MultiPoint)){
					Geometry temp = new GeoUtil().geometryBuffer(g.toText(), CRSUtil.getSirgas2000().toWKT(), 0.00001, false);
					if(temp instanceof MultiPolygon){
						g = temp;
					}else{
						g = new GeometryFactory().createMultiPolygon(new Polygon[]{(Polygon) temp});
					}
				}else if(g instanceof Polygon){
					g = new GeometryFactory().createMultiPolygon(new Polygon[]{(Polygon)g});
				}
				wkt = g.toText();
			}else if(this.tipo == null){
				throw new NullPointerException("Tipo está vazio.");
			}
			
			return  "GEO["+GeoJSONObject.buildFeatureType(wkt).getGeometry().toString()+"]GEO";
		} catch (JSONException | ParseException e) {
			e.printStackTrace();
			return null;
		} 
	}
}

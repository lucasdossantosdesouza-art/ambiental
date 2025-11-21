package br.gov.ms.imasul.siriema.model;

import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.geotools.geojson.geom.GeometryJSON;
import org.geotools.geometry.jts.WKTReader2;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.PrecisionModel;
import com.vividsolutions.jts.io.ParseException;
import com.vividsolutions.jts.io.WKTReader;

public class GeoJSONObject extends JSONObject {

	public static final String TYPE_MEMBER = "type";
	public static final String GEOMETRY_MEMBER = "geometry";
	public static final String PROPERTIES_MEMBER = "properties";
	public static final String FEATURES_MEMBER = "features";
	public static final String CRS_MEMBER = "crs";

	private GeoJSONType type;

	public GeoJSONObject(GeoJSONType type) {
		super();
		setType(type);
	}

	public GeoJSONObject() {
		super();
		setType(GeoJSONType.FEATURE);
	}

	private void setType(GeoJSONType type) {
		this.type = type;

		try {
			this.put(TYPE_MEMBER, this.type.getName());

			if (isFeature()) {
				setGeometry(new JSONObject());
				setProperties(new JSONObject());

			} else if (isFeatureCollection()) {
				setFeatures(new JSONArray());
			}
		} catch (JSONException e) {
			e.printStackTrace();
		}
	}

	public JSONObject getGeometry() throws JSONException {
		return this.getJSONObject(GEOMETRY_MEMBER);
	}

	private void setGeometry(JSONObject geometry) throws JSONException {
		this.put(GEOMETRY_MEMBER, geometry);
	}

	public JSONObject getProperties() throws JSONException {
		return this.getJSONObject(PROPERTIES_MEMBER);
	}

	private void setProperties(JSONObject properties) throws JSONException {
		this.put(PROPERTIES_MEMBER, properties);
	}
	
	public void addProperty(String key, Object value) throws JSONException {
		getProperties().put(key, value);
	}

	public JSONArray getFeatures() throws JSONException {
		return this.getJSONArray(FEATURES_MEMBER);
	}

	private void setFeatures(JSONArray features) throws JSONException {
		this.put(FEATURES_MEMBER, features);
	}
	
	public void addFeature(JSONObject feature) throws JSONException {
		getFeatures().put(feature);
	}
	
	public JSONObject getCRS() throws JSONException {
		return this.getJSONObject(CRS_MEMBER);
	}

	public void setCRS(JSONObject crs) throws JSONException {
		this.put(CRS_MEMBER, crs);
	}

	public boolean isFeature() {
		return isType(GeoJSONType.FEATURE);
	}

	public boolean isFeatureCollection() {
		return isType(GeoJSONType.FEATURECOLLECTION);
	}

	public boolean isType(GeoJSONType type) {
		return this.type.equals(type);
	}
	
	public static GeoJSONObject buildFeatureType(String wkt) throws JSONException, ParseException {
		WKTReader r = new WKTReader2();
		GeometryJSON gj = new GeometryJSON(new PrecisionModel(PrecisionModel.FLOATING).getMaximumSignificantDigits());
		Geometry geometry = r.read(wkt);

		GeoJSONObject geojson = new GeoJSONObject();
		geojson.setGeometry(new JSONObject(gj.toString(geometry)));

		return geojson;
	}

	public static GeoJSONObject buildFeatureWithWkt(String wkt) throws JSONException {
		String geoJson = "{ \"geometry\": \"" + wkt + "\" }";

		GeoJSONObject feature = new GeoJSONObject();
		feature.setGeometry(new JSONObject(geoJson));

		return feature;
	}

}
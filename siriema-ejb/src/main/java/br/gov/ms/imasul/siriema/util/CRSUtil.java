package br.gov.ms.imasul.siriema.util;

import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.geotools.metadata.iso.citation.Citations;
import org.geotools.referencing.CRS;
import org.geotools.referencing.wkt.Formattable;
import org.geotools.resources.CRSUtilities;
import org.opengis.referencing.FactoryException;
import org.opengis.referencing.crs.CoordinateReferenceSystem;
import org.opengis.referencing.operation.MathTransform;

public class CRSUtil {

	private static final String Conica_Albers_Brasil = 
			"PROJCS[\"Conica_Equivalente_de_Albers_Brasil\","
			+ "GEOGCS[\"GCS_SIRGAS2000\","
				+ "DATUM[\"D_SIRGAS2000\","
				+ "SPHEROID[\"Geodetic_Reference_System_of_1980\",6378137,298.2572221009113]],"
				+ "PRIMEM[\"Greenwich\",0.0],"
				+ "UNIT[\"Degree\",0.017453292519943295]],"
			+ "PROJECTION[\"Albers\"],"
			+ "PARAMETER[\"False_Easting\",5000000],"
			+ "PARAMETER[\"False_Northing\",10000000],"
			+ "PARAMETER[\"Central_Meridian\",-54.0],"
			+ "PARAMETER[\"Standard_Parallel_1\",-2.0],"
			+ "PARAMETER[\"Standard_Parallel_2\",-22.0],"
			+ "PARAMETER[\"Latitude_Of_Origin\",-12.0],"
			+ "UNIT[\"Meter\",1.0]]";
	
	public static final String SIRGAS_2000 =
							"GEOGCS[\"SIRGAS 2000\","
						+ 	"DATUM[\"D_SIRGAS_2000\","
						+ 	"SPHEROID[\"GRS_1980\",6378137,298.257222101]],"
						+ 	"PRIMEM[\"Greenwich\",0],"
						+ 	"UNIT[\"Degree\",0.01745329251994328],"
						+ 	"AUTHORITY[\"EPSG\",\"4674\"]]";
	
	public static CoordinateReferenceSystem getConicaAlbers() {
		try {
			return CRS.parseWKT(Conica_Albers_Brasil);
		} catch (FactoryException e) {
			return null;
		}
	}
	
	public static CoordinateReferenceSystem getSirgas2000() {
		try {
			return CRS.parseWKT(SIRGAS_2000);
		} catch (FactoryException e) {
			return null;
		}
	}
	
	public static MathTransform getAlbersTransform(CoordinateReferenceSystem crs) throws FactoryException {
		return CRS.findMathTransform(crs, CRSUtil.getConicaAlbers(), true);
	}
	
	public static MathTransform getCRSTransform(CoordinateReferenceSystem crs) throws FactoryException {
		return CRS.findMathTransform(CRSUtil.getConicaAlbers(), crs, true);
	}
	
	public static boolean isLinear(CoordinateReferenceSystem crs) {
		return CRSUtilities.getUnit(crs.getCoordinateSystem()).toString().equals("m");
	}
	
	public static boolean isLinear(String textCRS) throws FactoryException {
		return isLinear(CRS.parseWKT(textCRS));
	}
	
	public static boolean isAngular(String textCRS) throws FactoryException {
		return isAngular(CRS.parseWKT(textCRS));
	}
	
	public static boolean isAngular(CoordinateReferenceSystem crs) {
		return !isLinear(crs);
	}
	
	public static String formatCRS(String textCRS) throws FactoryException {
		Formattable formattable = (Formattable) CRS.parseWKT(textCRS);
		return formattable.toWKT(Citations.OGC, 2);
	}
	
    /**
     * @see <a href="http://geojson.org/geojson-spec.html#coordinate-reference-system-objects">GeoJSON Coordinate Reference System Objects</a>
     */
	public static JSONObject getJson(CoordinateReferenceSystem crs)
			throws JSONException, FactoryException {
		
		JSONObject json = new JSONObject();

		json.put("type", "name");
		
		JSONObject properties = new JSONObject();
		properties.put("name", getCode(crs).toString());
		
		json.put("properties", properties);
		
		return json;
	}
	
	public static Integer getCode(CoordinateReferenceSystem crs)
			throws FactoryException {
		return CRS.lookupEpsgCode(crs, true);
	}

	public static String getIdentifier(CoordinateReferenceSystem crs)
			throws FactoryException {
		return "EPSG:" + getCode(crs);
	}

	public static String getWkt(CoordinateReferenceSystem crs) {
		return crs.toWKT();
	}
	
}

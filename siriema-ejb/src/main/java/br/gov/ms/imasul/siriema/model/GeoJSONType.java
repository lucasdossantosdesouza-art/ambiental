package br.gov.ms.imasul.siriema.model;

public enum GeoJSONType {

    /**
     * @see <a href="http://geojson.org/geojson-spec.html#point">GeoJSON Point geometry object</a>
     */
    POINT("Point"),
    
    /**
     * @see <a href="http://geojson.org/geojson-spec.html#multipoint">GeoJSON MultiPoint geometry object</a>
     */
    MULTIPOINT("MultiPoint"),
    
    /**
     * @see <a href="http://geojson.org/geojson-spec.html#linestring">GeoJSON LineString geometry object</a>
     */
    LINESTRING("LineString"),
    
    /**
     * @see <a href="http://geojson.org/geojson-spec.html#multilinestring">GeoJSON MultiLineString geometry object</a>
     */
    MULTILINESTRING("MultiLineString"),
    
    /**
     * @see <a href="http://geojson.org/geojson-spec.html#polygon">GeoJSON Polygon geometry object</a>
     */
    POLYGON("Polygon"),
    
    /**
     * @see <a href="http://geojson.org/geojson-spec.html#multipolygon">GeoJSON MultiPolygon geometry object</a>
     */
    MULTIPOLYGON("MultiPolygon"),
    
    /**
     * @see <a href="http://geojson.org/geojson-spec.html#linestring">GeoJSON collection of geometry objects</a>
     */
    GEOMETRYCOLLECTION("GeometryCollection"),
    
    /**
     * @see <a href="http://geojson.org/geojson-spec.html#feature-objects">GeoJSON feature object</a>
     */
    FEATURE("Feature"),
    
    /**
     * @see <a href="http://geojson.org/geojson-spec.html#linestring">GeoJSON collection of feature objects</a>
     */
	FEATURECOLLECTION("FeatureCollection");

	
	private String name;
	
	private GeoJSONType(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}
	
	public static GeoJSONType fromName(final String name) {
		return valueOf(name.toUpperCase());
	}

}

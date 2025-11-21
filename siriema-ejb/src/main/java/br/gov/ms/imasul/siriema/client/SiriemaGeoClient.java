package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.util.HttpUtil;
import org.apache.http.client.ClientProtocolException;
import org.apache.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class SiriemaGeoClient {

	private static Logger logger = Logger.getLogger(SiriemaGeoClient.class);

	private final static String SERVER_PROPERTIES = "META-INF/server.properties";

	public static String getHostName() {
		Properties prop = new Properties();
		
		try {
			InputStream input = SiriemaGeoClient.class.getClassLoader().getResourceAsStream(SERVER_PROPERTIES);
			
			if (input == null) {
				logger.error("Arquivo de proprieadade não encontrado: "+ SERVER_PROPERTIES);
				return null;
			}

			prop.load(input);

		} catch (IOException e) {
			e.printStackTrace();
		}

		return prop.getProperty("siriemaGeoHostUrl");

	}
	
	/** @param json no formato {"areaImovelId": Integer, "biomas": [{"nome":String},{"nome":String}]}*/
	public String verificaAreaPorBiomas(String json) throws ClientProtocolException, IOException {
		return (String) new HttpUtil().executeHttpPost(getHostName()+"/siriemageo/resources/carRS/getIntersectionFromAreaImovelByBioma", json);
	}
	
	/** @param json no formato {"geometry": String, "projecao": String}*/
	public Boolean verificaInterseccaoComAreaPlaniciePantanal(String json) throws ClientProtocolException, IOException {
		String result = new HttpUtil().executeHttpPost(getHostName()+"/siriemageo/resources/carRS/checkIntersectWithAreaPlaniciePantanal", json).toString();
		
		return new Boolean(result);
	}
	
	/** @param json no formato {"carId": Integer, "porcentagem": Double}*/
	public Boolean verificaSeEstaNoMS(String json) throws ClientProtocolException, IOException {
		String result = new HttpUtil().executeHttpPost(getHostName()+"/siriemageo/resources/carRS/getIntersectionAreaDentroDoMS", json).toString();
		return new Boolean(result);
	}
	
	/** @param json no formato {"carId": Integer, "classe1": Integer, "classe2":Integer}*/
	public Boolean checkIntersectsBetweenClasses(String json) throws ClientProtocolException, IOException{
		String result = new HttpUtil().executeHttpPost(getHostName()+"/siriemageo/resources/carRS/checkIntersectsBetweenClasses", json).toString();
		return new Boolean(result);
	}
	
	/**
	 * Recebe um json no formato {areaImovelId: Integer} e apaga essa área no Sisla
	 * @param json 
	 * @throws ClientProtocolException
	 * @throws IOException
	 */
	public void deleteAreaImovelById(String json) throws ClientProtocolException, IOException {
		new HttpUtil().executeHttpPost(getHostName()+"/siriemageo/resources/carRS/deleteAreaImovelById", json);
	}
	
	/**
	 * Recebe um json no formato {"car": Integer, "referencia": Integer, "classe": Integer, "grupo": Integer, "largura": Integer, "wkt": String, "projecao": Integer} e apaga essa área no Sisla
	 * @param json 
	 * @throws ClientProtocolException
	 * @throws IOException
	 */
	public void saveAreaImovel(String json) throws ClientProtocolException, IOException {
		new HttpUtil().executeHttpPost(getHostName()+"/siriemageo/resources/carRS/saveAreaImovel", json);
	}
	
	/**
	 * Atualiza o numero do Car nas classes Area Imovel.
	 * 
	 * @param json no formato {"carId" : Integer, "novoNumeroCar" : String}
	 * @throws ClientProtocolException
	 * @throws IOException
	 */
	public void updateClasseAreaImovelSetNumeroCarWhereId(String json) throws ClientProtocolException, IOException {
		new HttpUtil().executeHttpPost(getHostName()+"/siriemageo/resources/carRS/updateClasseAreaImovelSetNumeroCarWhereId", json);
	}
	
	/**
	 * Retorna todas as Terras Indigenas do Sisla.
	 * 
	 * @throws ClientProtocolException
	 * @throws IOException
	 */
	public String getAllTerrasIndigenas() throws ClientProtocolException, IOException{
		return new HttpUtil().executeHttpPost(getHostName()+"/siriemageo/resources/carRS/getAllTerrasIndigenas");
	}

	/** @param json no formato {"carId": Integer, "classe": Integer, "grupo": Integer}*/
	public Boolean checkIntersectsBetweenClasseAndGrupo(String json) throws ClientProtocolException, IOException{
		String result = new HttpUtil().executeHttpPost(getHostName()+"/siriemageo/resources/carRS/checkIntersectsBetweenClasses", json).toString();
		return new Boolean(result);
	}
	
	/** @param json no formato {"geometria": String, "projecao": String}*/
	public Boolean intersectaTerrasIndigenas(String json) throws ClientProtocolException, IOException{
		String result = new HttpUtil().executeHttpPost(getHostName()+"/siriemageo/resources/carRS/intersectaTerrasIndigenas", json).toString();
		return new Boolean(result);
	}
	
	/** @param json no formato {"geometria": String, "projecao": String}*/
	public Boolean intersectaUnidadeDeConservacao(String json) throws ClientProtocolException, IOException{
		String result = new HttpUtil().executeHttpPost(getHostName()+"/siriemageo/resources/carRS/intersectaUnidadeDeConservacao", json).toString();
		return new Boolean(result);
	}
 }

package br.gov.ms.imasul.siriema.util;

import br.com.common.util.logger.Logger;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.simple.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.codehaus.jettison.json.JSONArray;

public class HttpUtil {
	
	private static final Logger log = Logger.getLogger(HttpUtil.class);
	
	public String executeHttpPost(String url) throws IOException {
		String jsonOutput = "";
		CloseableHttpClient httpClient = HttpClientBuilder.create().build();
		
		try {
			HttpPost postRequest = new HttpPost(url);
			HttpResponse response = httpClient.execute(postRequest);

			if (response.getStatusLine().getStatusCode() != 200) {
				throw new RuntimeException("Failed : HTTP error code : "+response.getStatusLine().getStatusCode());
			}

			BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));

			String line;
			while ((line = br.readLine()) != null) {
				jsonOutput += line;
			}
		} finally {
			httpClient.close();
		}
		
		return jsonOutput;
	}
	
	public String executeHttpPost(String url, String param) throws IOException {
		String jsonOutput = "";
		CloseableHttpClient httpClient = HttpClientBuilder.create().build();
		
		try {
			HttpPost postRequest = new HttpPost(url);
			
			StringEntity requestEntity = new StringEntity(param, ContentType.APPLICATION_JSON);
			postRequest.setEntity(requestEntity);
			
			HttpResponse response = httpClient.execute(postRequest);

			if (response.getStatusLine().getStatusCode() != 200) {
				throw new RuntimeException("Failed : HTTP error code : "+response.getStatusLine().getStatusCode());
			}

			BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));

			String line;
			while ((line = br.readLine()) != null) {
				jsonOutput += line;
			}
		} finally {
			httpClient.close();
		}
		
		return jsonOutput;
	}
	
	public String executeHttpPost(String url, Map<String, String> map) throws IOException{
		String jsonOutput = "";
		CloseableHttpClient httpClient = HttpClientBuilder.create().build();
		
		try {
			
			HttpPost postRequest = new HttpPost(url);
			
			List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
			
			for(Entry<String, String> entry: map.entrySet()){
				nameValuePairs.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
			}
			
			postRequest.setEntity(new UrlEncodedFormEntity(nameValuePairs));
			
			HttpResponse response = httpClient.execute(postRequest);
			
			if (response.getStatusLine().getStatusCode() != 200) {
				throw new RuntimeException("Failed : HTTP error code : "+response.getStatusLine().getStatusCode());
			}

			BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));

			String line;
			while ((line = br.readLine()) != null) {
				jsonOutput += line;
			}
		} finally {
			httpClient.close();
		}
		
		return jsonOutput;
	}

	public HttpResponse executePost(String url, JSONObject json) throws Exception{
		CloseableHttpClient httpClient = HttpClientBuilder.create().build();
		HttpResponse response = null;
		HttpPost postRequest = new HttpPost(url);
		StringEntity requestEntity = new StringEntity(json.toString(), ContentType.APPLICATION_JSON);
		postRequest.setEntity(requestEntity);
		response = httpClient.execute(postRequest);

		if (response.getStatusLine().getStatusCode() != 200 && response.getStatusLine().getStatusCode() != 400) {
			throw new RuntimeException("Failed : HTTP error code : "+response.getStatusLine().getStatusCode());
		}else if(response.getStatusLine().getStatusCode() == 400){
			String jsonResponse = new String( EntityUtils.toByteArray(response.getEntity()));
			throw new RuntimeException(jsonResponse);
		}

		return response;
	}

	public HttpResponse executePost(String url, JSONArray json) throws Exception{
		CloseableHttpClient httpClient = HttpClientBuilder.create().build();
		HttpResponse response = null;
		HttpPost postRequest = new HttpPost(url);
		StringEntity requestEntity = new StringEntity(json.toString(), ContentType.APPLICATION_JSON);
		postRequest.setEntity(requestEntity);
		response = httpClient.execute(postRequest);

		if (response.getStatusLine().getStatusCode() != 200 && response.getStatusLine().getStatusCode() != 400) {
			throw new RuntimeException("Failed : HTTP error code : "+response.getStatusLine().getStatusCode());
		}else if(response.getStatusLine().getStatusCode() == 400){
			String jsonResponse = new String( EntityUtils.toByteArray(response.getEntity()));
			throw new RuntimeException(jsonResponse);
		}

		return response;
	}

	public HttpResponse executeDelete(String url) throws Exception{
		CloseableHttpClient httpClient = HttpClientBuilder.create().build();
		HttpResponse response = null;
		HttpDelete deleteRequest = new HttpDelete(url);
		response = httpClient.execute(deleteRequest);

		if (response.getStatusLine().getStatusCode() != 200 && response.getStatusLine().getStatusCode() != 400) {
			throw new RuntimeException("Failed : HTTP error code : "+response.getStatusLine().getStatusCode());
		}else if(response.getStatusLine().getStatusCode() == 400){
			String jsonResponse = new String( EntityUtils.toByteArray(response.getEntity()));
			throw new RuntimeException(jsonResponse);
		}

		return response;
	}

	public HttpResponse executeGet(String url) throws Exception{
		CloseableHttpClient httpClient = HttpClientBuilder.create().build();
		HttpResponse response = null;
		HttpGet getRequest = new HttpGet(url);
		response = httpClient.execute(getRequest);

		if (response.getStatusLine().getStatusCode() != 200 && response.getStatusLine().getStatusCode() != 400) {
			throw new RuntimeException("Failed : HTTP error code : "+response.getStatusLine().getStatusCode());
		}else if(response.getStatusLine().getStatusCode() == 400){
			String jsonResponse = new String(EntityUtils.toByteArray(response.getEntity()));
			throw new RuntimeException(jsonResponse);
		}

		return response;
	}

	public HttpResponse executePut(String url, JSONObject json) throws Exception{
		CloseableHttpClient httpClient = HttpClientBuilder.create().build();
		HttpResponse response = null;
		HttpPut putRequest = new HttpPut(url);
		StringEntity requestEntity = new StringEntity(json.toString(), ContentType.APPLICATION_JSON);
		putRequest.setEntity(requestEntity);
		response = httpClient.execute(putRequest);

		if (response.getStatusLine().getStatusCode() != 200 && response.getStatusLine().getStatusCode() != 400) {
			throw new RuntimeException("Failed : HTTP error code : "+response.getStatusLine().getStatusCode());
		}else if(response.getStatusLine().getStatusCode() == 400){
			String jsonResponse = new String( EntityUtils.toByteArray(response.getEntity()));
			throw new RuntimeException(jsonResponse);
		}

		return response;
	}
	
	public static String toJson(Object lista) {

		ObjectMapper mapper = new ObjectMapper();
		
		try {
			String json = mapper.writeValueAsString(lista);
			return json;
		
		} catch (IOException ex) {
			String nameMethod = Thread.currentThread().getStackTrace()[1].getMethodName();
			log.error("Erro ao iniciar o método '" + nameMethod + "'.", ex);	
		}
		
		return null;
	}
}

package br.gov.ms.imasul.siriema.bo;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import br.gov.ms.imasul.siriema.client.MicroServiceGeoTriboIndigenaClient;
import br.gov.ms.imasul.siriema.domain.TriboIndigena;
import org.apache.http.client.ClientProtocolException;
import org.codehaus.jettison.json.JSONException;
import org.javers.common.collections.Lists;

public class TriboIndigenaBO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public List<String> getAllTribos() throws Exception {
		try {
			List<TriboIndigena> triboIndigenas= new MicroServiceGeoTriboIndigenaClient().findAll();
			
			List<String> tribos = new ArrayList<String>();

			for(TriboIndigena triboIndigena : triboIndigenas){
				tribos.add(new String(triboIndigena.getTerraiNom().getBytes(), "UTF-8"));
			}
			
			Collections.sort(tribos, new Comparator<String>() {
				public int compare(String o1, String o2) {
					return o1.compareTo(o2);
				};
			});
			
			return tribos;
		} catch (ClientProtocolException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return null;
	}

	public List<String> buildListTriboFromString(String tribos) {
		if(tribos == null){
			return new ArrayList<String>();
		}
		
		if(tribos != null && tribos.contains(",")){
			return new ArrayList<String>(Lists.asList(tribos.split(",")));
		}else{
			return new ArrayList<String>(Lists.asList(tribos));
		}
	}

	public String buildStringFromListTribos(List<String> tribos) {
		return tribos != null ? tribos.toString().replace("[", "").replace("]", "") : null;
	}
}

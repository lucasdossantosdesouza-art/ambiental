package br.gov.ms.imasul.siriema.util;

import java.util.List;

import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.entity.Pessoa;

public class OficioMinisterioPublicoConverterJson {
	
	public List<OficioMinisterioPublico> converterJsonForListObject(String json){
		try {
			JSONArray jsonArray = new JSONArray(json);
			for (int i = 0; i < jsonArray.length(); i++) {
				converterJsonForObject(jsonArray.getJSONObject(i));
			}
			System.out.println(jsonArray);
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	public OficioMinisterioPublico converterJsonForObject(JSONObject json) throws JSONException{
		OficioMinisterioPublico novo = new OficioMinisterioPublico();
		
		novo.setDescricao(json.getString("descricao"));
		novo.setNumeroOficio(json.getString("numeroOficio"));
		
		return novo;
	}
	
	public Pessoa converterPessoa(JSONObject jsonObject){
		Pessoa pessoa = new Pessoa() {
			
			@Override
			public void setNomePessoa(String nome) {
				
			}
			
			@Override
			public String getNumeroIdentificacao() {
				// TODO Auto-generated method stub
				return null;
			}
			
			@Override
			public String getNomePessoa() {
				// TODO Auto-generated method stub
				return null;
			}
		};
		
		
		return null;
		
	}
	
}

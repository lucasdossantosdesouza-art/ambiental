package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.Aquifero;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoAquiferoClient {

    JSONObject json = null;
    Gson gson = new Gson();

    public Integer saveAquifero(Aquifero aquifero) throws  Exception {
        json = new JSONObject();

        json.put("nome",aquifero.getNome());
        json.put("corpodagua",aquifero.getCorpodagua());
        json.put("projecao",aquifero.getProjecao());
        json.put("wkt",aquifero.getWkt());
        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf( HostClient.HOSTGEO + "/aquifero"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        Aquifero aquiferoResult = null;
        aquiferoResult = (Aquifero) gson.fromJson(jsonResponse.toString(), Aquifero.class);

        return aquiferoResult.getId();
    }

    public boolean deleteAquifero(Integer idAquifero) throws  Exception {

        HttpResponse httpResponse = new HttpUtil().executeDelete(String.valueOf(HostClient.HOSTGEO + "/aquifero/" + idAquifero));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

    public Integer updateAquifero(Aquifero aquifero) throws  Exception {
        json = new JSONObject();

        json.put("id",aquifero.getId());
        json.put("nome",aquifero.getNome());
        json.put("corpodagua",aquifero.getCorpodagua());
        json.put("projecao",aquifero.getProjecao());
        json.put("wkt",aquifero.getWkt());
        HttpResponse httpResponse = new HttpUtil().executePut(String.valueOf(HostClient.HOSTGEO + "/aquifero"),json);

        return httpResponse.getStatusLine().getStatusCode();
    }

    public List<Integer> listaAquiferos(Aquifero aquifero)throws  Exception  {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HostClient.HOSTGEO + "/aquifero/"+
                java.net.URLEncoder.encode(aquifero.getWkt(),"ISO-8859-1")) );
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<Integer> aquiferos = null;
        aquiferos = (List<Integer>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<Integer>>() {
        }.getType());

        return aquiferos;
    }




}

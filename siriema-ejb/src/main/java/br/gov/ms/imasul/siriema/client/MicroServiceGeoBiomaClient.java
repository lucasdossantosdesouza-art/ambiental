package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.Bioma;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoBiomaClient {

    Gson gson = new Gson();
    JSONObject json = null;

    public List<String> findBioma(String wkt, Integer projecao) throws  Exception {
        json = new JSONObject();
        json.put("projecao",projecao);
        json.put("wkt",wkt);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/bioma/findBioma") ,json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        List<String> biomasResult = null;
        biomasResult =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<String>>() {}.getType());
        List<String> biomasRetorno=new ArrayList<>();
        for (String b:biomasResult) {
            if(!biomasRetorno.contains(b.trim())){
                biomasRetorno.add(b);
            }
        }
        return biomasRetorno;
    }
    public List<Bioma> getIntersectionByBioma(Bioma bio) throws  Exception {
        json = new JSONObject();
        json.put("projecao",bio.getProjecao());
        json.put("wkt",bio.getWkt());

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/bioma/intersectionByBioma") ,json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        List<Bioma> biomasResult = null;
        biomasResult =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<Bioma>>() {}.getType());
        return biomasResult;
    }

    public  List<Object[]> getBiomaSobreEmpreendimento(String wkt, Integer projecao) throws  Exception {
        json = new JSONObject();
        json.put("projecao",projecao);
        json.put("wkt",wkt);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/bioma/" +
                "findBiomaSobreEmpreendimento"),json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));

        List<Object[]> indigenasResult = null;
        indigenasResult =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<Object[]>>() {}.getType());

        return indigenasResult;
    }

    public  List<Object[]> getBiomaMataAtlanticaSobreEmpreendimento(String wkt, Integer projecao) throws  Exception {
        json = new JSONObject();
        json.put("projecao",projecao);
        json.put("wkt",wkt);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/bioma/" +
                "findBiomaMataAtlanticaSobreEmpreendimento"),json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));

        List<Object[]> indigenasResult = null;
        indigenasResult =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<Object[]>>() {}.getType());

        return indigenasResult;
    }


}

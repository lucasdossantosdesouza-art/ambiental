package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.Bioma;
import br.gov.ms.imasul.siriema.domain.CarAreaImovel;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoPlaniciePantanalClient {

    Gson gson = new Gson();
    JSONObject json = null;

    public Boolean getIntersectionByPlaniciePantanal(CarAreaImovel carAreaImovel) throws  Exception {
        json = new JSONObject();
        json.put("projecao", carAreaImovel.getProjecao());
        json.put("wkt", carAreaImovel.getWkt());

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/planiciepantanal/interseccaoPantanal") ,json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));

        return gson.fromJson(jsonResponse.toString(),Boolean.class);

    }

    public Boolean getContainsByPlaniciePantanal(CarAreaImovel carAreaImovel) throws  Exception {
        json = new JSONObject();
        json.put("projecao", carAreaImovel.getProjecao());
        json.put("wkt", carAreaImovel.getWkt());

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/planiciepantanal/containsPantanal") ,json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));

        return gson.fromJson(jsonResponse.toString(),Boolean.class);

    }

    public  List<Object[]> getAreasRestritasPantanalImovelEmpreendimento(String wkt, Integer projecao) throws  Exception {
        json = new JSONObject();
        json.put("projecao",projecao);
        json.put("wkt",wkt);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/planiciepantanal/" +
                "findPlaniciePantanalImovelEmpreendimento"),json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));

        List<Object[]> result = null;
        result =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<Object[]>>() {}.getType());

        return result;
    }


}

package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.util.HttpUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoSitioArqueologicoMsIphanClient {

    Gson gson = new Gson();
    JSONObject json = null;

    public  List<Object[]> getSitioArqueologicoMsIphanImovelEmpreendimento(String wkt, Integer projecao) throws  Exception {
        json = new JSONObject();
        json.put("projecao",projecao);
        json.put("wkt",wkt);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/sitioarqueologicoms/" +
                "findSitiosArqueologicosMsIphanImovelEmpreendimento"),json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));

        List<Object[]> result = null;
        result =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<Object[]>>() {}.getType());

        return result;
    }

}
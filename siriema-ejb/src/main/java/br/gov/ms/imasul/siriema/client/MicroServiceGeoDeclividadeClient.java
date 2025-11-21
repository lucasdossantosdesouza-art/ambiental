package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.util.HttpUtil;
import br.gov.ms.imasul.siriema.wrapper.DeclividadeWrapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoDeclividadeClient {

    Gson gson = new Gson();
    JSONObject json = null;

    public  List<DeclividadeWrapper> getDeclividadeSobreEmpreendimento(String wkt, Integer projecao) throws  Exception {
        json = new JSONObject();
        json.put("projecao",projecao);
        json.put("wkt",wkt);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/declividade/" +
                "findDeclividadeSobreEmpreendimento"),json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));

        List<DeclividadeWrapper> result = null;
        result =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<DeclividadeWrapper>>() {}.getType());

        return result;
    }

}

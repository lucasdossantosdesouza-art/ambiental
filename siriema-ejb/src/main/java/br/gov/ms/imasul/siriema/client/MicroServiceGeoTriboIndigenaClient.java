package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.Bioma;
import br.gov.ms.imasul.siriema.domain.PontoMonitoramento;
import br.gov.ms.imasul.siriema.domain.TriboIndigena;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoTriboIndigenaClient {
    Gson gson = new Gson();

    public List<TriboIndigena> findAll() throws  Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HostClient.HOSTGEO + "/indigena/allTerrasIndigenas"));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<TriboIndigena>>() {}.getType());
    }


}

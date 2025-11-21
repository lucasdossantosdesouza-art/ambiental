package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.Municipio;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoMunicipioClient {

    Gson gson = new Gson();
    JSONObject json = null;

    public Municipio recuperarMunicipioWkt(String wkt, Integer projecao) throws  Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HostClient.HOSTGEO + "/municipio/recupera/" +
                java.net.URLEncoder.encode(wkt,"ISO-8859-1"))+ "/" + projecao);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        Municipio municipioResult = null;
        municipioResult =  gson.fromJson(jsonResponse.toString(),Municipio.class);

        return municipioResult;
    }

    public List<Municipio> findMunicipioFromWKT(String wkt, Integer projecao) throws  Exception {
        json = new JSONObject();
        json.put("projecao",projecao);
        json.put("wkt",wkt);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "municipio/wkt"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<Municipio> municipiosResult = null;
        municipiosResult =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<Municipio>>() {}.getType());

        return municipiosResult;
    }


}

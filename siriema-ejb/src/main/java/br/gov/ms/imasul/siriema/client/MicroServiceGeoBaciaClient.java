package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.Bacia;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoBaciaClient {

    JSONObject json = null;
    Gson gson = new Gson();

    public Integer saveBacia(Bacia bacia) throws Exception {
        json = new JSONObject();

        json.put("idBacia",bacia.getIdBacia());
        json.put("ativo",bacia.getAtivo().toString());
        json.put("projecao",bacia.getProjecao());
        json.put("wkt",bacia.getWkt());
        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/bacia"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        Bacia baciaResult = null;
        baciaResult = (Bacia) gson.fromJson(jsonResponse.toString(), Bacia.class);

        return baciaResult.getId();
    }

    public List<Integer> recuperarBaciaWkt(String wkt, Integer projecao) throws  Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HostClient.HOSTGEO + "/bacia/recupera/" +
                java.net.URLEncoder.encode(wkt,"ISO-8859-1")) + "/" + projecao);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        List<Integer> baciasResult = null;
        baciasResult =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<Integer>>() {}.getType());

        return baciasResult;
    }

    public Integer alteraSituacaoBacia(Bacia bacia) throws  Exception {
        json = new JSONObject();

        json.put("ativo",bacia.getAtivo().toString());
        json.put("id",bacia.getId());
        json.put("idBacia",bacia.getIdBacia());
        HttpResponse httpResponse = new HttpUtil().executePut(String.valueOf(HostClient.HOSTGEO + "/bacia/situacao"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        Bacia baciaResult = null;
        baciaResult = (Bacia) gson.fromJson(jsonResponse.toString(), Bacia.class);

        return baciaResult.getId();
    }

    public boolean deleteBacia(Integer idBacia,Integer id) throws  Exception {
        HttpResponse httpResponse = new HttpUtil().executeDelete(String.valueOf(HostClient.HOSTGEO + "/bacia/delInativas/"
                + idBacia +"/" + id));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

}

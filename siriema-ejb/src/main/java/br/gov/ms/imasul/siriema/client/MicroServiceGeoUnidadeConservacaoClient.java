package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.util.HttpUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoUnidadeConservacaoClient {

    Gson gson = new Gson();
    JSONObject json = null;

    public String findBiomaUnidadeConservacao(String wkt, Integer projecao) throws  Exception {
        json = new JSONObject();
        json.put("projecao",projecao);
        json.put("wkt",wkt);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/unidadeconservacao/findUnidadeConservacao"),json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));

        return  jsonResponse.toString();
    }


    public List<Boolean> validaRemanescenteVegetacaoRLTotalmenteSobreUC(String remanescenteRL, String projecao) throws  Exception {
        json = new JSONObject();
        json.put("projecao",Integer.parseInt(projecao));
        json.put("wkt",remanescenteRL);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/unidadeconservacao/ucContemRemanescenteVegetacaoRL"),json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));

        List<Boolean> remanescentes = null;
        remanescentes =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<Boolean>>() {}.getType());
        return  remanescentes;
    }

    public Boolean possuiUCDominioPublicoAndProtecaoIntegralByIdCAR(Integer idCAR) throws  Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HostClient.HOSTGEO + "/unidadeconservacao/" +
                "findUCDominioPublicoAndProtecaoIntegral/" + idCAR));
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        return gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

    public  List<Object[]> findSobreposicaoUCComImovelEmprendimento(String wkt, Integer projecao) throws  Exception {
        json = new JSONObject();
        json.put("projecao",projecao);
        json.put("wkt",wkt);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/unidadeconservacao/" +
                "sobreposicaoUCComImovelEmprendimento"),json);

        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        List<Object[]> UCresult = gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<Object[]>>() {}.getType());

        return  UCresult;
    }

}

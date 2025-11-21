package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.AreaRestrita;
import br.gov.ms.imasul.siriema.domain.CarAreaImovel;
import br.gov.ms.imasul.siriema.domain.TriboIndigena;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.codehaus.jettison.json.JSONArray;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoAreaRestritaClient {
    JSONObject json = null;
    Gson gson = new Gson();

    public Boolean validaClasseAtividade(List<AreaRestrita> areasRestritas) throws  Exception {
        json = new JSONObject();

        JSONArray jsonArray = new JSONArray();
        for (AreaRestrita areaRestrita : areasRestritas) {
            json.put( "wkt", areaRestrita.getWkt() );
            json.put( "projecao", areaRestrita.getProjecao() );
            jsonArray.put( json );
        }

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/arearestrita/intersectaEntornoRioTaquari"),jsonArray);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return gson.fromJson(jsonResponse.toString(),Boolean.class);
    }

    public  List<Object[]> getTerrasrestritasSobreImovelEmpreendimento(String wkt, Integer projecao) throws  Exception {
        json = new JSONObject();
        json.put("projecao",projecao);
        json.put("wkt",wkt);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/arearestrita/" +
                "findAreasRestritaSobreImovelEmpreendimento"),json);
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));

        List<Object[]> result = null;
        result =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<Object[]>>() {}.getType());

        return result;
    }

}

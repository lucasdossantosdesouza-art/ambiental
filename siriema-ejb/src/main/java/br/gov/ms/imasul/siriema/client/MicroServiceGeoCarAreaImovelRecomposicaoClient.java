package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.CarAreaImovel;
import br.gov.ms.imasul.siriema.domain.CarAreaImovelRecomposicao;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import br.gov.ms.imasul.siriema.wrapper.EmpreendimentoWrapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.codehaus.jettison.json.JSONArray;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

import static br.gov.ms.imasul.siriema.client.HostClient.HOSTGEO;

public class MicroServiceGeoCarAreaImovelRecomposicaoClient {

    JSONObject json = null;
    Gson gson = new Gson();

    public List<Integer> getAreasProtegidas(Integer idCar, String tipo) throws Exception {

        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HostClient.HOSTGEO + "/carareaimovelrecomposicao/areasProtegidas/" +
                idCar + "/" + tipo));
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        List<Integer> ids = null;
        ids = (List<Integer>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<Integer>>() {}.getType());

        return ids;
    }

    public String getCalculaAreaParaRecomposicao(List<CarAreaImovel> carAreaImovels) throws Exception {
        json = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        for ( CarAreaImovel carAreaImovel : carAreaImovels) {
            json.put("cl",carAreaImovel.getCl());
            json.put("projecao",carAreaImovel.getProjecao());
            json.put("car",carAreaImovel.getCar());
            json.put("area",carAreaImovel.getArea());
            json.put("app",carAreaImovel.getApp());
            json.put("buffer",carAreaImovel.getBuffer());
            json.put("geoAreaProtegida",carAreaImovel.getGeoAreaprotegida());
            json.put("geoApp",carAreaImovel.getGeoApp());
            jsonArray.put(json);
        }
        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf( HostClient.HOSTGEO + "/carareaimovelrecomposicao/areaParaRecomposicao"),jsonArray);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        return jsonResponse.toString();
    }

    public List<CarAreaImovelRecomposicao> getAreasDeRecomposicaoParaGeracaoDeFeicoes(Integer idCar) throws Exception{
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HostClient.HOSTGEO + "/carareaimovelrecomposicao/areasDeRecomposicaoByFeicao/" +
                idCar));
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        List<CarAreaImovelRecomposicao> carAreaImovelRecomposicaos = null;
        carAreaImovelRecomposicaos = (List<CarAreaImovelRecomposicao>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<CarAreaImovelRecomposicao>>() {}.getType());

        return carAreaImovelRecomposicaos;
    }


}

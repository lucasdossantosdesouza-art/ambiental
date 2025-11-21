package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.CarAreaImovel;
import br.gov.ms.imasul.siriema.domain.CarAreaImovelTcrae;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import br.gov.ms.imasul.siriema.wrapper.RespostaConsultaWrapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.codehaus.jettison.json.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static br.gov.ms.imasul.siriema.client.HostClient.HOSTGEO;

public class MicroServiceGeoCarAreaImovelTcraeClient {

    JSONObject json = null;
    Gson gson = new Gson();

    public List<Integer> validaInterseccaoAreaTcrae(String geo, Integer classe, Integer projecao,Integer tcrae) throws Exception {
        json = new JSONObject();
        json.put("classe",classe);
        json.put("projecao",projecao);
        json.put("wkt",geo);
        json.put("tcraeId",tcrae);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf( HOSTGEO + "/carareaimoveltcrae/interseccaoAreaTcrae"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<Integer> interccta = null;
        interccta = (List<Integer>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<Integer>>() {}.getType());

        return interccta;
    }

    public CarAreaImovelTcrae addAreasImovelTcrae(CarAreaImovelTcrae carAreaImovelTcrae) throws  Exception {
        json = new JSONObject();
        JSONArray jsonArray = new JSONArray();

        json.put("classe",carAreaImovelTcrae.getClasse());
        json.put("projecao",carAreaImovelTcrae.getProjecao());
        json.put("wkt",carAreaImovelTcrae.getWkt());
        json.put("car",carAreaImovelTcrae.getCar());
        json.put("tcraeId",carAreaImovelTcrae.getTcraeId());
        json.put("numerotcrae",carAreaImovelTcrae.getNumerotcrae());

        jsonArray.put(json);


        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf( HOSTGEO + "/carareaimoveltcrae"),jsonArray);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        CarAreaImovelTcrae carAreaImovelTcraeResult = null;
        carAreaImovelTcraeResult = gson.fromJson(jsonResponse.toString(), CarAreaImovelTcrae.class);
        return carAreaImovelTcraeResult;
    }

    public List<String> getValidaInterseccaoAreaMatriculaComCrae(String geo, Integer classe, String projecao) throws Exception {

        json = new JSONObject();
        json.put("classe",classe);
        json.put("wkt",geo);
        json.put("projecao",projecao);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf( HOSTGEO + "/carareaimoveltcrae/interseccaoAreaMatriculaComCrae"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<String> interction = null;
        interction = (List<String>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<String>>() {}.getType());
        return interction;
    }

    public List<CarAreaImovelTcrae> getFindbytcrae(Integer idTcrae) throws Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf( HOSTGEO + "/carareaimoveltcrae/findbytcrae/" +idTcrae));
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        List<CarAreaImovelTcrae> carAreaImovelsResult = null;
        carAreaImovelsResult = (List<CarAreaImovelTcrae>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<CarAreaImovelTcrae>>() {}.getType());
        return carAreaImovelsResult;
    }

    public boolean alterarSituacaoGeoTcrae(Integer id) throws Exception{
    HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf( HOSTGEO + "/carareaimoveltcrae/situacaoCarTcrae/" +
                id ));
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        boolean excluido = false;
        excluido = gson.fromJson(jsonResponse.toString(), Boolean.class);
        return excluido;
    }
}

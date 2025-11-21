package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.CarAreaImovel;
import br.gov.ms.imasul.siriema.domain.CarAreaImovelTcrae;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import br.gov.ms.imasul.siriema.wrapper.EmpreendimentoWrapper;
import br.gov.ms.imasul.siriema.wrapper.RespostaConsultaWrapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.codehaus.jettison.json.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static br.gov.ms.imasul.siriema.client.HostClient.HOSTGEO;

public class MicroServiceGeoCarAreaImovelClient {

    JSONObject json = null;
    Gson gson = new Gson();

    public List<RespostaConsultaWrapper> validaGeo(List<CarAreaImovel> carAreaImovels) throws Exception {
        json = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        for (CarAreaImovel carAreaImovel : carAreaImovels) {
            json.put("cl", carAreaImovel.getCl());
            json.put("projecao", carAreaImovel.getProjecao());
            json.put("wkt", carAreaImovel.getWkt());
            jsonArray.put(json);
        }

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HOSTGEO + "/carareaimovel/geocar"), jsonArray);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<RespostaConsultaWrapper> respostaResult = null;
        respostaResult = (List<RespostaConsultaWrapper>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<RespostaConsultaWrapper>>() {
        }.getType());
        return respostaResult;
    }

    public String addAreasImovel(List<CarAreaImovel> carAreaImovels) throws Exception {
        json = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        for (CarAreaImovel carAreaImovel : carAreaImovels) {
            json.put("cl", carAreaImovel.getCl());
            json.put("projecao", carAreaImovel.getProjecao());
            json.put("wkt", carAreaImovel.getWkt());
            json.put("car", carAreaImovel.getCar());
            json.put("gr", carAreaImovel.getGr());
            json.put("referencia", carAreaImovel.getReferencia());
            json.put("largura", carAreaImovel.getLargura());
            json.put("larguraapp", carAreaImovel.getLarguraApp());
            json.put("situacao", carAreaImovel.getSituacao());

            jsonArray.put(json);
        }

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HOSTGEO + "/carareaimovel"), jsonArray);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        return jsonResponse.toString();
    }

    public boolean deleteAreasImovel(Integer carId) throws Exception {

        HttpResponse httpResponse = new HttpUtil().executeDelete(String.valueOf(HOSTGEO + "/carareaimovel/delByCar/" + carId));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

    public String getInterseccaoPantanal(Integer idCar, Integer projecao) throws Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HOSTGEO + "/carareaimovel/interseccaoPantanal/" +
                idCar + "/" + projecao));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        String wktResult = null;
        wktResult = jsonResponse.toString();

        return wktResult;
    }

    public Boolean getAtualizaAreaImovelByCAR(Integer idCar, boolean situacao, String numeroCar, Double quantidadeModuloFiscal) throws  Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf( HOSTGEO + "carareaimovel/atualizaAreaImovelByCAR/" +
                idCar + "/" + situacao + "/"+ numeroCar +"/"+ quantidadeModuloFiscal));
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

    public String getCentroideFromGeometry(String wkt, Integer projecao) throws Exception {
        json = new JSONObject();
        json.put("projecao", projecao);
        json.put("wkt", wkt);

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HOSTGEO + "/carareaimovel/centroideFromGeometry"), json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        String wktResult = null;
        wktResult = jsonResponse.toString();

        return wktResult;
    }

    public String calculaSobreposicaoImovel(Integer idCar) {
        String jsonResponse = null;
        try {
            HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HOSTGEO + "/carareaimovel/areaCalculada/" + idCar));
            jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return jsonResponse.toString();
    }

    public Double calculaSobreposicaoReservasLegais(Integer idCar) throws Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HOSTGEO + "/carareaimovel/sobreposicaoReservasLegais/" +
                idCar));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        Double area = null;
        area = gson.fromJson(jsonResponse.toString(), Double.class);

        return area;
    }

    public String calculaAreaDeAppSobreAUCEAppDegradada(List<CarAreaImovel> carAreaImovels) throws Exception, ParseException {
        json = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        for (CarAreaImovel carAreaImovel : carAreaImovels) {
            json.put("cl", carAreaImovel.getCl());
            json.put("projecao", carAreaImovel.getProjecao());
            json.put("car", carAreaImovel.getCar());
            json.put("area", carAreaImovel.getArea());
            json.put("app", carAreaImovel.getReferencia());
            json.put("buffer", carAreaImovel.getBuffer());
            json.put("geoAreaProtegida", carAreaImovel.getGeoAreaprotegida());
            json.put("geoApp", carAreaImovel.getGeoApp());
            jsonArray.put(json);
        }
        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HOSTGEO + "/carareaimovel/areaDeAppSobreAUCEAppDegradada"), jsonArray);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        return jsonResponse.toString();
    }


    public CarAreaImovel getAreaImovelFromClasse(Integer idCar, Integer classe) throws Exception {

        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf( HOSTGEO + "/carareaimovel/findbycarandclasse/" +
               idCar + "/" + classe));
        String jsonResponse = new String( EntityUtils.toByteArray(httpResponse.getEntity()));
        return (CarAreaImovel) gson.fromJson(jsonResponse.toString(), CarAreaImovel.class);
    }

    public List<CarAreaImovel> getAreasImovelFromGrupo(Integer idCar, Integer grupo) throws Exception {

        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HOSTGEO + "/carareaimovel/findbygrupo/" +
                idCar + "/" + grupo));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<CarAreaImovel> carAreaImovelsResult = null;
        carAreaImovelsResult = (List<CarAreaImovel>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<CarAreaImovel>>() {
        }.getType());

        return carAreaImovelsResult;
    }

    public List<CarAreaImovel> getAreasImovel(Integer idCar) throws Exception {

        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HOSTGEO + "/carareaimovel/findbyareas/" +
                idCar ));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<CarAreaImovel> carAreaImovelsResult = null;
        carAreaImovelsResult = (List<CarAreaImovel>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<CarAreaImovel>>() {
        }.getType());

        return carAreaImovelsResult;
    }

    public boolean getImovelTotalmenteSobreUC(Integer carId) throws Exception {

        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HOSTGEO + "/carareaimovel/imovelTotalmenteSobreUC/" + carId));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

    public CarAreaImovel retificar(JSONArray json) throws Exception {
        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HOSTGEO + "/carareaimovel/retificacao"), json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        CarAreaImovel carAreaImovelsResult = null;
        carAreaImovelsResult = (CarAreaImovel) gson.fromJson(jsonResponse.toString(), CarAreaImovel.class);

        return carAreaImovelsResult;
    }

    public Boolean verificaInterseccaoClasses(CarAreaImovel carAreaImovel) throws Exception {
        json = new JSONObject();
        json.put("cl",carAreaImovel.getCl());
        json.put("projecao",carAreaImovel.getProjecao());
        json.put("car",carAreaImovel.getCar());
        json.put("wkt",carAreaImovel.getWkt());

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf( HOSTGEO + "/carareaimovel/interseccaoClasses"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

    public Boolean verificaInterseccaoGrupo(CarAreaImovel carAreaImovel) throws Exception {
        json = new JSONObject();
        json.put("gr",carAreaImovel.getGr());
        json.put("projecao",carAreaImovel.getProjecao());
        json.put("car",carAreaImovel.getCar());
        json.put("wkt",carAreaImovel.getWkt());

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf( HOSTGEO + "/carareaimovel/verificaInterseccaoGrupo"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

    public Boolean getIntersectionAreaDentroDoMS(CarAreaImovel carAreaImovel) throws Exception {
        json = new JSONObject();
        json.put("car", carAreaImovel.getCar());
        json.put("porcentagem", carAreaImovel.getPorcentagem());

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HOSTGEO + "/carareaimovel/getIntersectionAreaDentroDoMS"), json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        Boolean interctMS = null;
        interctMS = (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
        return interctMS;
    }


    public String getAreaByCarAndClasse(Integer carId, Integer classe) throws Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf( HOSTGEO + "/carareaimovel/findareabycarandclasse/" +
                carId + "/" + classe));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        return jsonResponse;
    }

    public CarAreaImovel convertGeometriaSirgas2000(CarAreaImovelTcrae carAreaImovelTcrae) throws Exception {
        json = new JSONObject();
        json.put("wkt", carAreaImovelTcrae.getWkt());
        json.put("projecao", carAreaImovelTcrae.getProjecao());

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HOSTGEO + "/carareaimovel/convertGeometriaSirgas2000ParaGeometriaParametro"), json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        return  gson.fromJson(jsonResponse.toString(), CarAreaImovel.class);
    }

    public Double getAreaTotalApp(Integer carId, Integer grupo, Integer projecao) throws Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf( HOSTGEO + "/carareaimovel/findaAreaTotalApp/" +
                carId + "/" + grupo + "/" + projecao));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        return gson.fromJson(jsonResponse.toString(), Double.class);
    }


    public Map<String,Double> findIntersectionAreaImovelByBioma(Integer carId, Integer areaImovelId, String biomas) throws Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf( HOSTGEO + "/carareaimovel/intersectionAreaImovelByBioma/" +
                carId + "/" + areaImovelId+ "/"+ java.net.URLEncoder.encode(biomas,"ISO-8859-1")));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        return gson.fromJson(jsonResponse.toString(), Map.class);
    }

    public List<EmpreendimentoWrapper> verificaSobreposicaoCarEmpreendimento(EmpreendimentoWrapper empreendimentoWrapper) throws Exception {
        json = new JSONObject();
        json.put("idCar",empreendimentoWrapper.getIdCar());
        json.put("projecao",empreendimentoWrapper.getProjecao());
        json.put("geometry",empreendimentoWrapper.getGeometry());

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf( HOSTGEO + "/carareaimovel/sobreposicaoAreasCarComEmpreendimento"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        List<EmpreendimentoWrapper> empreendimentoWrappersResult = null;
        empreendimentoWrappersResult = (List<EmpreendimentoWrapper>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<EmpreendimentoWrapper>>() {
        }.getType());

        return empreendimentoWrappersResult;
    }

}

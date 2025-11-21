package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.CarAreaImovel;
import br.gov.ms.imasul.siriema.domain.Wrapper.AreaImovelLicenciamentoWrapper;
import br.gov.ms.imasul.siriema.entity.AreaImovelLicenciamento;
import br.gov.ms.imasul.siriema.entity.Imovel;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import br.gov.ms.imasul.siriema.wrapper.EmpreendimentoWrapper;
import br.gov.ms.imasul.siriema.wrapper.RespostaConsultaWrapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.codehaus.jettison.json.JSONArray;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import static br.gov.ms.imasul.siriema.client.HostClient.HOSTGEO;

public class MicroServiceGeoAreaImovelLicenciamentoClient {

    JSONObject json = null;
    Gson gson = new Gson();


    public AreaImovelLicenciamentoWrapper addAreasImovelLicenciamento(Imovel model, Collection<AreaImovelLicenciamento> areaImoveis) throws  Exception {
        json = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        for (AreaImovelLicenciamento arearImovel: areaImoveis) {
            json.put("cl", arearImovel.getClasse().getCodigo());
            json.put("projecao", model.getProjecaoGeorreferenciamento().getCodigo());
            json.put("wkt", arearImovel.getGeometry());
            json.put("imovel", arearImovel.getImovelLicenciamento().getId());
            jsonArray.put(json);
        }

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf( HOSTGEO + "/areaimovellicenciamento/addareasimovel"), jsonArray);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        AreaImovelLicenciamentoWrapper areaImovelLicenciamentoWrapper = gson.fromJson(jsonResponse.toString(), AreaImovelLicenciamentoWrapper.class);
        return areaImovelLicenciamentoWrapper;
    }

    public List<AreaImovelLicenciamentoWrapper> getAreasImovelLicenciamento(Integer idImovel, Integer projecao) throws Exception {

        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HOSTGEO + "/areaimovellicenciamento/findbyimovel/"+idImovel+"/"+projecao));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<AreaImovelLicenciamentoWrapper> areaImovelsResult = null;
        areaImovelsResult = (List<AreaImovelLicenciamentoWrapper>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<AreaImovelLicenciamentoWrapper  >>() {
        }.getType());

        return areaImovelsResult;
    }

    public List<RespostaConsultaWrapper> validaGeo(List<AreaImovelLicenciamento> areaImoveis) throws Exception {
        json = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        for (AreaImovelLicenciamento arearImovel: areaImoveis) {
            json.put("cl", arearImovel.getCl());
            json.put("projecao", arearImovel.getProjecao());
            json.put("wkt", arearImovel.getWkt());
            jsonArray.put(json);
        }

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HOSTGEO + "/carareaimovel/geocar"), jsonArray);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<RespostaConsultaWrapper> respostaResult = null;
        respostaResult = (List<RespostaConsultaWrapper>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<RespostaConsultaWrapper>>() {
        }.getType());
        return respostaResult;
    }

    public List<EmpreendimentoWrapper> verificaSobreposicaoImovelEmpreendimento(EmpreendimentoWrapper empreendimentoWrapper) throws Exception {
        json = new JSONObject();
        json.put("idImovel",empreendimentoWrapper.getIdImovel());
        json.put("projecao",empreendimentoWrapper.getProjecao());
        json.put("geometry",empreendimentoWrapper.getGeometry());

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf( HOSTGEO + "/areaimovellicenciamento/sobreposicaoAreasImovelComEmpreendimento"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        List<EmpreendimentoWrapper> empreendimentoWrappersResult = null;
        empreendimentoWrappersResult = (List<EmpreendimentoWrapper>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<EmpreendimentoWrapper>>() {
        }.getType());
        return empreendimentoWrappersResult;
    }
    public Double getAreaTotalApp(Integer idImovel, Integer projecao) throws Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf( HOSTGEO + "/areaimovellicenciamento/appTotalImovel/" +
                idImovel + "/" + projecao));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        return gson.fromJson(jsonResponse.toString(), Double.class);
    }

}

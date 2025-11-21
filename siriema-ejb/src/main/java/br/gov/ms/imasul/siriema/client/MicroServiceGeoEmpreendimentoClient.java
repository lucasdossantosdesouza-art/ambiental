package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.CarAreaImovel;
import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import br.gov.ms.imasul.siriema.wrapper.RespostaConsultaWrapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.commons.lang.StringUtils;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.codehaus.jettison.json.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static br.gov.ms.imasul.siriema.client.HostClient.HOSTGEO;

public class MicroServiceGeoEmpreendimentoClient {

    JSONObject json = null;
    Gson gson = new Gson();

    public List<RespostaConsultaWrapper> validaGeo(List<Empreendimento> empreendimentos) throws Exception {
        json = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        for (Empreendimento empreendimento : empreendimentos) {
            json.put("projecao", empreendimento.getProjecaoStr());
            json.put("wkt", empreendimento.getWkt());
            jsonArray.put(json);
        }

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HOSTGEO + "/empreendimento/geoempreendimento"), jsonArray);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<RespostaConsultaWrapper> respostaResult = null;
        respostaResult = (List<RespostaConsultaWrapper>) gson.fromJson(jsonResponse.toString(), new TypeToken<ArrayList<RespostaConsultaWrapper>>() {
        }.getType());
        return respostaResult;
    }


    public Boolean addEmpreendimento(Empreendimento empreendimento) throws Exception {
        json = new JSONObject();
        if(empreendimento.getId() != null){
            json.put("idEmpreendimento", empreendimento.getId());
        }
        if(StringUtils.isNotEmpty(empreendimento.getTipoEmpreendimento().getItem())){
            json.put("tipo",empreendimento.getTipoEmpreendimento().getItem());
        }
        json.put("ativo", true);
        json.put("projecao", empreendimento.getProjecaoStr());
        json.put("wkt", empreendimento.getWkt());
        json.put("car", empreendimento.getCarId());
        json.put("contemObrasLineares", empreendimento.getContemObrasLineares());

        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HOSTGEO + "/empreendimento"), json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        Boolean empreendimento1 = null;
        empreendimento1 = gson.fromJson(jsonResponse.toString(), Boolean.class);

        return empreendimento1;
    }
}

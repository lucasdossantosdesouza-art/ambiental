package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.PontoMonitoramento;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoPontoMonitoramentoClient {

    Gson gson = new Gson();
    JSONObject json = null;

    public Integer savePontoMonitoramento(PontoMonitoramento pontoMonitoramento) throws  Exception {
        json = new JSONObject();

        json.put("ativo",pontoMonitoramento.getAtivo().toString());
        json.put("projecao",pontoMonitoramento.getProjecao());
        json.put("numero",pontoMonitoramento.getNumero());
        json.put("wktPto",pontoMonitoramento.getWkt());
        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "/pontomonitoramento"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        PontoMonitoramento pontoMonitoramentoResult = null;
        pontoMonitoramentoResult = (PontoMonitoramento) gson.fromJson(jsonResponse.toString(), PontoMonitoramento.class);

        return pontoMonitoramentoResult.getId();
    }

    public Boolean alteraSituacaoPontoMonitoramento(PontoMonitoramento pontoMonitoramento) throws  Exception {
        json = new JSONObject();

        json.put("ativo",pontoMonitoramento.getAtivo().toString());
        json.put("id",pontoMonitoramento.getId());
        HttpResponse httpResponse = new HttpUtil().executePut(String.valueOf(HostClient.HOSTGEO + "/pontomonitoramento/situacao"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

    public boolean deletePonto(Integer idPonto) throws  Exception {
        HttpResponse httpResponse = new HttpUtil().executeDelete(String.valueOf(HostClient.HOSTGEO + "/pontomonitoramento/delete/" + idPonto));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

    public List<PontoMonitoramento> findPontosByCordenadas(PontoMonitoramento pontoMonitoramento) throws  Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HostClient.HOSTGEO + "/pontomonitoramento/coordenadas/" +
                java.net.URLEncoder.encode(pontoMonitoramento.getWkt(),"ISO-8859-1")) + "/" +
                pontoMonitoramento.getDistancia() + "/" + pontoMonitoramento.getProjecao());
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<PontoMonitoramento> pontoMonitoramentosResult = null;
        pontoMonitoramentosResult =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<PontoMonitoramento>>() {}.getType());

        return pontoMonitoramentosResult;
    }

    public List<PontoMonitoramento> findPontosPorCorposDagua(String idsBacias, Integer distancia) throws  Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HostClient.HOSTGEO + "/pontomonitoramento/pontosCorpoDagua/" +
               idsBacias + "/" + distancia));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<PontoMonitoramento> pontoMonitoramentosResult = null;
        pontoMonitoramentosResult =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<PontoMonitoramento>>() {}.getType());

        return pontoMonitoramentosResult;
    }


}

package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.domain.PontoInterferencia;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;

import java.util.ArrayList;
import java.util.List;

public class MicroServiceGeoPontoInterferenciaClient {

    JSONObject json = null;
    Gson gson = new Gson();

    public Integer savePontoInterferencia(PontoInterferencia pontoInterferencia) throws Exception, ParseException {
        json = new JSONObject();

        json.put("ativo",pontoInterferencia.getAtivo().toString());
        json.put("projecao",pontoInterferencia.getProjecao());
        json.put("numero",pontoInterferencia.getNumero());
        json.put("wktPto",pontoInterferencia.getWktPto());
        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HostClient.HOSTGEO + "pontointerferencia"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        PontoInterferencia pontoInterferenciaResult = null;
        pontoInterferenciaResult = (PontoInterferencia) gson.fromJson(jsonResponse.toString(), PontoInterferencia.class);
        return pontoInterferenciaResult.getId();
    }

    public Boolean alteraSituacaoPontoInterferencia(PontoInterferencia pontoInterferencia) throws Exception {
        json = new JSONObject();

        json.put("ativo",pontoInterferencia.getAtivo().toString());
        json.put("id",pontoInterferencia.getId());
        HttpResponse httpResponse = new HttpUtil().executePut(String.valueOf(HostClient.HOSTGEO + "/pontointerferencia/situacao"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

    public Integer alteraPontoInterferencia(PontoInterferencia pontoInterferencia) throws  Exception {
        json = new JSONObject();

        json.put("ativo",pontoInterferencia.getAtivo().toString());
        json.put("numero",pontoInterferencia.getNumero());
        json.put("wktPto",pontoInterferencia.getWktPto());
        json.put("projecao",pontoInterferencia.getProjecao());
        HttpResponse httpResponse = new HttpUtil().executePut(String.valueOf(HostClient.HOSTGEO + "/pontointerferencia"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        PontoInterferencia pontoInterferenciaResult = null;
        pontoInterferenciaResult = (PontoInterferencia) gson.fromJson(jsonResponse.toString(), PontoInterferencia.class);

        return pontoInterferenciaResult.getId();
    }

    public List<PontoInterferencia> findPontoInterferenciaByDistance(PontoInterferencia pontoInterferencia) throws  Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HostClient.HOSTGEO + "/pontointerferencia/distancia/" +
                java.net.URLEncoder.encode(pontoInterferencia.getWktPto(),"ISO-8859-1")) + "/" + pontoInterferencia.getDistancia());
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<PontoInterferencia> pontoInterferenciasResult = null;
        pontoInterferenciasResult =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<PontoInterferencia>>() {}.getType());
        return pontoInterferenciasResult;
    }

    public List<PontoInterferencia> findPontosPorCorposDagua(String idsBacias, Integer distancia) throws  Exception {
        HttpResponse httpResponse = new HttpUtil().executeGet(String.valueOf(HostClient.HOSTGEO + "/pontointerferencia/pontosCorpoDagua/" +
               idsBacias + "/" + distancia));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        List<PontoInterferencia> pontoInterferenciasResult = null;
        pontoInterferenciasResult =  gson.fromJson(jsonResponse.toString(),new TypeToken<ArrayList<PontoInterferencia>>() {}.getType());
        return pontoInterferenciasResult;
    }


}

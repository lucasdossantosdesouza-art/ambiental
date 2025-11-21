package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.util.HttpUtil;
import br.gov.ms.imasul.siriema.wrapper.DadosLicencaRelatorioWrapper;
import com.google.gson.Gson;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;

public class MicroServiceGeoDadosLicenca {

    JSONObject json = null;
    Gson gson = new Gson();

    public Boolean saveDadosLicenca(DadosLicencaRelatorioWrapper licenca) throws  Exception {
        json = new JSONObject();
        json.put("gid", licenca.getGid());
        json.put("idCar", licenca.getIdCar());
        json.put("idImovel", licenca.getIdImovel());
        json.put("idLicenca", licenca.getIdLicenca());
        json.put("idEmpreendimento", licenca.getIdEmpreendimento());
        json.put("classe", licenca.getClasse());
        json.put("grupoCar", licenca.getGrupoCar());
        if(licenca.getGeometry() != null) {
            json.put("wkt", licenca.getGeometry().toText());
        }
        HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf( HostClient.HOSTGEO + "/dados-licenca-relatorio/save"),json);
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

    public Boolean deleteDadosLicenca(Integer idLicenca) throws  Exception {

        HttpResponse httpResponse = new HttpUtil().executeDelete(String.valueOf(HostClient.HOSTGEO + "/dados-licenca-relatorio/delete/" + idLicenca));
        String jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return (Boolean) gson.fromJson(jsonResponse.toString(), Boolean.class);
    }

}

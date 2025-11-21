package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.client.imp.SiriemaGeoServiceClientImp;
import br.gov.ms.imasul.siriema.client.imp.SiriemaGeoServiceTcraeClientImp;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import javax.enterprise.context.RequestScoped;
import javax.inject.Named;
import java.io.Serializable;

@Named
@RequestScoped
public class CarService implements Serializable {
    private SiriemaGeoServiceTcraeClientImp tcraeGeoClient = new SiriemaGeoServiceTcraeClientImp();
    private SiriemaGeoServiceClientImp geoServiceClientImp = new SiriemaGeoServiceClientImp();


    public String recuperaAreaTcrae(Integer tcraeId) {
        JSONArray areasDoTcrae = new JSONArray();

        String response = tcraeGeoClient.findAreaTcrae(tcraeId);

        if (response.isEmpty()) {
            return areasDoTcrae.toString();
        }

        try {
            JSONArray json = new JSONArray(response);

            for (int posicaoJson = 0; posicaoJson < json.length(); posicaoJson++) {
                areasDoTcrae.put(json.getJSONObject(posicaoJson));
            }
        } catch (JSONException e) {
            throw new SGIErrorException("Ocorreu um erro durante a geração das feições. Tente novamente ou entre em contato com nosso suporte.");
        }

        return areasDoTcrae.toString();
    }

    public String recuperaAreaRecomposicao(Integer carId) {
        JSONArray areasDoRecomposicao = new JSONArray();

        String response = geoServiceClientImp.findAreaRecomposicao(carId);

        if (response.isEmpty()) {
            return areasDoRecomposicao.toString();
        }

        try {
            JSONArray json = new JSONArray(response);

            for (int posicaoJson = 0; posicaoJson < json.length(); posicaoJson++) {
                areasDoRecomposicao.put(json.getJSONObject(posicaoJson));
            }
        } catch (JSONException e) {
            throw new SGIErrorException("Ocorreu um erro durante a geração das feições. Tente novamente ou entre em contato com nosso suporte.");
        }

        return areasDoRecomposicao.toString();
    }

    public String recuperaAreaByConflito(Integer carId, CAR carConflito) {
        JSONArray areasDoConflito = new JSONArray();

        String response = geoServiceClientImp.findAreaByConflito(carId,carConflito.getId());

        if (response.isEmpty()) {
            return areasDoConflito.toString();
        }

        try {
            JSONArray json = new JSONArray(response);

            for (int posicaoJson = 0; posicaoJson < json.length(); posicaoJson++) {
                areasDoConflito.put(json.getJSONObject(posicaoJson));
            }

        } catch (JSONException e) {
            throw new SGIErrorException("Ocorreu um erro durante a geração das feições. Tente novamente ou entre em contato com nosso suporte.");
        }
        return areasDoConflito.toString();
    }
}

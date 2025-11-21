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
public class ImovelService implements Serializable {
      private SiriemaGeoServiceClientImp geoServiceClientImp = new SiriemaGeoServiceClientImp();

    public String recuperaAreaImovel(Integer imovelId, Integer projecao) {
        JSONArray areasLicenciamento = new JSONArray();

        String response = geoServiceClientImp.findAreaImovelLincenciamento(imovelId, projecao);

        if (response.isEmpty()) {
            return areasLicenciamento.toString();
        }

        try {
            JSONArray json = new JSONArray(response);

            for (int posicaoJson = 0; posicaoJson < json.length(); posicaoJson++) {
                areasLicenciamento.put(json.getJSONObject(posicaoJson));
            }
        } catch (JSONException e) {
            throw new SGIErrorException("Ocorreu um erro durante a geração das feições. Tente novamente ou entre em contato com nosso suporte.");
        }

        return areasLicenciamento.toString();
    }


}

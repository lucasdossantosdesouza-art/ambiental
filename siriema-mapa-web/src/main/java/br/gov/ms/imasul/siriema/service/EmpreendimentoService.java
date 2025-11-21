package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.client.imp.SiriemaGeoServiceClientImp;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;

import javax.annotation.PostConstruct;
import javax.enterprise.context.RequestScoped;
import javax.inject.Named;
import java.io.Serializable;


@Named
@RequestScoped
public class EmpreendimentoService implements Serializable {

    private SiriemaGeoServiceClientImp siriemaGeoServiceClient = new SiriemaGeoServiceClientImp();

    @PostConstruct
    public void init() {
    }

    public String recuperaEmpreendimento(Empreendimento empreendimento, Boolean isCar) {
        JSONArray empreendimentoJson = new JSONArray();
        try {
            String response = siriemaGeoServiceClient.findEmpreendimento(empreendimento.getId(), isCar);
            if (!response.isEmpty()) {
                JSONArray json = new JSONArray(response);
                for (int i = 0; i < json.length(); i++) {
                    empreendimentoJson.put(json.getJSONObject(i));
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro durante a geração das feições. Tente novamente ou entre em contato com nosso suporte.");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return empreendimentoJson.toString();
    }

    public String recuperaAreaImovel(CAR car) {
        JSONArray areasDoImovel = new JSONArray();
        try {
            for (GrupoAreaImovel grupo : GrupoAreaImovel.values()) {
                String response = siriemaGeoServiceClient.findAreaImovel(car.getId(), grupo);
                if (!response.isEmpty()) {
                    JSONArray areasDoGrupo = new JSONArray(response);
                    for (int i = 0; i < areasDoGrupo.length(); i++) {
                        areasDoImovel.put(areasDoGrupo.getJSONObject(i));
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro durante a geração das feições. Tente novamente ou entre em contato com nosso suporte.");
        }
        return areasDoImovel.toString();
    }
}

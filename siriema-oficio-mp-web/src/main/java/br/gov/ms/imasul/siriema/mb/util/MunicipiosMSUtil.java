package br.gov.ms.imasul.siriema.mb.util;

import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.entity.Municipio;

import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class MunicipiosMSUtil implements Serializable{

    @Inject
    private MunicipioBO municipioBO;


    public List<Municipio> getMunicipios(){
        return municipioBO.findAllByEstadoUf("MS");
    }
}

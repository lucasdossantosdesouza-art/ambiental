package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.bo.IAnaliseOutorgaBO;
import br.gov.ms.imasul.siriema.entity.Outorga;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import org.apache.log4j.Logger;;

@Stateless
@LocalBean
public class OutorgaSiriemaService {

    @EJB
    IAnaliseOutorgaBO iAnaliseOutorgaBO;

    public boolean atualizarMemoriaCalculo(Integer idoutorga) {
        Outorga outorga = this.iAnaliseOutorgaBO.findById(Outorga.class, idoutorga);
        if (outorga != null) {
            this.iAnaliseOutorgaBO.evictOutorgaCacheById(idoutorga);
            return true;
        }
        return false;
    }
}
package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.entity.CAR;
import org.apache.log4j.Logger;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;

@Stateless
@LocalBean
public class CarSiriemaService {

    private static Logger log = Logger.getLogger(CarSiriemaService.class);

    @EJB
    ICarBO carBO;

    public boolean atualizarCARConflitoPerimetro(Integer idcar) {
        log.info("MÉTODO PARA ATUALIZAÇÃO DE CONFLITO DE PERIMETRO DO CAR DE ID:"  + idcar + " FOI CHAMADO PELA API.");
        CAR car = this.carBO.findById(CAR.class, idcar);
        if (car != null) {
            this.carBO.evictCARCacheByIdCAR(idcar);
            log.info("FINALIZANDO MÉTODO PARA ATUALIZAÇÃO DE CONFLITO DE PERIMETRO DO CAR DE ID:"  + idcar + ".");
            return true;
        }
        return false;
    }
}

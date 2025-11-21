package br.gov.ms.imasul.siriema.Consumer;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.entity.CAR;

import javax.annotation.PostConstruct;
import javax.inject.Named;
import java.io.Serializable;

@Named
public class ConsumerAmbientalMapa extends BaseConsumer<CAR> implements Serializable{

    public ConsumerAmbientalMapa() {
        super("integracao-ambiental-mapa/mapa");
    }

    @PostConstruct
    public void init(){
        consumerUtil.setClasse(CAR.class);
        setPorta("4200");
    }

    public String verMapaByCar(Integer idCar) {
        try {
            Integer idUF = Integer.valueOf(getConsumerUtil().getConsumerBundle().getString("idUF"));
            return montarUrlMapaCar(idCar, idUF, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public String verMapaByConflito(Integer idCar, Integer idCarConflito) {
        try {
            Integer idUF = Integer.valueOf(getConsumerUtil().getConsumerBundle().getString("idUF"));
            return montarUrlMapaCarConflito(idCar, idUF, false,idCarConflito);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    public String verMapaByCarEdit(Integer idCar) {
        try {
            Integer idUF = Integer.valueOf(getConsumerUtil().getConsumerBundle().getString("idUF"));
            return montarUrlMapaCar(idCar, idUF, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public String montarUrlMapaCar(Integer idCar, Integer idUF, boolean editavel) {
        return urlMapa()
                + "/mapa?car=" + idCar
                + "&uf=" + idUF
                + "&editavel=" + editavel;
    }
    public String montarUrlMapaCarConflito(Integer idCar, Integer idUF, boolean editavel,Integer idConflito) {
        return urlMapa()
                + "/mapa?car=" + idCar
                + "&uf=" + idUF
                + "&idConflito="+idConflito
                + "&editavel=" + editavel;
    }

    public String urlMapa() {
        return getConsumerUtil().getConsumerBundle().getString("mapa.angular.hosturl");
    }

    public String verMapaByDurh(String numeroDurh) {
        try {
            return urlMapa() + "/mapa?durh=" + numeroDurh;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


}
package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.ParecerWrapper;
import br.gov.ms.imasul.siriema.entity.ParecerProcessoAdministrativo;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class ConsumerParecerOficio extends BaseConsumer<ParecerProcessoAdministrativo> implements Serializable {

    @Inject
    private ConsumerUtil<ParecerWrapper> consumerParecer;

    public ConsumerParecerOficio() {
        super("oficio-mp/parecer");
    }

    @PostConstruct
    public void init(){
        consumerParecer.setClasse(ParecerWrapper.class);
        consumerUtil.setClasse(ParecerProcessoAdministrativo.class);
    }

    public List<ParecerWrapper> findPareceres(Integer idOficio) throws SGIInfoException{
        try {
            return consumerParecer.getListResultByExecuteGetPathVariable(idOficio, getUrlFindPareceres(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIInfoException("O sistema não se comportou da forma desejada, por isso seus dados de " +
                    "Parecerer de Ofício não foram recuperados. Por favor, entre em contato com o suporte técnico " +
                    "informando esse problema.");
        }
    }

    public ParecerWrapper save(ParecerWrapper parecerWrapper) throws Exception {
        try {
            String json = consumerParecer.serializeEntity(parecerWrapper);
            String url  = parecerWrapper.getIdParecer() != null ? getUrlEditParcer() : getUrlSave();

            return consumerParecer.getSingleResultByExecutePostJson(json, url, getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e.getMessage(), e );
        }
    }

    public ParecerWrapper deleteParecer(Integer id) throws SGIInfoException  {
        try {
            return consumerParecer.getSingleResultByExecutePutPathVariable(id, getUrlDeleteParecerer(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIInfoException("Ocorreu um problema ao deletar arquivo de parecer. ");
        }

    }

    public String getUrlFindPareceres() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findPareceres");
    }

    public String getUrlDeleteParecerer() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.deleteParecer");
    }

    private String getUrlEditParcer() {
        return getUrlRoot() + getController() + "/" + consumerParecer.getConsumerBundle().getString("url.editParcer");
    }


}

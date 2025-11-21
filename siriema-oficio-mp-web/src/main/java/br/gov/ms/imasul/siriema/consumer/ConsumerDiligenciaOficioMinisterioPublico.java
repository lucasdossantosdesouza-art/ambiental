package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.DiligenciaWrapper;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

import javax.annotation.PostConstruct;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class ConsumerDiligenciaOficioMinisterioPublico extends BaseConsumer<DiligenciaWrapper> implements Serializable {

    public ConsumerDiligenciaOficioMinisterioPublico() {
        super("oficio-mp/diligencia");
    }

    @PostConstruct
    public void init(){
        consumerUtil.setClasse(DiligenciaWrapper.class);
        setPorta("9057");
    }

    public List<DiligenciaWrapper> findDiligenciaByOficio(Integer idOficio) throws SGIInfoException {
        try {
            return getConsumerUtil().getListResultByExecuteGetPathVariable(idOficio, getUrlFindDiligencias(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIInfoException(e.getMessage());
        }
    }

    public Boolean validaDeleteDiligencia(DiligenciaWrapper diligenciaWrapper) throws Exception {
        return getConsumerUtil().getBooleanResultByExecutePostJson(getJsonModel(diligenciaWrapper), getUrlValidaDeleteDiligencia(),getPorta());
    }

    @Override
    public DiligenciaWrapper save(DiligenciaWrapper model) {
        String url  = model.getId() != null ? getUrlEditDiligencia() : getUrlSaveDiligencia();
        try {
            return getConsumerUtil().getSingleResultByExecutePostJson(getJsonModel(model), url, getPorta());
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    public Boolean analisarDiligencia(Integer diligenciaId) {
        try {
            return getConsumerUtil().getBooleanResultByExecuteGet(getUrlAnalisarDiligencia(), diligenciaId,getPorta());
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    public List<DiligenciaWrapper> findDiligenciaByOficioForDetalhes(Integer idOficio) {
        try {
            return getConsumerUtil().getListResultByExecuteGetPathVariable(idOficio, getUrlFindDiligenciasByOficioForDetalhes(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIInfoException(e.getMessage());
        }
    }

    public String getUrlFindDiligencias() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findDiligencias");
    }

    public String getUrlFindDiligenciasByOficioForDetalhes() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findDiligenciasByOficioForDetalhes");
    }

    public String getUrlSaveDiligencia() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.saveDiligencia");
    }

    public String getUrlEditDiligencia() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.editDiligencia");
    }

    public String getUrlValidaDeleteDiligencia() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.validaDeleteDiligencia");
    }

    public String getUrlAnalisarDiligencia() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.analisarDiligencia");
    }


}

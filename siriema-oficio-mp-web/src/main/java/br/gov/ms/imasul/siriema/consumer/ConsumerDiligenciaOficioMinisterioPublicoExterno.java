package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.DiligenciaWrapper;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

import javax.annotation.PostConstruct;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class ConsumerDiligenciaOficioMinisterioPublicoExterno extends BaseConsumer<DiligenciaWrapper> implements Serializable {

    public ConsumerDiligenciaOficioMinisterioPublicoExterno() {
        super("oficio-mp/diligencia-externo");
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
            throw new SGIInfoException(e.getMessage());
        }
    }

    @Override
    public DiligenciaWrapper save(DiligenciaWrapper model) {
            throw new SGIInfoException("Não há implementação para este método.");
    }

    public Boolean iniciarConfirmacao(Integer diligenciaId) {
        try {
            return getConsumerUtil().getBooleanResultByExecutePut(getUrlIniciarConfirmacaoDaDiligencia(), diligenciaId, getPorta());
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    public DiligenciaWrapper findById(Integer idDiligencia){
        try {
            return getConsumerUtil().getSingleResultByExecuteGetPathVariable(idDiligencia, getUrlFindById(), getPorta());
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    public Boolean confirmarDiligencia(DiligenciaWrapper model) {
        try {
            return getConsumerUtil().getBooleanResultByExecutePostJson(getJsonModel(model), getUrlConfirmarDiligencia(),getPorta());
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    public String getUrlFindDiligencias() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findDiligencias");
    }

    public String getUrlIniciarConfirmacaoDaDiligencia() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.iniciarConfirmacaoDaDiligencia");
    }

    public String getUrlConfirmarDiligencia() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.confirmarDiligencia");
    }

}

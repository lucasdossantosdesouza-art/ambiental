package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.DiligenciaDocumentoWrapper;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

import javax.annotation.PostConstruct;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class ConsumerDocumentoDiligenciaOficioMinisterioPublico extends BaseConsumer<DiligenciaDocumentoWrapper> implements Serializable {

    public ConsumerDocumentoDiligenciaOficioMinisterioPublico() {
        super("oficio-mp/documentoDiligencia");
    }

    @PostConstruct
    public void init(){
        consumerUtil.setClasse(DiligenciaDocumentoWrapper.class);
        setPorta("9057");
    }

    public List<DiligenciaDocumentoWrapper> findDocumentosByDiligencia(Integer idDiligencia) throws SGIInfoException {
        try {
            return getConsumerUtil().getListResultByExecuteGetPathVariable(idDiligencia, getUrlFindDocumentos(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIInfoException(e.getMessage());
        }
    }

    public String getUrlFindDocumentos() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findDocumentosDiligencia");
    }

}

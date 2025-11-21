package br.gov.ms.imasul.siriema.consumer;


import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.DocumentoAnexadoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.KeyValueWrapper;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import java.io.Serializable;
import java.util.List;

public class ConsumerDocumentosAnexadosOficio extends BaseConsumer<ProcessoAdministrativoDocumento> implements Serializable {

    @Inject
    private ConsumerUtil<DocumentoAnexadoWrapper> consumerDocumento;
    @Inject
    private ConsumerUtil<KeyValueWrapper> consumerModeloDeDocumento;

    public ConsumerDocumentosAnexadosOficio() {
        super("oficio-mp/documento");
    }


    @PostConstruct
    public void init(){
        consumerDocumento.setClasse(DocumentoAnexadoWrapper.class);
        consumerModeloDeDocumento.setClasse(KeyValueWrapper.class);
        setPorta("9057");
    }

    public DocumentoAnexadoWrapper save(DocumentoAnexadoWrapper anexo) throws Exception {
        try {
            String json = consumerDocumento.serializeEntity(anexo);
            String url = anexo.getIdDocumento() != null ? getUrlEdit() : getUrlSave();

            return consumerDocumento.getSingleResultByExecutePostJson(json, url, getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e.getMessage(), e);
        }
    }

    public void deleteDocumento(DocumentoAnexadoWrapper anexo) throws Exception {
        consumerDocumento.getSingleResultByExecuteDeletePathVariable(anexo.getIdDocumento(), getUrlDelete(), getPorta());
    }

    public List<KeyValueWrapper> getModelosDeDocumento() throws Exception {
        return consumerModeloDeDocumento.getListResultByExecuteGet(getUrlFindAllModelosDeDocumento(), getPorta());
    }

    public String getUrlEdit() {
        return "api/" + getController() + "/" + consumerDocumento.getConsumerBundle().getString("url.editAnexoAnalise");
    }

    public String getUrlFindAllModelosDeDocumento(){
        return "api/" + getController() + "/" + consumerModeloDeDocumento.getConsumerBundle().getString("url.findAllModelosDeDocumento");
    }

}

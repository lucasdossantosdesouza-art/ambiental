package br.gov.ms.imasul.siriema.mb.util;

import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.consumer.ConsumerSolicitacaoServicoExterno;
import br.gov.ms.imasul.siriema.domain.wrapper.DocumentoSolicitacaoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.SolicitacaoWrapper;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class DocumentoMbUtil implements Serializable{

    @Inject
    ConsumerSolicitacaoServicoExterno consumer;

    @Inject
    FacesUtil facesUtil;

    @EnableClientResponseInterceptor
    public List<DocumentoSolicitacaoWrapper> carregaDocumentosSolicitacao(SolicitacaoWrapper solicitacaoWrapper){
        try {
            return consumer.getDocumentosSolicitacaoBySolicitacao(solicitacaoWrapper);
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao buscar os documentos anexados à Solicitação: "
                    + solicitacaoWrapper.getId());

            return null;
        }
    }
}

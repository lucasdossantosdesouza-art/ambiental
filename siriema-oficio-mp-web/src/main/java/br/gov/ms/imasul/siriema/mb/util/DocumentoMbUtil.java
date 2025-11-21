package br.gov.ms.imasul.siriema.mb.util;

import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.consumer.ConsumerOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.consumer.ConsumerOficioMinisterioPublicoInterno;
import br.gov.ms.imasul.siriema.entity.DocumentoOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.domain.wrapper.DocumentoAnexadoWrapper;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class DocumentoMbUtil implements Serializable{

    @Inject
    ConsumerOficioMinisterioPublico consumer;

    @Inject
    ConsumerOficioMinisterioPublicoInterno consumerInterno;

    @Inject
    FacesUtil facesUtil;

    @EnableClientResponseInterceptor
    public List<DocumentoOficioMinisterioPublico> carregaDocumentosOficio(OficioMinisterioPublico oficio){
        try {
            return consumer.getDocumentosOficioByOficio(oficio);
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao buscar os documentos anexados ao Ofício: "
                    + oficio.getNumeroOficio());

            return null;
        }
    }

    public List<DocumentoAnexadoWrapper> carregaAnexosOficio(OficioMinisterioPublico oficio) {
        try {
            return consumerInterno.getAnexosOficioByOficio(oficio);
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao buscar os documentos anexados ao Ofício: "
                    + oficio.getNumeroOficio());

            return null;
        }
    }

}

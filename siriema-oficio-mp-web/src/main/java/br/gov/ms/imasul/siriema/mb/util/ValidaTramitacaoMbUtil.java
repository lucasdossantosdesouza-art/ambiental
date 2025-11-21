package br.gov.ms.imasul.siriema.mb.util;

import br.gov.ms.imasul.siriema.entity.Tramitacao;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;

@Named
public class ValidaTramitacaoMbUtil implements Serializable{

    @Inject
    FacesUtil facesUtil;

    public void validaCamposFormalizacao(Tramitacao tramitacao){
        if (tramitacao != null){
            if (tramitacao.getComentario() == null || tramitacao.getComentario().isEmpty()){
                facesUtil.addErrorMessage(null,"Texto - Preenchimento Obrigatório.");
            }
        }else{
            facesUtil.addErrorMessage(null,"Erro ao validar Formalização");
        }
    }

}

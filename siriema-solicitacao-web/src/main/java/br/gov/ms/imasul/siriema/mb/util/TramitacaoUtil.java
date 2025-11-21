package br.gov.ms.imasul.siriema.mb.util;

import br.gov.ms.imasul.siriema.domain.wrapper.TramitacaoSolicitacaoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.SolicitacaoWrapper;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;

import javax.inject.Named;
import java.io.Serializable;

@Named
public class TramitacaoUtil implements Serializable {

    public void validaTramitar(SolicitacaoWrapper solicitacaoWrapper,
                               PessoaFisica tecnicoLogado) throws Exception {

        if (!solicitacaoWrapper.getTramitacaoSolicitacaoWrapper().getNomeEtapa().equals("ATIVO")) {
            throw new Exception("Somente Solicitações Ativas podem ser tramitadas..");
        }

        TramitacaoSolicitacaoWrapper tramitacaoAtual = solicitacaoWrapper.getTramitacaoSolicitacaoWrapper();
        if (!tramitacaoAtual.getNomeTecnico().equals(tecnicoLogado.getNomePessoa())) {
            throw new Exception("Você não é o responsável por esta Solicitação.");
        }

    }

}
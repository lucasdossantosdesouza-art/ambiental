package br.gov.ms.imasul.siriema.mb.util;

import br.gov.ms.imasul.siriema.bo.TramitacaoBO;
import br.gov.ms.imasul.siriema.domain.SituacaoProcesso;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.Tramitacao;
import org.springframework.beans.factory.annotation.Autowired;

import javax.inject.Named;
import java.io.Serializable;

@Named
public class TramitacaoUtil implements Serializable {

    @Autowired
    private TramitacaoBO tramitacaoBO;

    public void validaTramitar(OficioMinisterioPublico model,
                               PessoaFisica tecnicoLogado) throws Exception {

        if (!model.getSituacaoProcesso().equals(SituacaoProcesso.ATIVO)) {
            throw new Exception("Somente processos Ativos podem ser tramitados.");
        }

        Tramitacao tramitacaoAtual = model.getTramitacaoAtual();
        if (!tramitacaoAtual.getTecnico().equals(tecnicoLogado)) {
            throw new Exception("Você não é o responsável pelo processo.");
        }

    }

}
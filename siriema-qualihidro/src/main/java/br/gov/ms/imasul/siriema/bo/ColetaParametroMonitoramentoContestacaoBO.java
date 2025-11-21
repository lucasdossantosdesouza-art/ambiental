/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.DeterminacaoParametroMonitoramento;
import br.gov.ms.imasul.siriema.domain.SituacaoContestacaoColeta;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import java.util.List;

@Local(IColetaParametroMonitoramentoContestacaoBO.class)
@Stateless(name = "ColetaParametroMonitoramentoContestacaoBO")
public class ColetaParametroMonitoramentoContestacaoBO extends BaseBO<ColetaParametroMonitoramentoContestacao> implements IColetaParametroMonitoramentoContestacaoBO {

    @Override
    public List<ColetaParametroMonitoramentoContestacao> findAllByColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramentoContestacao> runNamedQuery("ColetaParametroMonitoramentoContestacao.findAllByColetaParametroMonitoramento")
                    .setParam("coletaParametroMonitoramento", coletaParametroMonitoramento).getResultList();
        } catch (Exception e) {
            throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<ColetaParametroMonitoramentoContestacao> findAllPendentesByColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramentoContestacao> runNamedQuery("ColetaParametroMonitoramentoContestacao.findAllPendentesByColetaParametroMonitoramento")
                    .setParam("coletaParametroMonitoramento", coletaParametroMonitoramento)
                    .setParam("situacao", SituacaoContestacaoColeta.PENDENTE).getResultList();
        } catch (Exception e) {
            throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<ColetaParametroMonitoramentoContestacao> findAllByColetaParametroMonitoramentoAndDeterminacao(ColetaParametroMonitoramento coletaParametroMonitoramento, DeterminacaoParametroMonitoramento determinacao) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramentoContestacao> runNamedQuery("ColetaParametroMonitoramentoContestacao.findAllByColetaParametroMonitoramentoAndDeterminacao")
                    .setParam("coletaParametroMonitoramento", coletaParametroMonitoramento)
                    .setParam("determinacao", determinacao)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public ColetaParametroMonitoramentoContestacao save(ColetaParametroMonitoramentoContestacao model) throws SGIException {
        return super.save(model);
    }


    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void delete(ColetaParametroMonitoramentoContestacao model) throws SGIException {
        super.delete(model);
    }

}

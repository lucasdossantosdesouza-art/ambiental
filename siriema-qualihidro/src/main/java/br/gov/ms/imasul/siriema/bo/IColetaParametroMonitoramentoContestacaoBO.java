/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.DeterminacaoParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.util.List;

public interface IColetaParametroMonitoramentoContestacaoBO extends IBaseBO<ColetaParametroMonitoramentoContestacao> {

    public List<ColetaParametroMonitoramentoContestacao> findAllByColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) throws SGIException;

    public List<ColetaParametroMonitoramentoContestacao> findAllPendentesByColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) throws SGIException;

    public List<ColetaParametroMonitoramentoContestacao> findAllByColetaParametroMonitoramentoAndDeterminacao(ColetaParametroMonitoramento coletaParametroMonitoramento, DeterminacaoParametroMonitoramento determinacao) throws SGIException;

    /**
     * @param model
     * @return
     * @throws Exception
     */
    public ColetaParametroMonitoramentoContestacao save(ColetaParametroMonitoramentoContestacao model) throws SGIException;

    /**
     * @param model
     * @throws Exception
     */
    public void delete(ColetaParametroMonitoramentoContestacao model) throws SGIException;


}

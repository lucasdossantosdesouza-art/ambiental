package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.Matriz;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramentoPadraoQualidade;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 *
 */
@Local(IPontoMonitoramentoPadraoQualidadeBO.class)
@Stateless(name = "PontoMonitoramentoPadraoQualidadeBO")
public class PontoMonitoramentoPadraoQualidadeBO extends BaseBO<PontoMonitoramentoPadraoQualidade> implements IPontoMonitoramentoPadraoQualidadeBO {

	@Override
	public List<PontoMonitoramentoPadraoQualidade> findAllByPontoMonitoramento(
			PontoMonitoramento pontoMonitoramento) throws SGIException {
		try {
			return dao.<PontoMonitoramentoPadraoQualidade> runNamedQuery("PontoMonitoramentoPadraoQualidade.findAllByPontoMonitoramento")
						.setParam("pontoMonitoramento", pontoMonitoramento).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IPontoMonitoramentoPadraoQualidadeBO#findAllByPontoMonitoramentoMatriz(br.gov.ms.imasul.siriema.entity.PontoMonitoramento, br.gov.ms.imasul.siriema.entity.Matriz)
	 */
	@Override
	public PontoMonitoramentoPadraoQualidade findByPontoMonitoramentoMatriz(PontoMonitoramento pontoMonitoramento, Matriz matriz)
			throws SGIException {
		
		try {
			return dao.<PontoMonitoramentoPadraoQualidade> runNamedQuery("PontoMonitoramentoPadraoQualidade.findAllByPontoMonitoramentoMatriz")
					.setParam("pontoMonitoramento", pontoMonitoramento).setParam("matriz", matriz).getSingleResult();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados da consulta por ponto de monitoramento e matriz. "+e.getMessage(), Level.ERROR);
		}
	}
	
	
}
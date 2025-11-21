package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.SituacaoSolicitacaoCancelamentoTCRAE;
import br.gov.ms.imasul.siriema.entity.AlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.SolicitacaoCancelamentoTCRAE;
import br.gov.ms.imasul.siriema.entity.TransacaoMovimentacaoCompensacao;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.persistence.NoResultException;
import java.util.List;

public class SolicitacaoCancelamentoTCRAERepository extends BaseNonEjbBO<SolicitacaoCancelamentoTCRAE> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SolicitacaoCancelamentoTCRAE findSolicitacaoCancelamentoByTransacao(
			TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) throws SGIException {
		try {
			return (SolicitacaoCancelamentoTCRAE) dao.createNamedQuery(
							"SolicitacaoCancelamentoTCRAE.findByTransacao")
					.setParameter("transacaoMovimentacao", transacaoMovimentacaoCompensacao)
					.getSingleResult();
		} catch(NoResultException e) {
			return null;
		}catch (Exception e) {
			logger.error(e);
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}


	public List<SolicitacaoCancelamentoTCRAE> findSolicitacoesCancelamentoTcraeAndSituacaoSolicitacao(CAR car, SituacaoSolicitacaoCancelamentoTCRAE situacaoSolicitacaoCancelamentoTCRAE) {
		try {
			return  dao.createNamedQuery(
					"SolicitacaoCancelamentoTCRAE.findSolicitacoesCancelamentoTcraeAndSituacaoSolicitacao")
					.setParameter("car", car)
					.setParameter("situacaoSolicitacaoCancelamentoTCRAE", situacaoSolicitacaoCancelamentoTCRAE)
					.getResultList();
		} catch(NoResultException e) {
			return null;
		}catch (Exception e) {
			logger.error(e);
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
}

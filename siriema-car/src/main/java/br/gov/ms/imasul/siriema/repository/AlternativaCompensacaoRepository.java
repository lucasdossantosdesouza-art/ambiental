package br.gov.ms.imasul.siriema.repository;


import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.AlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.MovimentacaoCompensacao;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.util.List;

public class AlternativaCompensacaoRepository extends BaseNonEjbBO<AlternativaCompensacaoCar> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public List<AlternativaCompensacaoCar> getAlternativasCompensacaoCarByTipoAndCarNaoAprovado(
			CAR car, TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) throws SGIException {
		try {
			return dao
					.<AlternativaCompensacaoCar> runNamedQuery(
							"AlternativaCompensacaoCar.findAllByCARAndTipoAndCarCompensacaoNaoAprovado")
					.setParam("cAR", car)
					.setParam("situacaoCarCompensacao", SituacaoCar.APROVADO)
					.setParam("tipo", tipoAlternativaCompensacaoCar)
					.getResultList();
		} catch (Exception e) {
			String message = e.getMessage();
			logger.error(message);
			throw new SGIException(message, SGIException.Level.ERROR);
		}
	}

	public AlternativaCompensacaoCar findAllByCARAndCARCompensacao(MovimentacaoCompensacao movimentacaoCompensacao) throws SGIException {
		try {
			return dao
					.<AlternativaCompensacaoCar> runNamedQuery(
							"AlternativaCompensacaoCar.findAllByCARAndCARCompensacao")
					.setParam("car", movimentacaoCompensacao.getCarDestino())
					.setParam("carCompensacao", movimentacaoCompensacao.getCarOrigem())
					.getResultList().get(0);
		} catch (Exception e) {
			String message = e.getMessage();
			logger.error(message);
			throw new SGIException(message, SGIException.Level.ERROR);
		}
	}

}

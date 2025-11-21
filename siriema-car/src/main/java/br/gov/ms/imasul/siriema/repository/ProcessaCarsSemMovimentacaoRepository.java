package br.gov.ms.imasul.siriema.repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.domain.RazaoCompensacao;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.repository.BaseRepository;

public class ProcessaCarsSemMovimentacaoRepository extends BaseNonEjbBO<CAR> {

	private static final long serialVersionUID = 1L;

//	public ProcessaCarsSemMovimentacaoRepository(EntityManager em) {
//		super(em);
//	}

	@SuppressWarnings("unchecked")
	public List<Object> getAllCarsComCompensacaoSemMovimentacao() {
		Query query = dao
				.createQuery("SELECT c.id FROM CAR c "
						+ "INNER JOIN RegularizacaoPassivoRL regularizacaoRL on regularizacaoRL = c.regularizacaoPassivoRL " 
						+ "WHERE c.situacaoCar In :situacoes "
						+ "And c.regularizacaoPassivoRL != null And regularizacaoRL.compensacao = :compensacao "
						+ "And EXISTS(SELECT alternativa FROM AlternativaCompensacaoCar alternativa WHERE alternativa.car = c) "
						+ "And NOT EXISTS(SELECT mv FROM MovimentacaoCompensacao mv WHERE mv.carDestino = c And mv.razaoCompensacao = :razaoCompensacao)");

		query.setParameter("situacoes", SituacaoCar.getCarAtivos());
		query.setParameter("compensacao", true);
		query.setParameter("razaoCompensacao", RazaoCompensacao.PEDIDO);
		
		return query.getResultList();
	}
}

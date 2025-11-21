package br.gov.ms.imasul.siriema.schedule;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.bo.SituacaoPagamentoAutoInfracaoBO;
import br.gov.ms.imasul.siriema.entity.AutoInfracao;
import br.gov.ms.imasul.siriema.entity.AutoInfracaoBoleto;
import br.gov.ms.imasul.siriema.repository.AutoInfracaoRepository;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Stateless
@LocalBean
public class AutoInfracaoJob {
	
	@EJB IBaseDAO dao;
	
	public void atualizaSituacaoPagamento() throws SGIException {
		
		List<AutoInfracao> listAutoInfracao = new AutoInfracaoRepository(dao.getEntityManager()).findAllDiferentePagoAndNaoSeAplicaComBoletos();
		
		for (AutoInfracao autoInfracao : listAutoInfracao) {
			List<AutoInfracaoBoleto> autoBoletos = new AutoInfracaoRepository(dao.getEntityManager()).findAllAutoInfracaoBoletoDiferenteCancelado(autoInfracao);
			new SituacaoPagamentoAutoInfracaoBO().chooseSituacaoPagamentoAutoInfracao(autoInfracao, autoBoletos);
			dao.update(autoInfracao);
		}

		System.out.println("@Schedule->AutoInfracao->AtualizaSituacaoPagamento ... OK");
	}
	
}
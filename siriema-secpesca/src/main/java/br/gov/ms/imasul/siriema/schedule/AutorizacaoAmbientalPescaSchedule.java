package br.gov.ms.imasul.siriema.schedule;

import java.util.Calendar;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;

import br.gov.ms.imasul.siriema.bo.BoletoBO;
import br.gov.ms.imasul.siriema.domain.SituacaoAutorizacaoPesca;
import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.SituacaoMovimento;
import br.gov.ms.imasul.siriema.entity.AutorizacaoAmbientalPesca;
import br.gov.ms.imasul.siriema.entity.Boleto;
import br.gov.ms.imasul.siriema.entity.MovimentoBoleto;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.exception.SGIException;

@Stateless
@LocalBean
public class AutorizacaoAmbientalPescaSchedule {

	@EJB IBaseDAO dao;
	
	@Inject BoletoBO boletoBO;
	
	/**
	 * Atualiza a situação de pagamento de uma autorização de pesca. 
	 */
	
	public void processaBoletosPagos() throws SGIException {
		try {
			// pega as autorizacoes que estao como PENDENTES ou VENCIDAS e o boleto ja foi PAGO.
			List<AutorizacaoAmbientalPesca> autorizacoesPagas =	dao.<AutorizacaoAmbientalPesca> runNamedQuery("AutorizacaoAmbientalPesca.findAllBySituacaoAndBoletoPago")
						.setParam("situacaoAutorizacao", EnumSet.of(SituacaoAutorizacaoPesca.PENDENTE, SituacaoAutorizacaoPesca.VENCIDA))
						.setParam("situacaoBoleto", EnumSet.of(SituacaoBoleto.PAGO,	SituacaoBoleto.DUPLICADO))
						.setParam("dataLimiteVerificacao", DateUtil.add(new Date(), -15, Calendar.DAY_OF_MONTH)).getResultList(); 

			for (AutorizacaoAmbientalPesca autorizacaoParaAtivar : autorizacoesPagas) {
				Boleto boleto = autorizacaoParaAtivar.getBoleto();
				
				autorizacaoParaAtivar.setSituacao(SituacaoAutorizacaoPesca.ATIVA);
				// Utilizar a data de pagamento do boleto para a data de expedição autorização
				Date dataPagamentoBoleto = verificaDataPagamento(boletoBO.getMovimentoBoletos(boleto));
				if(dataPagamentoBoleto != null){
					autorizacaoParaAtivar.setDataExpedicao(dataPagamentoBoleto);

					Calendar calVencimento = Calendar.getInstance();
					calVencimento.setTime(dataPagamentoBoleto);
					if (autorizacaoParaAtivar.getModalidadePeriodo() != null) {
						switch (autorizacaoParaAtivar.getModalidadePeriodo().getPeriodoModalidadePesca()) {
						case MENSAL:
							calVencimento.add(Calendar.MONTH, 1);
							autorizacaoParaAtivar.setDataVencimento(calVencimento.getTime());
							break;
						case TRIMESTRAL:
							calVencimento.add(Calendar.MONTH, 3);
							autorizacaoParaAtivar.setDataVencimento(calVencimento.getTime());
							break;
						case ANUAL:
							calVencimento.add(Calendar.YEAR, 1);
							autorizacaoParaAtivar.setDataVencimento(calVencimento.getTime());
							break;
						case SEMANAL:
							calVencimento.add(Calendar.WEEK_OF_MONTH, 1);
							autorizacaoParaAtivar.setDataVencimento(calVencimento.getTime());
						}
					}
					dao.update(autorizacaoParaAtivar);
				}
			}
		} catch (Exception e) {
			System.out.println("@Schedule->SECPESCA->processaBoletosPagos ... ERRO");
			e.printStackTrace();
			return;
		}
		System.out.println("@Schedule->SECPESCA->processaBoletosPagos ... OK");
	}
	
	private Date verificaDataPagamento(List<MovimentoBoleto> movimentoBoletos) {
		for (MovimentoBoleto movimentoBoleto : movimentoBoletos) {
			if(movimentoBoleto.getSituacaoMovimento().equals(SituacaoMovimento.PAGO))
				return movimentoBoleto.getDataMovimento();
		}
		return null;
	}

	/**
	 * Verifica se alguma autorização de pesca está PENDENTE ou ATIVA e com seu prazo de validade vencido e marca ela como tal.
	 * Foram ignoradas as autorizações de pesca para aposentados e idosos.
	 */
		public void processaVencimentoValidade() {
		try {
			List<AutorizacaoAmbientalPesca> autorizacoesAtivasVencidas = 
					dao.<AutorizacaoAmbientalPesca> runNamedQuery("AutorizacaoAmbientalPesca.findAllBySituacaoAndDataVencimento")
						.setParam("situacao", EnumSet.of(SituacaoAutorizacaoPesca.PENDENTE, SituacaoAutorizacaoPesca.ATIVA))
						.setParam("dataVencimento", DateUtil.add(DateUtil.getDataComHoraFinal(new Date()), -1, Calendar.DAY_OF_MONTH))
							.getResultList();
	
			for (AutorizacaoAmbientalPesca autorizacaoVencida : autorizacoesAtivasVencidas) {
				autorizacaoVencida.setSituacao(SituacaoAutorizacaoPesca.VENCIDA);
				autorizacaoVencida = dao.update(autorizacaoVencida);
			}
		} catch (Exception e) {
			System.out.println("@Schedule->SECPESCA->processaVencimentoValidade ... ERRO");
			e.printStackTrace();
			return;
		}
		System.out.println("@Schedule->SECPESCA->processaVencimentoValidade ... OK");
	}
}
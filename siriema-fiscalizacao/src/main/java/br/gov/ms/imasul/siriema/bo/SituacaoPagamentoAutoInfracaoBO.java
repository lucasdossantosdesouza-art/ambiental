package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;
import java.util.List;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoAutoInfracao;
import br.gov.ms.imasul.siriema.entity.AutoInfracao;
import br.gov.ms.imasul.siriema.entity.AutoInfracaoBoleto;

public class SituacaoPagamentoAutoInfracaoBO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public void chooseSituacaoPagamentoAutoInfracao(AutoInfracao model, List<AutoInfracaoBoleto> autoInfracaoBoletos) {
		switch (model.getTipo()) {
		case MULTA:
			verificaSituacaoPagamentoAutoInfracao(model, autoInfracaoBoletos);
			break;
		
		case ADVERTENCIA:
			if(autoInfracaoBoletos.isEmpty()) {
				model.setSituacaoPagamento(SituacaoPagamentoAutoInfracao.NAO_SE_APLICA);
			} else {
				verificaSituacaoPagamentoAutoInfracao(model, autoInfracaoBoletos);
			}
			
			break;
		}
	}

	private void verificaSituacaoPagamentoAutoInfracao(AutoInfracao model, List<AutoInfracaoBoleto> autoInfracaoBoletos) {
		if(todosOsBoletosEstaoCancelados(model, autoInfracaoBoletos) || autoInfracaoBoletos.isEmpty()) {
			model.setSituacaoPagamento(SituacaoPagamentoAutoInfracao.A_COBRAR);
		} else if (constaPeloMenosUmBoletoVencido(model, autoInfracaoBoletos)) {
			model.setSituacaoPagamento(SituacaoPagamentoAutoInfracao.INADIMPLENTE);
		} else if (constamApenasBoletosEmitidos(model, autoInfracaoBoletos)) {
			model.setSituacaoPagamento(SituacaoPagamentoAutoInfracao.COBRADO);
		} else if (constamApenasBoletosPagosOuDuplicados(model, autoInfracaoBoletos)) {
			model.setSituacaoPagamento(SituacaoPagamentoAutoInfracao.PAGO);
		} else if (constaPeloMenosUmBoletoPagoOuDuplicadoEOutrosNaoVencidos(model, autoInfracaoBoletos)) {
			model.setSituacaoPagamento(SituacaoPagamentoAutoInfracao.PARCIALMENTE_PAGO);
		}
	}
	
	private boolean todosOsBoletosEstaoCancelados(AutoInfracao model, List<AutoInfracaoBoleto> autoInfracaoBoletos) {
		for (AutoInfracaoBoleto autoInfracaoBoleto : autoInfracaoBoletos) {
			if (!autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.CANCELADO)) {
				return false;
			}
		}
		return true;
	}

	private boolean constaPeloMenosUmBoletoVencido(AutoInfracao model, List<AutoInfracaoBoleto> autoInfracaoBoletos) {
		boolean constaPeloMenosUmBoletoVencido = false;
		
		for (AutoInfracaoBoleto autoInfracaoBoleto : autoInfracaoBoletos) {
			if(autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.VENCIDO)) {
				constaPeloMenosUmBoletoVencido = true;
				break;
			}
		}
		
		return constaPeloMenosUmBoletoVencido;
	}
	
	private boolean constamApenasBoletosEmitidos(AutoInfracao model, List<AutoInfracaoBoleto> autoInfracaoBoletos) {
		for (AutoInfracaoBoleto autoInfracaoBoleto : autoInfracaoBoletos) {
			if (!autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.EMITIDO) && !autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.CANCELADO)) {
				return false;
			}
		}
		return true;
	}
	
	private boolean constamApenasBoletosPagosOuDuplicados(AutoInfracao model, List<AutoInfracaoBoleto> autoInfracaoBoletos) {
		for (AutoInfracaoBoleto autoInfracaoBoleto : autoInfracaoBoletos) {
			if (!autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.PAGO)
					&& !autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.DUPLICADO)
					&& !autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.CANCELADO)) {
				return false;
			}
		}
		return true;
	}
	
	private boolean constaPeloMenosUmBoletoPagoOuDuplicadoEOutrosNaoVencidos(AutoInfracao model, List<AutoInfracaoBoleto> autoInfracaoBoletos) {
		int pagoOuDuplicado = 0;
		int vencido = 0;
		for (AutoInfracaoBoleto autoInfracaoBoleto : autoInfracaoBoletos) {
			if(autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.VENCIDO)){
				vencido ++;
			}else if ((autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.PAGO) 
					|| autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.DUPLICADO))) {
				pagoOuDuplicado ++;
			}
		}
		
		if (pagoOuDuplicado > 0 && vencido == 0) {
			return true;
		}
		return false;
	}
	
}

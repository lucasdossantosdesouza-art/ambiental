package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;
import java.util.List;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.UnidadeMonetaria;
import br.gov.ms.imasul.siriema.entity.AutoInfracao;
import br.gov.ms.imasul.siriema.entity.AutoInfracaoBoleto;

public class CalculoValoresBoletoBO  implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public Double getValorTotalBoletos(UnidadeMonetaria unidadeMonetaria, List<AutoInfracaoBoleto> autoBoletos) {
		Double soma=0d;
		for (AutoInfracaoBoleto autoInfracaoBoleto : autoBoletos) {
			
			if(unidadeMonetaria == null) {
				soma+=autoInfracaoBoleto.getBoleto().getValorReal();
			} else if(unidadeMonetaria.equals(UnidadeMonetaria.REAL)) {
				soma+=autoInfracaoBoleto.getBoleto().getValorReal();
			} else if (unidadeMonetaria.equals(UnidadeMonetaria.UFERMS)) {
				soma+=autoInfracaoBoleto.getBoleto().getValorUferms();
			}
		}
		
		return soma;
	}
	
	public Double getValorTotalBoletosEmitidos(UnidadeMonetaria unidadeMonetaria, List<AutoInfracaoBoleto> autoBoletos) {
		Double soma=0d;
		
		for (AutoInfracaoBoleto autoInfracaoBoleto : autoBoletos) {
			if(!autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.CANCELADO) &&
			   !autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.RESTITUIDO)){
				if(unidadeMonetaria == null) {
					soma+=autoInfracaoBoleto.getBoleto().getValorReal();
				} else if(unidadeMonetaria.equals(UnidadeMonetaria.REAL)) {
					soma+=autoInfracaoBoleto.getBoleto().getValorReal();
				} else if (unidadeMonetaria.equals(UnidadeMonetaria.UFERMS)) {
					soma+=autoInfracaoBoleto.getBoleto().getValorUferms();
				}
			}
		}
		
		return soma;
	}
	
	public Double getValorTotalBoletosPagos(UnidadeMonetaria unidadeMonetaria, List<AutoInfracaoBoleto> autoBoletos) {
		Double soma=0d;
		
		for (AutoInfracaoBoleto autoInfracaoBoleto : autoBoletos) {
			if(autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.PAGO) ||
			   autoInfracaoBoleto.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.DUPLICADO)){
				if(unidadeMonetaria == null) {
					soma+=autoInfracaoBoleto.getBoleto().getValorPago();
				} else if(unidadeMonetaria.equals(UnidadeMonetaria.REAL)) {
					soma+=autoInfracaoBoleto.getBoleto().getValorPago();
				} else if (unidadeMonetaria.equals(UnidadeMonetaria.UFERMS)) {
					soma+=autoInfracaoBoleto.getBoleto().getValorUferms();
				}
			}
		}
		
		return soma;
	}
	
	public Double getValorTotalBoletosDevidos(UnidadeMonetaria unidadeMonetaria, List<AutoInfracaoBoleto> autoBoletos) {
		Double totalDevido=0d;
		totalDevido = getValorTotalBoletosEmitidos(unidadeMonetaria, autoBoletos) - getValorTotalBoletosPagos(unidadeMonetaria, autoBoletos);
		
		return totalDevido;
	}
	
	public Double getValorTotalDevido(UnidadeMonetaria unidadeMonetaria, List<AutoInfracaoBoleto> autoBoletos, AutoInfracao model) {
		Double totalDevido=0d;
		totalDevido = getValorTotalAuto(model) - getValorTotalBoletosPagos(unidadeMonetaria, autoBoletos);
		
		return totalDevido;
	}

	private Double getValorTotalAuto(AutoInfracao model) {
		if (model.getValorMultaAtual() != null) {
			return model.getValorMultaAtual();
		}else {
			return model.getValorMulta();
		}
	}
	
}

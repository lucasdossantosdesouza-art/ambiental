package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.com.common.util.logger.Logger;
import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoBarramento;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoCaptacaoSuperficial;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoDisponibilidadeHidrica;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoLancamento;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoSuperficial;
import br.gov.ms.imasul.siriema.entity.ProcessoOutorgaDeclaracaoUso;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.sgi.crud.exception.SGIException;


public class DisponibilidadeHidricaColetivoBO{
	
	public static final Logger logger =  Logger.getLogger(AnaliseOutorgaBO.class);
	
	public Double calculoMontanteSaldoInicial(MemoriaCalculoSuperficial mcs, CalculoDisHidricaDTO disHidricaDTO) throws Exception {
		
		Double somaAreaDrenagemBarramentosMontante = 0d;
		Double somaVazoesDefluentesBarramentosMontante = 0d;
		for (ProcessoOutorgaDeclaracaoUso poduBarramento : disHidricaDTO.getListMontanteBarramentoNaoFioDagua()) {
			MemoriaCalculoBarramento mcb =  (MemoriaCalculoBarramento) poduBarramento.getMemoriaCalculoDisponibilidadeHidrica();
			
			if(mcb.isReprovada()) {
				somaAreaDrenagemBarramentosMontante += mcb.getMemoriaCalculoManual().getAreaDrenagem();
				somaVazoesDefluentesBarramentosMontante += ((MemoriaCalculoBarramento) mcb.getMemoriaCalculoManual()).
						getVazaoDefluenteMedia();
			} else {
				somaAreaDrenagemBarramentosMontante += mcb.getAreaDrenagem();
				somaVazoesDefluentesBarramentosMontante += mcb.getVazaoDefluenteMedia();
			}
		}
		
		Double novoQ95 = (mcs.getAreaDrenagem() - somaAreaDrenagemBarramentosMontante) * mcs.getVazaoReferenciaNoPonto();
		novoQ95 += somaVazoesDefluentesBarramentosMontante;
		
		return novoQ95;
	}
	
	public void calculaPercentualColetivo(CalculoDisHidricaDTO disHidricaDTO) throws Exception {
		Double comprometimentoColetivo;
		
		Double Q95= NumberUtil.getDoubleOrZero(disHidricaDTO.getMemoriaCalculoAnalisada().getVazaoReferencia());
		Double somaQRecCaptacaoSuperficial = 0d;
		Double somaVazaoMediaLancamento = 0d;
		
		List<ProcessoOutorgaDeclaracaoUso> processosOutorgaDeclaracaoUso = disHidricaDTO.getListDURHMontante();
		
		for (ProcessoOutorgaDeclaracaoUso podu : processosOutorgaDeclaracaoUso) {
			MemoriaCalculoDisponibilidadeHidrica  mcdh =  podu.getMemoriaCalculoDisponibilidadeHidrica();
			
			if(mcdh instanceof MemoriaCalculoCaptacaoSuperficial){
				MemoriaCalculoCaptacaoSuperficial mccs = (MemoriaCalculoCaptacaoSuperficial) mcdh;
				
				if(mccs.isReprovada()) {
					somaQRecCaptacaoSuperficial+=((MemoriaCalculoCaptacaoSuperficial) mccs.getMemoriaCalculoManual()).getVazaoRequerida();
				} else {
					somaQRecCaptacaoSuperficial+=mccs.getVazaoRequerida();
				}
				
			}else if(mcdh instanceof MemoriaCalculoLancamento){
				MemoriaCalculoLancamento mcl = (MemoriaCalculoLancamento) mcdh;
				
				if(mcl.isReprovada()) {
					somaVazaoMediaLancamento += ((MemoriaCalculoLancamento) mcl.getMemoriaCalculoManual()).getVazaoMedia();
				} else {
					somaVazaoMediaLancamento += mcl.getVazaoMedia();
				}
			}
		}
		logger.debug("\n\n- Realizando cálculo de Comprometimento Coletivo Quantitativo com os seguintes parâmetros:\n ");
		disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n- Realizando cálculo de Comprometimento Coletivo Quantitativo com os seguintes parâmetros:\n");

		if (disHidricaDTO.getMemoriaCalculoAnalisada() instanceof MemoriaCalculoLancamento) {
			comprometimentoColetivo=(1-(Q95-somaQRecCaptacaoSuperficial+somaVazaoMediaLancamento + NumberUtil.getDoubleOrZero(new MemoriaCalculoLancamentoBO().getVazaoMediaLancamento(disHidricaDTO.getDeclaracaoAnalisada())))/Q95)*100;
			disHidricaDTO.getMemoriaCalculoAnalisada().setComprometimentoColetivoQuantitativo(NumberUtil.getDoubleOrZero(comprometimentoColetivo));

			logger.debug("\n (1-({0} - {1} + {2} + {3}) / {4})*100\n\n", Q95, somaQRecCaptacaoSuperficial, somaVazaoMediaLancamento, NumberUtil.getDoubleOrZero(new MemoriaCalculoLancamentoBO().getVazaoMediaLancamento(disHidricaDTO.getDeclaracaoAnalisada())), Q95);
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n (1-("+Q95+" - "+somaQRecCaptacaoSuperficial+" + "+somaVazaoMediaLancamento+" + "+NumberUtil.getDoubleOrZero(new MemoriaCalculoLancamentoBO().getVazaoMediaLancamento(disHidricaDTO.getDeclaracaoAnalisada()))+") / "+Q95+")*100\n");

		} else if(disHidricaDTO.getMemoriaCalculoAnalisada() instanceof MemoriaCalculoCaptacaoSuperficial){
			comprometimentoColetivo = (1 - (Q95-somaQRecCaptacaoSuperficial+somaVazaoMediaLancamento - NumberUtil.getDoubleOrZero(disHidricaDTO.getMemoriaCalculoAnalisada().<MemoriaCalculoCaptacaoSuperficial>self().getVazaoRequerida()))/Q95) * 100;
			disHidricaDTO.getMemoriaCalculoAnalisada().setComprometimentoColetivoQuantitativo(NumberUtil.getDoubleOrZero(comprometimentoColetivo));

			logger.debug("\n (1-({0} - {1} + {2} - {3}) / {4})*100\n\n", Q95, somaQRecCaptacaoSuperficial, somaVazaoMediaLancamento, NumberUtil.getDoubleOrZero(disHidricaDTO.getMemoriaCalculoAnalisada().<MemoriaCalculoCaptacaoSuperficial>self().getVazaoRequerida()), Q95);
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n (1-("+Q95+" - "+somaQRecCaptacaoSuperficial+" + "+somaVazaoMediaLancamento+" + "+NumberUtil.getDoubleOrZero(disHidricaDTO.getMemoriaCalculoAnalisada().<MemoriaCalculoCaptacaoSuperficial>self().getVazaoRequerida())+") / "+Q95+")*100");
		}
		printLogCalculoPercentualColetivo(disHidricaDTO);
	}

	private void printLogCalculoPercentualColetivo(CalculoDisHidricaDTO disHidricaDTO) {
		String sinalFormula = "-";
		if (disHidricaDTO.getMemoriaCalculoAnalisada() instanceof MemoriaCalculoLancamento) sinalFormula = "+";

		logger.debug("\n (1-(Q95 - SVRCS + SVML " + sinalFormula + " QRec) / Q95) * 100");
		logger.debug("\n --Legenda Cálculo Comprometimento Coletivo--");
		logger.debug("\n - Q95   = Vazão de Referência");
		logger.debug("\n - SVRCS = Soma das Vazões Requeridas de Captação Superficial.");
		logger.debug("\n - SVML  = Soma das Vazões Médias de Lançamento.");
		logger.debug("\n - QRec  = Vazão Média do Lançamento sendo analisado.\n");

		disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n (1-(Q95 - SVRCS + SVML " + sinalFormula + "  QRec) / Q95) * 100 \n");
		disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n --Legenda Cálculo Comprometimento Coletivo--");
		disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n - Q95   = Vazão de Referência");
		disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n - SVRCS = Soma das Vazões Requeridas de Captação Superficial.");
		disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n - SVML  = Soma das Vazões Médias de Lançamento.");
		disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n - QRec  = Vazão Média do Lançamento sendo analisado.\n");
	}
	
}




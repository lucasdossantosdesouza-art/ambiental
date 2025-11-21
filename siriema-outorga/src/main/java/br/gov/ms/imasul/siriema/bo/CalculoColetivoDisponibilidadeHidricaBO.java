package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Locale;
import java.util.Map;

import br.com.common.util.logger.Logger;
import br.gov.ms.imasul.siriema.domain.UnidadeVazao;
import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoVazaoCaptacao;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoCaptacaoSuperficial;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoLancamento;
import br.gov.ms.imasul.siriema.entity.ProcessoOutorgaDeclaracaoUso;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

public class CalculoColetivoDisponibilidadeHidricaBO {
	
	/**
	 * Valor da velocidade da agua em Metros/Dia.
	 */
	public static double VELOCIDADE_AGUA = 43200.00;
	
	/**
	 * Valores de Teta e Coeficiente de desoxigena√ß√£o a 20¬∞.
	 */
	public static double VALOR_TETA = 1.047;
	public static double VALOR_K120 = 0.17;
	
	public static final Logger logger =  Logger.getLogger(CalculoColetivoDisponibilidadeHidricaBO.class);
	
	/**
	 * @param  qef		Vaz√£o M√©dia da DURH.
	 * @param  ln		Concentra√ß√£o da DBO na se√ß√£o de interesse.
	 * @param  cperm	DBO limite
	 * @param  cnat		Valor Padr√£o da Concentra√ß√£o de Nitrog√™nio Amonical total.
	 * 
	 * @return Qdil 	Resultado do C√°lculo do coeficiente de dilui√ß√£o da DURH.
	 * 		   			n a Montante do ponto sendo analisado.
	 */
	public double calculaCoeficieteDiluicaoDURH(CalculoDisHidricaDTO disHidricaDTO, double qef, double ln, double cperm, double cnat) {
		logger.debug("  - Valores Coeficiente de Diluicao ({0}*(({1} - {2})/({2} - {3})))", qef, ln, cperm, cnat);
		if (disHidricaDTO != null) disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n  - Valores Coeficiente de Diluicao ("+qef+"*(("+ln+" - "+cperm+")/("+cperm+" - "+cnat+")))");
		return Double.valueOf(String.format(Locale.US, "%.2f", qef*((ln - cperm)/(cperm - cnat))));
	}
	
	/**
	 * @param  vazaoMedia			Valor da Vaz√£o M√©dia informada na Declara√ß√£o de Uso.
	 * @param  horasLancamento		Quantidade de horas de lan√ßamento informada na Declara√ß√£o de Uso.
	 * 
	 * @return Qef 				    Resultado do C√°lculo da vaz√£o m√©dia da Declara√ß√£o de Uso.
	 */
	public double calculaVazaoMediaDURH(double vazaoMedia, double horasLancamento) {
		return Double.valueOf(String.format(Locale.US, "%.2f", (vazaoMedia*horasLancamento)/24));
	}
	
	/**
	 * @param  cef	ConcentraÁ„o do Efluente.
	 * @param  k1t	Representa o Coeficiente de desoxigena√ß√£o.
	 * @param  t	Tempo que a correnteza leva para chegar ao ponto que esta sendo analisado.
	 * 
	 * @return Ln   Resultado do C√°lculo da Concentra√ß√£o da DBO na se√ß√£o de interesse.
	 */
	public double calculaConcentracaoDBO(CalculoDisHidricaDTO disHidricaDTO, double cef, double k1t, double t) {
		logger.debug("  - Valores ConcentraÁ„o DBO ({0}*({1}^(-{2}*{3})))", cef, getConstanteEuler(), k1t, t);
		if (disHidricaDTO != null) disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n  - Valores ConcentraÁ„o DBO ("+cef+"*("+ getConstanteEuler()+"^(-"+k1t+"*"+t+")))");
		return Double.valueOf(String.format(Locale.US, "%.2f", cef*(Math.pow(getConstanteEuler(), (-k1t*t)))));
	}	
	
	/**
	 * @param  t	 Valor padr„o∞.
	 * 
	 * @return K1T   Resultado do C√°lculo do Coeficiente de desoxigena√ß√£o.
	 */
	public double calculaCoeficienteDeDesoxigenacao(CalculoDisHidricaDTO disHidricaDTO, double t) {
		logger.debug("  - Valores Coeficiente de Desoxigenacao ({0} * ({1}^({2} - 20)))", VALOR_K120, VALOR_TETA, t);
		if (disHidricaDTO != null) disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n  - Valores Coeficiente de Desoxigenacao ("+VALOR_K120+" * ("+VALOR_TETA+"^("+t+" - 20)))");
		return Double.valueOf(String.format(Locale.US, "%.2f", VALOR_K120 * Math.pow(VALOR_TETA, (t - 20))));
	}
	
	/**
	 * @param  distancia 	Distancia entre o ponto analisado e o ponto a montante.
	 * 
	 * @return t   		 	Resultado do C√°lculo do Coeficiente de desoxigena√ß√£o.
	 */
	public double calculaTempoDeslocamento(CalculoDisHidricaDTO disHidricaDTO, double distancia) {
		logger.debug("  - Valores Tempo de Deslocamento ({0}/{1})", distancia, VELOCIDADE_AGUA);
		if (disHidricaDTO != null) disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n  - Valores Tempo de Deslocamento ("+distancia+"/"+VELOCIDADE_AGUA+")");
		return Double.valueOf(String.format(Locale.US, "%.2f", distancia/VELOCIDADE_AGUA));
	}
	
	/**
	 * @param  qef	Representa a vaz√£o m√©dia da DURH.
	 * @param  qdil	Representa o coeficiente de dilui√ß√£o da DURH.
	 * 
	 * @return Qind Resultado do C√°lculo da Vaz√£o Indispon√≠vel da DURH;
	 */
	public double calculaVazaoIndisponivel(CalculoDisHidricaDTO disHidricaDTO, double qef, double qdil) {
		logger.debug("  - Valores Vaz„o Indisponivel ({0} + {1})", qef, qdil);
		if (disHidricaDTO != null) disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n  - Valores Vaz„o Indisponivel ("+qef+" + "+qdil+")");
		return Double.valueOf(String.format(Locale.US, "%.2f", qef + qdil));	
	}
	
	/**
	 * @return  e 	Contante de Euler considerando apenas 3 casas decimais.
	 */
	public double getConstanteEuler() {
		return Double.valueOf(String.format(Locale.US, "%.3f", Math.E));
	}
	
	public Double calcularVazaoIndisponivelTotal(CalculoDisHidricaDTO disHidricaDTO)
			throws SGIException {
		Double vazaoIndisponivelTotal = 0.00;
		
		logger.debug("\n******************************* Processo de Outorga a Montante considerados no c·lculo *******************************");
		disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n********** Processo de Outorga a Montante considerados no c·lculo **********");
		for(ProcessoOutorgaDeclaracaoUso p : disHidricaDTO.getListDURHMontante()){
			logger.debug("\nN∫: {0} - {1}",p.processoOutorga.getNumero(),p.declaracaoUso.getNumero());
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\nN∫: " + p.processoOutorga.getNumero() + " - " + p.declaracaoUso.getNumero());
		}
		
		for (Map.Entry<MemoriaCalculoLancamento, Double> entry : disHidricaDTO.getMapMontanteLancamento().entrySet()) {
			logger.debug("\n******************************* Valores *******************************");
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n********** Valores **********");
		    entry.getKey().setTempoDeslocamento(calculaTempoDeslocamento(disHidricaDTO,entry.getValue()));
		    entry.getKey().setCoeficienteDesoxigenacao(calculaCoeficienteDeDesoxigenacao(disHidricaDTO,25 /* Valor Padr„o */));
		    entry.getKey().setConcentracaoDBO(calculaConcentracaoDBO(disHidricaDTO,
		    		entry.getKey().getConcentracaoEfluente(),
		    		entry.getKey().getCoeficienteDesoxigenacao(), 
		    		entry.getKey().getTempoDeslocamento())
		    );
		    entry.getKey().setCoeficienteDiluicao(calculaCoeficieteDiluicaoDURH(disHidricaDTO,
		    		entry.getKey().getVazaoMedia(), 
		    		entry.getKey().getConcentracaoDBO(), 
		    		NumberUtil.getDoubleOrZero(disHidricaDTO.getMemoriaCalculoAnalisada().getCeperm()),
		    		entry.getKey().getCnat())
		    );
		    entry.getKey().setVazaoIndisponivel(calculaVazaoIndisponivel(disHidricaDTO,
		    		entry.getKey().getVazaoMedia(), 
		    		entry.getKey().getCoeficienteDiluicao())
		    );
		    
		    vazaoIndisponivelTotal += entry.getKey().getVazaoIndisponivel();
		    
		    logger.debug("************************************* Resultados **************************");
		    logger.debug("  - Tempo de Deslocamento (distancia/VELOCIDADE_AGUA): {0}", entry.getKey().getTempoDeslocamento());
			logger.debug("  - Coeficiente de Desoxigenacao (VALOR_K120 * (VALOR_TETA^(t - 20))): {0}", entry.getKey().getCoeficienteDesoxigenacao());
			logger.debug("  - ConcentraÁ„o DBO (cef*(ConstanteEuler^(-k1t*t))): {0}", entry.getKey().getConcentracaoDBO());
			logger.debug("  - Coeficiente de Diluicao (qef*((ln - cperm)/(cperm - cnat))): {0}", entry.getKey().getCoeficienteDiluicao());
			logger.debug("  - Vaz„o Indisponivel (qef + qdil): {0}", entry.getKey().getVazaoIndisponivel());
			logger.debug("**************************************************************************");

			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n********** Resultados **********");
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n  - Tempo de Deslocamento (distancia/VELOCIDADE_AGUA): " + entry.getKey().getTempoDeslocamento());
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n  - Coeficiente de Desoxigenacao (VALOR_K120 * (VALOR_TETA^(t - 20))): " +  entry.getKey().getCoeficienteDesoxigenacao());
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n  - ConcentraÁ„o DBO (cef*(ConstanteEuler^(-k1t*t))): " +  entry.getKey().getConcentracaoDBO());
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n  - Coeficiente de Diluicao (qef*((ln - cperm)/(cperm - cnat))): " +  entry.getKey().getCoeficienteDiluicao());
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n  - Vaz„o Indisponivel (qef + qdil): " +  entry.getKey().getVazaoIndisponivel());
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n********************************");
		}
		
		return vazaoIndisponivelTotal > 0 ? vazaoIndisponivelTotal : 0d;
	}
	
	public Double calcularVazaoRemanescente(CalculoDisHidricaDTO disHidricaDTO) throws SGIException {
		Double vazaoRemanescente = 0.0;
		
		vazaoRemanescente = disHidricaDTO.getMemoriaCalculoAnalisada().getVazaoReferencia()
				+ getSomatorioVazaoMediaMontante(disHidricaDTO.getMapMontanteLancamento())
														- getSomatorioVazaoRequeridaMontante(disHidricaDTO.getListMontanteCaptacaoSuperficial());
	
		if(disHidricaDTO.getDeclaracaoAnalisada().isCaptacaoSuperficial()) {
			vazaoRemanescente -= disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial().getVazaoRequerida();
		} else if (disHidricaDTO.getDeclaracaoAnalisada().isLancamento()) {
			vazaoRemanescente += getVazaoMedia(disHidricaDTO.getDeclaracaoAnalisada());
		}
		
		return vazaoRemanescente;
	}
	
	private Double getVazaoMedia(DeclaracaoUso declaracaoAnalisada) {
		
		ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao = declaracaoAnalisada.getConfiguracaoVazaoCaptacoes().get(0);

		if(configuracaoVazaoCaptacao.getVazaoMedia() == null){
			throw new SGIErrorException("Ocorreu um erro ao calcular a Vaz„o Remanescente na DeclaraÁ„o de Uso: "+declaracaoAnalisada.getNumero()+". A Vaz„o MÈdia n„o foi informada.");
		}
		
		if(configuracaoVazaoCaptacao.getUnidadeVazaoCaptacao().equals(UnidadeVazao.METROS_CUBICOS_POR_HORA)){
			return configuracaoVazaoCaptacao.getVazaoMedia() * UnidadeVazao.LITROS_POR_SEGUNDO.getFator();
		}
		
		return configuracaoVazaoCaptacao.getVazaoMedia();
	}

	public Double getSomatorioVazaoRequeridaMontante(List<MemoriaCalculoCaptacaoSuperficial> listMontanteCS) {
		Double vazaoRequeridaTotal = 0.00;
		
		for(MemoriaCalculoCaptacaoSuperficial mccs : listMontanteCS) {
			
			if(mccs == null){
				continue;
			}
			
			vazaoRequeridaTotal += NumberUtil.getDoubleOrZero(mccs.getVazaoRequerida());
		}
		
		return vazaoRequeridaTotal;
	}
	
	public Double getSomatorioVazaoMediaMontante(Map<MemoriaCalculoLancamento, Double> mapMontanteLancamento) {
		Double vazaoMediaTotal = 0.00;
		
		for (Map.Entry<MemoriaCalculoLancamento, Double> entry : mapMontanteLancamento.entrySet()) {
			vazaoMediaTotal += entry.getKey().getVazaoMedia();
		}
		
		return vazaoMediaTotal;
	}
	
	
}

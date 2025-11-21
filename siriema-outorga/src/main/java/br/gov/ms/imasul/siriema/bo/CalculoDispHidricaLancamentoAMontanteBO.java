package br.gov.ms.imasul.siriema.bo;

import java.util.Date;

import br.com.common.util.logger.Logger;
import br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoLancamento;
import br.gov.ms.imasul.siriema.gis.rio.bo.ArvoreRioBO;

public class CalculoDispHidricaLancamentoAMontanteBO extends CalculoDispHidricaAMontanteBO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Logger logger =  Logger.getLogger(AnaliseOutorgaBO.class);
	
	public void  calculoColetivoAMontanteLancamento(CalculoDisHidricaDTO calculoDisHidricaDTO) throws Exception {
		DisponibilidadeHidricaColetivoBO disponibilidadeHidricaColetivoBO = new DisponibilidadeHidricaColetivoBO();
		
		calculoDisHidricaDTO.setArvoreRioBO(new ArvoreRioBO(calculoDisHidricaDTO));
		
		carregaDeclaracoesUsoAMontante(calculoDisHidricaDTO);
		construirListasAndMapsParaCalculosDeDispHidrica(calculoDisHidricaDTO);
		realizaCalculosECarregaMemoriaCalculoLancamento(calculoDisHidricaDTO);

		if (calculoDisHidricaDTO.getListDURHMontante().isEmpty()) {
			logger.debug("Não há declarações de Uso a Montante");
			calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\nNão há declarações de Uso a Montante");
		}
	    
	    logger.debug("Cálculo Coletivo - DURH: "+ calculoDisHidricaDTO.getDeclaracaoAnalisada().getNumero());
		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\nCálculo Coletivo - DURH: "+ calculoDisHidricaDTO.getDeclaracaoAnalisada().getNumero());

	    disponibilidadeHidricaColetivoBO.calculaPercentualColetivo(calculoDisHidricaDTO);

		printResultadosCalculoIndividual(calculoDisHidricaDTO);
		printMemoriaCalculoLancamento(calculoDisHidricaDTO.getMemoriaCalculoLancamento());
	}

	public void realizaCalculosECarregaMemoriaCalculoLancamento(CalculoDisHidricaDTO calculoDisHidricaDTO)
			throws Exception {
		CalculoColetivoDisponibilidadeHidricaBO coletivoDisHidricaBO = new CalculoColetivoDisponibilidadeHidricaBO();
		DisponibilidadeHidricaColetivoBO disponibilidadeHidricaColetivoBO = new DisponibilidadeHidricaColetivoBO();
		
		Double vazaoReferencia = disponibilidadeHidricaColetivoBO.calculoMontanteSaldoInicial(calculoDisHidricaDTO.getMemoriaCalculoLancamento(),calculoDisHidricaDTO);
		
		calculoDisHidricaDTO.getMemoriaCalculoLancamento().setVazaoReferencia(vazaoReferencia);
		
		calculaComprometimentoIndividual(calculoDisHidricaDTO);
		
		calculoDisHidricaDTO.getMemoriaCalculoLancamento().setVazaoIndisponivel(calculaVazaoIndisponivel(calculoDisHidricaDTO));
		calculoDisHidricaDTO.getMemoriaCalculoLancamento().setVazaoIndisponivelTotal(coletivoDisHidricaBO.calcularVazaoIndisponivelTotal(calculoDisHidricaDTO));
		calculoDisHidricaDTO.getMemoriaCalculoLancamento().setSomaVazaoIndisponivelMontante(calculaSomaVazoesIndisponiveisMontante(calculoDisHidricaDTO));
		calculoDisHidricaDTO.getMemoriaCalculoLancamento().setVazaoRemanescente(coletivoDisHidricaBO.calcularVazaoRemanescente(calculoDisHidricaDTO));
	}

	private void calculaComprometimentoIndividual(
			CalculoDisHidricaDTO calculoDisHidricaDTO) {
		Double comprometimentoIndividual = (calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoDiluicaoConsiderada() / calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoReferencia()) * 100d;
		
		if(comprometimentoIndividual.isNaN()){
			comprometimentoIndividual = 0d;
		}

		calculoDisHidricaDTO.getMemoriaCalculoLancamento().setComprometimentoIndividual(new MemoriaCalculoLancamentoBO().getDoubleFormated(comprometimentoIndividual));
		calculoDisHidricaDTO.getMemoriaCalculoLancamento().setDataCriacao(new Date());

		if (isVazaoDiluicaoConsideradaEMenorOuIgualQ95Calculada(calculoDisHidricaDTO)) {
				calculoDisHidricaDTO.getMemoriaCalculoLancamento().setMemoriaCalculoReprovada(Boolean.FALSE);
		}
	}

	private boolean isProcessoOutorgaLancamentoEsgotamentoSanitario(CalculoDisHidricaDTO calculoDisHidricaDTO) {
		return (calculoDisHidricaDTO.getDeclaracaoAnalisada() != null
				&& calculoDisHidricaDTO.getDeclaracaoAnalisada().getFinalidadeUso() != null
				&& TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES.equals(calculoDisHidricaDTO.getDeclaracaoAnalisada().getTipoPontoInterferencia())
				&& TipoFinalidadeUso.ESGOTAMENTOSANITARIO.equals(calculoDisHidricaDTO.getDeclaracaoAnalisada().getTipoFinalidadeUso()));
	}

	private boolean isProcessoOutorgaAnteriorADataDaResolucaoCERHMSQuarentaEQuatro(CalculoDisHidricaDTO calculoDisHidricaDTO) {
		return calculoDisHidricaDTO.getDeclaracaoAnalisada().getFinalidadeUso().getAnteriorADataDaResolucaoCERHMSQuarentaEQuatro() != null
				&& calculoDisHidricaDTO.getDeclaracaoAnalisada().getFinalidadeUso().getAnteriorADataDaResolucaoCERHMSQuarentaEQuatro();
	}

	private Double getPorcentagemCalculoComprometimentoIndividualLancamentoEsgotamento (CalculoDisHidricaDTO calculoDisHidricaDTO) {
		if (isProcessoOutorgaLancamentoEsgotamentoSanitario(calculoDisHidricaDTO)
			&& isProcessoOutorgaAnteriorADataDaResolucaoCERHMSQuarentaEQuatro(calculoDisHidricaDTO)) {
			return 100d;
		} else {
			return 50d;
		}
	}

	private double getQ95Calculada(CalculoDisHidricaDTO calculoDisHidricaDTO) {
		return ((calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoReferencia() / 100) * getPorcentagemCalculoComprometimentoIndividualLancamentoEsgotamento(calculoDisHidricaDTO));
	}

	private boolean isVazaoDiluicaoConsideradaEMenorOuIgualQ95Calculada(CalculoDisHidricaDTO calculoDisHidricaDTO) {
		return (calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoDiluicaoConsiderada() <= getQ95Calculada(calculoDisHidricaDTO));
	}

	private double calculaSomaVazoesIndisponiveisMontante(CalculoDisHidricaDTO calculoDisHidricaDTO) {
		return (calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoMedia()
				+ calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoDiluicaoConsiderada())
				+ calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoIndisponivelTotal();
	}

	private double calculaVazaoIndisponivel(CalculoDisHidricaDTO calculoDisHidricaDTO) {
		return calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoMedia() + calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoDiluicaoConsiderada();
	}

	private void printResultadosCalculoIndividual(CalculoDisHidricaDTO calculoDisHidricaDTO) {
		logger.debug("\n***Cálculo Individual***");
		logger.debug("- Área de Drenagem: {0}", calculoDisHidricaDTO.getMemoriaCalculoLancamento().getAreaDrenagem());
		logger.debug("- Vazão de Referencia no Ponto: {0}", calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoReferenciaNoPonto());
		logger.debug("- Vazão de Referencia: {0}", calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoReferencia());
		logger.debug("- Cperm: {0}", calculoDisHidricaDTO.getMemoriaCalculoLancamento().getCeperm());
		logger.debug("- Temperatura: {0}", calculoDisHidricaDTO.getMemoriaCalculoLancamento().getTemperatura());
		logger.debug("- Vazão Diluição DBO: {0}", calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoDiluicaoDBO());
		logger.debug("- Vazão Diluição Temperatura: {0}", calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoDiluicaoTemperatura());
		logger.debug("- Vazão Diluição Considerada: {0}", calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoDiluicaoConsiderada());
		logger.debug("- Vazão Média: {0}", calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoMedia());
		logger.debug("- Comprometimento Individual ((Vazão Diluição Considerada/Vazão Referência) * 100): {0}",
				calculoDisHidricaDTO.getMemoriaCalculoLancamento().getComprometimentoIndividual());


		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n***Cálculo Individual***");
		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n- Área de Drenagem: " + calculoDisHidricaDTO.getMemoriaCalculoLancamento().getAreaDrenagem());
		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n- Vazão de Referencia no Ponto (q95): " + calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoReferenciaNoPonto());
		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n- Vazão de Referencia (Q95): " + calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoReferencia());
		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n- Cperm: " + calculoDisHidricaDTO.getMemoriaCalculoLancamento().getCeperm());
		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n- Temperatura: " + calculoDisHidricaDTO.getMemoriaCalculoLancamento().getTemperatura());
		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n- Vazão Diluição DBO: " + calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoDiluicaoDBO());
		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n- Vazão Diluição Temperatura: " + calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoDiluicaoTemperatura());
		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n- Vazão Diluição Considerada: " + calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoDiluicaoConsiderada());
		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n- Vazão Média: " + calculoDisHidricaDTO.getMemoriaCalculoLancamento().getVazaoMedia());
		calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n- Comprometimento Individual ((Vazão Diluição Considerada/Vazão Referência) * 100): " +
				calculoDisHidricaDTO.getMemoriaCalculoLancamento().getComprometimentoIndividual());
	}

	private void printMemoriaCalculoLancamento(MemoriaCalculoLancamento memoriaCalculoLancamento) {
		logger.debug("\n- Vazão Referência Atualizada: {0}", memoriaCalculoLancamento.getVazaoReferencia());
	    logger.debug("\n- Vazão Indisponivel Total: {0}", memoriaCalculoLancamento.getSomaVazaoIndisponivelMontante());
	    logger.debug("\n- Vazão Remanescente: {0}", memoriaCalculoLancamento.getVazaoRemanescente());
	    logger.debug("\n- Comprometimento Coletivo Qualitativo (Soma das Vazoes Indisponiveis <= Vazao Remanescente)  : {0}", (memoriaCalculoLancamento.getSomaVazaoIndisponivelMontante() <= memoriaCalculoLancamento.getVazaoRemanescente()) ? "SIM" : "NÃO");
	    logger.debug("\n- Comprometimento Coletivo Quantitativo: {0} (Índice Quantitativo (%))", memoriaCalculoLancamento.getComprometimentoColetivoQuantitativo());

		memoriaCalculoLancamento.getLogBuilder().append("\n- Vazão Referência Atualizada: " + memoriaCalculoLancamento.getVazaoReferencia());
		memoriaCalculoLancamento.getLogBuilder().append("\n- Vazão Indisponivel Total: " + memoriaCalculoLancamento.getSomaVazaoIndisponivelMontante());
		memoriaCalculoLancamento.getLogBuilder().append("\n- Vazão Remanescente: " + memoriaCalculoLancamento.getVazaoRemanescente());
		memoriaCalculoLancamento.getLogBuilder().append("\n- Comprometimento Coletivo Qualitativo (Soma das Vazoes Indisponiveis <= Vazao Remanescente): " + ((memoriaCalculoLancamento.getSomaVazaoIndisponivelMontante() <= memoriaCalculoLancamento.getVazaoRemanescente()) ? "SIM" : "NÃO"));
		memoriaCalculoLancamento.getLogBuilder().append("\n- Comprometimento Coletivo Quantitativo: " + memoriaCalculoLancamento.getComprometimentoColetivoQuantitativo());
	}
}

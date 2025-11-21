package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.domain.UnidadeVazao;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoVazaoCaptacao;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.FinalidadeUso;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoLancamento;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.sgi.crud.exception.SGIErrorException;


public class MemoriaCalculoLancamentoBO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public Double calculaValorConcentracaoEfluente(Double dbo520, Double percentualDbo520) {
		dbo520 = NumberUtil.getDoubleOrZero(dbo520);
		percentualDbo520 = NumberUtil.getDoubleOrZero(percentualDbo520);
		Double valorConcentracaoEfluente = dbo520 *  (1 - (percentualDbo520/100));
		return valorConcentracaoEfluente;
	}

	public Double calculaCoeficienteDiluicao(Double valorConcentracaoEfluente, Double dboPadraoQualidade, Double calculoVazaoMediaLancamento) {
		valorConcentracaoEfluente = NumberUtil.getDoubleOrZero(valorConcentracaoEfluente);
		dboPadraoQualidade = NumberUtil.getDoubleOrZero(dboPadraoQualidade);
		Double Qef = NumberUtil.getDoubleOrZero(calculoVazaoMediaLancamento);
		
		if((dboPadraoQualidade - 1) == 0){
			return 0d;
		}
		
		Double coeficienteDiluicao = Qef * ((valorConcentracaoEfluente - dboPadraoQualidade) / (dboPadraoQualidade - 1));
		
		return coeficienteDiluicao;
	}
	
	/**
	 * 
	 * Fórmula mudou de  (vazãoMedia * 24)/(horasDia + (minDia/60))  para  (vazãoMedia * (horasDia + (minDia/60))/24)   
	 */
	public Double calculaVazaoMediaLancamentoDia(Double vazaoMedia,	Double horasDia, Double minDia) {
		vazaoMedia = NumberUtil.getDoubleOrZero(vazaoMedia);
		horasDia = NumberUtil.getDoubleOrZero(horasDia);
		minDia = NumberUtil.getDoubleOrZero(minDia);
		
		Double horasMinutos;
		Double resultado;
		
		horasMinutos = (horasDia + (minDia/60));
			
		if(horasMinutos == 0.0) {
			 return 0.0;
		} else {
			resultado = (vazaoMedia * horasMinutos) / 24;
		}
		
		// Qef LOG AQUI
		return resultado;
	}

	public Double calculaCoeficienteDiluicaoDia(Double vazaoMediaLancamentoDia, Double coeficienteDiluicao) {
		vazaoMediaLancamentoDia = NumberUtil.getDoubleOrZero(vazaoMediaLancamentoDia);
		coeficienteDiluicao = NumberUtil.getDoubleOrZero(coeficienteDiluicao);
		return vazaoMediaLancamentoDia * coeficienteDiluicao;
	}

 
	public Double calculaVazaoDiluicaoTemperatura(Double temperatura, Double temperaturaRIO, Double vazaoMediaLancamentoDia, Double mediaTemperatura){
		temperatura = NumberUtil.getDoubleOrZero(temperatura);
		temperaturaRIO = NumberUtil.getDoubleOrZero(temperaturaRIO);
		mediaTemperatura = NumberUtil.getDoubleOrZero(mediaTemperatura);
		
		Double  coeficienteDiluicaoTemperatura = ((temperatura - (temperaturaRIO + 3)) / 3) * vazaoMediaLancamentoDia;
		
		return coeficienteDiluicaoTemperatura;
	}
	
	
	public void realizaCalculoIndividualLancamento(MemoriaCalculoLancamento calculoLancamento, 
			DeclaracaoUso declaracaoUso, ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao, 
			PessoaFisica tecnicoLogado) throws Exception {
		
		Double dbo = declaracaoUso.getFinalidadeUso().getDbo();
		
		Double percentualDBO = declaracaoUso.getFinalidadeUso().getMediaDbo();
		Double temperaturaLancamento = getTemperaturaLancamento(declaracaoUso.getFinalidadeUso());
		
		Double valorConcentracaoEfluente = calculaValorConcentracaoEfluente(dbo, percentualDBO);
		
		Double calculoVazaoMediaLancamento = calculaVazaoMediaLancamentoDia(getEmLitrosPorSegundo(configuracaoVazaoCaptacao) , configuracaoVazaoCaptacao.getHorasDia().doubleValue(), configuracaoVazaoCaptacao.getMinutosDia().doubleValue());
		Double calculoDiluicaoDBO = calculaCoeficienteDiluicao(valorConcentracaoEfluente, calculoLancamento.getCeperm(),calculoVazaoMediaLancamento);
		
		Double calculoDiluicaoTemperatura = calculaVazaoDiluicaoTemperatura(temperaturaLancamento, calculoLancamento.getTemperatura(), calculoVazaoMediaLancamento, declaracaoUso.getFinalidadeUso().getMediaTemperatura());
		
		calculoLancamento.setVazaoDiluicaoDBO(getDoubleFormated(calculoDiluicaoDBO));
		calculoLancamento.setVazaoDiluicaoTemperatura(getDoubleFormated(calculoDiluicaoTemperatura));
		calculoLancamento.setVazaoDiluicaoConsiderada(getDoubleFormated(calculoDiluicaoDBO), getDoubleFormated(calculoDiluicaoTemperatura));
		calculoLancamento.setVazaoMedia(calculoVazaoMediaLancamento);
		calculoLancamento.setConcentracaoEfluente(valorConcentracaoEfluente);
	}

	public Double getTemperaturaLancamento(FinalidadeUso finalidadeUso) {
		Double temperatura = NumberUtil.getDoubleOrZero(finalidadeUso.getTemperatura());
		Double temperaturaMedia = NumberUtil.getDoubleOrZero(finalidadeUso.getMediaTemperatura());
		Double result = temperatura - (temperatura * (temperaturaMedia / 100));
		return NumberUtil.format(result, 4);
	}
	
	public Double getVazaoMediaLancamento(DeclaracaoUso declaracaoUso) throws Exception{
		ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao = declaracaoUso.getConfiguracaoVazaoCaptacoes().get(0);
		return getEmLitrosPorSegundo(configuracaoVazaoCaptacao);
	}

	public Double getEmLitrosPorSegundo(ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao) throws Exception {
		if (configuracaoVazaoCaptacao.getVazaoMedia() != null) {
			if (configuracaoVazaoCaptacao.getUnidadeVazaoCaptacao().equals(
					UnidadeVazao.LITROS_POR_SEGUNDO)) {
				return configuracaoVazaoCaptacao.getVazaoMedia();
			}
			Double result = configuracaoVazaoCaptacao.getVazaoMedia()
					* UnidadeVazao.LITROS_POR_SEGUNDO.getFator();
			return new Double(String.format("%.4f", result).replace(",", "."));
		}else {
			throw new SGIErrorException("O campo Vazão Média não foi preenchido pelo requerente no cadastro da DURH. "
					+ "Para prosseguir é necessário que o requente retifique a DURH e preencha esse campo.");
		}
		
	}
	
	/**
	 * Remove o - dos 0.0
	 * @param doubleNumber
	 * @return
	 */
	public Double getDoubleFormated(Double doubleNumber) {
		if(NumberUtil.isValidDouble(doubleNumber)){
			DecimalFormat format = new DecimalFormat("0.##", new DecimalFormatSymbols(new Locale("pt","br")));
			Double d = new Double(format.format(doubleNumber).replace(",", "."));
			if(d == 0.0){
				if(d.toString().contains("-")){
					d = d * -1;
				}
			}
			return d;
		}
		
		return 0.00;
		
	}

	private boolean isProcessoOutorgaLancamentoEsgotamentoSanitario(DeclaracaoUso declaracaoUso) {
		return (declaracaoUso != null
				&& declaracaoUso.getFinalidadeUso() != null
				&& TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES.equals(declaracaoUso.getTipoPontoInterferencia())
				&& TipoFinalidadeUso.ESGOTAMENTOSANITARIO.equals(declaracaoUso.getTipoFinalidadeUso()));
	}

	private boolean isProcessoOutorgaAnteriorADataDaResolucaoCERHMSQuarentaEQuatro(DeclaracaoUso declaracaoUso) {
		return declaracaoUso.getFinalidadeUso().getAnteriorADataDaResolucaoCERHMSQuarentaEQuatro() != null
				&& declaracaoUso.getFinalidadeUso().getAnteriorADataDaResolucaoCERHMSQuarentaEQuatro();
	}

	private Double getPorcentagemCalculoComprometimentoIndividualLancamentoEsgotamento (DeclaracaoUso declaracaoUso) {
		if (isProcessoOutorgaLancamentoEsgotamentoSanitario(declaracaoUso)
				&& isProcessoOutorgaAnteriorADataDaResolucaoCERHMSQuarentaEQuatro(declaracaoUso)) {
			return 100d;
		} else {
			return 50d;
		}
	}

	public double getQ95Calculada(MemoriaCalculoLancamento memoriaCalculoLancamento, DeclaracaoUso declaracaoUso) {
		return ((memoriaCalculoLancamento.getVazaoReferencia() / 100) * getPorcentagemCalculoComprometimentoIndividualLancamentoEsgotamento(declaracaoUso));
	}
}

/**
 * 
 */
package br.com.nexen.florestal.facade.insert;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Boleto;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.TipoArrecadacaoBoleto;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Daniel Pires Martins
 * @since 13/12/2010
 */
public class FacadeInsertBoletoParcelado extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final Logger logger = Logger.getLogger(FacadeInsertBoletoParcelado.class);

	private PessoaFisica tecnico;
	private Pessoa pessoa;
	private TipoArrecadacaoBoleto tipoArrecadacaoBoleto;
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#beforeExecute(br.com.nexen.xfweb
	 * .facade. XFacadeContext)
	 */
	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Validator.assertRequired(facadeContext.getFields().get("pessoa.pkPessoa"), "Contribuinte obrigatório!");

		Pessoa pessoa = Pessoa.findPessoaByPrimaryKey(Integer.valueOf(facadeContext.getFields().get("pessoa.pkPessoa").toString()));
		if (pessoa == null) {
			throw new FacadeErrorException("Não foi possível recuperar o contribuinte!");
		}
		this.pessoa = pessoa;

		Validator.assertRequiredAtLeast("Número do processo obrigatório!", facadeContext.getFields().get("numeroProcesso"),
				facadeContext.getFields().get("processo.pkProcesso"));
		Validator.assertRequired(facadeContext.getFields().get("diaVencimento"), "Dia do vencimento obrigatório!");
		Validator.assertRequiredAtLeast("O valor em Uferms ou Real deve ser preenchido!", facadeContext.getFields().get("valorUferms"),
				facadeContext.getFields().get("valorReal"));
		Validator.assertRequired(facadeContext.getFields().get("tipoArrecadacaoBoleto.pkTipoArrecadacaoBoleto"), "Tipo de Arrecadação obrigatório!");
		Validator.assertRequired(facadeContext.getFields().get("situacaoBoleto"), "Situação do boleto obrigatória!");

		PessoaFisica tecnico = (PessoaFisica) PessoaFisica.findByUser(facadeContext.getRequest().getLoginUser().getPkUser());
		if (tecnico != null) {
			facadeContext.getFields().put("tecnico.pkPessoa", tecnico.getPkPessoa());
			facadeContext.getFields().put("centroInformacao.pkCentroInformacao", tecnico.getPropriedadesTecnico().getCentroInformacao().getPkCentroInformacao());
		} else {
			throw new FacadeErrorException("Não foi possível recuperar o usuário desta operação!");
		}

		TipoArrecadacaoBoleto tipoArrecadacaoBoleto = TipoArrecadacaoBoleto.findByPrimaryKey(Integer.valueOf(facadeContext.getFields()
				.get("tipoArrecadacaoBoleto.pkTipoArrecadacaoBoleto").toString()));
		if (tipoArrecadacaoBoleto == null) {
			throw new FacadeErrorException("Não foi possivel recuperar tipo de arrecadação!");
		}
		this.tipoArrecadacaoBoleto = tipoArrecadacaoBoleto;

		Validator.assertRequired(facadeContext.getFields().get("quantidadeParcela"), "Quantidade de parcela obrigatória!");
		Integer quantidadeParcela = Integer.valueOf(facadeContext.getFields().get("quantidadeParcela").toString());
		if (quantidadeParcela < 0) {
			throw new FacadeInfoException("A quantidade de parcelas deve ser um numero positivo.");
		}

		this.tecnico = tecnico;

		if (StringUtils.isNotEmpty(facadeContext.getFields().get("processo.pkProcesso").toString())) {
			Processo processo = Processo.findByPrimaryKey(Integer.valueOf(facadeContext.getFields().get("processo.pkProcesso").toString()));
			Validator.assertNotNull(processo, "Processo não encontrado. Favor informar um número válido.");
			facadeContext.setAttribute("processo", processo);
		}
	}

	/**
	 * A criação do boleto será: o código do primeiro boleto será cadastrado nos
	 * outros boletos para identificar o vínculo entre eles.
	 */
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Double valorReal = 0d, valorUferms = 0d;

		// Quando os 2 valores estiverem preenchidos, o sistema irá utilizar o
		// valor da
		// uferms para ser correto (em termos da lei).
		if (facadeContext.getFields().get("valorUferms") != null && facadeContext.getFields().get("valorUferms").equals("")) {
			valorReal = NumberUtil.convertToDouble(facadeContext.getFields().get("valorReal").toString());
		} else {
			valorUferms = NumberUtil.convertToDouble(facadeContext.getFields().get("valorUferms").toString());
		}

		Integer quantidadeParcela = Integer.valueOf(facadeContext.getFields().get("quantidadeParcela").toString());
		String diaVencimentoCheck = (facadeContext.getFields().get("diaVencimentoCheck") != null ? facadeContext.getFields().get("diaVencimentoCheck").toString() : null);
		Integer diaVencimento = Integer.valueOf(facadeContext.getFields().get("diaVencimento").toString());
		String numeroProcesso = facadeContext.getFields().get("numeroProcesso").toString();
		String observacao = facadeContext.getFields().get("observacao").toString();
		String empreendimento = facadeContext.getFields().get("empreendimento").toString();

		// Instanciado apenas para recuperar o valor da uferms atual
		Boleto boletoPai = new Boleto();
		Double valorUfermsAtual = boletoPai.getValorUfermsAtual();

		Processo processo = (Processo)facadeContext.getAttribute("processo");
		
		boletoPai = this.saveBoleto(0, valorUfermsAtual, valorUferms, valorReal, quantidadeParcela, diaVencimentoCheck, diaVencimento, numeroProcesso, empreendimento, observacao, processo, null);
		facadeContext.getEntityManager().persist(boletoPai);

		Boleto boletoFilho;
		for (int i = 1; i < quantidadeParcela; i++) {
			boletoFilho = this.saveBoleto(i, valorUfermsAtual, valorUferms, valorReal, quantidadeParcela, diaVencimentoCheck, diaVencimento, numeroProcesso, empreendimento, observacao,processo, 
					boletoPai);
			facadeContext.getEntityManager().persist(boletoFilho);
		}
		logger.info("FIM PARCELAMENTO BOLETO");
	}

	/**
	 * Método para criar o objeto BOLETO calculando as parcelas
	 * 
	 * @param incrementalMes
	 * @param valorUfermsAtual
	 * @param ufermsDigitada
	 * @param realDigitado
	 * @param quantidadeParcela
	 * @param diaVencimentoCheck
	 * @param diaVencimento
	 * @param numeroProcesso
	 * @param observacao
	 * @param boletoAnterior
	 * @return
	 */
	private Boleto saveBoleto(Integer incrementalMes, Double valorUfermsAtual, Double ufermsDigitada, Double realDigitado, Integer quantidadeParcela,
			String diaVencimentoCheck, Integer diaVencimento, String numeroProcesso, String empreendimento, String observacao, Processo processo, Boleto boletoAnterior) {
		Double ufermsDigitadaParcela = 0d, valorBoleto = 0d;
		Boleto boleto = new Boleto();

		// Se o operador digitar em uferms
		if (ufermsDigitada != 0d) {
			ufermsDigitadaParcela = ufermsDigitada / quantidadeParcela;
			valorBoleto = valorUfermsAtual * ufermsDigitadaParcela;

			// Se o operador digitar em real
		} else {
			ufermsDigitadaParcela = (realDigitado / boleto.getValorUfermsAtual()) / quantidadeParcela;
			valorBoleto = realDigitado / quantidadeParcela;
		}

		BigDecimal bigUferms = new BigDecimal(ufermsDigitadaParcela);
		BigDecimal bigReal = new BigDecimal(valorBoleto);

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.set(Calendar.DAY_OF_MONTH, Integer.valueOf(diaVencimento));

		// Marcado no formulário como emissão do 1º boleto a partir do mês atual
		if (diaVencimentoCheck != null && diaVencimentoCheck == "1") {
			calendar.add(Calendar.MONTH, incrementalMes);
		} else {
			calendar.add(Calendar.MONTH, incrementalMes + 1);
		}

		boleto.setDataVencimento(calendar.getTime());
		boleto.setCentroInformacao(this.tecnico.getPropriedadesTecnico().getCentroInformacao());
		boleto.setDataEmissao(new Date());
		if(processo!=null){
			boleto.setProcesso(processo);
			boleto.setEmpreendimento(processo.getEmpreendimento().getNome());
		} else {
			boleto.setNumeroProcesso(numeroProcesso);	
			boleto.setEmpreendimento(empreendimento);
		}
		
		boleto.setObservacao(observacao);
		boleto.setPessoa(this.pessoa);
		boleto.setTecnico(this.tecnico);
		boleto.setTipoArrecadacaoBoleto(this.tipoArrecadacaoBoleto);
		boleto.setSituacaoBoleto(Boleto.SituacaoBoleto.EMITIDO);
		boleto.setBoletoAnterior(boletoAnterior);

		if (incrementalMes + 1 > 1) {
			boleto.setValorUferms(bigUferms.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue());
			boleto.setValorReal(bigReal.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue());

			logger.info("Parcela " + incrementalMes + ", Vencimento: " + calendar.getTime() + ", Valor (R$): " + boleto.getValorReal() + ", Valor (UFERMS): "
					+ boleto.getValorUferms() + ", Valor Uferms Atual: " + valorUfermsAtual);

			// Arredondamento das casas decimais para cima na primeira parcela
		} else {

			if (ufermsDigitada != 0d) {
				// Verifica se o resto da divisão eh diferente de 0 e se o resto
				// não eh
				// igual ao próprio valor
				if (!(new BigDecimal(ufermsDigitada).remainder(new BigDecimal(quantidadeParcela))).equals(new BigDecimal(0d))
						&& !(new BigDecimal(ufermsDigitada).remainder(new BigDecimal(quantidadeParcela))).equals(new BigDecimal(valorBoleto))) {
					boleto.setValorReal(bigReal.setScale(2, BigDecimal.ROUND_UP).doubleValue());
					boleto.setValorUferms(bigUferms.setScale(2, BigDecimal.ROUND_UP).doubleValue());

					logger.info("Primeira Parcela " + (incrementalMes + 1) + ", Vencimento: " + new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(calendar.getTime())
							+ ", Valor (R$): " + boleto.getValorReal() + ", Valor (UFERMS): " + boleto.getValorUferms() + ", Valor Uferms Atual: " + valorUfermsAtual);
				} else {
					boleto.setValorUferms(bigUferms.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue());
					boleto.setValorReal(bigReal.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue());

					logger.info("Parcela " + incrementalMes + ", Vencimento: " + calendar.getTime() + ", Valor (R$): " + boleto.getValorReal() + ", Valor (UFERMS): "
							+ boleto.getValorUferms() + ", Valor Uferms Atual: " + valorUfermsAtual);
				}
			} else {
				// Verifica se o resto da divisão eh diferente de 0 e se o resto
				// não eh
				// igual ao próprio valor
				if (!(new BigDecimal(realDigitado).remainder(new BigDecimal(quantidadeParcela))).equals(new BigDecimal(0d))
						&& !(new BigDecimal(realDigitado).remainder(new BigDecimal(quantidadeParcela))).equals(new BigDecimal(valorBoleto))) {
					boleto.setValorReal(bigReal.setScale(2, BigDecimal.ROUND_UP).doubleValue());
					boleto.setValorUferms(bigUferms.setScale(2, BigDecimal.ROUND_UP).doubleValue());

					logger.info("Primeira Parcela " + (incrementalMes + 1) + ", Vencimento: " + new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(calendar.getTime())
							+ ", Valor (R$): " + boleto.getValorReal() + ", Valor (UFERMS): " + boleto.getValorUferms() + ", Valor Uferms Atual: " + valorUfermsAtual);
				} else {
					boleto.setValorUferms(bigUferms.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue());
					boleto.setValorReal(bigReal.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue());

					logger.info("Parcela " + incrementalMes + ", Vencimento: " + calendar.getTime() + ", Valor (R$): " + boleto.getValorReal() + ", Valor (UFERMS): "
							+ boleto.getValorUferms() + ", Valor Uferms Atual: " + valorUfermsAtual);
				}
			}
		}

		return boleto;
	}
}
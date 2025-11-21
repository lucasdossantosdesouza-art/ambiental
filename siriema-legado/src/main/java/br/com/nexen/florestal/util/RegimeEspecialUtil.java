/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.nexen.florestal.util;

import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Pessoa;

/**
 * 
 * @author Ronaldo
 */
public class RegimeEspecialUtil {

	private static final Logger logger = Logger
			.getLogger(RegimeEspecialUtil.class);

	/**
	 * Retorna a data final do período de apuração mais proximo à data atual, no
	 * passado. Sendo assim se a data atual é 20/05/2009, o período sendo de 10
	 * dias, tendo começado o regime especial no dia 01/05/2009 o valor
	 * retornado será de 20/05/2009.
	 * 
	 * @param pessoa
	 *            Pessoa que possui regime especial de pagamento da TMF
	 * @return Data final do período de apuração mais próximo.
	 */
	public static Date getDataFinalApuracao(Pessoa pessoa) {


		// Calculando a data inicial e final do ultimo periodo de apuracao
		Date hoje = new Date();
		Calendar atual = Calendar.getInstance();
		atual.setTime(hoje);
		atual.set(Calendar.HOUR, 0);
		atual.set(Calendar.MINUTE, 0);
		atual.set(Calendar.SECOND, 0);
		atual.set(Calendar.MILLISECOND, 0);
		hoje = atual.getTime();
		Date inicio;
		logger.debug("DATA DE INICIO DO REGIME ESPECIAL: "
				+ pessoa.getDataRegimeEspecial());
		logger.debug("PERIODO DO REGIME ESPECIAL: "
				+ pessoa.getPeriodoRegimeEspecial());
		inicio = pessoa.getDataRegimeEspecial();

		Calendar cal = Calendar.getInstance();
		cal.setTime(inicio);

		long diff = hoje.getTime() - inicio.getTime();
		float diffDays = (diff / (24 * 60 * 60 * 1000));
		int qtdePeriodo = (int) (diffDays / pessoa.getPeriodoRegimeEspecial());

		int diasPassados = qtdePeriodo * pessoa.getPeriodoRegimeEspecial();
		cal.add(Calendar.DAY_OF_MONTH, diasPassados + 1);

		logger.debug("DIFERENCA EM DIAS: " + diffDays);
		logger.debug("QUANTIDADE DE PERIODOssS: " + qtdePeriodo);
		logger.debug("DIAS PASSADOS: " + diasPassados);

		return cal.getTime();
	}

	/**
	 * Retorna a data final do período de apuração mais proximo à data atual, no
	 * passado. Sendo assim se a data atual é 20/05/2009, o período sendo de 10
	 * dias, tendo começado o regime especial no dia 01/05/2009 o valor
	 * retornado será de 11/05/2009.
	 * 
	 * @param pessoa
	 *            Pessoa que possui regime especial de pagamento da TMF
	 * @return Data final do período de apuração mais próximo.
	 */
	public static Date getDataInicialApuracao(Pessoa pessoa) {
		Calendar cal = Calendar.getInstance();

		cal.setTime(getDataFinalApuracao(pessoa));
		cal.add(Calendar.DAY_OF_MONTH, -1 * pessoa.getPeriodoRegimeEspecial());
		return cal.getTime();

	}

	/**
	 * Retorna a data inicial do período de pagamento atual. Sendo assim se a
	 * data atual é 20/05/2009, o período de apuração sendo de 5 dias e de
	 * pagamento 5, tendo começado o regime especial no dia 01/05/2009 o valor
	 * retornado será de 16/05/2009.
	 * 
	 * @param pessoa
	 *            Pessoa que possui regime especial de pagamento da TMF
	 * @return Data final do período de apuração mais próximo.
	 */
	public static Date getDataInicialPagamento(Pessoa pessoa) {
		Calendar cal = Calendar.getInstance();

		cal.setTime(getDataFinalApuracao(pessoa));
		cal.add(Calendar.DAY_OF_MONTH, 1);
		return cal.getTime();
	}

	/**
	 * Retorna a data final do período de pagamento atual. Sendo assim se a data
	 * atual é 20/05/2009, o período de apuração sendo de 5 dias e de pagamento
	 * 5, tendo começado o regime especial no dia 01/05/2009 o valor retornado
	 * será de 20/05/2009.
	 * 
	 * @param pessoa
	 *            Pessoa que possui regime especial de pagamento da TMF
	 * @return Data final do período de apuração mais próximo.
	 */
	public static Date getDataFinalPagamento(Pessoa pessoa) {
		Calendar cal = Calendar.getInstance();

		cal.setTime(getDataFinalApuracao(pessoa));
		cal.add(Calendar.DAY_OF_MONTH, pessoa
				.getPeriodoPagamentoRegimeEspecial());
		return cal.getTime();
	}

}

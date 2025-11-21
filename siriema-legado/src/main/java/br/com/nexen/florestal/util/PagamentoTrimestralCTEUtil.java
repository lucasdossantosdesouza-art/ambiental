package br.com.nexen.florestal.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;

import javax.persistence.EntityManager;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.florestal.model.CteAtividadePotencialmentePoluidora;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.florestal.model.Porte;
import br.com.nexen.florestal.model.TaxaAtividadePoluidora;
import br.com.nexen.xfweb.util.DateUtil;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.XContext;

/**
 * Esta classe representa um utilitário de consulta.
 * 
 * @author Arilson Brito
 * @version 1.0
 */
public class PagamentoTrimestralCTEUtil {

	/**
	 * Método responsável por verificar se o CTE deve pagar tributo, de acordo
	 * com o porte e as atividades potencialmente poluidoras da pessoa no
	 * trimestre corrente
	 * 
	 * @param Cte
	 *            cte
	 * @return boolean
	 */

	public static final boolean pagaTributoTFAE(Cte cte,
			EntityManager broker) throws Exception {
		boolean resposta = false;
		try {
			SimpleDateFormat ftYear = new SimpleDateFormat("yyyy");

			/** Ano corrente */
			Integer ano = new Integer(ftYear.format(new Date()));
			Double valorMaximo = new Double(0.0);
			Iterator<CteAtividadePotencialmentePoluidora> iCteAtividadesPP = cte
					.getAtividadesPotencialmentePoluidorasVigentes(DateUtil
							.formatDate(DateUtil.getCurrentDateTime(),
									"dd/MM/yyyy HH:mm", "yyyy-MM-dd"), broker);
			Pessoa pessoa = cte.getPessoa();
			PessoaJuridica pessoaJuridica = null;
			Porte porte = null;
			if (pessoa.getTipo().intValue() == Pessoa.JURIDICA) {
				pessoaJuridica = PessoaJuridica.findByPrimaryKey(pessoa
						.getPkPessoa(), broker);
				porte = pessoaJuridica.getPorte(ano, broker);
				while (iCteAtividadesPP.hasNext()) {
					CteAtividadePotencialmentePoluidora cteAtividadePotencialmentePoluidora = (CteAtividadePotencialmentePoluidora) iCteAtividadesPP
							.next();
					XContext.logger
							.debug("CteAtividadePotencialmentePoluidora = "
									+ cteAtividadePotencialmentePoluidora
											.toString());
					TaxaAtividadePoluidora taxaAtividadePoluidora = TaxaAtividadePoluidora
							.findByPotencialPorte(
									cteAtividadePotencialmentePoluidora
											.getAtividadePotencialmentePoluidora()
											.getPotencialPoluidor().getPkPotencialPoluidor(), porte
											.getPkPorte(), broker);
					
					if (NumberUtil.convertToDouble(taxaAtividadePoluidora
							.getValorIMASUL().toString()) > valorMaximo) {
						valorMaximo = NumberUtil
								.convertToDouble(taxaAtividadePoluidora
										.getValorIMASUL().toString());
					}
				}
			}
			XContext.logger.debug("EXECUTOU O METODO PAGATRIBUTOTFAE");
			XContext.logger.debug("VALOR DA TFAE = [" + valorMaximo + "]");
			if (valorMaximo > 0) {
				resposta = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
			XContext.logger
					.error("ERRO AO TENTAR RECUPERAR O VALOR DO ÓRGÃO AMBIENTAL ["
							+ e.getMessage() + "]");
		}
		return resposta;
	}
}

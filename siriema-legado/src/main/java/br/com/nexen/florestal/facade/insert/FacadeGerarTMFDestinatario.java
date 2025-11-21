package br.com.nexen.florestal.facade.insert;

import java.math.BigDecimal;
import java.math.MathContext;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.StringTokenizer;

import javax.persistence.NoResultException;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.DescontoSolicitadoTMF;
import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.florestal.model.TipoDescontoTMF;
import br.com.nexen.florestal.util.CalendarioUtil;
import br.com.nexen.florestal.util.ColecaoUtil;
import br.com.nexen.florestal.util.DataUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.QueryUtil;

/**
 * TMF emitida pelo Destinatário
 * 
 * @author Isis do Val
 * 
 */
public class FacadeGerarTMFDestinatario extends EmptyFacade {
	

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext)
			throws FacadeWarnException, FacadeErrorException,
			FacadeInfoException, FacadeException {

		Pessoa remetente = null;
		Caf cafRemetente = new Caf();

		List<?> produtos = (List<?>) facadeContext.getRequest().getSession(true)
				.getAttribute("produtos");
		

		/**
		 * Verifica se a pessoa informou os produtos da nota
		 */
		if (produtos == null || produtos.size() == 0) {
			throw new FacadeInfoException(
					"É necessário informar o(s) produto(s) da nota fiscal.");
		}

		/**
		 * Verifica se o remetente (pessoa fisica) é valido
		 */
		if ((facadeContext.getFields().containsKey("cpf") && !facadeContext
				.getFields().get("cpf").equals(""))
				|| (facadeContext.getFields().containsKey("passaporte") && !facadeContext
						.getFields().get("passaporte").equals(""))) {

			StringBuilder jpql = new StringBuilder();
			jpql.append("select obj from PessoaFisica obj ");
			jpql.append("where ");
			if (facadeContext.getFields().containsKey("cpf")
					&& !facadeContext.getFields().get("cpf").equals("")) {
				jpql.append("obj.cpf = '");
				jpql.append(facadeContext.getFields().get("cpf").toString());
				jpql.append("'");
			} else {
				jpql.append("obj.passaporte = '");
				jpql.append(facadeContext.getFields().get("passaporte")
						.toString());
				jpql.append("'");
			}

			try {
				remetente = (Pessoa) facadeContext.getEntityManager()
						.createQuery(jpql.toString()).getSingleResult();
			} catch (NoResultException e) {
				throw new FacadeInfoException(
						"Não foi encontrada nenhuma Pessoa Física em nossa base de dados para o CPF/Passaporte informado!");
			}

			if (remetente != null) {
				cafRemetente = remetente.getCaf();

				/**
				 * Verifica se o remetente possui CAF
				 */
				if (cafRemetente == null) {
					throw new FacadeInfoException(
							"O Remetente da Nota Fiscal não possui um CAF.");
					/**
					 * Verifica se o remetente possui CAF ativo
					 */
				} else if (cafRemetente.getStatus() != Caf.ATIVO) {
					throw new FacadeInfoException(
							"O Remetente da Nota Fiscal não possui um CAF válido.");

				}
			} else {
				throw new FacadeInfoException(
						"Não foi encontrada nenhuma Pessoa Física em nossa base de dados para o CPF/Passaporte informado!");
			}
		}

		/**
		 * Verifica se o remetente (pessoa juridica) é valido
		 */
		if ((facadeContext.getFields().containsKey("cnpj") && !facadeContext
				.getFields().get("cnpj").equals(""))
				|| (facadeContext.getFields().containsKey(
						"identificacaoEstrangeira") && !facadeContext
						.getFields().get("identificacaoEstrangeira").equals(""))) {

			StringBuilder jpqlPJ = new StringBuilder();
			jpqlPJ.append("select obj from PessoaJuridica obj ");
			jpqlPJ.append("where ");

			if (facadeContext.getFields().containsKey("cnpj")
					&& !facadeContext.getFields().get("cnpj").equals("")) {
				jpqlPJ.append("obj.cnpj = '");
				jpqlPJ.append(facadeContext.getFields().get("cnpj").toString());
				jpqlPJ.append("'");
			} else {
				jpqlPJ.append("obj.identificacaoEstrangeira = '");
				jpqlPJ.append(facadeContext.getFields().get(
						"identificacaoEstrangeira").toString());
				jpqlPJ.append("'");
			}

			try {
				remetente = (Pessoa) facadeContext.getEntityManager()
						.createQuery(jpqlPJ.toString()).getSingleResult();
			} catch (NoResultException e) {
				throw new FacadeInfoException(
						"Não foi encontrada nenhuma Pessoa Jurídica em nossa base de dados para o CNPJ/Identificacao Estrangeira informada!");
			}

			if (remetente != null) {
				cafRemetente = remetente.getCaf();

				/**
				 * Verifica se o remetente possui CAF
				 */
				if (cafRemetente == null) {
					throw new FacadeInfoException(
							"O Remetente da Nota Fiscal não possui um CAF.");

					/**
					 * Verifica se o remetente possui CAF ativo
					 */
				} else if (cafRemetente.getStatus() != Caf.ATIVO) {
					throw new FacadeInfoException(
							"O Remetente da Nota Fiscal não possui um CAF válido.");
				}
			} else {
				throw new FacadeInfoException(
						"Não foi encontrada nenhuma Pessoa Jurídica em nossa base de dados para o CNPJ/Identificacao Estrangeira informada!");
			}
		}

		/**
		 * Formatando o número das notas, completando com zeros a esquerda
		 */
		String notaFiscal = facadeContext.getFields().get("numeroNotaFiscal")
				.toString();

		if (notaFiscal.length() < 20) {
			int dif = 20 - notaFiscal.length();
			for (int i = 0; i < dif; i++) {
				notaFiscal = "0" + notaFiscal;
			}
		}

		/**
		 * Validando a nota fiscal, para que não existam notas formadas apenas
		 * por zeros
		 */
		StringTokenizer sTNota = new StringTokenizer(notaFiscal, "0");

		if (!sTNota.hasMoreTokens()) {
			throw new FacadeWarnException(
					" O número da nota fiscal não é válido.");
		}

		/** VALIDA A DATA DE EMISSÃO DA NOTA FISCAL**/
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		try {
			Date dataNotaFiscal = dateFormat.parse(facadeContext.getFields()
					.get("dataNotaFiscal").toString());
			if (dataNotaFiscal.after(new Date())) {
				throw new FacadeWarnException(
						"A Data de Emissão da Nota Fiscal informada não é válida.");
			}
		} catch (ParseException e) {
			e.printStackTrace();
			throw new FacadeInfoException("Informe a Data de Emissão da Nota Fiscal.");
		}

		

		/**
		 * Verifica se o número da nota já foi informado para aquele Remetente
		 * REMOVIDO POR CONTA DA NF-E
		 * TODO ADICIONAR A SERIE DA NOTA
		 */
//		StringBuilder jpqlTMF = new StringBuilder();
//		jpqlTMF.append("select obj from TMF obj ");
//		jpqlTMF.append("where obj.remetente.pkCaf = :fkRemetente ");
//		jpqlTMF
//				.append("and obj.numeroNotaFiscal like concat(concat('%',:numeroNotaFiscal),'%') ");
//		jpqlTMF.append("and obj.statusImpressao <> :statusImpressao ");
		Map<String, Object> parametros = new HashMap<String, Object>();
//		parametros.put("fkRemetente", cafRemetente.getPkCaf());
//		parametros.put("numeroNotaFiscal", notaFiscal);
//		parametros.put("statusImpressao", TMF.StatusImpressao.CANCELADA);
//
//		TMF tmf = (TMF) QueryUtil.getSingleResult(jpqlTMF.toString(),
//				parametros);
//
//		if (tmf != null) {
//			throw new FacadeInfoException(
//					"Já existe uma TMF com número da Nota Fiscal <b>"
//							+ facadeContext.getFields().get("numeroNotaFiscal")
//									.toString() + "</b> e " + "Remetente <b>"
//							+ cafRemetente.getPessoa().getNumeroIdentificacao()
//							+ "</b>.");
//		}

		TMF tmf = new TMF();

		tmf.setNumeroNotaFiscal(notaFiscal);
		if (facadeContext.getFields().containsKey("dataNotaFiscal")
				&& !facadeContext.getFields().get("dataNotaFiscal").equals("")) {
			tmf.setDataNotaFiscal(DataUtil.getData(facadeContext.getFields()
					.get("dataNotaFiscal").toString()));
		}
		if (facadeContext.getFields().containsKey("fkDestinatario")
				&& !facadeContext.getFields().get("fkDestinatario").equals("")) {
			tmf.setDestinatario(QueryUtil
					.find(Caf.class, new Integer(facadeContext.getFields().get(
							"fkDestinatario").toString())));
		}

		if ((facadeContext.getFields().containsKey("cpf") && !facadeContext
				.getFields().get("cpf").equals(""))
				|| (facadeContext.getFields().containsKey("passaporte") && !facadeContext
						.getFields().get("passaporte").equals(""))) {
			parametros = new HashMap<String, Object>();
			StringBuilder qryPF = new StringBuilder();
			qryPF.append("select obj from PessoaFisica obj ");
			qryPF.append("where ");

			if (facadeContext.getFields().containsKey("cpf")
					&& !facadeContext.getFields().get("cpf").equals("")) {
				qryPF.append("obj.cpf = :cpf");
				parametros.put("cpf", facadeContext.getFields().get("cpf")
						.toString());
			} else {
				qryPF.append("obj.passaporte = :passaporte");
				parametros.put("passaporte", facadeContext.getFields().get(
						"passaporte").toString());
			}

			PessoaFisica pessoaFisica = QueryUtil.getSingleResult(qryPF
					.toString(), parametros);
			if (pessoaFisica != null) {
				cafRemetente = pessoaFisica.getCaf();
				if (cafRemetente != null
						&& cafRemetente.getStatus() == Caf.ATIVO) {
					tmf.setRemetente(cafRemetente);
				}
			}
		}
		if ((facadeContext.getFields().containsKey("cnpj") && !facadeContext
				.getFields().get("cnpj").equals(""))
				|| (facadeContext.getFields().containsKey(
						"identificacaoEstrangeira") && !facadeContext
						.getFields().get("identificacaoEstrangeira").equals(""))) {

			parametros = new HashMap<String, Object>();
			StringBuilder qryPJ = new StringBuilder();
			qryPJ.append("select obj from PessoaJuridica obj ");
			qryPJ.append("where ");

			if (facadeContext.getFields().containsKey("cnpj")
					&& !facadeContext.getFields().get("cnpj").equals("")) {
				qryPJ.append("obj.cnpj = :cnpj");
				parametros.put("cnpj", facadeContext.getFields().get("cnpj")
						.toString());

			} else {
				qryPJ
						.append("obj.identificacaoEstrangeira = :identificacaoEstrangeira");
				parametros
						.put("identificacaoEstrangeira", facadeContext
								.getFields().get("identificacaoEstrangeira")
								.toString());

			}

			// PessoaJuridica pessoaJuridica = (PessoaJuridica) facadeContext
			// .getEntityManager().createQuery(qryPJ.toString())
			// .getSingleResult();
			PessoaJuridica pessoaJuridica = QueryUtil.getSingleResult(qryPJ
					.toString(), parametros);

			if (pessoaJuridica != null) {
				cafRemetente = pessoaJuridica.getCaf();
				if (cafRemetente != null
						&& cafRemetente.getStatus() == Caf.ATIVO) {
					tmf.setRemetente(cafRemetente);
				}
			}
		}

		Double valor = 0.0;
		if (produtos != null && !produtos.isEmpty()) {
			for (ListIterator<?> iter = produtos.listIterator(); iter.hasNext();) {
				ProdutoTMF produtoTMF = (ProdutoTMF)iter.next();
				valor += produtoTMF.getValorTMF();
			}
		}

		tmf.setEmissor(tmf.getDestinatario());
		tmf.setDataEmissao(new Date());
		tmf.setValorTotalProdutos(valor);
		tmf.setStatusImpressao(TMF.StatusImpressao.PENDENTE);
		tmf.setStatusPagamento(TMF.StatusPagamento.NAO_PAGO);
		tmf.setStatusBloqueio(TMF.StatusBloqueio.Desbloqueada);
		facadeContext.getRequest().getSession(true).setAttribute("tmf", tmf);

		List<DescontoTMF> descontosTMF = new ArrayList<DescontoTMF>();
		Double valorTotalTMF = new Double(tmf.getValorTotalProdutos());
		Integer fkCafDestinatario = tmf.getDestinatario().getPkCaf();
		Integer anoReferencia = CalendarioUtil.getAnoAtual();

		Double valorDescontoTMF = 0d;
		Double saldoDescontoSolicitadoTMF = 0d;
		Double saldoDescontoTMF = 0d;
		Double descontoTotalTMF = 0d;

		// Data limite baseada no DECRETO N° 12.697, DE 6 DE JANEIRO DE
		// 2009. (30 de abril do ano atual)
		Calendar dataAtual = Calendar.getInstance();
		dataAtual.setTime(new Date());
		Calendar dataLimite = Calendar.getInstance();
		dataLimite.set(anoReferencia, 03, 30);

		// Caso a data atual seja menor ou igual a data limite o ano de
		// referencia deve ser o anterior ao ano vigente
		if (dataAtual.before(dataLimite) || dataAtual.equals(dataLimite)) {
			anoReferencia--;
		}

		/**
		 * CALCULO DO DESCONTO PARA A TMF
		 */
		/**
		 * Resgatando todos os descontos solicitados para a CAF do
		 * destinatario(Pessoa logada no sistema)
		 */
		StringBuilder qry = new StringBuilder();
		qry.append("select obj from DescontoSolicitadoTMF obj ");
		qry.append("where obj.caf.pkCaf = :fkCaf ");
		qry.append("and obj.status = :status ");
		qry.append("and obj.anoReferencia = :anoReferencia ");
		@SuppressWarnings("unchecked")
		List<DescontoSolicitadoTMF> ret = facadeContext.getEntityManager().createQuery(qry.toString())
				.setParameter("fkCaf", fkCafDestinatario).setParameter(
						"status", DescontoSolicitadoTMF.APROVADO).setParameter(
						"anoReferencia", anoReferencia).getResultList();

		Iterator<?> iDescontoSolicitado = ColecaoUtil.getIterator(ret);

		while (iDescontoSolicitado.hasNext()) {
			DescontoSolicitadoTMF descontoSolicitadoTMF = (DescontoSolicitadoTMF) iDescontoSolicitado
					.next();
			DescontoTMF descontoTMF = new DescontoTMF();
			if (descontoSolicitadoTMF != null) {
				/**
				 * Resgatando os descontos de TMF ja concedidos anteriormente
				 * para calcular o quanto do desconto solicitado ja foi
				 * utilizado
				 */
				saldoDescontoTMF = DescontoTMF
						.findTotalDescontoTMFByFkDescontoSolicitadoTMF(
								descontoSolicitadoTMF
										.getPkDescontoSolicitadoTMF(), tmf
										.getPkTMF());
				if (saldoDescontoTMF == null) {
					saldoDescontoTMF = 0.0d;
				}

				/**
				 * Somando todos o total dos descontos ja concedidos nas tmf's
				 * para este CAF
				 */
				saldoDescontoTMF = DescontoTMF
						.findTotalDescontoTMFByFkDescontoSolicitadoTMF(
								descontoSolicitadoTMF
										.getPkDescontoSolicitadoTMF(), tmf
										.getPkTMF());
				if (saldoDescontoTMF == null) {
					saldoDescontoTMF = 0.0d;
				}

				/**
				 * Saldo atual do desconto solicitado
				 */
				saldoDescontoSolicitadoTMF = descontoSolicitadoTMF.getValor()
						- saldoDescontoTMF;
				BigDecimal saldoDescontoSolicitadoTMFAux = new BigDecimal(
						saldoDescontoSolicitadoTMF, MathContext.DECIMAL32)
						.setScale(2, BigDecimal.ROUND_DOWN);
				saldoDescontoSolicitadoTMF = saldoDescontoSolicitadoTMFAux
						.doubleValue();
				TipoDescontoTMF tipoDescontoTMF = descontoSolicitadoTMF
						.getTipoDescontoTMF();
				/**
				 * Valor do desconto de acordo com o percentual do Tipo de
				 * desconto em questao
				 */
				valorDescontoTMF += Math.rint((valorTotalTMF
						* (tipoDescontoTMF.getPercentual()) / 100) * 100.0) / 100.0;

				/**
				 * Verifica se ainda existe saldoSolicitado disponivel para
				 * fornecer o desconto. Se houver, soma ao desconto total o
				 * valorDodesconto calculado para a TMF. Se nao houver, soma ao
				 * desconto total o valor disponivel no saldoSolicitado
				 */
				if (saldoDescontoSolicitadoTMF > valorDescontoTMF) {
					descontoTotalTMF += valorDescontoTMF;
					/**
					 * Guardando o objeto de referencia para cada desconto
					 * concedito para a TMF
					 */
					descontoTMF.setDescontoSolicitadoTMF(descontoSolicitadoTMF);
					// descontoTMF.setTMF(tmf);
					descontoTMF
							.setValor(Math.rint(valorDescontoTMF * 100.0) / 100.0);
					descontosTMF.add(descontoTMF);
				} else {
					descontoTotalTMF += saldoDescontoSolicitadoTMF;
					/**
					 * Guardando o objeto de referencia para cada desconto
					 * concedito para a TMF caso o saldoDescontoSolicitadoTMF >
					 * 0
					 */
					if (saldoDescontoSolicitadoTMF > 0) {
						descontoTMF
								.setDescontoSolicitadoTMF(descontoSolicitadoTMF);
						// descontoTMF.setTMF(tmf);
						descontoTMF
								.setValor(Math
										.rint(saldoDescontoSolicitadoTMF * 100.0) / 100.0);
						descontosTMF.add(descontoTMF);
					}
				}
				saldoDescontoTMF = 0.0;
				valorDescontoTMF = 0.0;
			}
		}
		/**
		 * Colocando na session
		 */
		facadeContext.getRequest().getSession(true).setAttribute(
				"descontosTMF", descontosTMF);

		/**
		 * Colocando na session
		 */
		Integer tipoPagamentoTMF = (facadeContext.getFields().get(
				"tipoPagamentoTMF") != null) ? Integer.valueOf(facadeContext
				.getFields().get("tipoPagamentoTMF").toString()) : TMF.A_VISTA;

		tmf.setTipoTMF(TMF.ORIGINAL);
		// tmf.setTipoTMF(Integer.valueOf(tipoPagamentoTMF));
		tmf.setValorTotalProdutos(Math.rint(valorTotalTMF * 100.0) / 100.0);
		descontoTotalTMF = Math.rint(descontoTotalTMF * 100.0) / 100.0;
		tmf.setValorTotalDesconto(descontoTotalTMF);
		tmf.setValorDevido(Math
				.rint((valorTotalTMF - descontoTotalTMF) * 100.0) / 100.0);
		tmf.setTipoPagamento(tipoPagamentoTMF);
		facadeContext.getRequest().getSession(true).setAttribute("tmf", tmf);
		facadeContext.getRequest().setXDestiny("externo/TMF/Confirma.jsp");
	}

}

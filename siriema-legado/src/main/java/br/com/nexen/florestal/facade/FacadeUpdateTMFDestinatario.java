package br.com.nexen.florestal.facade;

import java.math.BigDecimal;
import java.math.MathContext;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.StringTokenizer;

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
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * Editar TMF emitida pelo Destinatário
 * 
 * @author Letícia Calmon
 * 
 */
public class FacadeUpdateTMFDestinatario extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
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
		if ((facadeContext.getFields().containsKey("cpf") && !facadeContext.getFields().get("cpf").equals(""))
				|| (facadeContext.getFields().containsKey("passaporte") && !facadeContext.getFields().get(
						"passaporte").equals(""))) {

			if (facadeContext.getFields().containsKey("cpf") && !facadeContext.getFields().get("cpf").equals("")) {
				remetente = PessoaFisica.findByIdentificacao(facadeContext.getFields().get("cpf").toString());
			} else {
				remetente = PessoaFisica.findByIdentificacao(facadeContext.getFields().get("passaporte").toString());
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
		if ((facadeContext.getFields().containsKey("cnpj") && !facadeContext.getFields().get("cnpj").equals(""))
				|| (facadeContext.getFields().containsKey("identificacaoEstrangeira") && !facadeContext.getFields()
						.get("identificacaoEstrangeira").equals(""))) {

			if (facadeContext.getFields().containsKey("cnpj") && !facadeContext.getFields().get("cnpj").equals("")) {
				remetente = PessoaJuridica.findByIdentificacao(facadeContext.getFields().get("cnpj").toString());
			} else {
				remetente = PessoaJuridica.findByIdentificacao(facadeContext.getFields().get("identificacaoEstrangeira").toString());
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
		String notaFiscal = facadeContext.getFields().get("numeroNotaFiscal").toString();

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

		/**
		 * Verifica se o número da nota já foi informado para aquele Remetente
		 */
		Iterator<TMF> tmf = TMF.findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressaoAndPkTMF(
				cafRemetente.getPkCaf(), notaFiscal, TMF.StatusImpressao.CANCELADA, facadeContext.getRequest().getXOId());
		if (tmf != null && tmf.hasNext()) {
			throw new FacadeInfoException(
					"Já existe uma TMF com número da Nota Fiscal <b>"
							+ notaFiscal + "</b> e " + "Remetente <b>"
							+ cafRemetente.getPessoa().getNumeroIdentificacao()
							+ "</b>.");
		}

	}

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		TMF tmf = TMF.findByPrimaryKey(facadeContext.getRequest().getXOId());

		if (facadeContext.getFields().containsKey("numeroNotaFiscal")
				&& !facadeContext.getFields().get("numeroNotaFiscal").equals("")) {
			/**
			 * Formatando o número das notas, completando com zeros a esquerda
			 */
			String notaFiscal = facadeContext.getFields().get("numeroNotaFiscal").toString();

			if (notaFiscal.length() < 20) {
				int dif = 20 - notaFiscal.length();
				for (int i = 0; i < dif; i++) {
					notaFiscal = "0" + notaFiscal;
				}
			}
			tmf.setNumeroNotaFiscal(notaFiscal);
		}

		if (facadeContext.getFields().containsKey("dataNotaFiscal")
				&& !facadeContext.getFields().get("dataNotaFiscal").equals("")) {
			try {
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date date = dateFormat.parse(facadeContext.getFields().get("dataNotaFiscal").toString());
			if (date.after(new Date())) {
				throw new FacadeWarnException(
						"A Data de Emissão da Nota Fiscal informada não é válida.");
			}
			tmf.setDataNotaFiscal(date);
			} catch (ParseException ex) {
				throw new FacadeErrorException(
						"Erro de formatação na data da nota fiscal!"
								+ "\nProcure o administrador do sistema.");
			}
		}
		
		if (facadeContext.getFields().containsKey("fkDestinatario")
				&& !facadeContext.getFields().get("fkDestinatario").equals("")) {
			tmf.setDestinatario(Caf.findByPrimaryKey(Integer.valueOf(facadeContext.getFields().get("fkDestinatario").toString())));
			
		}
		if ((facadeContext.getFields().containsKey("cpf") && !facadeContext.getFields().get("cpf").equals(""))
				|| (facadeContext.getFields().containsKey("passaporte") && !facadeContext.getFields().get(
						"passaporte").equals(""))) {
			PessoaFisica pessoaFisica;
			
			if (facadeContext.getFields().containsKey("cpf") && !facadeContext.getFields().get("cpf").equals("")) {
				pessoaFisica = PessoaFisica.findByIdentificacao(facadeContext.getFields().get("cpf").toString());
			} else {
				pessoaFisica = PessoaFisica.findByIdentificacao(facadeContext.getFields().get("passaporte").toString());
			}
			
			if (pessoaFisica != null) {
				Caf cafRemetente = pessoaFisica.getCaf();
				if (cafRemetente != null
						&& cafRemetente.getStatus() == Caf.ATIVO) {
					tmf.setRemetente(Caf.findByPrimaryKey(cafRemetente.getPkCaf()));
				}
			}
		}
		
		if ((facadeContext.getFields().containsKey("cnpj") && !facadeContext.getFields().get("cnpj").equals(""))
				|| (facadeContext.getFields().containsKey("identificacaoEstrangeira") && !facadeContext.getFields()
						.get("identificacaoEstrangeira").equals(""))) {
			PessoaJuridica pessoaJuridica;
			
			if (facadeContext.getFields().containsKey("cnpj") && !facadeContext.getFields().get("cnpj").equals("")) {
				pessoaJuridica = PessoaJuridica.findByIdentificacao(facadeContext.getFields().get("cnpj").toString());
			} else {
				pessoaJuridica = PessoaJuridica.findByIdentificacao(facadeContext.getFields().get("identificacaoEstrangeira").toString());
			}

			if (pessoaJuridica != null) {
				Caf cafRemetente = pessoaJuridica.getCaf();
				if (cafRemetente != null
						&& cafRemetente.getStatus() == Caf.ATIVO) {
					tmf.setRemetente(Caf.findByPrimaryKey(cafRemetente.getPkCaf()));
				}
			}
		}

		List<?> produtos = (List<?>) facadeContext.getRequest().getSession(true)
				.getAttribute("produtos");
		Double valor = 0.0;
		if (produtos != null && !produtos.isEmpty()) {
			for (ListIterator<?> iter = produtos.listIterator(); iter.hasNext();) {
				ProdutoTMF produtoTMF = (ProdutoTMF) iter.next();
				valor += produtoTMF.getValorTMF();
			}
		}

		tmf.setValorTotalProdutos(valor);
		facadeContext.getRequest().getSession(true).setAttribute("tmf", tmf);
	}

	// public void afterExecute(XFacadeContext facadeContext
	// )
	// throws FacadeInfoException, FacadeErrorException, FacadeException {
	//
	// TMF tmf = (TMF) facadeContext.getRequest().getSession(true).getAttribute("tmf");
	// List descontosTMF = new ArrayList();
	// facadeContext.getRequest().getSession().removeAttribute("tmf");
	// Double valorTotalTMF = new Double(tmf.getValorTotalProdutos());
	// Integer fkCafDestinatario = tmf.getFkDestinatario();
	//
	// /**
	// * CALCULO DO DESCONTO PARA A TMF
	// */
	// /**
	// * Resgatando todos os descontos solicitados para o CAF do destinatario
	// */
	// Criteria criteria = new Criteria();
	// criteria.addEqualTo("fkCaf", fkCafDestinatario);
	// criteria.addEqualTo("status", DescontoSolicitadoTMF.APROVADO);
	// DescontoSolicitadoTMF descontoSolicitadoTMF = (DescontoSolicitadoTMF)
	// QueryBuilder
	// .findObject(DescontoSolicitadoTMF.class, criteria);
	// Double valorDescontoTMF = 0d;
	//
	// if (descontoSolicitadoTMF != null) {
	// TipoDescontoTMF tipoDescontoTMF = descontoSolicitadoTMF
	// .getTipoDescontoTMF();
	//
	// /**
	// * Valor do desconto de acordo com o percentual do Tipo de desconto
	// * em questao
	// */
	// valorDescontoTMF = (valorTotalTMF
	// * NumberUtil.convertToDouble(tipoDescontoTMF
	// .getPercentual()) / 100);
	//
	// /**
	// * Guardando o objeto de referencia para o desconto concedito para a
	// * TMF
	// */
	// DescontoTMF descontoTMF = new DescontoTMF();
	// descontoTMF.setFkDescontoSolicitadoTMF(descontoSolicitadoTMF
	// .getPkDescontoSolicitadoTMF());
	// descontoTMF.setTMF(tmf);
	// descontoTMF.setValor(NumberUtil.convertToString(valorDescontoTMF));
	// descontosTMF.add(descontoTMF);
	// facadeContext.getRequest().getSession(true).setAttribute("descontosTMF", descontosTMF);
	// }
	//
	// /**
	// * Salvando o desconto e o valor devido na TMF apos calculos
	// */
	// tmf.setValorTotalProdutos(NumberUtil.convertToString(valorTotalTMF));
	// tmf.setValorTotalDesconto(NumberUtil.convertToString(valorDescontoTMF));
	// tmf.setValorDevido(NumberUtil.convertToString(valorTotalTMF
	// - valorDescontoTMF));
	// facadeContext.getRequest().getSession(true).setAttribute("tmf", tmf);
	// facadeContext.getRequest().setXDestiny("externo/TMF/Confirma.jsp");
	// }

	public void afterExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		TMF tmf = (TMF) facadeContext.getRequest().getSession(true).getAttribute("tmf");
		List<DescontoTMF> descontosTMF = new ArrayList<DescontoTMF>();
		facadeContext.getRequest().getSession().removeAttribute("tmf");
		Double valorTotalTMF = new Double(tmf.getValorTotalProdutos());
		Integer fkCafDestinatario = tmf.getDestinatario().getPkCaf();
		Integer anoAtual = CalendarioUtil.getAnoAtual();
		Caf cafDestinatario= Caf.findByPrimaryKey(fkCafDestinatario);
		Double valorDescontoTMF = 0d;
		Double saldoDescontoSolicitadoTMF = 0d;
		Double saldoDescontoTMF = 0d;
		Double descontoTotalTMF = 0d;

		/**
		 * CALCULO DO DESCONTO PARA A TMF
		 */
		/**
		 * Resgatando todos os descontos solicitados para a CAF do
		 * destinatario(Pessoa logada no sistema)
		 */
		
		Iterator<DescontoSolicitadoTMF> iDescontoSolicitado = DescontoSolicitadoTMF.findDescontoSolicitadoTMFByFkCafAndStatusAndAnoReferencia(
				cafDestinatario, DescontoSolicitadoTMF.APROVADO, anoAtual);
		
		while (iDescontoSolicitado.hasNext()) {
			DescontoSolicitadoTMF descontoSolicitadoTMF = (DescontoSolicitadoTMF) iDescontoSolicitado
					.next();
			DescontoTMF descontoTMF = new DescontoTMF();
			if (descontoSolicitadoTMF != null
					&& descontoSolicitadoTMF.getAnoReferencia().intValue() != 2008) {
				/**
				 * Resgatando os descontos de TMF ja concedidos anteriormente
				 * para calcular o quanto do desconto solicitado ja foi
				 * utilizado
				 */
				saldoDescontoTMF = DescontoTMF
						.findTotalDescontoTMFByFkDescontoSolicitadoTMF(
								descontoSolicitadoTMF
										.getPkDescontoSolicitadoTMF(), tmf.getPkTMF());
				if (saldoDescontoTMF == null) {
					saldoDescontoTMF = 0.0d;
				}
				
				/**
				 * Saldo atual do desconto solicitado
				 */
				saldoDescontoSolicitadoTMF = descontoSolicitadoTMF.getValor() - saldoDescontoTMF;
				BigDecimal saldoDescontoSolicitadoTMFAux = new BigDecimal(saldoDescontoSolicitadoTMF,MathContext.DECIMAL32).setScale(2, BigDecimal.ROUND_DOWN);
				saldoDescontoSolicitadoTMF = saldoDescontoSolicitadoTMFAux.doubleValue();
				TipoDescontoTMF tipoDescontoTMF = descontoSolicitadoTMF.getTipoDescontoTMF();
				/**
				 * Valor do desconto de acordo com o percentual do Tipo de
				 * desconto em questao
				 */
				valorDescontoTMF += Math.rint((valorTotalTMF
						* (tipoDescontoTMF.getPercentual()) / 100)*100.0)/100.0;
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
					descontoTMF.setDescontoSolicitadoTMF(
							DescontoSolicitadoTMF.findByPrimaryKey(descontoSolicitadoTMF.getPkDescontoSolicitadoTMF()));
					descontoTMF.setTMF(tmf);
					descontoTMF.setValor(Math.rint(valorDescontoTMF*100.0)/100.0);
					descontosTMF.add(descontoTMF);
				} else {
					descontoTotalTMF += saldoDescontoSolicitadoTMF;
					/**
					 * Guardando o objeto de referencia para cada desconto
					 * concedito para a TMF caso o saldoDescontoSolicitadoTMF >
					 * 0
					 */
					if (saldoDescontoSolicitadoTMF > 0) {
						descontoTMF.setDescontoSolicitadoTMF(
								DescontoSolicitadoTMF.findByPrimaryKey(descontoSolicitadoTMF.getPkDescontoSolicitadoTMF()));
						descontoTMF.setTMF(tmf);
						descontoTMF.setValor(Math.rint(saldoDescontoSolicitadoTMF*100.0)/100.0);
						descontosTMF.add(descontoTMF);
					}
				}
				saldoDescontoTMF = 0.0;
				valorDescontoTMF = 0.0;
			} else if (descontoSolicitadoTMF != null) {
				descontoTotalTMF = Math.rint((valorTotalTMF
						* (descontoSolicitadoTMF.getTipoDescontoTMF().getPercentual()) / 100)*100.0)/100.0;
				descontoTMF.setDescontoSolicitadoTMF(
						DescontoSolicitadoTMF.findByPrimaryKey(descontoSolicitadoTMF.getPkDescontoSolicitadoTMF()));
				descontoTMF.setValor(descontoTotalTMF);
				descontosTMF.add(descontoTMF);
			}
		}
		/**
		 * Colocando na session
		 */
		facadeContext.getRequest().getSession(true).setAttribute("descontosTMF", descontosTMF);

		/**
		 * Colocando na session
		 */
		tmf.setValorTotalProdutos(Math.rint(valorTotalTMF*100.0)/100.0);
		tmf.setValorTotalDesconto(Math.rint(descontoTotalTMF*100.0)/100.0);
		tmf.setValorDevido(Math.rint((valorTotalTMF - descontoTotalTMF)*100.0)/100.0);
		facadeContext.getRequest().getSession(true).setAttribute("tmf", tmf);
		facadeContext.getRequest().setXDestiny("externo/TMF/Confirma.jsp");
	}

}

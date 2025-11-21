package br.com.nexen.florestal.facade.insert;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.ConfiguracaoTMF;
import br.com.nexen.florestal.model.DescontoSolicitadoTMF;
import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.florestal.model.ProdutoUnidade;
import br.com.nexen.florestal.model.TipoDescontoTMF;
import br.com.nexen.florestal.model.TipoOrigem;
import br.com.nexen.florestal.util.CalendarioUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;
import br.com.nexen.xfweb.util.XContext;

public class FacadeAdicionaProdutoTmf extends EmptyFacade {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@SuppressWarnings("unused")
	private static final Logger logger = Logger.getLogger(FacadeAdicionaProdutoTmf.class);

	@SuppressWarnings("unchecked")
	public void execute(XFacadeContext facadeContext) throws FacadeInfoException, FacadeErrorException, FacadeException {
		List<ProdutoTMF> produtos = new ArrayList<ProdutoTMF>();
		Double valor = null;
		Integer fkProduto = new Integer(facadeContext.getFields().get("fkProduto").toString());
		Integer fkTipoOrigem = new Integer(facadeContext.getFields().get("fkTipoOrigem").toString());
		Integer fkUnidade = new Integer(facadeContext.getFields().get("fkUnidade").toString());
		Double volume = NumberUtil.convertToDouble(facadeContext.getFields().get("volume").toString());
		Boolean validacaoTmfAssociada = false;
		Integer pkTMF = (Integer) facadeContext.getRequest().getSession(true).getAttribute("pkTMF");

		// resgatando os valores da sessao se existirem
		if (facadeContext.getRequest().getSession(true).getAttribute("produtos") != null) {
			produtos = (List<ProdutoTMF>) facadeContext.getRequest().getSession(true).getAttribute("produtos");
			// Limita a quantidade de produtos por TMF
			if (produtos.size() >= 3) {
				throw new FacadeInfoException("Cada TMF deve possuir no máximo 3 produtos, para adicionar"
											  + " outros produtos gere uma nova TMF!");
			}
			// Verificando se o produto ja esta associado a TMF
			for (ListIterator<ProdutoTMF> iter = produtos.listIterator(); iter.hasNext();) {
				ProdutoTMF produtoTMF = iter.next();

//				Integer pkProdutoAux = produtoTMF.getProdutoUnidade().getProduto().getPkProduto();				
				
				if (produtoTMF.getTipoOrigem().getPkTipoOrigem().equals(fkTipoOrigem) && produtoTMF.getProdutoUnidade().getProduto().getPkProduto().equals(fkProduto)) {
					throw new FacadeInfoException("Esse produto já esta associado a TMF!");
				}
//				if (produtoTMF.getTipoOrigem().getPkTipoOrigem() == fkTipoOrigem && produtoTMF.getProdutoUnidade().getProduto().getPkProduto() == fkProduto) {
//					throw new FacadeInfoException("Esse produto já esta associado a TMF!");
//				}
			}
		} else {
			facadeContext.getRequest().getSession(true).setAttribute("produtos", produtos);
		}
		
		if (validacaoTmfAssociada) {
			throw new FacadeErrorException("Esse produto já está associado a TMF!");
		}

		/** Faz a Verificação do Destinatario para ver se o mesmo tem cadastro e ou CAF */

		Pessoa destinatario;
		if ((facadeContext.getRequest().getSession(true).getAttribute("fkDestinatario")) !=null){
			Integer pkCafDestinatario = new Integer(facadeContext.getRequest().getSession(true).getAttribute("fkDestinatario").toString());
			Caf pessoaDestinatarioCaf = Caf.findByPrimaryKey(pkCafDestinatario);
			destinatario = pessoaDestinatarioCaf.getPessoa(); }
		else{
			destinatario = (Pessoa) facadeContext.getRequest().getSession(
			true).getAttribute("destinatario");
		}
		Validator.assertNotNull(destinatario, "Favor informar o destinatário da nota fiscal.");
		
		Caf cafDestinatario = null;
		if (destinatario != null) {
			cafDestinatario = destinatario.getCaf();
			if (cafDestinatario == null) {
				throw new FacadeInfoException("O Destinatário da Nota Fiscal não possui um CAF.");
			}
		}

	
		ProdutoTMF produtoTMF = new ProdutoTMF();
		// Buscando o objeto ProdutoUnidade de acordo com o produto e unidade de
		// medida selecionados na pagina
		ProdutoUnidade produtoUnidade = ProdutoUnidade.findByProdutoUnidade(fkProduto, fkUnidade);
		produtoTMF.setProdutoUnidade(produtoUnidade);
		produtoTMF.setVolume(NumberUtil.convertToDouble(facadeContext.getFields().get("volume").toString()));
		produtoTMF.setTipoOrigem(TipoOrigem.findByPrimaryKey(fkTipoOrigem));
		// Buscando o objeto ConfiguracaoTmf de acordocom o produto/Unidade e o
		// tipo de origem selecionados na pagina
		ConfiguracaoTMF configuracaoTMF = ConfiguracaoTMF.findByProdutoUnidadeTipoOrigem(produtoUnidade.getPkProdutoUnidade(), fkTipoOrigem);
		Double valorConfig = null;
		// Se a busca for retornada, em valorConfig guarda o valor da
		// configuracao da TMF para o calculo
		if (configuracaoTMF != null) {
			valorConfig = configuracaoTMF.getValor();
		}
		// Retornando o valor em UFERMS
		Double valorUferms = NumberUtil.convertToDouble(XContext.VariableModule.getVariableByName("VALOR.UFERMS"));
		// Atribuindo o valorTmf para o Objeto garantindo o calculo para as
		// possiveis situacoes
		if (valorConfig != null && valorUferms != null) {
			valor = volume * valorUferms * valorConfig;
			valor = Math.rint(valor*100.0)/100.0; //Faz o Arredondamento para 02 Casas Decimais
			produtoTMF.setValorTMF(valor);
		} else if (valorUferms != null) {
			valor = volume * valorUferms;
			valor = Math.rint(valor*100.0)/100.0; //Faz o Arredondamento para 02 Casas Decimais
			produtoTMF.setValorTMF(valor);
		}

		produtos.add(produtoTMF);

		Double valorTotalTMF = 0.0;

		if (produtos != null && !produtos.isEmpty()) {
			for (ListIterator<ProdutoTMF> iter = produtos.listIterator(); iter.hasNext();) {
				produtoTMF = iter.next();
				valorTotalTMF += produtoTMF.getValorTMF();
			}
		}

		
		List<DescontoTMF> descontosTMF = new ArrayList<DescontoTMF>();


    	Double valorDescontoTMF = 0d;
		Double saldoDescontoSolicitadoTMF = 0d;
		Double saldoDescontoTMF = 0d;
		Double descontoTotalTMF = 0d;
		Integer anoReferencia = CalendarioUtil.getAnoAtual();

		// Data limite baseada no DECRETO N° 12.697, DE 6 DE JANEIRO DE 2009.
		// (30 de abril do ano atual)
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
		Iterator<DescontoSolicitadoTMF> iDescontoSolicitado = DescontoSolicitadoTMF.
						findDescontoSolicitadoTMFByFkCafAndStatusAndAnoReferencia(cafDestinatario, DescontoSolicitadoTMF.APROVADO,anoReferencia);
		while (iDescontoSolicitado.hasNext()) {
			DescontoSolicitadoTMF descontoSolicitadoTMF = (DescontoSolicitadoTMF) iDescontoSolicitado.next();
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
										.getPkDescontoSolicitadoTMF(), pkTMF);
				if (saldoDescontoTMF == null) {
					saldoDescontoTMF = 0.0d;
				}
				/**
				 * Saldo atual do desconto solicitado
				 */
				saldoDescontoSolicitadoTMF =  new BigDecimal(descontoSolicitadoTMF.getValor(),MathContext.DECIMAL32).setScale(2, BigDecimal.ROUND_DOWN).doubleValue() - saldoDescontoTMF;
				BigDecimal saldoDescontoSolicitadoTMFAux = new BigDecimal(saldoDescontoSolicitadoTMF,MathContext.DECIMAL32).setScale(2, BigDecimal.ROUND_DOWN);
				saldoDescontoSolicitadoTMF = saldoDescontoSolicitadoTMFAux.doubleValue();
				TipoDescontoTMF tipoDescontoTMF = descontoSolicitadoTMF.getTipoDescontoTMF();
				/**
				 * Valor do desconto de acordo com o percentual do Tipo de
				 * desconto em questao
				 */
				valorDescontoTMF += Math.rint((valorTotalTMF * tipoDescontoTMF.getPercentual() / 100)*100.0)/100.0;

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
					 * concedido para a TMF
					 */
					descontoTMF.setDescontoSolicitadoTMF(DescontoSolicitadoTMF.findByPrimaryKey(descontoSolicitadoTMF.getPkDescontoSolicitadoTMF()));
					descontoTMF.setValor(Math.rint(valorDescontoTMF*100.0)/100.0);
					descontosTMF.add(descontoTMF);
				} else {
					descontoTotalTMF += saldoDescontoSolicitadoTMF;
					/**
					 * Guardando o objeto de referencia para cada desconto
					 * concedido para a TMF caso o saldoDescontoSolicitadoTMF >
					 * 0
					 */
					if (saldoDescontoSolicitadoTMF > 0) {
						descontoTMF.setDescontoSolicitadoTMF(DescontoSolicitadoTMF.findByPrimaryKey(descontoSolicitadoTMF.getPkDescontoSolicitadoTMF()));
						descontoTMF.setValor(Math.rint(saldoDescontoSolicitadoTMF*100.0)/100.0);
						descontosTMF.add(descontoTMF);
					}
				}
				saldoDescontoTMF = 0.0;
				valorDescontoTMF = 0.0;
				if (descontoTotalTMF < 0) {
					descontoTotalTMF = 0.0d;
				}

			}
		}
		/**
		 * Colocando na session
		 */
		facadeContext.getRequest().getSession(true).setAttribute("descontosTMF", descontosTMF);
	}
}

package br.com.nexen.florestal.facade;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.florestal.util.DataUtil;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * Editar uma TMF emitida pelo Remetente
 * 
 * @author Letícia Calmon
 * 
 */
public class FacadeUpdateTMFRemetente extends FacadeValidaTMF {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public void execute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeWarnException {

		Caf cafDestinatario = (Caf) facadeContext
				.getAttribute("cafDestinatario");
		List<ProdutoTMF> produtos = (List<ProdutoTMF>) facadeContext
				.getAttribute("produtos");
		String notaFiscal = facadeContext.getFields().get("numeroNotaFiscal")
				.toString();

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
		 * Faz o parse da data da nota fiscal
		 */
		Date date = DataUtil.getData(facadeContext.getFields().get(
				"dataNotaFiscal").toString());

		/**
		 * Calcula o valor total dos produtos
		 */
		Double valor = 0.0;
		if (produtos != null && !produtos.isEmpty()) {
			for (ListIterator<ProdutoTMF> iter = produtos.listIterator(); iter
					.hasNext();) {
				ProdutoTMF produtoTMF = iter.next();
				valor += produtoTMF.getValorTMF();
			}
		}

		/**
		 * Busca a TMF
		 */
		TMF tmf = TMF.findByPrimaryKey(facadeContext.getRequest().getXOId());
	//	tmf = facadeContext.getEntityManager().merge(tmf);
		
		/**
		 * Verifica o status da Nota, caso já tenha sido aprovada pelo destinatario nao pode mudar o mesmo
		 */
		if(tmf.getStatusImpressao().equals(TMF.StatusImpressao.AUTORIZADO_REMETENTE)){
			Validator.assertNotEquals("O destinatário não pode ser alterado após a aprovação de impressão.",tmf.getDestinatario().getPkCaf(),cafDestinatario.getPkCaf());
		}
		tmf.setNumeroNotaFiscal(notaFiscal);
		tmf.setDataNotaFiscal(date);
		tmf.setRemetente(Caf.findByPrimaryKey(Integer.valueOf(facadeContext
				.getFields().get("fkRemetente").toString())));
		tmf.setDestinatario(cafDestinatario);
		tmf.setValorTotalProdutos(valor);

		List<DescontoTMF> descontosTMF = new ArrayList<DescontoTMF>();
		Double valorTotalTMF = tmf.getValorTotalProdutos();

		Double descontoTotalTMF = somaDescontos(facadeContext);

		/**
		 * Salvando o desconto e o valor devido na TMF apos calculos
		 */
		Integer tipoPagamentoTMF = null;
		if (facadeContext.getFields().get("tipoPagamentoTMF") != null
				&& !facadeContext.getFields().get("tipoPagamentoTMF")
						.equals("")) {
			tipoPagamentoTMF = Integer.valueOf(facadeContext.getFields().get(
					"tipoPagamentoTMF").toString());
		} else {
			tipoPagamentoTMF = TMF.A_VISTA;
		}
		tmf.setTipoTMF(Integer.valueOf(tipoPagamentoTMF));
		tmf.setValorTotalProdutos(Math.rint(valorTotalTMF*100.0)/100.0);
		tmf.setValorTotalDesconto(Math.rint(descontoTotalTMF*100.0)/100.0);
		tmf.setValorDevido(Math.rint((valorTotalTMF - descontoTotalTMF)*100.0)/100.0);

		/**
		 * Colocando na session
		 */
		facadeContext.getRequest().getSession(true).setAttribute("descontosTMF", descontosTMF);
		facadeContext.getRequest().getSession(true).setAttribute("tmf", tmf);
		facadeContext.getRequest().setXDestiny("externo/TMF/Confirma.jsp");
	}
	
	private Double somaDescontos(XFacadeContext facadeContext){
		double totalDesconto = 0.0d;
		List<?> descontosTMF = (List<?>)facadeContext.getRequest().getSession().getAttribute("descontosTMF");
		
		for (Iterator<?> iterator = descontosTMF.iterator(); iterator.hasNext();) {
			DescontoTMF descontoTMF = (DescontoTMF) iterator.next();
			totalDesconto=+descontoTMF.getValor();
		}
		return totalDesconto;
	}
}

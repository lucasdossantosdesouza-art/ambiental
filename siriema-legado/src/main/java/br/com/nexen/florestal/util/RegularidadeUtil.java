package br.com.nexen.florestal.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import br.com.nexen.florestal.model.CTEDocumento;
import br.com.nexen.florestal.model.Cte;
import br.com.nexen.florestal.model.PagamentoCTE;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.servlet.XRequest;

/**
 * Essa classe é um utilitário para verificação da regularidade do CTE junto ao
 * ÓRGÃO AMBIENTAL e ao IBAMA. Atualiza o status do Cte e recupera suas irregularidades,
 * caso seu status esteja irregular. <br>
 * 
 * @author Isis do Val
 */

public class RegularidadeUtil {

	/**
	 * ATUALIZA O STATUS DO CTE
	 * 
	 * @param numeroCpfCnpj
	 * @param broker
	 * @throws Exception
	 */
//	public static void atualizaStatusCte(String numeroCpfCnpj,
//			EntityManager broker, XRequest request) throws Exception {
//		Pessoa pessoa = Pessoa.getPessoaByIdentificacao(numeroCpfCnpj);
//		Cte cte = pessoa.getCte();
//		cte = broker.merge(cte);
//		br.com.nexen.florestal.webservice.binding.Pessoa pessoaWS = XWebServiceIBAMAUtil.conectaPessoaConsultaIBAMA(
//				numeroCpfCnpj, "NC");
//		if (cte.getStatus().equals(Cte.ATIVO)
//				&& !XWebServiceIBAMAUtil.isRegularIBAMA(pessoaWS)) {
//			cte.setStatus(Cte.IRREGULAR);
//		} else if (cte.getStatus().equals(Cte.IRREGULAR) && cte.isRegular()) {
//			cte.setStatus(Cte.ATIVO);
//		}
//		broker.persist(cte);
//		request.getSession().setAttribute("cte", cte);
//	}
//
	/**
	 * CASO O CTE ESTEJA IRREGULAR DEVIDO AO SEU VENCIMENTO, É ADICIONADO NA
	 * LISTA DE PENDÊNCIAS O VENCIMENTO
	 * 
	 * @throws FacadeInfoException
	 */
	public static List<Pendencia> verificaIrregularidadeVencimento(
			XRequest request, Cte cte) throws FacadeInfoException {
		List<Pendencia> novaLista = new ArrayList<Pendencia>();
		if (!cte.isRegularVencimento()) {
			Pendencia pendencia = new Pendencia();
			pendencia.setTipo(Pendencia.VENCIMENTO);
			pendencia.setDescricao("O prazo de validade do CTE está VENCIDO.");
			novaLista.add(pendencia);
		}

		return novaLista;
	}

	/**
	 * CASO O CTE ESTEJA IRREGULAR DEVIDO AO ATRASO DE PAGAMENTO, É ADICIONADO
	 * NA LISTA DE PENDÊNCIAS OS PAGAMENTOS ATRASADOS
	 * 
	 * @throws FacadeInfoException
	 */
	public static List<Pendencia> verificaIrregularidadePagamento(
			XRequest request, Cte cte) throws FacadeInfoException {
		List<Pendencia> novaLista = new ArrayList<Pendencia>();
		if (!cte.isRegularPagamento()) {
			Iterator<PagamentoCTE> iPagamentos = cte.getPagamentosCTEAtrasados();
			while (iPagamentos.hasNext()) {
				PagamentoCTE pagamento = iPagamentos.next();
				Pendencia pendencia = new Pendencia();
				pendencia.setTipo(Pendencia.PAGAMENTO);
				pendencia
						.setDescricao("Não foi identificado o pagamento do DAEMS do "
								+ pagamento.getNomeTrimestre()
								+ " trimestre de " + pagamento.getAno() + ".");
				novaLista.add(pendencia);
			}
		}
		return novaLista;
	}

	/**
	 * CASO O CTE ESTEJA IRREGULAR DEVIDO À IRREGULARIDADES COM O IBAMA, É
	 * ADICIONADA NA LISTA DE PENDÊNCIAS AS IRREGULARIDADES
	 * 
	 * @param numeroCpfCnpj
	 * @throws Exception
	 */
//	public static List<Pendencia> verificaIrregularidadeIBAMA(
//			String numeroCpfCnpj, XRequest request, Cte cte) throws Exception {
//		br.com.nexen.florestal.webservice.binding.Pessoa pessoaWS = XWebServiceIBAMAUtil.conectaPessoaConsultaIBAMA(
//				numeroCpfCnpj, "NC");
//		List<Pendencia> novaLista = new ArrayList<Pendencia>();
////		Adicionar o webservice do IBAMA apos a integracao
////		List<br.com.nexen.florestal.webservice.binding.Irregularidade> irregularidadesWS = XWebServiceIBAMAUtil
////				.getIrregularidadePessoaIBAMA(pessoaWS);
////		if (irregularidadesWS != null) {
////			Iterator<br.com.nexen.florestal.webservice.binding.Irregularidade> iIrregularidadesWS = irregularidadesWS.iterator();
////			while (iIrregularidadesWS.hasNext()) {
////				br.com.nexen.florestal.webservice.binding.Irregularidade irregularidadeWS = iIrregularidadesWS
////						.next();
////				Pendencia pendencia = new Pendencia();
////				pendencia.setTipo(Pendencia.IBAMA);
////				pendencia.setDescricao(irregularidadeWS
////						.getInconsistenciaMensagem());
////				novaLista.add(pendencia);
////			}
////		}
//		return novaLista;
//	}
//
	/**
	 * ADICIONA OS DOCUMENTOS PENDENTES DE APRESENTAÇÃO NA LISTA DE PENDÊNCIAS.
	 */
	public static List<Pendencia> verificaDocumentosPendentes(XRequest request,
			Cte cte) {
		List<Pendencia> novaLista = new ArrayList<Pendencia>();
		Iterator<CTEDocumento> iDocumentos = cte.getDocumentosCTEPendentes();
		while (iDocumentos.hasNext()) {
			CTEDocumento cDocumento = iDocumentos.next();
			Pendencia pendencia = new Pendencia();
			pendencia.setTipo(Pendencia.DOCUMENTO);
			pendencia
					.setDescricao("Não foi apresentando ao ÓRGÃO AMBIENTAL a documentação do(a) "
							+ cDocumento.getDocumento().getNome() + ".");
			novaLista.add(pendencia);
		}
		return novaLista;
	}

	/**
	 * ATUALIZA A REGULARIDADE DO CTE JUNTO AO ESTADO E AO IBAMA, RETORNANDO A
	 * LISTA DE PENDÊNCIAS.
	 * 
	 * @param numeroCpfCnpj
	 * @param broker
	 * @param request
	 * @throws Exception
	 */
//	public static void atualizaRegularidadeCTE(String numeroCpfCnpj,
//			EntityManager broker, XRequest request) throws Exception {
//
//		List<Pendencia> listaPendencias = new ArrayList<Pendencia>();
//		request.getSession().setAttribute("listaPendencias", listaPendencias);
//
//		atualizaStatusCte(numeroCpfCnpj, broker, request);
//		Cte cte = (Cte) request.getSession().getAttribute("cte");
//
//		if (cte.getStatus().equals(Cte.IRREGULAR)) {
//
//			/** VERIFICANDO A REGULARIDADE DO VENCIMENTO * */
//			listaPendencias.addAll(verificaIrregularidadeVencimento(request,
//					cte));
//
//			/** VERIFICANDO A REGULARIDADE DO PAGAMENTO * */
//			listaPendencias
//					.addAll(verificaIrregularidadePagamento(request, cte));
//
//			/** VERIFICANDO A REGULARIDADE DO IBAMA* */
//			listaPendencias.addAll(verificaIrregularidadeIBAMA(numeroCpfCnpj,
//					request, cte));
//
//		} else if (cte.getStatus().equals(Cte.PENDENTE)) {
//
//			/** VERIFICANDO A ENTREGA DA DOCUMENTAÇÃO * */
//			listaPendencias.addAll(verificaDocumentosPendentes(request, cte));
//		}
//
//		request.getSession().setAttribute("listaPendencias", listaPendencias);
//	}
}

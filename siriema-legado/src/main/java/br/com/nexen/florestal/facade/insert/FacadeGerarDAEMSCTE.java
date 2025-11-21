package br.com.nexen.florestal.facade.insert;

import java.io.IOException;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.methods.GetMethod;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.florestal.model.DAEMSCTE;
import br.com.nexen.florestal.model.PagamentoCTE;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.florestal.util.DAEMSUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.XContext;

/**
 * Facade responsável por recuperar o numero do documento da DAEMS e seta-lo no
 * PagamentoCte
 * 
 * @author Letícia Calmon
 * @version 1.0
 */

public class FacadeGerarDAEMSCTE extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void afterExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException,
			FacadeWarnException, FacadeException {

		PagamentoCTE pagamentoCte = PagamentoCTE.findByPrimaryKey(new Integer(
				facadeContext.getFields().get("pkPagamentoCTE").toString()));

		/**
		 * Caso não exista o débito, exibe uma mensagem avisando, caso exista e
		 * ja esteja pago, exibe uma mensagem avisando.
		 */
		if (pagamentoCte == null) {
			throw new FacadeInfoException(
					"Não existe boleto para o ano/trimestre informado.");
		} else if (pagamentoCte.getStatus().equals(PagamentoCTE.PAGO)) {
			throw new FacadeInfoException(
					"Não existe pendência de pagamento para o ano/trimestre informado.");
		}

		Cte cte = pagamentoCte.getCte();
		if (cte.getPessoa().getTipo().intValue() == Pessoa.JURIDICA) {
			PessoaJuridica pessoaJuridica = PessoaJuridica.findByPrimaryKey(cte.getPessoa().getPkPessoa());
			if (pessoaJuridica != null) {
				// URL padrão do IBAMA para a geração da Guia de Recolhimento da
				// União
				String urlIBAMA = XContext.VariableModule
						.getVariableByName("URL.GRU.IBAMA");
				urlIBAMA += "?cnpj=" + pessoaJuridica.getCnpj() + "&ano="
						+ pagamentoCte.getAno() + "&trimestre="
						+ pagamentoCte.getTrimestre() + "&num_banco=1";
				facadeContext.getRequest().getSession(true).setAttribute("urlIBAMA", urlIBAMA);
			}
		}

		// Recuperando os parametro a serem passados para a pagina da DAEMS
		String daemsURL = DAEMSUtil.getURL(pagamentoCte);

		final GetMethod get = new GetMethod(daemsURL);
		get.setFollowRedirects(true);
		get.setRequestHeader("encoding", "ISO-8859-1");
		String html = "";
		try {
			final HttpClient client = new HttpClient();
			// Executando metodo com a pagina de geracao da DAEMS
			final int status = client.executeMethod(get);
			if (status == HttpStatus.SC_OK) {

				DAEMSCTE daemscte = new DAEMSCTE();

				// Obtendo o HTML da pagina
				html = get.getResponseBodyAsString();
				String[] string = html.split("[\n]");
				if (string.length > 30) {
					String tagDocumento = string[301].trim();
					int i = tagDocumento.indexOf("&nbsp");

					// Recuperando o numero do documento para ser relacionado
					// com a
					// CTE atraves do objeto DAEMSCTE
					String numeroDocumento = tagDocumento.substring(0, i);
					numeroDocumento = numeroDocumento.substring(numeroDocumento
							.length() - 14, numeroDocumento.length());

					String valorBase = pagamentoCte.getValorIMASULBoleto();
					daemscte.setPagamentoCTE(pagamentoCte);
					daemscte.setNumeroDAEMS(removeMascara(numeroDocumento));
					daemscte.setValorBase(valorBase);
					daemscte.setValorJuros(pagamentoCte
							.getValorJuros(valorBase));
					daemscte.setValorMulta(pagamentoCte.getValorMulta());
					daemscte.setPercentualJuros(NumberUtil
							.convertToString(pagamentoCte
									.getPercentualJurosBoleto()));
					daemscte.setPercentualMulta(NumberUtil
							.convertToString(pagamentoCte
									.getPercentualMultaBoleto()));

					// Salvando a DAEMSCTE com o numero do documento DAEMS e
					// valores
					facadeContext.getEntityManager().persist(daemscte);

					// A String eh passada pela sessao para o JSP
					facadeContext.getRequest().getSession(true).setAttribute("DAEMSURLCTE",
							daemsURL);
					// Chamando a pagina de retorno onde a DAEMS sera carregada
					facadeContext.getRequest().setXDestiny("externo/DAEMSCTE/Info.jsp");
				} else {
					facadeContext.getRequest().setXDestiny("externo/DAEMSCTE/ServicoIndisponivel.jsp");
				}
			} else if (status == HttpStatus.SC_REQUEST_TIMEOUT) {
				throw new IOException(
						"Tempo limite para recuperação das informações foi ultrapassado.");
			} else if (status == HttpStatus.SC_NOT_FOUND) {
				throw new FacadeInfoException("O endereço [" + daemsURL
						+ "] não foi encontrado.");
			} else if (status == HttpStatus.SC_BAD_REQUEST) {
				throw new FacadeInfoException("O endereço [" + daemsURL
						+ "] não foi encontrado.");
			} else if (status == HttpStatus.SC_INTERNAL_SERVER_ERROR) {
				throw new FacadeInfoException("A página [" + daemsURL
						+ "] está com algum erro de codificação. Status "
						+ status + " - " + HttpStatus.getStatusText(status));
			} else {
				throw new FacadeInfoException(
						"Não foi possível processar conteudo da página [" + daemsURL
								+ "]. Status " + status + " - "
								+ HttpStatus.getStatusText(status));
			}

			facadeContext.getEntityManager().persist(cte);

		} catch (Exception e) {
			XContext.logger.error("Ocorreu um erro na geração da DAEMS.", e);
		}

	}

	private String removeMascara(String documento) {
		String numeroDocumento = documento.replace(".", "");
		numeroDocumento = numeroDocumento.replace("-", "");
		return numeroDocumento;
	}
}

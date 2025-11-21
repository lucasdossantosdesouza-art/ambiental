package br.com.nexen.florestal.util;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import br.com.nexen.florestal.domain.wrapper.DadosTMFWrapper;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Apuracao;
import br.com.nexen.florestal.model.DAEMS;
import br.com.nexen.florestal.model.PagamentoCTE;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.XContext;

/**
 * Essa classe é um utilitário para a geração da URL de geração de um DAEMS.<br>
 * Para utiliza-la deve-se criar um objeto DAEMS, contendo todo os seus dados,
 * <br>
 * e então chamar o método estático "getURL" que retornará uma String contendo
 * <br>
 * a URL de geração do DAEMS.
 * 
 * @author Ronaldo
 */
public class DAEMSUtil {

	private static final Logger logger = Logger.getLogger(DAEMSUtil.class);
	/**
	 * Esse método retorna a url codificada em UTF-8, segundo padrão da W3C, para <br>
	 * a geração do DAEMS passado como parâmetro.
	 * @param daems Objeto DAEMS que será impresso pela URL retornada
	 * @return URL da página que gera o DAEMS passado.
	 * 
	 * 
	 * http://www1.sefaz.ms.gov.br/taxa_tmf/daems.asp?
	 * nome=Ronaldo%20de%20Oliveira%20Florence&
	 * cpfCnpj=81238177549&
	 * dtvencimento=14112008&
	 * dtpagamento=13112008&
	 * referencia=042008&
	 * valorprincipal=7750&
	 * valormulta=1000&
	 * valorjuros=500&
	 * histo1=Documento%20Emitido%20Pela%20Internet&
	 * histo2=Produto:%20Carvao%20de%20Eucalipto&
	 * histo3=Nota%20Fiscal:%20100
	 */
	public static String getURL(DAEMS daems) {
	
		SimpleDateFormat toString = new SimpleDateFormat("DDMMYYYY");
		SimpleDateFormat toDate = new SimpleDateFormat("DD/MM/YYYY");
		StringBuffer url = new StringBuffer(XContext.VariableModule.getVariableByName("SEFAZ.DAEMS.URL"));
		url.append("?");
		url.append("cpfCnpj=" + daems.getId());
		try {
			url.append("&referencia=" + toString.format(toDate.parse(daems.getReferencia())));
			url.append("&dtvencimento=" + daems.getVencimento());
			url.append("&dtpagamento=" + daems.getVencimento());
		} catch (ParseException e) {
			XContext.logger.error("Ocorreu um erro parse da Data.",e);	
		}
		url.append("&valorjuros=" + daems.getJuros());
		url.append("&valorprincipal=" + daems.getPrincipal());
		url.append("&valormulta=" + daems.getMulta());
		int i = 4;
		for (String msg : daems.getMsg()) {
			url.append("&histo" + i + "=" + msg);
			i++;
		}
		try{
			String encodedUrl = URLEncoder.encode(url.toString(), "UTF-8");
			return encodedUrl;
		} catch (UnsupportedEncodingException e) {
			XContext.logger.error("Ocorreu um erro ao codificar a URL pedida. O enconding UTF-8 não foi encontrado.",e);	
			return url.toString();
		}
	}
	
	/**
	 * Esse método se utiliza de um request para construir a URL codificada,<br>
	 * enconding UTF-8, de geração do DAEMS.
	 * Os parametros esperados no request são:<br>
	 * <ul>
	 * 	<li>id</li>
	 * 	<li>referência</li>
	 * 	<li>vencimento</li>
	 *  <li>juros</li>
	 *  <li>principal</li>
	 *  <li>total</li>
	 *  <li>msg - sendo que podem existir até 5 campos com esse nome, contendo 34 caracters no máximo.</li>
	 * </ul>
	 * @param request Contendo os parametros para geração do DAEMS
	 * @return URL codificada para geração do DAEMS
	 */
	public static String getURL(HttpServletRequest request){
		StringBuffer url = new StringBuffer(XContext.VariableModule
				.getVariableByName("SEFAZ.DAEMS.URL"));
		
		url.append("?");
		url.append("id=" + request.getParameter("id"));
		url.append("&referencia=" + request.getParameter("referencia"));
		url.append("&vencimento=" + request.getParameter("vencimento"));
		url.append("&juros=" + request.getParameter("juros"));
		url.append("&principal=" + request.getParameter("principal"));
		url.append("&total=" + request.getParameter("total"));
		int i = 1;
		for (String msg : request.getParameterValues("msg")) {
			url.append("&msg" + i + "=" + msg);
			i++;
		}
		try{
			String encodedUrl = URLEncoder.encode(url.toString(), "UTF-8");
			return encodedUrl;
		} catch (UnsupportedEncodingException e) {
			XContext.logger.error("Ocorreu um erro ao codificar a URL pedida. O enconding UTF-8 não foi encontrado.",e);	
			return url.toString();
		}
	}
	
	private static Date getDataVencimentoTmf(){
		Date atual = new Date();
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(atual);
		calendar.add(Calendar.DAY_OF_MONTH,3);
/** Retirado o código abaixo para deixar a DAEMS com prazo de pagto p/3 dias da impressão,
 *  e não sendo mais no ultimo dia do mes 		
 */
//		int day = calendar.getActualMaximum(GregorianCalendar.DAY_OF_MONTH);
//		if(day==calendar.get(GregorianCalendar.DAY_OF_MONTH)){
//			calendar.set(GregorianCalendar.MONTH, calendar.get(GregorianCalendar.MONTH)+1);
//			day = calendar.getActualMaximum(GregorianCalendar.DAY_OF_MONTH);
//		}
//		calendar.set(GregorianCalendar.DAY_OF_MONTH, day);
		return calendar.getTime();
	}

	
	public static String verificaNome(String nome){
		if (nome.length() > 10){
			nome = nome.substring(0,8) + ".";
		}
		return nome;
	}
	/**
	 * Esse metodo retorna a URL de geração do DAEMS atraves de um objeto TMF.
	 * @param tmf 
	 * @return
	 */
	public static String getURL(TMF tmf,String variableName){
		SimpleDateFormat toString = new SimpleDateFormat("ddMMyyyy");
		SimpleDateFormat referencia = new SimpleDateFormat("MMyyyy");
		String daemsUrl = XContext.VariableModule
		.getVariableByName(variableName);
		StringBuffer url = new StringBuffer();
		url.append("?");
		try{ 
			Pessoa pessoa = tmf.getDestinatario().getPessoa();	
			url.append("nome="+URLEncoder.encode(pessoa.getNomePessoa(),"UTF-8"));
			url.append("&cpfCnpj=" + URLEncoder.encode(StringUtils.replace(StringUtils.replace(StringUtils.replace(pessoa.getNumeroIdentificacao(),".",""),"-",""),"/",""), "UTF-8"));
			url.append("&referencia=" + URLEncoder.encode(referencia.format(new Date()), "UTF-8"));
			url.append("&dtvencimento=" + URLEncoder.encode(toString.format(getDataVencimentoTmf()), "UTF-8"));
			url.append("&dtpagamento=" + URLEncoder.encode(toString.format(getDataVencimentoTmf()), "UTF-8"));
			url.append("&valorjuros=" + URLEncoder.encode(XContext.VariableModule.getVariableByName("FLORESTAL.TMF.JUROS"), "UTF-8"));
			String valorPrincipal = NumberUtil.convertToString(tmf.getValorDevido());
			url.append("&valorprincipal=" + URLEncoder.encode(valorPrincipal, "UTF-8"));
			url.append("&valormulta=" + URLEncoder.encode(XContext.VariableModule.getVariableByName("FLORESTAL.TMF.MULTA"), "UTF-8"));
			String dataFormatada = new SimpleDateFormat("dd/MM/yyyy").format(tmf.getDataNotaFiscal());
			url.append("&histo1=" + URLEncoder.encode("Nota Fiscal: "+tmf.getNumeroNotaFiscal().toString()+" - "+dataFormatada, "UTF-8"));
			url.append("&histo2=" + URLEncoder.encode("\n Remetente: "+tmf.getRemetente().getPessoa().getNumeroIdentificacao(), "UTF-8"));
			Iterator<ProdutoTMF> iProdutos = tmf.getProdutos();
			int i=3;
			while ( i < 6 && iProdutos.hasNext()){
				ProdutoTMF produto = (ProdutoTMF)iProdutos.next();
				String unidade = produto.getProdutoUnidade().getUnidade().getSimbolo();
				unidade = unidade.replace("³","3");
				unidade = unidade.replace("²","2");
				url.append("&histo"+i+"=" + URLEncoder.encode(" - "+produto.getProdutoUnidade().getProduto().getNome()+
							": "+produto.getVolume().toString()+" "+unidade, "UTF-8"));
				i++;
				/**
				 * Coloca a origem do produto na ultima linha
				 */
				url.append("&histo"+i+"=" + URLEncoder.encode("Origem: "+produto.getTipoOrigem().getNome(), "UTF-8"));
				i++;
			}
			return daemsUrl+url;
		} catch (UnsupportedEncodingException e) {
			XContext.logger.error("Ocorreu um erro ao codificar a URL pedida. O enconding UTF-8 não foi encontrado.",e);	
			return daemsUrl+url.toString();
		}
	}

	public static DadosTMFWrapper getDadosURLHTTP(TMF tmf){
		DadosTMFWrapper dadosTMFWrapper = new DadosTMFWrapper();
		SimpleDateFormat toString = new SimpleDateFormat("ddMMyyyy");
		SimpleDateFormat referencia = new SimpleDateFormat("MMyyyy");
		Pessoa pessoa = tmf.getDestinatario().getPessoa();
		dadosTMFWrapper.setNome(pessoa.getNomePessoa());
		dadosTMFWrapper.setNumeroIdentificacao(StringUtils.replace(StringUtils.replace(StringUtils.replace(pessoa.getNumeroIdentificacao(),".",""),"-",""),"/",""));
		dadosTMFWrapper.setReferencia(referencia.format(new Date()));
		dadosTMFWrapper.setVencimento(toString.format(getDataVencimentoTmf()));
		dadosTMFWrapper.setPagamento(toString.format(getDataVencimentoTmf()));
		dadosTMFWrapper.setValorJuros(XContext.VariableModule.getVariableByName("FLORESTAL.TMF.JUROS"));
		String valorPrincipal = NumberUtil.convertToString(tmf.getValorDevido());
		dadosTMFWrapper.setValorPrincipal(valorPrincipal);
		dadosTMFWrapper.setValorMulta(XContext.VariableModule.getVariableByName("FLORESTAL.TMF.MULTA"));
		String dataFormatada = new SimpleDateFormat("dd/MM/yyyy").format(tmf.getDataNotaFiscal());
		StringBuffer historico = new StringBuffer();
		historico.append("histo1=" + "Nota Fiscal: "+tmf.getNumeroNotaFiscal().toString()+" - "+dataFormatada);
		historico.append("&histo2=" + "\n Remetente: "+tmf.getRemetente().getPessoa().getNumeroIdentificacao());
		Iterator<ProdutoTMF> iProdutos = tmf.getProdutos();
		int i=3;
		while ( i < 6 && iProdutos.hasNext()){
			ProdutoTMF produto = iProdutos.next();
			String unidade = produto.getProdutoUnidade().getUnidade().getSimbolo();
			unidade = unidade.replace("³","3");
			unidade = unidade.replace("²","2");
			historico.append("&histo"+i+"=" + " - "+produto.getProdutoUnidade().getProduto().getNome()+
					": "+produto.getVolume().toString()+" "+unidade);
			i++;
			/**
			 * Coloca a origem do produto na ultima linha
			 */
			historico.append("&histo"+i+"=" + "Origem: "+produto.getTipoOrigem().getNome());
			i++;
		}
		dadosTMFWrapper.setHistoricos(historico.toString());
		return dadosTMFWrapper;
	}
	
	
	/**
	 * Esse metodo retorna a URL de geração do DAEMS atraves de um objeto TMF.
	 * @param tmf 
	 * @return
	 */
	public static String getURL(Apuracao apuracao){
		SimpleDateFormat toString = new SimpleDateFormat("ddMMyyyy");
		SimpleDateFormat referencia = new SimpleDateFormat("MMyyyy");
		SimpleDateFormat formatData = new SimpleDateFormat("dd/MM/yyyy");
	
		Date dataVencimento = apuracao.getDataVencimento();
		
		String daemsUrl = XContext.VariableModule
		.getVariableByName("SEFAZ.DAEMS.URL");
		StringBuffer url = new StringBuffer();
		url.append("?");
		try{ 
			Pessoa pessoa = apuracao.getCaf().getPessoa();	
			url.append("nome="+URLEncoder.encode(pessoa.getNomePessoa(),"UTF-8"));	
			url.append("&cpfCnpj=" + URLEncoder.encode(StringUtils.replace(StringUtils.replace(StringUtils.replace(pessoa.getNumeroIdentificacao(),".",""),"-",""),"/",""), "UTF-8"));
			url.append("&referencia=" + URLEncoder.encode(referencia.format(new Date()), "UTF-8"));
			url.append("&dtvencimento=" + URLEncoder.encode(toString.format(dataVencimento), "UTF-8"));
			url.append("&dtpagamento=" + URLEncoder.encode(toString.format(dataVencimento), "UTF-8"));
			url.append("&valorjuros=" + URLEncoder.encode(XContext.VariableModule
					.getVariableByName("FLORESTAL.TMF.JUROS"), "UTF-8"));
			NumberFormat numberFormat = NumberFormat.getInstance(new Locale("PT","br"));
			numberFormat.setMinimumFractionDigits(2);
			numberFormat.setMaximumFractionDigits(2);
			String valorPrincipal = numberFormat.format(apuracao.getValorDevido());
			valorPrincipal = StringUtils.replace(valorPrincipal,".","");
			valorPrincipal = StringUtils.replace(valorPrincipal,",","");
			url.append("&valorprincipal=" + URLEncoder.encode(valorPrincipal, "UTF-8"));
			url.append("&valormulta=" + URLEncoder.encode(XContext.VariableModule
					.getVariableByName("FLORESTAL.TMF.MULTA"), "UTF-8"));
			url.append("&histo1=" + URLEncoder.encode("APURACAO DA TMF REFERENTE AO PERIODO DE: ", "UTF-8"));
			url.append("&histo2=" + URLEncoder.encode(formatData.format(apuracao.getDataInicio())+" ate "+(formatData.format(apuracao.getDataFim())), "UTF-8"));
			logger.debug("URL DO DAEMS: "+daemsUrl+url);
			return daemsUrl+url;
		} catch (UnsupportedEncodingException e) {
			logger.error("Ocorreu um erro ao codificar a URL pedida. O enconding UTF-8 não foi encontrado.",e);	
			return daemsUrl+url.toString();
		}
	}

	/**
	 * Esse metodo retorna a URL de geração do DAEMS atraves de um objeto CTE.
	 * 
	 * @param pagamentoCte
	 * @return String
	 */
	public static String getURL(PagamentoCTE pagamentoCte) throws FacadeInfoException, FacadeWarnException{
		String daemsUrl = XContext.VariableModule
			.getVariableByName("SEFAZ.DAEMS.URL.CTE");
		StringBuffer url = new StringBuffer();
		url.append("?");
		try{ 
			SimpleDateFormat toString = new SimpleDateFormat("ddMMyyyy");
			SimpleDateFormat formatData = new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat referencia = new SimpleDateFormat("MMyyyy");
			
			//String mensagem1 = "Conforme lei x, ao pagar essa taxa você tem direito a desconto na TCFA.";
			String mensagem1 = "";
			String mensagem2 = "";
			String mensagem3 = "";
			
			Date dataVencimento = formatData.parse(pagamentoCte.getDataVencimentoBoleto());
			Date dataPagamento = pagamentoCte.getDataPagamentoEmDia();
			Date dataReferencia = dataVencimento;
			Date dataAtual = new Date();
			
			String valorPrincipal = pagamentoCte.getValorIMASULBoleto();
			
			Double taxaJuros = pagamentoCte.getPercentualJurosBoleto();
			Double taxaMulta = pagamentoCte.getPercentualMultaBoleto();
			String valorJuros = pagamentoCte.getValorJuros(valorPrincipal);
			String valorMulta = pagamentoCte.getValorMulta();
			
			if (valorPrincipal.equals("0,00")){
				throw new FacadeException(
					"Não existe débito para o período informado.");
			}
			
			if (dataAtual.after(dataPagamento)){
				if (!taxaJuros.equals(0.00) && !taxaMulta.equals(0.00)){
					mensagem1 = "Vencimento em "+formatData.format(dataVencimento);
					mensagem2 = "Juros: "+NumberUtil.convertToString(taxaJuros*100)
						+"% Multa: "+NumberUtil.convertToString(taxaMulta*100)+"%";	
				}
				dataVencimento = pagamentoCte.getDataPagamentoEmAtraso();
				dataPagamento = dataVencimento;
			}
			if (pagamentoCte.hasMultaPorCadastramento()){
				mensagem3 = "Multa nao cadastramento: RS "+pagamentoCte.getValorMultaNaoCadastramento();
			}
			
			Pessoa pessoa = pagamentoCte.getCte().getPessoa();	
			
			String valorPrincipalFormatado = StringUtils.replace(StringUtils.replace(
					valorPrincipal,",",""),".","");
			String valorJurosFormatado = StringUtils.replace(StringUtils.replace(
					valorJuros,",",""),".","");
			String valorMultaFormatado = StringUtils.replace(StringUtils.replace(
					valorMulta,",",""),".","");
			String cpfCnpjFormatado = StringUtils.replace(StringUtils.replace(
					StringUtils.replace(pessoa.getNumeroIdentificacao(),".",""),"-",""),"/","");
			
			url.append("nome="+URLEncoder.encode(pessoa.getNomePessoa(),"UTF-8"));	
			url.append("&cpfCnpj=" + URLEncoder.encode(cpfCnpjFormatado, "UTF-8"));
			url.append("&referencia=" + URLEncoder.encode(referencia.format(dataReferencia), "UTF-8"));
			url.append("&dtvencimento=" + URLEncoder.encode(toString.format(dataVencimento), "UTF-8"));
			url.append("&dtpagamento=" + URLEncoder.encode(toString.format(dataPagamento), "UTF-8"));
			url.append("&valorprincipal=" + URLEncoder.encode(valorPrincipalFormatado, "UTF-8"));
			url.append("&valorjuros=" + URLEncoder.encode(valorJurosFormatado, "UTF-8"));
			url.append("&valormulta=" + URLEncoder.encode(valorMultaFormatado, "UTF-8"));
			url.append("&histo1=" + URLEncoder.encode(mensagem1, "UTF-8"));
			url.append("&histo2=" + URLEncoder.encode(mensagem2, "UTF-8"));
			url.append("&histo3=" + URLEncoder.encode(mensagem3, "UTF-8"));
			
			return daemsUrl+url;
			
		} catch (UnsupportedEncodingException e) {
			XContext.logger.error("Ocorreu um erro ao codificar a URL pedida. O enconding UTF-8 não foi encontrado.",e);	
			return daemsUrl+url.toString();
		} catch (FacadeInfoException e) {
			throw new FacadeInfoException(
					"Ocorreu um erro no cálculo da data. "
							+ "Favor contactar o administrador do sistema.");
		}catch (FacadeWarnException e) {
			throw new FacadeInfoException(
					"O porte para o ano "+pagamentoCte.getAno()+" não foi declarado!");
		}catch (FacadeException e) {
			throw new FacadeInfoException(
					"Não existe débito para o período informado.");
		}catch (ParseException e) {
			throw new FacadeInfoException(
					"Ocorreu um erro no cálculo da data. "
							+ "Favor contactar o administrador do sistema.");
		}	
	}	
}

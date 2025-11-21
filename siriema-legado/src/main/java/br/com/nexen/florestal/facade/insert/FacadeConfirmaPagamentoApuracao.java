package br.com.nexen.florestal.facade.insert;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Apuracao;
import br.com.nexen.florestal.model.DAEMSApuracao;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;

/**
 * Facade responsável por ler o arquivo de confirmação de pagamento de DAEMS e
 * setar na TMF, as informações referentes ao pagamento e alterar o status do
 * pagamento para PAGO. Formato do arquivo: CNPJ/CPF/IE Numérico de 14. Nº do
 * Documento Numérico de 11. Valor arrecadado Numérico de 11. Data de referêcia
 * Numérico de 6 (MMAAAA). Data de pagamento Numérico de 8 (DDMMAAAA).
 * 
 * @author abrito
 */

public class FacadeConfirmaPagamentoApuracao extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger
			.getLogger(FacadeConfirmaPagamentoApuracao.class);

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		BufferedReader in = null;
		String PATH = XContext.VariableModule
				.getVariableByName("PATH.PAGAMENTO.DAEMS");
		
		try {
			in = new BufferedReader(new FileReader(PATH));
			String str;
			String numDoc;
			String valorPagto;
			String dataPagto;
			Apuracao apuracao = null;
			NumberFormat valorEn = NumberFormat
			.getInstance(new Locale("pt", "BR"));
			valorEn.setMinimumFractionDigits(2);
			valorEn.setMaximumFractionDigits(2);

			while ((str = in.readLine()) != null) {
				if (!StringUtils.isEmpty(str)) {
					numDoc = str.substring(14, 25);
					valorPagto = str.substring(25, 38);
					dataPagto = str.substring(44, str.length());

					/**
					 * Localiza a DAEMSTMF pelo numero do documento recuperado
					 * do arquivo
					 */
					DAEMSApuracao daems = DAEMSApuracao.findDAEMSApuracaoByNumeroDAEMS(numDoc);
					if (daems != null && daems.getApuracao().getStatusPagamento() == Apuracao.StatusPagamento.NAO_PAGO) {
						apuracao = daems.getApuracao();
						// apuracao.setNumeroDAEMS(daemstmf.getNumeroDAEMS());
					}

					/** Seta na TMF o numero da DAEMS que foi paga */
					if (apuracao != null) {
						Double valor;
						try {
							valor = valorEn.parse(valorPagto).doubleValue();
						} catch (ParseException e) {
							logger.error("Ocorreu um erro no parsing do valor ["+valorPagto+"]",e);
							throw new FacadeErrorException("Ocorreu um erro no parsing do valor ["+valorPagto+"]");
						}
						apuracao.setValorPago(valor);

						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
						
						Date date =  dateFormat.parse(formatarDataPagamento(dataPagto));
						
						apuracao.setDataPagamento(date);
						/** Altera o status do pagamento para PAGO */
						apuracao.setStatusPagamento(Apuracao.StatusPagamento.PAGO);
						facadeContext.getEntityManager().persist(apuracao);
						facadeContext.getEntityManager().flush();
						
						Iterator<DAEMSApuracao> iDAEMS = DAEMSApuracao.
						findAllDAEMSApuracaoByFkApuracaoAndNumeroDAEMS(apuracao.getPkApuracao(), apuracao.getNumeroDAEMS());
						/**
						 * Deleta as DAEMS geradas anteriormente e que não foram
						 * pagas
						 */
						while (iDAEMS.hasNext()) {
							DAEMSApuracao delDaems = (DAEMSApuracao) iDAEMS.next();
							facadeContext.getEntityManager().remove(delDaems);
						}

					}

				}
			}
		} catch (FileNotFoundException e) {
			logger.error("Arquivo [" + PATH + "] não encotrado.", e);
		} catch (IOException e) {
			logger.error("Ocorreu um erro na leitura do arquivo [ "
					+ PATH + " ]", e);
		} catch (ParseException e) {
			logger.error("Erro.", e);
		} finally {
			try {
				in.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}

	private String formatarDataPagamento(String data) {
		String dtFormatada = data.substring(0, 2) + "/" + data.substring(2, 4)
				+ "/" + data.substring(4, data.length());
		return dtFormatada;
	}

	@SuppressWarnings("unused")
	private String formatarValorPagamento(String valor) {
		String valorFormatado = "";
		for (int i = 0; i < valor.length() - 2; i++) {
			if (valor.charAt(i) != '0') {
				valorFormatado += valor.substring(i, valor.length());
				break;
			}
		}
		valorFormatado = valorFormatado.substring(0,
				valorFormatado.length() - 2)
				+ ","
				+ valorFormatado.substring(valorFormatado.length() - 2,
						valorFormatado.length());
		return valorFormatado;
	}

}

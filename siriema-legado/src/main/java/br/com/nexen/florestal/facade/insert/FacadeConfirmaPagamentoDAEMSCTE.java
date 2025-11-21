package br.com.nexen.florestal.facade.insert;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;

import org.apache.commons.lang.StringUtils;

import br.com.nexen.florestal.model.DAEMSCTE;
import br.com.nexen.florestal.model.PagamentoCTE;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;

/**
 * Facade responsável por ler o arquivo de confirmação de pagamento de DAEMS do
 * CTE e setar em PagamentoCTE, as informações referentes ao pagamento e o
 * status do pagamento como PAGO. Formato do arquivo: CNPJ/CPF/IE Numérico de
 * 14. Nº do Documento Numérico de 11. Valor arrecadado Numérico de 11. Data de
 * referêcia Numérico de 6 (MMAAAA). Data de pagamento Numérico de 8 (DDMMAAAA).
 * 
 * @author Arilson Brito
 */

public class FacadeConfirmaPagamentoDAEMSCTE extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		BufferedReader in;
		String PATH = XContext.VariableModule
				.getVariableByName("PATH.PAGAMENTO.DAEMS.CTE");
		try {
			in = new BufferedReader(new FileReader(PATH));
			String str;
			String numDoc;
			String valorPagto;
			String dataPagto;
			PagamentoCTE pagamentoCTE = null;
			while ((str = in.readLine()) != null) {
				if (!StringUtils.isEmpty(str)) {
					numDoc = str.substring(14, 25);
					valorPagto = str.substring(25, 38);
					dataPagto = str.substring(44, str.length());

					/**
					 * Localiza a DAEMSTMF pelo numero do documento recuperado
					 * do arquivo
					 */
					DAEMSCTE daemscte = DAEMSCTE.findDAEMSCTEByNumeroDAEMS(numDoc);
					
					if (daemscte != null
							&& (daemscte.getPagamentoCTE().getStatus().equals(
									PagamentoCTE.PENDENTE) || daemscte
									.getPagamentoCTE().getStatus().equals(
											PagamentoCTE.ATRASADO))) {
						pagamentoCTE = daemscte.getPagamentoCTE();
						if (pagamentoCTE != null) {
							pagamentoCTE.setDaemsCte(daemscte);
							SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
							Date date = dateFormat.parse(dataPagto);
							pagamentoCTE.setDataPagamento(date);
							pagamentoCTE.setValorPago(formatarValorPagamento(valorPagto));
							pagamentoCTE.setStatus(PagamentoCTE.PAGO);

							facadeContext.getEntityManager().persist(pagamentoCTE);
							facadeContext.getEntityManager().flush();
							Iterator<DAEMSCTE> iDAEMSCTE = DAEMSCTE.findDAEMSCTEByPkPagamentoCTEAndPkDAEMSCTE(pagamentoCTE.getPkPagamentoCTE(), daemscte.getPkDAEMSCTE());
							/**
							 * Deleta as DAEMS geradas anteriormente e que não
							 * foram pagas
							 */
							while (iDAEMSCTE.hasNext()) {
								DAEMSCTE delDaems = (DAEMSCTE) iDAEMSCTE.next();
								facadeContext.getEntityManager().remove(delDaems);
							}
						}
					}
				}
			}
		} catch (FileNotFoundException e) {
			XContext.logger.error("Arquivo [" + PATH + "] não encotrado.", e);
		} catch (IOException e) {
			XContext.logger.error("Ocorreu um erro na leitura do arquivo [ "
					+ PATH + " ]", e);
		} catch (ParseException e) {
			throw new FacadeErrorException("Erro ao converter a data de pagamento!" +
					"\n Contate o administrador.");
		}
	}


	public String formatarValorPagamento(String valor) {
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

	public Integer getTrimestre(String anoReferencia) {
		Integer anoRef = null;
		Integer ref = new Integer(anoReferencia.substring(0, 2));
		if (ref <= 3) {
			anoRef = new Integer(1);
		} else if (ref <= 6) {
			anoRef = new Integer(2);
		} else if (ref <= 9) {
			anoRef = new Integer(3);
		} else if (ref <= 12) {
			anoRef = new Integer(4);
		}
		return anoRef;
	}
}

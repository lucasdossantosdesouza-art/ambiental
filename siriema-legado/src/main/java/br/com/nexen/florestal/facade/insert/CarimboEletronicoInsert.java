package br.com.nexen.florestal.facade.insert;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;

import br.com.nexen.florestal.model.CarimboEletronico;
import br.com.nexen.florestal.model.DocumentoProducao;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.DateUtil;

/**
 * <p>
 * Title: CFLORESTAL - Sistema de Controle Florestal
 * </p>
 * <p>
 * Description: SEMARH - Sistema de Controle Florestal
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author not attributable
 * @version 1.0
 */

public class CarimboEletronicoInsert extends FacadeInsert {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException,
			FacadeErrorException {

		try {
			String notaFiscal = facadeContext.getFields().get("notaFiscal")
					.toString();

			/**
			 * Formatando e validando nota fiscal, para que não existam notas
			 * formadas apenas por zeros e fazendo com que todas as notas sejam
			 * completadas com zeros a esquerda
			 */

			if (notaFiscal.length() < 10) {
				int dif = 10 - notaFiscal.length();
				for (int i = 0; i < dif; i++) {
					notaFiscal = "0" + notaFiscal;
				}
			}

			StringTokenizer sTNota = new StringTokenizer(notaFiscal, "0");

			if (!sTNota.hasMoreTokens()) {
				throw new FacadeWarnException(
						" O número da nota fiscal não é válido.");
			}

			facadeContext.getFields().put("status",
					CarimboEletronico.StatusNotaFiscal.Usada.ordinal());

			// procura o remetente atraves do documento de producao

			DocumentoProducao dp = DocumentoProducao
					.findByPrimaryKey(new Integer(facadeContext.getFields()
							.get("documentoProducao.pkDocumentoProducao").toString()));

			facadeContext.getFields().put("notaFiscal", notaFiscal);
			CarimboEletronico obj = CarimboEletronico
					.findByNotaFiscalStatusNotaFiscalEntidadeDocumentoProducao(
							notaFiscal, CarimboEletronico.StatusNotaFiscal.Usada, dp
									.getPessoa());
			if (obj != null) {
				throw new FacadeInfoException(
						"Já existe carimbo eletrônico cadastrado para a nota fiscal: "
								+ notaFiscal);
			}

			String codigoSeguranca = null;

			try {
				codigoSeguranca = CarimboEletronico.gerarCodigoSeguranca();
			} catch (Exception ex) {
				throw new FacadeException(
						"Não foi possível gerar código de segurança, tente novamente.",
						ex);
			}

			/**
			 * Teste por segurança para geração do codigo
			 */
			CarimboEletronico carimboEltronico = CarimboEletronico.findByCodigoSeguranca(codigoSeguranca);
			if (carimboEltronico != null) {
				throw new FacadeInfoException(
						"O código de segurança gerado já existe, tente novamente.");
			}

			facadeContext.getFields().put("codigoSeguranca", codigoSeguranca);
			facadeContext.getFields().put("dataEmissao",
					DateUtil.getCurrentDateTime());
			facadeContext.getFields().put("impressao", "0");
			String dataNota = facadeContext.getFields().get(
					"dataEmissaoNotaFiscal").toString();

			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date dDataNota = df.parse(dataNota);

			Calendar calendar = Calendar.getInstance();
			calendar.setTime(new Date());

			calendar.add(Calendar.DAY_OF_YEAR, -8);

			Calendar dataComparacao = Calendar.getInstance();
			dataComparacao.setTime(dDataNota);

			if (dataComparacao.before(calendar)) {
				throw new FacadeInfoException(
						"O prazo para solicitação do carimbo foi expirado."
								+ " Data da Nota Fiscal anterior a sete dias.");

			}

		} catch (ParseException ex) {
			throw new FacadeException("Falha no Parser.", ex);

		}

		/**
		 * coloca o status inicial do carimbo
		 */
		facadeContext.getFields().put("impressao", CarimboEletronico.Status.Pendente.ordinal());

	}
}

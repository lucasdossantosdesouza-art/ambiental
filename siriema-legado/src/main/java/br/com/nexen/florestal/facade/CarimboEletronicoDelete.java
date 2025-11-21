package br.com.nexen.florestal.facade;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.CarimboEletronico;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.exception.HTTPException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.util.DateUtil;
import br.com.nexen.xfweb.util.XContext;

/**
 * 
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

public class CarimboEletronicoDelete extends EmptyFacade {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger(CarimboEletronicoDelete.class);
	
	public void execute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException {

		CarimboEletronico carimboEletronico = CarimboEletronico
				.findByPrimaryKey(facadeContext.getRequest().getXOId());
		// Cancela Carimbo
		carimboEletronico.setStatus(CarimboEletronico.Status.Cancelado);
		// Libera Nota fiscal
		if (facadeContext.getFields().get("statusNF").toString().equals("sim")) {
			carimboEletronico
					.setStatusNotaFiscal(CarimboEletronico.StatusNotaFiscal.Livre);
		}

		/**
		 * Inserindo imformações para a notificação por e-mail antes da deleção
		 * do objeto.
		 */

		facadeContext.getFields().put("notaFiscal",
				carimboEletronico.getNotaFiscal());

		Pessoa pessoa = carimboEletronico.getDocumentoProducao().getPessoa();
		String nome = "";
		String id = "";
		if (pessoa instanceof PessoaFisica) {
			nome = ((PessoaFisica) pessoa).getNome();
			id = ((PessoaFisica) pessoa).getCpf();
		} else {
			nome = ((PessoaJuridica) pessoa).getRazaoSocial();
			id = ((PessoaJuridica) pessoa).getCnpj();
		}

		facadeContext.getFields().put("nomeRemetente", nome);
		facadeContext.getFields().put("CPFCNPJRemetente", id);
		facadeContext.getFields().put(
				"rafRemetente",
				carimboEletronico.getDocumentoProducao().getPessoa().getCaf()
						.getNumero());
		facadeContext.getFields().put("dataCancelamento",
				DateUtil.getCurrentDateTime());

		carimboEletronico = facadeContext.getEntityManager().merge(
				carimboEletronico);
		facadeContext.getEntityManager().persist(carimboEletronico);
	}

	public void afterExecute(XFacadeContext facadeContext

	) throws FacadeInfoException, FacadeException, FacadeWarnException {

		/***************************************************************
		 * Enviando o e-mail da notificação do cancelamento do carimbo
		 * eletronico
		 ***************************************************************/

		try {

			/* SMTP SERVER */
			String mailServer;
			try {
				mailServer = XContext.VariableModule
						.getVariableByName("MAIL.SMTP.HOST");
			} catch (NullPointerException ex) {
				throw new FacadeInfoException(
						"O carimbo foi Cancelado, mas não foi possível enviar a notificação. Variável de sistema indefinida. [MAIL.SMTP.HOST]");
			}

			/* REMETENTE */
			String messageSender;
			try {
				messageSender = XContext.VariableModule
						.getVariableByName("CFLORESTAL.CANCELAMENTO.EMAIL");
			} catch (NullPointerException ex) {
				throw new FacadeInfoException(
						"O carimbo foi Cancelado, mas não foi possível enviar a notificação. Variável de sistema indefinida. [CFLORESTAL.CANCELAMENTO.EMAIL]");
			}

			/* DESTINATARIO */
			String messageReceipt;
			try {
				messageReceipt = XContext.VariableModule
						.getVariableByName("CFLORESTAL.CANCELAMENTO.EMAIL");
			} catch (NullPointerException ex) {
				throw new FacadeInfoException(
						"O carimbo foi Cancelado, mas não foi possível enviar a notificação. Variável de sistema indefinida. [CFLORESTAL.CANCELAMENTO.EMAIL]");
			}

			/* ASSUNTO */
			String messageSubject = "Carimbo Cancelado";

			/* CORPO */
			String messageTemplate;
			try {
				messageTemplate = XMail
						.generateTemplate(
								XContext.VariableModule
										.getVariableByName("CFLORESTAL.CANCELAMENTO.TEMPLATE"),
								XMail.FILE);
			} catch (NullPointerException ex) {
				throw new FacadeInfoException(
						"O carimbo foi Cancelado, mas não foi possível enviar a notificação. Variável de sistema indefinida. [CFLORESTAL.CANCELAMENTO.TEMPLATE]");
			} catch (HTTPException e) {
				logger.error(
						"Ocorreu um erro na requisição da página de template. Código da requisição: "
								+ e.getHttpErrorCode(), e);
				throw new FacadeErrorException(
						"Não foi possível enviar o e-mail. Favor contactar o administrador do sistema.");
			}

			String serverHost;
			try {
				serverHost = XContext.VariableModule
						.getVariableByName("SERVER.HOST");
			} catch (NullPointerException ex) {
				throw new FacadeInfoException(
						"Variável de sistema indefinida. [SERVER.HOST]");
			}

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("SERVER.HOST", serverHost);
			map.putAll(facadeContext.getFields());

			String messageBody = XMail.transformMailTemplate(messageTemplate,
					map);

			Properties props = new Properties();
			props.put("mail.smtp.host", mailServer);
			Session s = Session.getInstance(props, null);
			MimeMessage message = new MimeMessage(s);
			/* REMETENTE */
			try {
				InternetAddress fromAddress = new InternetAddress(messageSender);
				message.setFrom(fromAddress);
			} catch (NullPointerException ex) {
				throw new FacadeInfoException(
						"Parâmetro obrigatório faltando. [REMETENTE]");
			}
			/* DESTINATARIO */
			try {
				message.setRecipients(Message.RecipientType.TO,
						new InternetAddress[] { new InternetAddress(
								messageReceipt) });
			} catch (NullPointerException ex) {
				throw new FacadeInfoException(
						"Parâmetro obrigatório faltando. [DESTINATARIO]");
			}
			/* ASSUNTO */
			message.setSubject(messageSubject);
			/* CORPO */
			message.setContent(messageBody, "text/html");
			/* ENVIAR */
			Transport.send(message);

			/* REDIRECIONA PARA A PAGINA DO FORMULARIO */
			facadeContext.getRequest().getSession(true).setAttribute(
					"XFWEB_DESTINY", "cflorestal/RAF/Default.jsp");
		} catch (AddressException ex) {
			throw new FacadeException(
					"O carimbo foi Cancelado, mas não foi possível enviar a notificação. O e-mail do remetente não é válido.",
					ex);
		} catch (MessagingException ex) {
			throw new FacadeException(
					"O carimbo foi Cancelado, mas ocorreu uma Não foi possível enviar o e-mail.",
					ex);
		}

	}

}

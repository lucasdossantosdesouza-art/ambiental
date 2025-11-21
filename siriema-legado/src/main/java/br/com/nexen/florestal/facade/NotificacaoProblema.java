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

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.exception.HTTPException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.util.XContext;

public class NotificacaoProblema extends EmptyFacade {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger(NotificacaoProblema.class);

	public void execute(XFacadeContext facadeContext

	) throws FacadeException, FacadeWarnException, FacadeInfoException,
			FacadeErrorException {

		try {

			/* SMTP SERVER */
			String mailServer;
			try {
				mailServer = XContext.VariableModule
						.getVariableByName("MAIL.SMTP.HOST");
			} catch (NullPointerException ex) {
				throw new FacadeInfoException(
						"Variável de sistema indefinida. [MAIL.SMTP.HOST]");
			}

			/* REMETENTE */
			String messageSender;
			try {
				messageSender = XContext.VariableModule
						.getVariableByName("CFLORESTAL.DENUNCIA.EMAIL");
			} catch (NullPointerException ex) {
				throw new FacadeInfoException(
						"Variável de sistema indefinida. [CFLORESTAL.DENUNCIA.EMAIL]");
			}

			/* DESTINATARIO */
			String messageReceipt;
			try {
				messageReceipt = XContext.VariableModule
						.getVariableByName("CFLORESTAL.DENUNCIA.EMAIL");
			} catch (NullPointerException ex) {
				throw new FacadeInfoException(
						"Variável de sistema indefinida. [CFLORESTAL.DENUNCIA.EMAIL]");
			}

			/* ASSUNTO */
			String messageSubject = "Irregularidades no Carimbo Eletrônico";

			/* CORPO */
			String messageTemplate;
			try {
				messageTemplate = XMail
						.generateTemplate(
								XContext.VariableModule
										.getVariableByName("CFLORESTAL.DENUNCIA.TEMPLATE"),
								XMail.FILE);
			} catch (NullPointerException ex) {
				throw new FacadeInfoException(
						"Variável de sistema indefinida. [CFLORESTAL.DENUNCIA.TEMPLATE]");
			} catch (HTTPException e) {
				logger.error(
						"Ocorreu um erro na requisição da página de template. Código da requisição: "
								+ e.getHttpErrorCode(), e);
				throw new FacadeErrorException(
						"Não foi possível enviar o e-mail com a denuncia. Favor contactar o administrador do sistema.");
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
					"XFWEB_DESTINY", "cflorestal/CodigoSeguranca/Default.jsp");
		} catch (AddressException ex) {
			throw new FacadeException("O e-mail do remetente não é válido.", ex);
		} catch (MessagingException ex) {
			throw new FacadeException(
					"Não foi possível enviar o e-mail. Tente novamente.", ex);
		}
	}

}

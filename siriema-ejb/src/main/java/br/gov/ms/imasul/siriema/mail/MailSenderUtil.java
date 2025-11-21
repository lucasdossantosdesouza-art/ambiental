package br.gov.ms.imasul.siriema.mail;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.StringTokenizer;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.SendFailedException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.apache.log4j.Logger;

import br.com.nexen.xfweb.mail.SMTPAuthenticator;
import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.util.HttpClientUtil;

public class MailSenderUtil {
	
	private static Logger logger = Logger.getLogger(MailSenderUtil.class);
	
	private String sender = null;
	
	private String server = null;
	
	private String password = null;
	
	private String hostname = null;
	
	private List<File> files = new ArrayList<File>();
	
	public Message.RecipientType recipientType = Message.RecipientType.TO;
	private final List<String> emails = new ArrayList<String>();
	
	private String subject = null;
	private String message = "Licencimento Ambiental - CAF";
	private long timeout = 5000; // 5 segundos de espera
	
	private Properties prop = new Properties();
	private InputStream input = null;
	
	private final static String filename = "META-INF/smtp.properties";
	
	private Map<String, Object> parametersToMessage = new HashMap<String, Object>();
 	
	private String fileHtmlTemplate = null;
	
	public MailSenderUtil(String subject, String fileHtmlTemplate){
		try {
	    	input = MailSenderUtil.class.getClassLoader().getResourceAsStream(filename);
	    	if(input==null){
	    		logger.error("Arquivo de propriradade n„o encontrado: " + filename);
			    return;
			}
	    	prop.load(input);
	    	
	    	server = prop.getProperty("server");
	    	sender = prop.getProperty("sender");
	    	password = prop.getProperty("pass");
	    	hostname = prop.getProperty("hostname");
			
	    	parametersToMessage.put("SERVER.HOST", hostname);
	    	this.subject = subject;
			this.fileHtmlTemplate = fileHtmlTemplate;
			
		} catch (IOException e) {
			logger.error(e.getMessage(), e);
		} finally {
			if(input!=null){
        		try {
        			input.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
        	}
		}
	}
	
	public String templateFromFile(String template) throws Exception  {
		try {
			HttpClientUtil util = new HttpClientUtil();

			if (hostname == null || "".equals(hostname)) {
				return null;
			}
			return util.getBodyFromUrl(hostname + "/" + template);
		} catch (Exception e) {
			throw new Exception("N„o foi possÌvel gerar o template de email.");
		}
	}
	
	/**
	 * Adiciona um e-mail ou v√°rio v√°rios e-mails separados por ponto e virgula.
	 * 
	 * @param email
	 *            String
	 */
	public void addEmail(String email) {
		StringTokenizer tokenAction = new StringTokenizer(email, ";", false);
		while (tokenAction.hasMoreTokens()) {
			this.emails.add(tokenAction.nextToken());
		}
	}

	public void addDefault(String email){
		this.emails.add(email);
	}
	
	public void send() throws Exception  {
		try {
			/**
			 * Valida√ß√µes para enviar o e-mail
			 */
			if (this.server == null || "".equals(this.server)) {
				throw new Exception("N„o foi definido o servidor SMTP de envio de e-mail.");
			}
			if (this.sender == null || "".equals(this.sender)) {
				throw new Exception("N„o foi definido o e-mail do destinat·rio do e-mail.");
			}

			/**
			 * Cria lista de destinatarios
			 */
			Collection<String> cEmails = new ArrayList<String>();

			// Cria uma cole√ß√£o com o email informados individualmente.
			if (this.emails.size() > 0) {
				Iterator<String> iMails = this.emails.iterator();
				while (iMails.hasNext()) {
					String email = iMails.next();
					if (!cEmails.contains(email)) {
						cEmails.add(email);
					}
				}
			}

			// Prepara os endere√ßos de email
			if (cEmails.size() > 0) { // verifica se possui e-mails
				InternetAddress toAddress[] = new InternetAddress[cEmails.size()];
				String emails = "";
				Iterator<String> iEmails = cEmails.iterator();
				int i = 0;
				while (iEmails.hasNext()) {
					String sEmail = iEmails.next();
					try {
						toAddress[i] = new InternetAddress(sEmail);
						emails += "[" + sEmail + "]";
						i++;
					} catch (AddressException ex) {
						logger.warn("O e-mail [" + sEmail + "] n„o È v·lido.");
					}
				}
				
				/**
				 * Todo pronto para enviar o e-mail
				 */
				if (toAddress.length > 0) { // Verifica se ap√≥s o filtro dos
					// e-mails invalidos ainda existe
					// itens
					logger.debug("Envio de e-mail para [" + cEmails.size() + "] usu·rios. "
							+ emails);

					// Prepara e envia o email
					InternetAddress fromAddress = new InternetAddress(this.sender);
					Properties props = new Properties();
					props.put("mail.smtp.host", this.server);
					Authenticator auth = null;
					if (this.password != null) {
						props.put("mail.smtp.auth", "true");
						auth = new SMTPAuthenticator(this.sender, this.password);
					}
					
					MimeMessage email = new MimeMessage(Session.getInstance(props, auth));
					email.setFrom(fromAddress);
					email.setRecipients(this.recipientType, toAddress);
					email.setSubject(this.subject, "ISO-8859-1");
					
					if(files.isEmpty()){
						email.setContent(this.message, "text/html; charset=ISO-8859-1");
					}else{
						Multipart multipart = new MimeMultipart();
						for (File f : files) {
							DataSource source = new FileDataSource(f);
						    BodyPart messageBodyPart = new MimeBodyPart();        
						    messageBodyPart.setDataHandler(new DataHandler(source));
						    messageBodyPart.setFileName(f.getName());
						    multipart.addBodyPart(messageBodyPart);
						}
						BodyPart messageBodyPart = new MimeBodyPart();
						messageBodyPart.setContent(this.message, "text/html; charset=ISO-8859-1");
						multipart.addBodyPart(messageBodyPart);
						email.setContent(multipart);
					}

					if (logger.isDebugEnabled()) {
						logger.debug("this.SMTPHost=" + this.server);
						logger.debug("timeout=" + timeout);
						logger.debug("fromAddress=" + fromAddress);
						logger.debug("toAddress=" + toAddress);
						logger.debug("this.subject=" + this.subject);
						logger.debug("email=" + email);
					}
					Transport.send(email);
				}
			}
		} catch (SendFailedException ex1) {
			logger.error("Falha inesperada ao tentar enviar e-mail [" + this.subject + "] ", ex1);
			throw new Exception("Falha inesperada ao tentar enviar e-mail [" + this.subject + "] ", ex1);
		} catch (MessagingException ex1) {
			logger.error("Falha inesperada: " + ex1.getMessage(), ex1);
		}
	}
	
	public void buildMessageTemplate() throws Exception{
		try {
			String messageTemplate = XMail.generateTemplate(fileHtmlTemplate, XMail.FILE);
			String messageBody = XMail.transformMailTemplate(messageTemplate,parametersToMessage);
			this.setMessage(messageBody);
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("N„o foi possÌvel construir corpo da mensagem do e-mail!");
		} 
	}
	
	public void addParameter(String parameterName, Object parameterValue){
		parametersToMessage.put(parameterName, parameterValue);
	}
	
	/**
	 * @param subject the subject to set
	 */
	public void setSubject(String subject) {
		this.subject = subject;
	}

	/**
	 * @param message the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * @return the serverHost
	 */
	public String getHostName() {
		return hostname;
	}
	
	public void addFile(File file){
		this.files.add(file);
	}
}

/**
 * 
 */
package br.com.nexen.florestal.facade;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.facade.insert.FacadeInsertPessoaFisica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.exception.HTTPException;
import br.com.nexen.xfweb.exception.XMailException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.mail.XSendMail;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.XContext;

/**
 * @author 
 *
 */
public class FacadeFaleConosco extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger(FacadeInsertPessoaFisica.class);
	
	@Override 
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		if (facadeContext.getFields().get("nome") == null || facadeContext.getFields().get("nome").toString().equals("")) {
			throw new FacadeWarnException("Nome obrigatório!");
		}
		
		if (facadeContext.getFields().get("fromEmail") == null || facadeContext.getFields().get("fromEmail").toString().equals("")) {
			throw new FacadeWarnException("E-mail obrigatório!"); 
		}
		
		if (facadeContext.getFields().get("telefone") == null || facadeContext.getFields().get("telefone").toString().equals("")) {
			throw new FacadeWarnException("Telefone obrigatório!");
		}
		
		if (facadeContext.getFields().get("mensagem") == null || facadeContext.getFields().get("mensagem").toString().equals("")) {
			throw new FacadeWarnException("Mensagem obrigatória!");
		}
		
		try {
			XSendMail mail = new XSendMail();
			// Variáveis do template
			String template = facadeContext.getRequest().getContextPath()+"/"+ XContext.VariableModule.getVariableByName("FLORESTAL.TEMPLATE.FALECONOSCO");
			// recuperando JSP que será utilizado no template do email
			String messageTemplate = XMail.generateTemplate(template,XMail.FILE);
			
			Map<String, Object> map = new HashMap<String, Object>();
			map.put("nome", facadeContext.getFields().get("nome").toString());
			map.put("fromEmail", facadeContext.getFields().get("fromEmail").toString());
			map.put("telefone", facadeContext.getFields().get("telefone").toString());
			map.put("mensagem", facadeContext.getFields().get("mensagem").toString());
			map.put("SERVER.HOST", XContext.VariableModule.getVariableByName("SERVER.HOST"));
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);

			mail.addEmail(XContext.VariableModule.getVariableByName("FLORESTAL.EMAIL.SUPORTE"));
			mail.setSubject("IMASUL - Fale Conosco");
			mail.setMessage(messageBody);
			mail.send(); // Send E-mail
			if (facadeContext.getRequest().getXOrigin().contains("/main/")) {
				facadeContext.getRequest().setXDestiny("main/faleconosco/done.jsp");
			}
		} catch (XMailException ex) {
			if (facadeContext.getRequest().getXOrigin().contains("/main/")) {
				facadeContext.getRequest().setXDestiny("main/faleconosco/done.jsp");
			} else {
				FacadeUtil.sendMessage(facadeContext,
								"Não foi poissivel envia sua solicitação! "
										+ "Favor contactar ÓRGÃO AMBIENTAL para nova solicitação.");
			}
			logger.error("ERRO - FALECONOSCO - XMailException -" + ex.getMessage(), ex);
		} catch (HTTPException ex) {
			if (facadeContext.getRequest().getXOrigin().contains("/main/")) {
				/** Se for cadastro externo * */
				facadeContext.getRequest().setXDestiny(
						"main/pessoafisica/doneEmail.jsp");
			} else {
				FacadeUtil
						.sendMessage(
								facadeContext,
								"Não foi possivel enviar sua solicitação! "
										+ "Favor contactar ÓRGÃO AMBIENTAL para nova solicitação.");
			}
			logger.error("ERRO - FALECONOSCO - HTTPException - " + ex.getMessage(), ex);
		}
//		super.execute(facadeContext);
	}
}

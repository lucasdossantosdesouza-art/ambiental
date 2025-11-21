/**
 * 
 */
package br.com.nexen.florestal.facade;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.PendenciaProcesso;
import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.florestal.model.Processo;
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
import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.util.XContext;

/**
 * Update da Pendencia de um Processo com Possibilidade de Envio de email
 * 
 * @author Marcelo C. Souza
 * @since 20/04/2011
 */
public class FacadeEnviaEmailPendenciaProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger
			.getLogger(FacadeEnviaEmailPendenciaProcesso.class);

	@Override
	public void execute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		Integer oId = facadeContext.getRequest().getXOId();

		PendenciaProcesso pendenciaProcesso = PendenciaProcesso.findByPrimaryKey(oId);
		String status;
		if (pendenciaProcesso!=null){
			 status = pendenciaProcesso.getNomeStatus(); 

			Processo processo = Processo.findByPrimaryKey(pendenciaProcesso.getProcesso().getPkProcesso());
			List<PessoaProcesso> participantes = PessoaProcesso
					.findPessoaProcessoByPkProcesso(processo.getPkProcesso());
			try {
				XSendMail mail;

				// Variáveis do template
				String template = XContext.VariableModule
						.getVariableByName("FLORESTAL.TEMPLATE.PENDENCIA");

				// recuperando JSP que será utilizado no template do email
				String messageTemplate = XMail.generateTemplate(template,
						XMail.FILE);

				for (Iterator<PessoaProcesso> iterator = participantes
						.iterator(); iterator.hasNext();) {
					PessoaProcesso pp = (PessoaProcesso) iterator.next();

					mail = new XSendMail();

					Map<String, Object> map = new HashMap<String, Object>();
					map.put("PROCESSO.NUMERO", processo.getNumero());
					map.put("USER.NAME", pp.getPessoa().getNomePessoa());
					map.put("USER.LOGIN", pp.getPessoa().getUser().getLogin());
					map.put("SERVER.HOST", XContext.VariableModule.getVariableByName("SERVER.HOST"));
					map.put("PENDENCIAPROCESSO.STATUS", status);
					// Prepara o texto e template do e-mail
					String messageBody = XMail.transformMailTemplate(
							messageTemplate, map);
					if(pp.getPessoa().getEmailAlternativo() != null){
						mail.addEmail(pp.getPessoa().getEmailAlternativo());
					}
					mail.addEmail(pp.getPessoa().getEmail());
					mail.setSubject("Órgão Ambiental - Pendência no Processo Ambiental");
					mail.setMessage(messageBody);
					mail.send(); // dispara o e-mail
				}

			} catch (XMailException ex) {
				throw new FacadeWarnException(ex.getMessage());
			} catch (HTTPException e) {
				logger.error(
						"Ocorreu um erro na requisição da página de template. Código da requisição: "
								+ e.getHttpErrorCode(), e);
				throw new FacadeErrorException(
						"Não foi possível enviar o e-mail com a Pendência. Favor contactar o administrador do sistema.");
			}
		}


	//**ENVIO AUTOMATICO PARA TODOS OS EMAILS DISTINTOS DO CADASTRO
/*		Integer oId = facadeContext.getRequest().getXOId();
		int pausaEnvio = 0;
		List<Pessoa> listaEmail = Pessoa.getListaEmail(0);
		if (listaEmail!=null){
			try {
				XSendMail mail = new XSendMail();

				// Variáveis do template
				String template = XContext.VariableModule
						.getVariableByName("FLORESTAL.TEMPLATE.LISTAEMAIL");

				// recuperando JSP que será utilizado no template do email
				String messageTemplate = XMail.generateTemplate(template,
						XMail.FILE);
				
				for (Iterator iterator = listaEmail.iterator(); iterator.hasNext();) {
					String pp = (String) iterator.next();

					Map<String, Object> map = new HashMap<String, Object>();
					map.put("SERVER.HOST", XContext.VariableModule.getVariableByName("SERVER.HOST"));
					// Prepara o texto e template do e-mail
					String messageBody = XMail.transformMailTemplate(
							messageTemplate, map);

					mail.addEmail(pp);
					mail.setSubject("IMASUL Informa: Publicações no Diario Oficial de Interesse Direto para a Ambiental");
					mail.setMessage(messageBody);
					mail.send(); // dispara o e-mail
					logger.info("Enviado email para: " + pp); 
					pausaEnvio++;
					if (pausaEnvio>50){
						pausaEnvio=0;
						try {   
							Thread.sleep(10000);   
						} catch (InterruptedException e) {   
						}
					}
				}

			} catch (XMailException ex) {
				throw new FacadeWarnException(ex.getMessage());
			} catch (HTTPException e) {
				logger.error(
						"Ocorreu um erro na requisição da página de template. Código da requisição: "
								+ e.getHttpErrorCode(), e);
				throw new FacadeErrorException(
						"Não foi possível enviar o e-mail com a Pendência. Favor contactar o administrador do sistema.");
			}
		}
*/
	}

		
		

}

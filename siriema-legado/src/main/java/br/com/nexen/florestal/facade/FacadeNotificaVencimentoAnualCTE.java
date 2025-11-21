package br.com.nexen.florestal.facade;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.mail.XSendMail;
import br.com.nexen.xfweb.util.XContext;

public class FacadeNotificaVencimentoAnualCTE extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Este método é responsável por gerar um pagamentoCTE para o CTE, caso o
	 * mesmo ainda não tenha sido gerado.
	 */
	public void execute(XFacadeContext facadeContext
			)
			throws FacadeWarnException, FacadeErrorException, FacadeException {

		try {
			Iterator<?> iCte = Cte.findAllNaoRevalidados();

			while (iCte.hasNext()) {
				Cte cte = (Cte) iCte.next();
				XContext.logger.debug(cte.toString());

				Pessoa pessoa = cte.getPessoa();
//				EntityManager broker = facadeContext.getEntityManager();
//				XWebServiceIBAMAUtil.atualizaDados(pessoa.getNumeroIdentificacao(), broker);
				XContext.logger
						.debug("EXECUTOU O ATUALIZA DADOS DE XWEBSERVICEIBAMA");

				XSendMail mail = new XSendMail();
				// Variáveis do template
				String template = XContext.VariableModule
						.getVariableByName("FLORESTAL.TEMPLATE.VENCIMENTO.CTE");
				// recuperando JSP que será utilizado no template do email
				String messageTemplate = XMail.generateTemplate(template,
						XMail.FILE);

				Map<String, Object> map = new HashMap<String, Object>();
				map.put("PESSOA.NAME", pessoa.getNomePessoa());
				map.put("VENCIMENTO.DATA", cte.getDataValidade());
				map.put("SERVER.HOST", XContext.VariableModule
						.getVariableByName("SERVER.HOST"));
				// Prepara o texto e template do e-mail
				String messageBody = XMail.transformMailTemplate(
						messageTemplate, map);

				mail.addEmail(pessoa.getEmail());
				mail.setSubject("SEMA - Revalidação do CTE");
				mail.setMessage(messageBody);
				mail.send(); // dispara o e-mail
			}
		} catch (Exception e) {
			e.printStackTrace();
			XContext.logger
					.error("Erro ao executar o JOB de notificacao de vencimento anual do CTE");
		}
	}
}

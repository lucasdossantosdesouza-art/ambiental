package br.com.nexen.florestal.facade;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.EntityManager;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.florestal.model.PagamentoCTE;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.util.CalendarioUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.mail.XSendMail;
import br.com.nexen.xfweb.util.XContext;

/**
 * Este classe é responsável por notificar a pessoa de que o pagamentoCTE do
 * trimestre está proximo de vencer.
 * 
 * @author Letícia Calmon
 * 
 */
public class FacadeNotificaVencimentoPagamentoTrimestralCTE extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeWarnException, FacadeErrorException, FacadeException {

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		Integer mes = calendar.get(Calendar.MONTH);
		Integer ano = calendar.get(Calendar.YEAR);
		Integer trimestre = CalendarioUtil.getTrimestreMes(mes);

		try {
			Iterator<?> iCte = Cte.findAllAprovados();

			while (iCte.hasNext()) {
				Cte cte = (Cte) iCte.next();
				XContext.logger.debug(cte.toString());

				Pessoa pessoa = cte.getPessoa();
				EntityManager broker = facadeContext.getEntityManager();
//				XWebServiceIBAMAUtil.atualizaDados(pessoa.getNumeroIdentificacao(), broker);
				XContext.logger
						.debug("EXECUTOU O ATUALIZA DADOS DE XWEBSERVICEIBAMA");

				PagamentoCTE pagamentoCTE = PagamentoCTE.findByCTEAnoTrimestre(
						cte.getPkCte(), ano, trimestre, broker);
				if (pagamentoCTE != null
						&& pagamentoCTE.getStatus().equals(
								PagamentoCTE.PENDENTE)) {

					XSendMail mail = new XSendMail();
					// Variáveis do template
					String template = XContext.VariableModule
							.getVariableByName("FLORESTAL.TEMPLATE.VENCIMENTO.PAGAMENTO.CTE");
					// recuperando JSP que será utilizado no template do email
					String messageTemplate = XMail.generateTemplate(template,
							XMail.FILE);

					Map<String, Object> map = new HashMap<String, Object>();
					map.put("PESSOA.NAME", pessoa.getNomePessoa());
					map.put("PAGAMENTO.ANO", pagamentoCTE.getAno());
					map.put("PAGAMENTO.TRIMESTRE", pagamentoCTE.getTrimestre());
					map.put("PAGAMENTO.DATA", pagamentoCTE.getDataVencimento());
					map.put("SERVER.HOST", XContext.VariableModule
							.getVariableByName("SERVER.HOST"));
					// Prepara o texto e template do e-mail
					String messageBody = XMail.transformMailTemplate(
							messageTemplate, map);

					mail.addEmail(pessoa.getEmail());
					mail.setSubject("SEMA - Vencimento do Pagamento do CTE do "
							+ pagamentoCTE.getTrimestre() + "º Trimestre de "
							+ pagamentoCTE.getAno());
					mail.setMessage(messageBody);
					mail.send(); // dispara o e-mail
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
			XContext.logger
					.error("Erro ao executar o JOB de notificacao de vencimento do pagamento trimestral do CTE");
		}
	}
}

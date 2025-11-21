package br.com.nexen.florestal.facade.insert;

import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.PendenciaProcesso;
import br.com.nexen.florestal.model.PessoaFisica;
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

public class FacadeInsertPendenciaProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger
			.getLogger(FacadeInsertPendenciaProcesso.class);

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		PendenciaProcesso pendenciaProcesso = new PendenciaProcesso();
		Processo processo = Processo
				.findByPrimaryKey(Integer.valueOf(facadeContext.getFields()
						.get("pkProcesso").toString()));
		String titulo = facadeContext.getFields().get("titulo").toString();
		Integer status = PendenciaProcesso.ABERTA;
		String descricao = facadeContext.getFields().get("descricao")
				.toString();

		pendenciaProcesso.setTitulo(titulo);
		pendenciaProcesso.setStatus(status);
		pendenciaProcesso.setDescricao(descricao);
		pendenciaProcesso.setProcesso(processo);
		pendenciaProcesso.setData(new Date());
		pendenciaProcesso.setStatus(PendenciaProcesso.ABERTA);
		PessoaFisica tecnico = (PessoaFisica) PessoaFisica.findByUser(facadeContext.getRequest()
				.getLoginUser().getPkUser());
		if (tecnico != null) {
			pendenciaProcesso.setTecnico(tecnico);
		} else {
			throw new FacadeErrorException(
					"Não foi possível recuperar o técnico desta operação!");
		}

		facadeContext.setAttribute("PENDENCIAPROCESSO.STATUS", "ABERTA");
		pendenciaProcesso = facadeContext.getEntityManager().merge(
				pendenciaProcesso);
		facadeContext.getEntityManager().persist(pendenciaProcesso);


	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#afterExecute(br.com.nexen.xfweb
	 * .facade.XFacadeContext)
	 */
	@Override
	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		Integer enviarEmail = Integer.valueOf(facadeContext.getFields().get(
				"enviarEmail").toString());

		if (enviarEmail.equals(0)) { // Enviar email aos Participantes

			Processo processo = Processo.findByPrimaryKey(Integer.valueOf(facadeContext.getFields().get("pkProcesso").toString()));
			List<PessoaProcesso> participantes = PessoaProcesso.findPessoaProcessoByPkProcesso(processo.getPkProcesso());
			try {
				XSendMail mail = new XSendMail();

				// Variáveis do template
				String template = XContext.VariableModule.getVariableByName("FLORESTAL.TEMPLATE.PENDENCIA");

				// recuperando JSP que será utilizado no template do email
				String messageTemplate = XMail.generateTemplate(template,XMail.FILE);

				String statusPendencia = (String) facadeContext.getAttribute("PENDENCIAPROCESSO.STATUS");

				for (Iterator<PessoaProcesso> iterator = participantes.iterator(); iterator.hasNext();) {
					PessoaProcesso pp = (PessoaProcesso) iterator.next();

					User user = User.findByPrimaryKey(pp.getPessoa().getUser().getPkUser());
					Map<String, Object> map = new HashMap<String, Object>();
					map.put("PROCESSO.NUMERO", processo.getNumero());
					map.put("USER.NAME", pp.getPessoa().getNomePessoa());
					map.put("USER.LOGIN", pp.getPessoa().getUser().getLogin());
					map.put("SERVER.HOST", XContext.VariableModule.getVariableByName("SERVER.HOST"));
					if (statusPendencia!=null){
						map.put("PENDENCIAPROCESSO.STATUS", statusPendencia);
					}else{
						map.put("PENDENCIAPROCESSO.STATUS", "");
					}
					// Prepara o texto e template do e-mail
					String messageBody = XMail.transformMailTemplate(messageTemplate, map);

					mail.addEmail(user.getEmail());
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

	}

}

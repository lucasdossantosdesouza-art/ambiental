package br.com.nexen.florestal.facade.insert;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.util.AutenticacaoUtil;
import br.com.nexen.florestal.util.DataUtil;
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
import br.com.nexen.xfweb.util.XContext;

public class FacadeSolicitaCAF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final Logger logger = Logger.getLogger(FacadeSolicitaCAF.class);
	
	private Object model = null;

	public Object getStoredObject() {
		return this.model;
	}

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException,
			FacadeWarnException {

		Pessoa pessoa = Pessoa.findPessoaByPrimaryKey(new Integer(facadeContext
				.getFields().get("pessoa.pkPessoa").toString()));
		Caf caf = pessoa.getCaf();
		if (caf != null) {
			throw new FacadeWarnException("Você já possui um número de CAF.");
		}

		
		//Atividade atividade = (Atividade) facadeContext.getFields().get("atividade.pkAtividade");
		if (pessoa.getAtividades().isEmpty()) {
			throw new FacadeWarnException("Selecione pelo menos uma Atividade.");
		}
	}


	public void execute(XFacadeContext facadeContext)
			throws FacadeWarnException, FacadeErrorException, FacadeException {

		/**
		 * Gera o número do CAF, atribui a data de registro como a data atual, a
		 * data de validade através do metodo getDataRevalidacao e a data da
		 * última revalidação como a data atual.
		 */

		Caf caf = (Caf) facadeContext.getRequest().getSession()
				.getAttribute("caf");
		this.model = caf;

		Date dataRegistro = new Date();
		caf.setStatus(Caf.ATIVO);
		Date dateValidade = caf.getDataRevalidacaoCAF(caf.getDataRegistro());
		caf.setDataValidade(dateValidade);
		caf.setDataUltimaRevalidacao(dataRegistro);
		facadeContext.getRequest().getSession().setAttribute("caf", caf);

		try {
			caf.setCodigoSeguranca(AutenticacaoUtil.gerarCodigoSeguranca());
		} catch (Exception ex) {
			throw new FacadeException(
					"Não foi possível gerar código de segurança, tente novamente.", ex);
		}

		facadeContext.getEntityManager().persist(caf);

	}

	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeWarnException, FacadeErrorException {
		Caf caf = (Caf) facadeContext.getRequest().getSession()
				.getAttribute("caf");
		/**
		 * Envia e-mail para o usuário
		 */
		try {
			XSendMail mail = new XSendMail();
			// Variáveis do template
			String template = facadeContext.getRequest().getContextPath()+"/"+ XContext.VariableModule
					.getVariableByName("FLORESTAL.TEMPLATE.CAF");
			// recuperando JSP que será utilizado no template do email
			String messageTemplate = XMail.generateTemplate(template,
					XMail.FILE);

			Map<String, Object> map = new HashMap<String, Object>();

			// map.put("PESSOA.NAME", caf.getPessoa().getNomePessoa(broker));
			map.put("PESSOA.NAME", caf.getPessoa().getNomePessoa());

			map.put("SERVER.HOST",
					XContext.VariableModule.getVariableByName("SERVER.HOST"));
			/** Todo RETIRAR APOS CONCLUSAO DOS TESTES DO CAF */
			// map.put("CAF.NUMERO", caf.getPessoa().getNumeroCAF());
			map.put("CAF.NUMERO", caf.getNumero());
			map.put("CAF.VALOR", caf.getValor());
			// map.put("CAF.DATAULTIMAREVALIDACAO",
			// caf.getDataUltimaRevalidacao().substring(0,
			// caf.getDataRegistro().indexOf("")));
			map.put("CAF.DATAULTIMAREVALIDACAO", DataUtil.getData(caf.getDataUltimaRevalidacao()));
			map.put("CAF.DATAVALIDADE", DataUtil.getData(caf.getDataValidade()));
			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,
					map);
			if(messageBody == null || "".equals(messageBody.trim())){
				messageBody = "SEMA - Número do CAF no Sistema Florestal";
			}
			mail.addEmail(caf.getPessoa().getEmail());
			mail.setSubject("SEMA - Número do CAF no Sistema Florestal");
			mail.setMessage(messageBody);
			mail.send(); // dispara o e-mail
		} catch (XMailException ex) {
			throw new FacadeErrorException(ex.getMessage());
		}catch (HTTPException e) {
			logger.error("Ocorreu um erro na requisição da página de template. Código da requisição: "+e.getHttpErrorCode(),e);
			throw new FacadeErrorException("Não foi possível enviar o e-mail de solicitação do CAF. Favor contactar o administrador do sistema.");
		}
	}
}

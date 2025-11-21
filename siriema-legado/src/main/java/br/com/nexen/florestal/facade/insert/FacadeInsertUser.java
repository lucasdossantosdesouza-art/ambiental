package br.com.nexen.florestal.facade.insert;

/**
 * Facade Responsável por criar um usuário ao final do cadastro de pessoa física/jurídica.
 * Os facade InsertPessoaFisica e InsertPessoaJuridica herdam deste facade e implementam 
 * apenas o método beforeExecute
 */
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.*;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.mail.XSendMail;
import br.com.nexen.xfweb.model.Group;
import br.com.nexen.xfweb.model.Module;
import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.TextRandom;
import br.com.nexen.xfweb.util.XContext;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class FacadeInsertUser extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger
			.getLogger(FacadeInsertUser.class);

	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Pessoa pessoa = (Pessoa) facadeContext.getAttribute("pessoa");
		String login = pessoa.getNumeroIdentificacao();
		facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);

		/** Elimina as barras do número* */
		StringTokenizer sTLogin = new StringTokenizer(login, "/");
		String t = "";
		while (sTLogin.hasMoreTokens()) {
			t += sTLogin.nextToken();
		}
		login = t;

		/** Elimina os pontos do número* */
		sTLogin = new StringTokenizer(login, ".");
		t = "";
		while (sTLogin.hasMoreTokens()) {
			t += sTLogin.nextToken();
		}
		login = t;

		/** Elimina os traços do número* */
		sTLogin = new StringTokenizer(login, "-");
		t = "";
		while (sTLogin.hasMoreTokens()) {
			t += sTLogin.nextToken();
		}
		login = t;

		/** Verifica se ja existe cadatrado* */
		User user = (User) User.findByLogin(login);
		if (user != null) {
			throw new FacadeWarnException("Já existe um login cadastrado com "
					+ pessoa.getNomeTipoIdentificacao() + " [" + login + "].");
		}

		/** Define o grupo do usuário (REMETENTE)* */
		String grupo = "";

		if (pessoa.getTipo().intValue() == Pessoa.FISICA) {
			grupo = XContext.VariableModule
					.getVariableByName("FLORESTAL.GRUPO.PF");
			if (StringUtils.isEmpty(grupo)) {
				throw new FacadeWarnException(
						"A variável FLORESTAL.GRUPO.PF não foi configurada, favor procurar o administrador do sistema.");
			}

		} else if (pessoa.getTipo().intValue() == Pessoa.JURIDICA) {
			grupo = XContext.VariableModule
					.getVariableByName("FLORESTAL.GRUPO.PJ");
			if (StringUtils.isEmpty(grupo)) {
				throw new FacadeWarnException(
						"A variável FLORESTAL.GRUPO.PJ não foi configurada, favor procurar o administrador do sistema.");
			}
		} else {
			grupo = XContext.VariableModule
					.getVariableByName("FLORESTAL.GRUPO.TC");
			if (StringUtils.isEmpty(grupo)) {
				throw new FacadeWarnException(
						"A variável FLORESTAL.GRUPO.TC não foi configurada, favor procurar o administrador do sistema.");
			}
		}
		Integer fkGroup = new Integer(grupo);

		/**
		 * Gera uma senha aleatória
		 */
		String password = null;
		try {
			TextRandom randPassowrd = new TextRandom(10, // tamanho
					false, // permite duplicar caracteres
					false, // permite misturar maiusculas e minúsculas
					TextRandom.IS_ALPHANUM);
			password = randPassowrd.getNewPassword();
		} catch (Exception ex) {
			logger.error("Ocorreu um erro ao gerar a senha do usuário.", ex);
			throw new FacadeErrorException("Não foi possível gerar senha.");
		}

		/**
		 * Cria o usuario
		 */
		User newUser = new User();
		newUser.setActive(User.ACTIVE);
		newUser.setAdministrator(User.INACTIVE);
		newUser.setAdministradorAplicativoFiscalizacao(User.INACTIVE);
		newUser.setChangePassword(User.CHANGEPASSWORD_YES);
		newUser.setBloqueado(User.BLOQUEADO_NO);
		newUser
				.setDescription("Usuário gerado automaticamente pelo cadastro de pessoas.");
		newUser.setEmail(pessoa.getEmail());
		newUser.setGroup(Group.findByPrimaryKey(fkGroup));

		/**
		 * Atribui um contexto ao usuário
		 */
		if (pessoa.getTipo().intValue() == Pessoa.FISICA) {
			String contexto = XContext.VariableModule
					.getVariableByName("FLORESTAL.CONTEXTO.PF");
			newUser.setModule(Module.findByCode(contexto)); // Módulo do
			// contexto de
			// pessoa física
		} else if (pessoa.getTipo().intValue() == Pessoa.JURIDICA) {
			String contexto = XContext.VariableModule
					.getVariableByName("FLORESTAL.CONTEXTO.PJ");
			newUser.setModule(Module.findByCode(contexto)); // Módulo do
			// contexto de
			// pessoa juridica
		} else {
			String contexto = XContext.VariableModule
					.getVariableByName("FLORESTAL.CONTEXTO.TC");
			newUser.setModule(Module.findByCode(contexto)); // Módulo do
			// contexto de
			// tecnico
		}

		newUser.setLogin(login);
		newUser.setName(pessoa.getNomePessoa());
		newUser.setPassword(password);
		facadeContext.getEntityManager().persist(newUser);
		facadeContext.setAttribute("user", newUser);
		
		facadeContext.setAttribute("login", login);
		facadeContext.setAttribute("senha", password);
		/**
		 * Envia e-mail para o usuário
		 */
		try {
			XSendMail mail = new XSendMail();
			// Variáveis do template
			String template = facadeContext.getRequest().getContextPath()+"/"+ XContext.VariableModule
					.getVariableByName("FLORESTAL.TEMPLATE.SENHA");
			// recuperando JSP que será utilizado no template do email
			String messageTemplate = XMail.generateTemplate(template,
					XMail.FILE);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("USER.NAME", login);
			map.put("PESSOA.NAME", pessoa.getNomePessoa());
			map.put("SERVER.HOST", XContext.VariableModule
					.getVariableByName("SERVER.HOST"));
			map.put("USER.PASSWORD", password);
			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,
					map);

			mail.addEmail(pessoa.getEmail());
			mail.setSubject("ÓRGÃO AMBIENTAL - Senha de Acesso ao Sistema Florestal");
			mail.setMessage(messageBody);
			mail.send(); // dispara o e-mail

		} catch (XMailException ex) {
			if (facadeContext.getRequest().getXOrigin().contains("/main/")) {
				/** Se for cadastro externo **/
				facadeContext.getRequest().setXDestiny(
						"/main/pessoafisica/doneEmail.jsp");
			} else {
				FacadeUtil.sendMessage(facadeContext, "Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio "
								+ "da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha.");
			}
			logger.error(ex.getMessage(), ex);
		} catch (HTTPException e) {
			if (facadeContext.getRequest().getXOrigin().contains("/main/")) {
				/** Se for cadastro externo **/
				facadeContext.getRequest().setXDestiny(
						"/main/pessoafisica/doneEmail.jsp");
			} else {
				FacadeUtil.sendMessage(facadeContext, "Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio "
								+ "da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha.");
			}
			logger.error(e.getMessage(), e);
		}
	}

	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		/** ASSOCIAR USUARIO À PESSOA* */
		Pessoa pessoa = (Pessoa) facadeContext.getAttribute("pessoa");
		User user = (User) facadeContext.getAttribute("user");
		pessoa.setUser(user);
		facadeContext.getEntityManager().persist(pessoa);
	}
}

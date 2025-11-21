package br.com.nexen.florestal.facade;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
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
import br.com.nexen.xfweb.util.TextRandom;
import br.com.nexen.xfweb.util.Validator;
import br.com.nexen.xfweb.util.XContext;

public class FacadeReenviarSenha extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger
			.getLogger(FacadeReenviarSenha.class);

	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		try {

			Pessoa pessoa = null;
			User user = null;
			// facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);

			/**
			 * Se vier da página main/pessoa/ReenviarSenha.jsp
			 */
			if (facadeContext.getRequest().getXOrigin().contains("/main/")) {
				if (facadeContext.getFields().containsKey("tipoIdentificacao")
						&& !facadeContext.getFields().get("tipoIdentificacao")
								.toString().equalsIgnoreCase("")) {

					Integer tipoIdentificacao = Integer.valueOf(facadeContext
							.getFields().get("tipoIdentificacao").toString());

					switch (tipoIdentificacao.intValue()) {
					case Pessoa.CPF:
						pessoa = (Pessoa) PessoaFisica
								.findByIdentificacao((String) facadeContext
										.getFields().get("cpf"));
						break;
					case Pessoa.PASSAPORTE:
						pessoa = (Pessoa) PessoaFisica
								.findByIdentificacao((String) facadeContext
										.getFields().get("passaporte"));
						break;
					case Pessoa.CNPJ:
						pessoa = (Pessoa) PessoaJuridica
								.findByIdentificacao((String) facadeContext
										.getFields().get("cnpj"));
						break;
					case Pessoa.ID_ESTRANGEIRA:
						pessoa = (Pessoa) PessoaJuridica
								.findByIdentificacao((String) facadeContext
										.getFields().get(
												"identificacaoEstrangeira"));
						break;
					}
				}

				/**
				 * Busca a resposta a pergunta do usuario
				 */
				Validator
						.assertRequired(facadeContext.getFields().get(
								"respostaPergunta"),
								"Favor responder se já realizou o login no sistema ou não.");
				Integer resposta = Integer.valueOf(facadeContext.getFields()
						.get("respostaPergunta").toString());

				if (pessoa != null) {
					user = User.findByPrimaryKey(pessoa.getUser().getPkUser());

					/** Significa que o usuário nunca logou no sistema */
					if (user.getChangePassword()
							.equals(User.CHANGEPASSWORD_YES)
							&& resposta.equals(1)) {
						if (facadeContext.getFields().containsKey("email")
								&& !facadeContext.getFields().get("email")
										.toString().equalsIgnoreCase("")) {

							pessoa.setEmail(facadeContext.getFields().get(
									"email").toString());
							if (user != null) {
								user.setEmail(facadeContext.getFields().get(
										"email").toString());
							}
							facadeContext.getRequest().getHttpRequest()
									.setAttribute(
											"email",
											facadeContext.getFields().get(
													"email").toString());
						}
					} else if (user.getChangePassword().equals(
							User.CHANGEPASSWORD_YES)
							&& resposta.equals(0)) {
						facadeContext
								.getRequest()
								.getHttpRequest()
								.setAttribute(
										"mensagem",
										"Você nunca realizou login no sistema, favor responder corretamente a pergunta.");
						facadeContext.getRequest().setXDestiny(
								"main/pessoa/mensagem.jsp");
					} else if (user.getChangePassword().equals(
							User.CHANGEPASSWORD_NO)
							&& resposta.equals(0)) {

						facadeContext.getRequest().getHttpRequest()
								.setAttribute("email", pessoa.getEmail());

					} else if (user.getChangePassword().equals(
							User.CHANGEPASSWORD_NO)
							&& resposta.equals(1)) {
						facadeContext
								.getRequest()
								.getHttpRequest()
								.setAttribute("mensagem",
										"Você já realizou login no sistema, favor responder corretamente a pergunta.");
						facadeContext.getRequest().setXDestiny(
								"main/pessoa/mensagem.jsp");
					}

				} else {
					throw new FacadeInfoException(
							"CPF/CNPJ não cadastrado no sistema.");
				}

			} else {
				/**
				 * Se vier da página florestal/Pessoa/SendMail.jsp
				 */
				pessoa = Pessoa.findPessoaByPrimaryKey(facadeContext
						.getRequest().getXOId());
				user = User.findByPrimaryKey(pessoa.getUser().getPkUser());

				if (facadeContext.getFields().containsKey("email")
						&& !facadeContext.getFields().get("email").toString()
								.equalsIgnoreCase("")) {
					pessoa.setEmail(facadeContext.getFields().get("email")
							.toString());
					if (user != null) {
						user.setEmail(facadeContext.getFields().get("email")
								.toString());
					}
				}
			}

			String password = null;
			try {
				TextRandom randPassowrd = new TextRandom(10, // tamanho
						false, // permite duplicar caracteres
						false, // permite misturar maiusculas e minúsculas
						TextRandom.IS_ALPHANUM);
				password = randPassowrd.getNewPassword();
			} catch (Exception ex) {
				throw new FacadeException("Não foi possível gerar senha.", ex);
			}

			user.setPassword(password);
			user.setChangePassword(User.CHANGEPASSWORD_YES);

			/**
			 * Grava as alterações dos dados da pessoa e do usuário
			 */

			user = facadeContext.getEntityManager().merge(user);
			pessoa = facadeContext.getEntityManager().merge(pessoa);
			facadeContext.getEntityManager().persist(user);
			facadeContext.getEntityManager().persist(pessoa);

			XSendMail mail = new XSendMail();

			// Variáveis do template
			String template = facadeContext.getRequest().getContextPath()
					+ "/"
					+ XContext.VariableModule
							.getVariableByName("FLORESTAL.TEMPLATE.SENHA");

			// recuperando JSP que será utilizado no template do email
			String messageTemplate = XMail.generateTemplate(template,
					XMail.FILE);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("USER.NAME", user.getLogin());
			map.put("PESSOA.NAME", user.getName());
			map.put("SERVER.HOST", XContext.VariableModule
					.getVariableByName("SERVER.HOST"));
			map.put("USER.PASSWORD", password);

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,
					map);

			mail.addEmail(user.getEmail());
			mail.setSubject("IMASUL - Senha de Acesso ao Sistema Florestal");
			mail.setMessage(messageBody);
			mail.send(); // dispara o e-mail

		} catch (XMailException ex) {
			throw new FacadeWarnException(ex.getMessage());
		} catch (HTTPException e) {
			logger.error(
					"Ocorreu um erro na requisição da página de template. Código da requisição: "
							+ e.getHttpErrorCode(), e);
			throw new FacadeErrorException(
					"Não foi possível enviar o e-mail com a senha. Favor contactar o administrador do sistema.");
		}
	}

}

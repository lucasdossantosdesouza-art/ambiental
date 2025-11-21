package br.gov.ms.imasul.siriema.bo;

import br.com.nexen.xfweb.exception.EncryptException;
import br.com.nexen.xfweb.exception.XMailException;
import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.mail.XSendMail;
import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.security.Cripto;
import br.com.nexen.xfweb.util.TextRandom;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.MD5Util;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.persistence.Persistence;
import javax.servlet.http.HttpSession;
import javax.validation.ConstraintViolationException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Default
@Stateless
@Local(IUsuarioBO.class)
public class UsuarioBO extends BaseBO<Usuario> implements IUsuarioBO {

	@Inject GrupoBO grupoBO;
	
	@EJB
	private IPessoaBO pessoaBO;

	@Audited
	@Override
	public void alterarSenha(Usuario usuario, String senhaNova, String senhaAntiga)
			throws SGIException, EncryptException {

		evictUsuarioCache(usuario.getId());

		if (!usuario.getPassword().equals(Cripto.encrypt(senhaAntiga))) {
			throw new SGIWarnException("A senha atual não é válida.");
		}

		if (usuario.getPassword().equals(Cripto.encrypt(senhaNova))) {
			throw new SGIWarnException("A nova senha deve ser diferente da atual.");
		}

		usuario.setClearTextPassword(senhaNova);
		usuario.setPassword(senhaNova);
		usuario.setChangePassword(0);
		usuario = super.save(usuario);

		evictUserCache(usuario.getId());
	}

	@Override
	public void sendMail(Usuario model) throws SGIInfoException{
		//Buscando usuário
		if(model == null){
			throw new SGIInfoException("Usuário não encontrado!");
		}
		if(model.getLogin() == null || model.getLogin().isEmpty()){
			throw new SGIInfoException("Login não encontrado!");
		}
		if(model.getEmail() == null || model.getEmail().isEmpty()){
			throw new SGIInfoException("E-mail não encontrado!");
		}

		try{
			//Gerando nova senha
			String password = geraSenha();

			evictUsuarioCache(model.getId());
			//Salvando nova senha
			model.setClearTextPassword(password);
			model.setPassword(password);
			model.setChangePassword(User.CHANGEPASSWORD_YES);
			model = super.save(model);

			FacesContext facesContext = FacesContext.getCurrentInstance();
			XSendMail mail = new XSendMail();
			// Variáveis do template
			String template = ((HttpSession)facesContext.getExternalContext().getSession(true)).getServletContext().getContextPath() + "/" + XContext.VariableModule.getVariableByName("FLORESTAL.TEMPLATE.SENHA");
			String messageTemplate = XMail.generateTemplate(template,XMail.FILE);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("USER.NAME", model.getLogin());
			map.put("PESSOA.NAME", model.getName());
			map.put("SERVER.HOST", XContext.VariableModule.getVariableByName("SERVER.HOST"));
			map.put("USER.PASSWORD", password);
			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);
			mail.addEmail(model.getEmail());
			mail.setSubject("IMASUL - Senha de Acesso ao Sistema Florestal");
			mail.setMessage(messageBody);

			mail.send(); // dispara o e-mail

			//limpa o cache da senha do usuario
			this.evictUserCache(model.getId());
		}catch(XMailException e){
			throw new SGIInfoException("Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha.");
		}catch (Exception ex) {
			throw new SGIInfoException("Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha.");
		}
	}

	/**
	 * Método responsável pelo reenvio da senha do usuário
	 */
	@Override
	public void confirmaEnvioSenha(Usuario model, Pessoa pessoa) throws SGIInfoException {
		if(model == null){
			throw new SGIInfoException("Usuário não encontrado!");
		}

		String path = "main/pessoa/templates/confirmaenviosenha.html";
		try{
			//Gerando nova senha
			String md5 = geraMD5(model);

			MailSenderUtil mail = new MailSenderUtil("", "");
			String messageTemplate = mail.templateFromFile(path);

			Map<String,Object> map = new HashMap<>();
			map.put("PESSOA.NOME", model.getName());
			map.put("PESSOA.LOGIN", model.getLogin());
			map.put("PESSOA.DATANASCIMENTO", pessoa != null && pessoa instanceof PessoaFisica ?  DateUtil.format(((PessoaFisica)pessoa).getDataNascimento()) : "");
			map.put("CODIGO.MD5", md5);
			map.put("SERVER.HOST", mail.getHostName());

			String messageBody = XMail.transformMailTemplate(messageTemplate, map);

			mail.addEmail(model.getEmail());
			mail.setSubject("IMASUL - Solicitação de alteração de senha");
			mail.setMessage(messageBody);
			mail.send();

		}catch (Exception e) {
			logger.error(e);
			throw new SGIWarnException("Não foi possível enviar o e-mail com a senha. Favor contactar o administrador do sistema.");
		}
	}
	
	/**
	 * Método responsável pelo reenvio da senha do usuário
	 */
	@Audited
	@Override
	public void reenviaSenha(Usuario model) throws SGIInfoException{
		//Buscando usuário
		if(model == null){
			throw new SGIInfoException("Usuário não encontrado!");
		}

		dao.getEntityManager().flush();

		if(model.getLogin() == null || model.getLogin().isEmpty()){
			throw new SGIInfoException("Login não encontrado!");
		}
		if(model.getEmail() == null || model.getEmail().isEmpty()){
			throw new SGIInfoException("E-mail não encontrado!");
		}
		try{
			//Gerando nova senha
			String password = geraSenha();

			//Salvando nova senha
			model.setClearTextPassword(password);
			model.setPassword(password);
			model.setChangePassword(User.CHANGEPASSWORD_YES);
			model = super.save(model);
			evictUserCache(model.getId());

			FacesContext facesContext = FacesContext.getCurrentInstance();
			XSendMail mail = new XSendMail();

			// Variáveis do template
			String template = ((HttpSession)facesContext.getExternalContext().getSession(true)).getServletContext().getContextPath() + "/" + XContext.VariableModule.getVariableByName("FLORESTAL.TEMPLATE.SENHA");
			//String template = facadeContext.getRequest().getContextPath() + "/" + XContext.VariableModule.getVariableByName("FLORESTAL.TEMPLATE.SENHA");

			// recuperando JSP que será utilizado no template do email
			String messageTemplate = XMail.generateTemplate(template,XMail.FILE);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("USER.NAME", model.getLogin());
			map.put("PESSOA.NAME", model.getName());
			map.put("SERVER.HOST", XContext.VariableModule.getVariableByName("SERVER.HOST"));
			map.put("USER.PASSWORD", password);

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);
			
			Pessoa pessoa = pessoaBO.getPessoaByUsuario(model);
			if(pessoa != null && pessoa.getEmailAlternativo() != null){
				mail.addEmail(pessoa.getEmailAlternativo());
			}
			mail.addEmail(model.getEmail());
			mail.setSubject("IMASUL - Senha de Acesso ao SIRIEMA");
			mail.setMessage(messageBody);
			mail.send();
		}catch (Exception e) {
			logger.error("Não foi possível enviar o e-mail com a senha. Favor contactar o administrador do sistema.",e);
			throw new SGIWarnException("Não foi possível enviar o e-mail com a senha. Favor contactar o administrador do sistema.");
		}
	}

	private String geraSenha() throws SGIErrorException{
		String password = null;
		try {
			TextRandom randPassowrd = new TextRandom(10, // tamanho
					false, // permite duplicar caracteres
					false, // permite misturar maiusculas e minúsculas
					TextRandom.IS_ALPHANUM);
			password = randPassowrd.getNewPassword();
		} catch (Exception ex) {
			logger.error("Não foi possível enviar o e-mail com a senha. Favor contactar o administrador do sistema.",ex);
			throw new SGIErrorException("Não foi possível gerar senha.");
		}
		return password;
	}

	@Override
	public Pessoa findPessoaByUsuario(Usuario usuario) throws SGIErrorException {
		return dao.<Pessoa> runNamedQuery("Pessoa.findPessaoByUsuario")
				.setParam("usuario", usuario)
				.getSingleResult();
	}

	@Override
	public PessoaFisica findPessoaFisicaByUsuario(Usuario usuario) throws SGIErrorException {
		return dao.<PessoaFisica> runNamedQuery("PessoaFisica.findByUsuario")
				.setParam("usuario", usuario)
				.getSingleResult();
	}

	@Override
	public String geraMD5(Usuario model) {
    	String message = model.getLogin() + DateUtil.format(new Date(), "YYYY-MM-DD");
		return MD5Util.generate(message);
	}

	@Override
	public List<Usuario> findAllByActive(Integer active) throws SGIException {
		return dao.<Usuario> runNamedQuery("Usuario.findAllByActive")
				.setParam("active", active)
					.getResultList();
	}

	@Override
	public Usuario findByLogin(String login) throws SGIException {
		return dao.<Usuario> runNamedQuery("Usuario.findAllByLogin")
				.setParam("login", login)
				.setParam("active", 1)
					.getSingleResult();
	}

	@Override
	public void evictUsuarioCache(Object primaryKey) throws SGIException {
		dao.getEntityManager().getEntityManagerFactory().getCache()
				.evict(Usuario.class, primaryKey);
	}

	@Override
	public void evictUserCache(Object primaryKey) {
		Persistence.createEntityManagerFactory("xfweb").getCache()
				.evict(User.class, primaryKey);
	}
	
	@Override
	public Usuario findByUser(User user) throws SGIException {
		if (user != null) {
			return dao.findById(Usuario.class, user.getPkUser());			
		}
		return null;
	}

	@Override
	public Usuario save(Usuario model) throws SGIException, ConstraintViolationException {
		return super.save(model);
	}

	@Override
	public Usuario setupUsuarioPessoa(Pessoa pessoa) throws SGIException {
		Usuario usuario = new Usuario();
		usuario.setActive(Usuario.ACTIVE);
		usuario.setAdministrator(Usuario.INACTIVE);
		usuario.setAdministradorAplicativoFiscalizacao(Usuario.INACTIVE);
		usuario.setBloqueado(Usuario.BLOQUEADO_NO);
		usuario.setDescription("Usuário gerado automaticamente pelo cadastro de pessoas.");
		
		String password = geraSenha();
		usuario.setClearTextPassword(password);
		usuario.setPassword(password);
		usuario.setChangePassword(Usuario.CHANGEPASSWORD_YES);

		updateUsuarioPessoa(pessoa, usuario);

		return usuario;
	}

	@Override
	public void updateUsuarioPessoa(Pessoa pessoa, Usuario usuario) {
		if (pessoa != null) {
			// Definições da pessoa
			usuario.setName(pessoa.getNomePessoa());
			usuario.setEmail(pessoa.getEmail());
			// Especificidades de pessoa física
			if (TipoPessoa.FISICA.equals(pessoa.getTipo())) {
				usuario.setLogin(((PessoaFisica)pessoa).getNumeroIdentificacao().replaceAll("\\D+", ""));
				usuario.setGroup(grupoBO.findGrupoPessoaFisica());
				usuario.setModule(dao.<Modulo> runNamedQuery("Modulo.findModuleByCode")
													.setParam("code", XContext.VariableModule.getVariableByName("FLORESTAL.CONTEXTO.PF"))
														.getSingleResult());
			}
			// Especificidades de pessoa jurídica
			if (TipoPessoa.JURIDICA.equals(pessoa.getTipo())) {
				usuario.setLogin(((PessoaJuridica)pessoa).getNumeroIdentificacao().replaceAll("\\D+", ""));
				usuario.setGroup(grupoBO.findGrupoPessoaJuridica());
				usuario.setModule(dao.<Modulo> runNamedQuery("Modulo.findModuleByCode")
						.setParam("code",XContext.VariableModule.getVariableByName("FLORESTAL.CONTEXTO.PJ"))
							.getSingleResult());
			}

			if (TipoPessoa.TECNICO.equals(pessoa.getTipo())) {
				usuario.setLogin(((PessoaFisica)pessoa).getNumeroIdentificacao().replaceAll("\\D+", ""));
				usuario.setGroup(grupoBO.findGrupoPessoaFisica());
				usuario.setModule(dao.<Modulo> runNamedQuery("Modulo.findModuleByCode")
						.setParam("code",XContext.VariableModule.getVariableByName("FLORESTAL.CONTEXTO.TC"))
						.getSingleResult());
			}



		}
	}


}

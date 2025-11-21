package br.gov.ms.imasul.siriema.bo;

import java.util.Date;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.enterprise.inject.Default;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;

import br.gov.ms.imasul.siriema.domain.EstadoCivil;
import br.gov.ms.imasul.siriema.domain.SituacaoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.Grupo;
import br.gov.ms.imasul.siriema.entity.GrupoAlternativo;
import br.gov.ms.imasul.siriema.entity.Modulo;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PropriedadesTecnico;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

import javax.persistence.TemporalType;
import java.util.Collections;

/**
 * @author Helton M. Leite
 * @since 09/05/2012
 * @version 1.0
 */
@Default
@Local(IPessoaFisicaBO.class)
@Stateless(name="PessoaFisicaBO")
public class PessoaFisicaBO extends BaseBO<PessoaFisica> implements IPessoaFisicaBO {

	@EJB IPessoaBO pessoaBO;
	@EJB IUsuarioBO usuarioBO;
	@EJB ITecnicoBO tecnicoBO;

	public java.util.List<PessoaFisica> findByPassaporteAndData(String numero, java.util.Date data) {
		if (numero == null || numero.trim().isEmpty() || data == null) {
			return Collections.emptyList();
		}
		try {
			return dao.getEntityManager()
					.createQuery(
							"SELECT p FROM PessoaFisica p " +
									"WHERE p.passaporte = :n AND p.dataPassaporte = :d", PessoaFisica.class)
					.setParameter("n", numero.trim())
					.setParameter("d", data, TemporalType.DATE)
					.setMaxResults(50)
					.getResultList();
		} catch (Exception e) {
			// mantém padrão do projeto para exceção
			throw new br.gov.ms.sgi.crud.exception.SGIErrorException(e.getMessage());
		}
	}

	public java.util.List<PessoaFisica> findByPassaporteLike(String partial) {
		if (partial == null || partial.trim().isEmpty()) {
			return Collections.emptyList();
		}

		try {
			return dao.getEntityManager()
					.createQuery(
							"SELECT p FROM PessoaFisica p " +
									"WHERE p.passaporte LIKE :n " +
									"ORDER BY p.nome", PessoaFisica.class)
					.setParameter("n", "%" + partial.trim() + "%")
					.setMaxResults(50)
					.getResultList();
		} catch (Exception e) {
			throw new br.gov.ms.sgi.crud.exception.SGIErrorException(e.getMessage());
		}
	}


	@Override
	public List<PessoaFisica> autoComplete(String numeroIdentificacao) throws SGIException, Exception {
		if (numeroIdentificacao != null && !numeroIdentificacao.isEmpty()) {
			return this.dao.<PessoaFisica> runNamedQuery("PessoaFisica.findAllByCPF")
					.setParam("cpf", numeroIdentificacao)
					.getResultList();
		} else {
			throw new SGIWarnException("Favor informar o número de identificação para a consulta.");
		}
	}

	@Override
	public PessoaFisica findByPassaporte(String passaporte) throws SGIException, Exception {
		try {
			return this.dao.<PessoaFisica> runNamedQuery("PessoaFisica.findAllByPassaporte")
					.setParam("passaporte", passaporte)
					.getSingleResult();
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 *
	 */
	@Override
	public PessoaFisica findByDocumento(String documento) throws SGIException, Exception {
		try {
			return this.dao.<PessoaFisica> runNamedQuery("PessoaFisica.findByDocumento")
					.setParam("documento", documento)
					.getSingleResult();
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 *
	 */
	private TipoIdentificacaoPessoa getTipoIdentificacaoPessoa(PessoaFisica model){
		TipoIdentificacaoPessoa tipoIdentificacaoPessoa = null;
		if (model.getCpf() != null) {
			tipoIdentificacaoPessoa = TipoIdentificacaoPessoa.CPF;
		} else {
			tipoIdentificacaoPessoa = TipoIdentificacaoPessoa.PASSAPORTE;
		}
		return tipoIdentificacaoPessoa;
	}

	/**
	 * Validando método save, assegurando que os valores preenchidos sigam as regras de negócio
	 *
	 * @param pessoaFisica
	 * @throws SGIException
	 */
	private void validateSave(PessoaFisica model) throws SGIException, Exception {

		PessoaFisica that = findByDocumento(model.getNumeroIdentificacao());
		if (that != null && !that.equals(model)) {
			throw new SGIWarnException(
					"Já existe um cadastro utilizando o número de identificação [" + model.getNumeroIdentificacao() + "].");
		}
		//validação para a data de nascimento não pode ser superior a data atual
		if(model.getDataNascimento() != null && model.getDataNascimento().after(new Date())){
			throw new SGIErrorException("A data de nascimento não é válida.");
		}
		//Caso seja preenchido o Número do Conselho Profissional sem selecioná-lo
		if(model.getNumeroConselhoProfissional() != null && !model.getNumeroConselhoProfissional().isEmpty() && model.getConselhoProfissional() == null){
			throw new SGIErrorException("Informe o Conselho Profissional.");
		}
		//Caso seja preenchido o Número do Conselho Profissional sem selecionar o estado
		if(model.getNumeroConselhoProfissional() != null && !model.getNumeroConselhoProfissional().isEmpty() && model.getEstadoEmissorConselhoProfissional() == null){
			throw new SGIErrorException("Informe o Estado do Conselho Profissional.");
		}
		if(model.getEmailAlternativo() != null && model.getEmailAlternativo().trim().isEmpty()){
			model.setEmailAlternativo(null);
		}

	}

	/**
	 * Método responsável pela inicialização das variáveis e configuração,
	 * assegurando que elas tenham os valores corretos para a chamada do save
	 *
	 * @param model
	 */
	private void setupSave(PessoaFisica model) {
		if (!model.isPersistent()) {
			model.setTipo(TipoPessoa.FISICA);
			model.setStatus(SituacaoPessoa.PENDENTE);
			model.setDataCadastro(new Date());
		}
		if (getTipoIdentificacaoPessoa(model).equals(TipoIdentificacaoPessoa.CPF)) {
			model.setPassaporte(null);
			model.setDataPassaporte(null);
		} else {
			model.setCpf(null);
		}
	}

	@Override
	@Audited
	public PessoaFisica save(PessoaFisica model) throws SGIException {
		try {
			// Inicializando / manipulando atributos
			setupSave(model);

			// Persistência da entidade e relações
			validateSave(model);

			saveConjuge(model);

			model = super.save(model);

			// Criação do usuário associado ao cadastro
			if (model.getUser() == null) {
				model.setUser(usuarioBO.setupUsuarioPessoa(model));
				// Atualização dos dados do usuário pelo cadastro
			} else {
				model.getUser().setName(model.getNomePessoa());
				model.getUser().setEmail(model.getEmail());
			}

			return model;

		} catch (ConstraintViolationException e) {
			for (ConstraintViolation<?> violation : e.getConstraintViolations()) {
				throw new SGIErrorException(violation.getMessage() + " ["+violation.getInvalidValue()+"]");
			}
			throw new SGIErrorException(e.getMessage());


		} 	catch (Exception e) {
			e.printStackTrace();
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}

	}

	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public void saveConjuge(PessoaFisica model) {
		if(model.getEstadoCivil() != null && model.getEstadoCivil().equals(EstadoCivil.CASADO)) {
			if(model.getConjuge() != null){
				model.setConjuge(setupConjuge(model));
			} else {
				throw new SGIErrorException("Cônjuge - Preenchimento Obrigatório");
			}

			if (model.getNumeroIdentificacao().equals(model.getConjuge().getNumeroIdentificacao())){
				throw new SGIErrorException(" CPF do conjugê não pode ser igual ao da pessoa que está sendo cadastrada."
						+ " Por favor, corrija o CPF do conjugê para prosseguir com o cadastro.");
			}
			if(model != null){
				if(!model.isPersistent()){
					model = savePessoaConjuge(model);
				}
			}
		}
	}

	@Override
	@Audited
	public PessoaFisica saveSemUsuario(PessoaFisica model) throws SGIException {
		try {
			if (!model.isPersistent()) {
				model.setTipo(TipoPessoa.FISICA);
				model.setStatus(SituacaoPessoa.PENDENTE);
				model.setDataCadastro(new Date());
				model.setPassaporte(null);
				model.setDataPassaporte(null);
			}

			validateSave(model);

			model = super.save(model);
			return model;

		} catch (ConstraintViolationException e) {
			for (ConstraintViolation<?> violation : e.getConstraintViolations()) {
				throw new SGIErrorException(violation.getMessage() + " ["+violation.getInvalidValue()+"]");
			}
			throw new SGIErrorException(e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	private PessoaFisica setupConjuge(PessoaFisica model){
		PessoaFisica conjuge = model.getConjuge();
		if(conjuge != null){
			if(!conjuge.isPersistent()){
				conjuge = savePessoaConjuge(conjuge);
			}
			if(conjuge.getUser() == null){
				conjuge.setUser(usuarioBO.setupUsuarioPessoa(conjuge));
				/**
				 * Bloqueio do serviço de envio de email - sprint 10 - em 08/04/2025.
				 */
				/*
				sendMail(conjuge);
				 */
			}


		}
		return conjuge;
	}

	private PessoaFisica savePessoaConjuge(PessoaFisica conjuge) {
		return super.save(conjuge);
	}

	/**
	 * Método responsável pelo envio de e-mail ao Usuário e à GRF após o cadastro.
	 *
	 * @param pessoaFisica
	 */
	public void sendMail(PessoaFisica pessoaFisica) throws SGIInfoException {
		//Enviando email para o usuário
		try{
			usuarioBO.sendMail(pessoaFisica.getUser());
			pessoaBO.sendMailGrf(pessoaFisica.getNome(), pessoaFisica.getNumeroIdentificacao());
		} catch(SGIException e){
			throw new SGIInfoException(e.getMessage());
		} catch (Exception e){
			throw new SGIInfoException("Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha.");
		}
	}

	/**
	 * Método responsável pelo reenvio da senha do usuário
	 */
	public void reenviaSenha(PessoaFisica pessoaFisica) throws SGIInfoException {
		try{

			if (pessoaFisica.getUser() == null) {
				pessoaFisica.setUser(usuarioBO.setupUsuarioPessoa(pessoaFisica));
				pessoaFisica = super.save(pessoaFisica);
			}

			usuarioBO.reenviaSenha(pessoaFisica.getUser());

		}catch(SGIException e){
			throw new SGIInfoException(e.getMessage());
		}catch (Exception e){
			throw new SGIInfoException("Não foi possível enviar o e-mail com a senha. Favor contactar o administrador do sistema.");
		}
	}

	public PessoaFisica criarTecnico(PessoaFisica pessoaFisica,
									 CentroInformacao centroInformacao, Grupo grupo, String matricula)
			throws SGIErrorException, SGIInfoException, SGIWarnException {

		// Validações
		if (grupo == null || !grupo.isPersistent()) {
			throw new SGIWarnException("É necessário escolher um novo grupo para conversão do técnico.");
		}
		if (centroInformacao == null || !centroInformacao.isPersistent()) {
			throw new SGIWarnException("É necessário escolher um centro de informação para conversão do técnico.");
		}
		try {
			try {
				PropriedadesTecnico propTecnico = new PropriedadesTecnico(centroInformacao, matricula);;
				pessoaFisica.setTipo(TipoPessoa.TECNICO);
				pessoaFisica.setPropriedadesTecnico(propTecnico);
				super.save(pessoaFisica);
			} catch (Exception e) {
				throw new SGIErrorException("Ocorreu uma falha de sistema ao criar técnico.");
			}
			// Redefine o grupo do usuário
			try {
				Modulo module = dao.<Modulo>runNamedQuery("Modulo.findRootModule").getSingleResult();
				Usuario usuario = pessoaFisica.getUser();
				usuario.setModule(module);
				usuario = usuarioBO.save(usuario);
				usuario.getGrupoAlternativos().add(new GrupoAlternativo(usuario, grupo));
				usuarioBO.evictUserCache(usuario.getId());
			} catch (SGIException e) {
				logger.error("Ocorreu uma falha de sistema ao redefinir a permissão do técnico.",e);
				throw new SGIErrorException("Ocorreu uma falha de sistema ao redefinir a permissão do técnico.");
			}
		} catch (SGIException e) {
			throw new SGIErrorException(e.getMessage());
		} catch (Exception e) {
			logger.error("Ocorreu uma falha de sistema ao redefinir a permissão do técnico.",e);
			throw new SGIErrorException("Este cadastro não é elegível para conversão do técnico.");
		}
		return pessoaFisica;
	}

	@Override
	public PessoaFisica findByCPF(String cpf) throws SGIException {
		try {
			return this.dao.<PessoaFisica> runNamedQuery("PessoaFisica.findByCPF")
					.setParam("cpf", cpf).getSingleResult();
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public List<PessoaFisica> findAllByTipo(TipoPessoa tipoPessoa) throws SGIException{
		try {
			return dao.<PessoaFisica> runNamedQuery("PessoaFisica.findAllByTipo")
					.setParam("tipo", tipoPessoa)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Long countAllByTipo(TipoPessoa tipoPessoa) throws SGIException{
		try {
			return (Long) dao.getEntityManager().createNamedQuery("PessoaFisica.countAllByTipo")
					.setParameter("tipo", tipoPessoa)
					.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<PessoaFisica> findAllByTipo(TipoPessoa tipoPessoa, Integer startingAt, Integer maxPerPage) throws SGIException{
		try {
			return dao.<PessoaFisica> runNamedQuery("PessoaFisica.findAllByTipo")
					.setParam("tipo", tipoPessoa)
					.setFirstResult(startingAt)
					.setMaxResults(maxPerPage)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public boolean validarCPF(PessoaFisica pessoa) throws SGIException {
		boolean valido = true;
		try {
			validateConstraints(pessoa);
			return valido;
		} catch (ConstraintViolationException e) {
			for (ConstraintViolation<?> violation : e.getConstraintViolations()) {
				if(violation.getPropertyPath().toString().equals("cpf")){
					valido = false;
				} else {
					valido = true;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
		return valido;
	}

	@Override
	public PessoaFisica findByIdFetchContatos(Integer id) throws SGIException {
		if (id == null) return null;
		try {
			List<PessoaFisica> lista = dao.getEntityManager()
					.createQuery(
							"SELECT DISTINCT p " +
									"FROM PessoaFisica p " +
									"LEFT JOIN FETCH p.pessoaEnderecoCorrespondencias pec " +
									"WHERE p.id = :id", PessoaFisica.class)
					.setParameter("id", id)
					.getResultList();

			return lista.isEmpty() ? null : lista.get(0);

		} catch (Exception e) {
			// mantém o padrão do projeto
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}

	}
}
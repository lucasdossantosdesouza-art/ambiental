package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.domain.SituacaoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoRelacaoPessoa;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

/**
 * @author lcmaia
 */
@Default
@Local(IPessoaJuridicaBO.class)
@Stateless(name="PessoaJuridicaBO")
public class PessoaJuridicaBO extends BaseBO<PessoaJuridica> implements IPessoaJuridicaBO {

	@EJB IPessoaBO pessoaBO;
	@EJB IUsuarioBO usuarioBO;
	@EJB IProcessoAdministrativoBO processoAdministrativoBO;
	@EJB IProcessoAdministrativoParticipeBO processoAdministrativoParticipeBO;
	@Inject PapelBO papelBO;

	@Inject @PessoaLoggedIn IPessoa pessoaLoggedIn;
	
	@Override
	public List<PessoaJuridica> autoComplete(String numeroIdentificacao) throws SGIException, Exception {
		if (numeroIdentificacao != null && !numeroIdentificacao.isEmpty()) {
			return dao.<PessoaJuridica> runNamedQuery("PessoaJuridica.findAllByCNPJ")
					.setParam("cnpj", numeroIdentificacao)
						.getResultList();
		} else {
			throw new SGIWarnException("Favor informar o número de identificação para a consulta.");
		}
	}
	
	/**
	 * 
	 */
	@Override
	public PessoaJuridica findByDocumento(String documento) throws SGIException, Exception {
		try {
			return this.dao.<PessoaJuridica> runNamedQuery("PessoaJuridica.findByDocumento")
						.setParam("documento", documento)
							.getSingleResult();
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 *
	 */
	@Override
	public List<RelacaoPessoa> getRelacaoPessoasByTipo(Pessoa model, EnumSet<TipoRelacaoPessoa> tipoRelacaoPessoaSet) throws SGIException {
		try {
			return dao.<RelacaoPessoa> runNamedQuery("RelacaoPessoa.findAllByPessoaAndTipoRelacao")
						.setParam("pessoa", model)
						.setParam("tipoRelacaoPessoa", tipoRelacaoPessoaSet)
							.getResultList();
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 *
	 */
	@Override
	public List<RelacaoPessoa> getRelacaoPessoas(Pessoa model) throws SGIException {
		try {
			return getRelacaoPessoasByTipo(model, EnumSet.allOf(TipoRelacaoPessoa.class));
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 *
	 */
	private void deleteRepresentantes(Pessoa model) throws SGIException {
		List<RelacaoPessoa> representantes = getRelacaoPessoasByTipo(model, EnumSet.of(TipoRelacaoPessoa.REPRESENTANTE_LEGAL));
		try {
			dao.deleteFromList(representantes);			
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		} finally {
			model.getRelacaoPessoas().removeAll(representantes);			
		}
	}
	
	/**
	 *
	 */
	private void insertRepresentantes(Pessoa model, List<RelacaoPessoa> list) throws SGIException {
		deleteRepresentantes(model);

		for (RelacaoPessoa item : list) {
			validateAddRelacaoPessoa(item, model.getRelacaoPessoas());
			item.setRepresentado(model);
	        if (!model.getRelacaoPessoas().contains(item)) {
	        	model.getRelacaoPessoas().add(item);
	        }
		}
	}
	
	/**
	 * Valida a adição (não adiciona) de uma nova variável na lista
	 * @param income Variável a ser verificada
	 * @param list Lista que receberá a variável
	 * @throws SGIException
	 */
	@Override
	public void validateAddRelacaoPessoa(RelacaoPessoa income, List<RelacaoPessoa> list) throws SGIException {
		// Uma mesma Pessoa não pode estar cadastrada mais de uma vez na lista
		for (RelacaoPessoa added : list) {
			if (added.getRepresentante().equals(income.getRepresentante())) {
				throw new SGIWarnException("A pessoa selecionada já está associada como representante.");
			}
		}
	}

	/**
	 * Validando método save, assegurando que os valores preenchidos sigam as regras de negócio
	 *
	 * @param model
	 * @throws Exception 
	 */
	private void validateSave(PessoaJuridica model, List<PessoaRamoAtividade> ramosAtividade, List<RelacaoPessoa> relacaoPessoas) throws SGIException, Exception{

		PessoaJuridica that = findByDocumento(model.getNumeroIdentificacao());
		if (that != null && !that.equals(model)) {
			throw new SGIWarnException(
					"Já existe um cadastro utilizando o número de identificação [" + model.getNumeroIdentificacao() + "].");
		}

		//so deve verificar os campos abaixo caso seja um cadastro externo
		if (pessoaLoggedIn == null || !pessoaLoggedIn.getTipo().equals(TipoPessoa.TECNICO)) {
			//Verificando a lista de Representantes Legais
			if (relacaoPessoas == null || relacaoPessoas.isEmpty()) {
				throw new SGIErrorException("Informe pelo menos um Representante Legal.");
			}
			// Verificando a lista de Ramo de Atividade
			if (ramosAtividade == null || ramosAtividade.isEmpty()) {
				throw new SGIErrorException("Informe pelo menos um Ramo de Atividade.");
			}
		}
		//Caso a empresa seja nacional, nacionalidade deve ser brasileira
		if (getTipoIdentificacaoPessoa(model).equals(TipoIdentificacaoPessoa.CNPJ)
				&& (!model.getNacionalidade().equalsIgnoreCase("BRASILEIRA")
						&& !model.getNacionalidade().equalsIgnoreCase("BRASILEIRO"))) {
			throw new SGIErrorException("Para este tipo de cadastro a nacionalidade deve ser preenchida como BRASILEIRA.");
		}
		//Validando a data de início da atividade
		if(model.getDataInicioAtividade() != null && model.getDataInicioAtividade().after(new Date())){
			throw new SGIErrorException("A Data de Início das Atividades informada não é válida.");
		}
	}

	/**
	 * Método responsável pela inicialização das variáveis e configuração,
	 * assegurando que elas tenham os valores corretos para a chamada do save
	 *
	 * @param model
	 */
	private void setupSave(PessoaJuridica model){
		if (!model.isPersistent()) {
			model.setTipo(TipoPessoa.JURIDICA);
			model.setStatus(SituacaoPessoa.PENDENTE);
			model.setDataCadastro(new Date());
		}
	}

	/**
	 * Método responsável pelo envio de e-mail ao Usuário e à GRF após o cadastro.
	 *
	 * @param model
	 */
	@Override
	public void sendMail(PessoaJuridica model) throws SGIInfoException{
		//Enviando email para o usuário
		try{
			usuarioBO.sendMail(model.getUser());
			pessoaBO.sendMailGrf(model.getRazaoSocial(), model.getNumeroIdentificacao());
		}catch(SGIException e){
			throw new SGIInfoException(e.getMessage());
		}catch (Exception e){
			throw new SGIInfoException("Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha.");
		}
	}

	/**
	 * Método responsável pelo reenvio da senha do usuário
	 */
	@Override
	public void reenviaSenha(PessoaJuridica model) throws SGIInfoException{
		try{
			if (model.getUser() == null) {
				model.setUser(usuarioBO.setupUsuarioPessoa(model));
				model = super.save(model);
			}

			usuarioBO.reenviaSenha(model.getUser());

		}catch(SGIException e){
			throw new SGIInfoException(e.getMessage());
		}catch (Exception e){
			throw new SGIInfoException("Não foi possível enviar o e-mail com a senha. Favor contactar o administrador do sistema.");
		}
	}
	
	/**
	 *
	 */
	private TipoIdentificacaoPessoa getTipoIdentificacaoPessoa(PessoaJuridica model){
		TipoIdentificacaoPessoa tipoIdentificacaoPessoa = null;
		if (model.getCnpj() != null) {
			tipoIdentificacaoPessoa = TipoIdentificacaoPessoa.CNPJ;
		} else {
			tipoIdentificacaoPessoa = TipoIdentificacaoPessoa.IDENTIFICACAO_ESTRANGEIRA;
		}
		return tipoIdentificacaoPessoa;
	}

	@Override
	public List<PessoaJuridica> findFiltered(Class<PessoaJuridica> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {
		String sql = "SELECT obj FROM " + clazz.getSimpleName() + " obj Where 1 = 1 ";
		
		try {

			sql += getSqlFiltered(filters);
			
			sql += " ORDER BY obj.razaoSocial DESC";
			
			TypedQuery<PessoaJuridica> query = dao.createQuery(sql, PessoaJuridica.class, new DefaultPaging(startingAt, maxPerPage));
			
			setParameterFiltered(filters, query);
			
			return query.getResultList();

		} catch (SGIException e) {
			e.printStackTrace();
		}

		return null;
	}

	private String getSqlFiltered(Map<String, Object> filters) {
		/**
		 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
		 */
		String sql = " AND ";
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "" && (!filter.getKey().toString().equals("tipoIdentificacaoPessoa"))) {
				if(filter.getKey().toString().equals("identificacaoPessoa") && filters.containsKey("tipoIdentificacaoPessoa")){
				//PESQUISA POR CNPJ / IDENTIFICAÇÃO ESTRANGEIRA DA PESSOA
					if(filters.get("tipoIdentificacaoPessoa").toString().equalsIgnoreCase("CNPJ")){
						sql += " obj.cnpj = :" + filter.getKey().toString().replace(".", "");
					}else if(filters.get("tipoIdentificacaoPessoa").toString().equalsIgnoreCase("IDENTIFICACAO_ESTRANGEIRA")){
						sql += " obj.identificacaoEstrangeira = :" + filter.getKey().toString().replace(".", "");
					}
				}else{
				//PESQUISA POR NOME FANTASIA E RAZAO SOCIAL
					sql += " obj." + filter.getKey().toString() + " like :" + filter.getKey().toString().replace(".", "");
				}
			}
		}
		
		return sql;
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
			Class<PessoaJuridica> clazz) throws ClassNotFoundException {

		try {
			String sql = "Select count(obj) from PessoaJuridica obj Where 1=1 ";
			sql += getSqlFiltered(filters);
			
			Query query = dao.createQuery(sql);

			setParameterFiltered(filters, query);
			
			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.debug(e);
		}
		return null;
	}
	
	private void setParameterFiltered(Map<String, Object> filters,
			Query query) {
		/**
		 *  Itera o HashMap para a definição dos parâmetros.
		 */
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "" && (!filter.getKey().toString().equals("tipoIdentificacaoPessoa"))) {
				if (filter.getKey().toString().equals("identificacaoPessoa")){
					query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
				}else{
					query.setParameter(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
				}
			}
		}
	}

	@Override
	@Audited
	public PessoaJuridica save(PessoaJuridica model,
			List<PessoaRamoAtividade> pessoaRamoAtividades,
			List<RelacaoPessoa> relacaoPessoas, List<Pessoa> antigosRepresentantes) throws SGIException {
		try {
			// Inicializando / manipulando atributos
			setupSave(model);
			
			// Validações
			validateSave(model, pessoaRamoAtividades, relacaoPessoas);
			
			// adiciona o novo Representante Legal a Lista de Partícipes do Processo com papel de Procurador
			addRepresentanteLegalPapelProcurador(model, relacaoPessoas, antigosRepresentantes);
			
			// Persistência da entidade e relações
			model = super.save(model);
			insertRepresentantes(model, relacaoPessoas);
			pessoaBO.insertPessoaRamoAtividades(model, pessoaRamoAtividades);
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
		} catch (SGIWarnException e) {
			throw new SGIWarnException(e.getMessage());
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	private void addRepresentanteLegalPapelProcurador(PessoaJuridica model, List<RelacaoPessoa> listRelacaoPessoa, List<Pessoa> antigosRepresentantes) {
		List<Pessoa> representantes = new ArrayList<Pessoa>();
		for(RelacaoPessoa relacaoPessoa : listRelacaoPessoa){
			if(relacaoPessoa.getTipoRelacaoPessoa().equals(TipoRelacaoPessoa.REPRESENTANTE_LEGAL))
				representantes.add(relacaoPessoa.getRepresentante());
		}
		for (ProcessoAdministrativo processoAdministrativo : processoAdministrativoBO.findProcessosByPessoaAndPapel(model,papelBO.getRequerente())) {
			processoAdministrativoParticipeBO.atualizaProcuradoresPj(processoAdministrativo, new ArrayList<Pessoa>(representantes), antigosRepresentantes, model);
		}
		
	}

	@Override
	public List<Pessoa> getRepresentantesLegais(Pessoa representado) throws SGIException {
		try {
			List<Pessoa> representantesLegais = new ArrayList<Pessoa>();
			for (RelacaoPessoa item : getRelacaoPessoasByTipo(representado, EnumSet.of(TipoRelacaoPessoa.REPRESENTANTE_LEGAL))) {
				representantesLegais.add(item.getRepresentante());
			}
			return representantesLegais;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public NaturezaJuridica findNaturezaJuridicaBySigla(String sigla){
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("sigla", sigla);
		
		return dao.findOneByFilter(NaturezaJuridica.class, filters);
	}
	
	@Override
	public List<PessoaJuridica> findByRepresentanteAndNaturezaJuridica(Pessoa pessoa) {
		try {
			return dao
					.<PessoaJuridica> runNamedQuery(
							"PessoaJuridica.findByRepresentanteAndNaturezaJuridica")
					.setParam("representante", pessoa).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public PessoaJuridica save(PessoaJuridica model, List<RelacaoPessoa> relacaoPessoas, List<Pessoa> antigosRepresentantes) throws SGIException {
		try {
			// Inicializando / manipulando atributos
			setupSave(model);

			// adiciona o novo Representante Legal a Lista de Partícipes do Processo com papel de Procurador
			addRepresentanteLegalPapelProcurador(model, relacaoPessoas, antigosRepresentantes);

			// Persistência da entidade e relações
			model = super.save(model);
			insertRepresentantes(model, relacaoPessoas);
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
		} catch (SGIWarnException e) {
			throw new SGIWarnException(e.getMessage());
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

}
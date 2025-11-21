/**
 *
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.Date;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;

import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.domain.SituacaoPessoa;
import br.gov.ms.imasul.siriema.domain.SituacaoRegimeEspecial;
import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.GrupoAlternativo;
import br.gov.ms.imasul.siriema.entity.Modulo;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PessoaRamoAtividade;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

/**
 * @author Helton M. Leite
 * @since 09/05/2012
 * @version 1.0
 */
@Default
@Local(ITecnicoBO.class)
@Stateless(name="TecnicoBO")
public class TecnicoBO extends BaseBO<PessoaFisica> implements ITecnicoBO {

	@EJB
	private IPessoaBO pessoaBO;
	@EJB
	private IUsuarioBO usuarioBO;

	@Inject GrupoBO grupoBO;

	@Override
	@Audited
	public PessoaFisica save(PessoaFisica tecnico, List<PessoaRamoAtividade> pessoaRamoAtividades, TipoIdentificacaoPessoa tipoIdentificacaoPessoa) throws SGIException {
		//Inicializando / manipulando variáveis
		setupSave(tecnico);

		validateSave(tecnico, pessoaRamoAtividades, tipoIdentificacaoPessoa);

		tecnico.setCidade(tecnico.getMunicipio().getNome());

		//INSERÇÃO
		tecnico = super.save(tecnico);

		if (tecnico.getUser() == null) {
			tecnico.setUser(usuarioBO.setupUsuarioPessoa(tecnico));
		}

		if (tecnico.getUser() != null) {
			usuarioBO.updateUsuarioPessoa(tecnico, tecnico.getUser());
		}

		return tecnico;
	}


	@Override
	public List<PessoaFisica> autoCompleteByNome(String nome) throws SGIException, Exception {
		if (nome != null && nome.length() > 0 && !nome.equals("")) {
			return this.dao.<PessoaFisica>runNamedQuery("PessoaFisica.findAllByNomeAndTipo")
					.setParam("nome", "%" + nome + "%")
					.setParam("tipo", TipoPessoa.TECNICO)
					.getResultList();
		} else {
			throw new SGIException("Técnico não encontrado!", Level.WARNING);
		}
	}

	/**
	 * Método responsável pelo envio de e-mail ao Usuário e à GRF após o cadastro.
	 *
	 * @param model
	 */
	public void sendMail(PessoaFisica model) throws SGIInfoException{
		//Enviando email para o usuário
		try{
			usuarioBO.sendMail(model.getUser());
			pessoaBO.sendMailGrf(model.getNome(), model.getNumeroIdentificacao());
		}catch(SGIException e){
			throw new SGIInfoException(e.getMessage());
		}catch (Exception e){
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha.",
							""));
			throw new SGIInfoException("Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha.");
		}
	}

	/**
	 * Método responsável pelo reenvio da senha do usuário
	 */
	public void reenviaSenha(PessoaFisica model) throws SGIInfoException{
		try{
			usuarioBO.reenviaSenha(model.getUser());
		}catch(SGIException e){
			throw new SGIInfoException(e.getMessage());
		}catch (Exception e){
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Não foi possível enviar o e-mail com a senha. Favor contactar o administrador do sistema.",
							""));
			throw new SGIInfoException("Não foi possível enviar o e-mail com a senha. Favor contactar o administrador do sistema.");
		}
	}

	public void destituirTecnico(PessoaFisica model) throws SGIInfoException{
		try{
			model.getPropriedadesTecnico().setCentroInformacao(null);
			model.getPropriedadesTecnico().setMatricula(null);
			model.setTipo(TipoPessoa.FISICA);
			super.save(model);

			try {
				Modulo modulo = dao.<Modulo> runNamedQuery("Modulo.findModuleByCode")
						.setParam("code",XContext.VariableModule.getVariableByName("FLORESTAL.CONTEXTO.PF"))
						.getSingleResult();
				Usuario usuario = model.getUser();
				usuario.setModule(modulo);

				usuario.getGrupoAlternativos().clear();
				dao.deleteCollection(usuario, GrupoAlternativo.class);

				usuarioBO.save(usuario);
				usuarioBO.evictUserCache(usuario.getId());
			} catch (SGIException e) {
				logger.error("Ocorreu uma falha de sistema ao redefinir a permissão do técnico.", e);
				throw new SGIErrorException("Ocorreu uma falha de sistema ao redefinir a permissão do técnico.");
			}
		} catch (SGIException e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Erro: "+e.getMessage(),
							""));
			throw new SGIInfoException(e.getMessage());
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Não foi possível realizar a operação. Favor contactar o administrador do sistema. ",
							""));
			throw new SGIInfoException("Não foi possível realizar a operação. Favor contactar o administrador do sistema.");
		}
	}

	/**
	 * Validando método save, assegurando que os valores preenchidos sigam as regras de negócio
	 *
	 * @param model
	 * @throws SGIException
	 */
	private void validateSave(PessoaFisica model, List<PessoaRamoAtividade> ramosAtividade, TipoIdentificacaoPessoa tipoIdentificacaoPessoa) throws SGIException{

		if ((model.getNome() == null) || (model.getNome().equals(""))) {
			throw new SGIErrorException("Informe o Nome.");
		}
		if ((tipoIdentificacaoPessoa == null) || (tipoIdentificacaoPessoa.getId() < 0) || (tipoIdentificacaoPessoa.getId() > 2)) {
			throw new SGIErrorException("Informe o Tipo de Pessoa.");
		}
		if ((tipoIdentificacaoPessoa.getId() == 0) && ((model.getCpf() == null) || (model.getCpf().equals("")))) {
			throw new SGIErrorException("Informe o CPF.");
		}
		if ((tipoIdentificacaoPessoa.getId() == 1) && ((model.getPassaporte() == null) || (model.getPassaporte().equals("")))) {
			throw new SGIErrorException("Informe o Passaporte.");
		}
		if ((model.getSexo() == null) || (model.getSexo().equals(""))) {
			throw new SGIErrorException("Informe o Sexo.");
		}
		if ((model.getEstadoCivil() == null) || (model.getEstadoCivil().equals(""))) {
			throw new SGIErrorException("Informe o Estado Civil.");
		}
		if ((model.getDataNascimento() == null) || (model.getDataNascimento().equals(""))) {
			throw new SGIErrorException("Informe a Data de Nascimento.");
		}
		if ((model.getNacionalidade() == null) || (model.getNacionalidade().equals(""))) {
			throw new SGIErrorException("Informe a Nacionalidade.");
		}
		if ((model.getEmail() == null) || (model.getEmail().equals(""))) {
			throw new SGIErrorException("Informe o E-mail.");
		}
		if ((model.getEndereco() == null) || (model.getEndereco().equals(""))) {
			throw new SGIErrorException("Informe o Endereço.");
		}
		if ((model.getCep() == null) || (model.getCep().equals(""))) {
			throw new SGIErrorException("Informe o CEP.");
		}


		//Verificando a lista
		if (ramosAtividade == null || ramosAtividade.isEmpty()) {
			throw new SGIErrorException("Informe pelo menos um Ramo de Atividade.");
		}
		//Caso a pessoa tenha informado o RG, verifica se a pessoa informou o órgão emissor e estado emissor
		if(model.getRg() != null && !model.getRg().isEmpty()){
			if(model.getOrgaoEmissor() == null || model.getOrgaoEmissor().isEmpty()){
				throw new SGIErrorException("Ao informar o RG, o órgão emissor também deve ser preenchido.");
			}
			if(model.getEstadoEmissor() == null){
				throw new SGIErrorException("Ao informar o RG, o estado emissor também deve ser preenchido.");
			}
		}
		//Verifica se o CPF já está cadastrado
		if(model.getCpf() != null && !model.getCpf().isEmpty()){
			List<PessoaFisica> lista = (List<PessoaFisica>) dao.findAllUnique(PessoaFisica.class, "cpf", ((Object)model.getCpf()));
			if(lista != null && lista.size() > 0  && lista.get(0).getId() != model.getId()) {
				throw new SGIException("O CPF informado já está cadastrado.", SGIException.Level.ERROR);
			}
		}
		//Verifica se o Passaporte já está cadastrado
		if(model.getPassaporte() != null && !model.getPassaporte().isEmpty()){
			List<PessoaFisica> lista = (List<PessoaFisica>) dao.findAllUnique(PessoaFisica.class, "passaporte", ((Object)model.getPassaporte()));
			if(lista != null && lista.size() > 0  && lista.get(0).getId() != model.getId()) {
				throw new SGIException("O Número do passaporte informado já está cadastrado.", SGIException.Level.ERROR);
			}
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
	private void setupSave(PessoaFisica model){

		model.setTipo(TipoPessoa.TECNICO);
		model.setStatus(SituacaoPessoa.ATIVA);
		model.setDataCadastro(new Date());

		/**
		 * Regime pagamento TMF - O tecnico nao precisa entao nao solicitara nunca
		 */
		model.setStatusRegimeEspecial(SituacaoRegimeEspecial.NAO_SOLICITADO);
		model.setPeriodoRegimeEspecial(0);
		model.setPeriodoPagamentoRegimeEspecial(0);
	}

	@Override
	public List<PessoaFisica> getAllByCentroInformacao(CentroInformacao ci) {
		try {
			return dao.<PessoaFisica>runNamedQuery("PessoaFisica.findAllTecnicosByCentroInformacao").setParam("centroInformacao", ci).getResultList();
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Erro: "+e.getMessage(),
							""));
			e.printStackTrace();
			throw new SGIException("Ocorreu um erro ao localizar os técnicos desse Setor.", SGIException.Level.ERROR);
		}
	}


	@Override
	public List<PessoaFisica> findAllTecnicosAtivos() {
		try {
			return dao.<PessoaFisica>runNamedQuery("PessoaFisica.findAllByTipoAndStatus")
					.setParam("tipo", TipoPessoa.TECNICO)
					.setParam("status", SituacaoPessoa.ATIVA)
					.getResultList();
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Erro: "+e.getMessage(),
							""));
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
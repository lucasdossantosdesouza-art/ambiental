package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Pessoa.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa uma pessoa, com os dados básicos. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Marcela Lima
 * @version 1.0
 * @see RelacaoPessoa
 * @see PessoaAtividade
 * @see Municipio
 * @see RelacaoPessoa
 * @see PessoaImovel
 */

@Entity
@Table( name = "f_pessoa" )
@Inheritance( strategy = InheritanceType.SINGLE_TABLE )
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.INTEGER)
@NamedQueries( {
		@NamedQuery( name = "findPessoaByUser", query = " Select p From Pessoa p Where "
				+ " p.user.pkUser = :fkUser" ),
		@NamedQuery( name = "findPessoaByCpf", query = " Select p From PessoaFisica p Where "
				+ " p.cpf = :Cpf" ),
		@NamedQuery( name = "listaEmail", query = " Select p.email From Pessoa p Where p.pkPessoa > :pkPessoa group by p.email" ),
		@NamedQuery( name = "Pessoa.getCarimboEletronicoDestinatariosVigentes", query = "Select ce From CarimboEletronico ce "
				+ " Where ce.entidadeDestinatario.pkPessoa = :pkPessoa "
				+ "   and ce.dataEmissao >= :ultimaRevalidacao "
				+ " order by ce.entidadeDestinatario.pkPessoa " ) } )
public abstract class Pessoa implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2987107868037218105L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkPessoa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = User.class )
	@JoinColumn( name = "fkUser" )
	private User user;
	/**
	 * Representa o status a pessoa.
	 */
	@Column(name = "status")
	private Integer status;
	/**
	 * Representa o status em que a pessoa está autorizada a acessar o sistema e realizar
	 * movimentações em suas contas correntes florestais.
	 */
	public static final int ATIVA = 1;
	/**
	 * Representa o status da pessoa no processo de cadastramento do RAF onde a taxa foi
	 * paga, mas sua solicitação ainda não foi aprovada por um técnico da SEMA.
	 */
	public static final int PENDENTE = 2;
	/**
	 * Representa o primeiro status da pessoa no processo de cadastramento do RAF.
	 * Significa que a pessoa se cadastrou, mas ainda não pagou a taxa..
	 */
	public static final int INADIMPLENTE = 0;
	/**
	 * Representa o status da pessoa no processo de cadastramento do RAF onde sua
	 * solicitação foi analisada por um técnico da SEMA, que identificou pendências. As
	 * pendências estarão listadas no processo que gerou o RAF..
	 */
	public static final int NOTIFICADA = 3;
	/**
	 * Representa o status da pessoa quando está suspensa temporariamente de suas
	 * atividades florestais. Neste status, a pessoa não tem permissão para acessar o
	 * sistema..
	 */
	public static final int SUSPENSA = 4;
	/**
	 * Representa o status da pessoa quando a data de validade de seu RAF expirou e não
	 * foi efetuada a revalidação.
	 */
	public static final int CAF_VENCIDO = 5;
	/**
	 * Representa o tipo da pessoa.
	 */
	@Column(name = "tipo")
	private Integer tipo;
	/**
	 * Representa o tipo para pessoa FÍSICA.
	 */
	public final static int FISICA = 0;
	/**
	 * Representa o tipo para pessoa JURÍDICA.
	 */
	public final static int JURIDICA = 1;
	/**
	 * Representa o tipo para TÉCNICO.
	 */
	public final static int TECNICO = 2;
	/**
	 * Identificação de pessoa física (usar no login)
	 */
	public final static int CPF = 0;
	/**
	 * Identificação de pessoa física (usar no login)
	 */
	public final static int PASSAPORTE = 1;
	/**
	 * Identificação de pessoa jurídica (usar no login)
	 */
	public final static int CNPJ = 2;
	/**
	 * Identificação de pessoa jurídica (usar no login)
	 */
	public final static int ID_ESTRANGEIRA = 3;
	/**
	 * Identificação de satus de cadastro para o regime especial do pagamento da TMF
	 */
	public final static int RE_PENDENTE = 0;
	/**
	 * Identificação de satus de cadastro para o regime especial do pagamento da TMF
	 */
	public static final int RE_APROVADO = 1;
	/**
	 * Identificação de satus de cadastro para o regime especial do pagamento da TMF
	 */
	public final static int RE_CANCELADO = 2;
	/**
	 * Identificação de satus de cadastro para o regime especial do pagamento da TMF
	 */
	public final static int RE_NAO_SOLICITADO = 3;
	/**
	 * Identificação de satus de cadastro para o regime especial do pagamento da TMF
	 */
	public final static int RE_SUSPENSO = 4;
	/**
	 * Data em que a pessoa efetuou cadastro pela internet. Campo preenchido
	 * automaticamente pelo sistema.
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataCadastro;
	/**
	 * Nacionalidade da pessoa..
	 */
	private String nacionalidade;
	/**
	 * Telefone da pessoa..
	 */
	private String telefone;
	/**
	 * Telefone alternativo da pessoa.
	 */
	private String telefoneAlternativo1;
	/**
	 * Segundo telefone alternativo da pessoa.
	 */
	private String telefoneAlternativo2;
	/**
	 * E-mail da pessoa..
	 */
	private String email;
	/**
	 * E-mail Alternativo da pessoa..
	 */
	private String emailAlternativo;
	/**
	 * Fax da pessoa..
	 */
	private String fax;
	/**
	 * Fax alternativo da pessoa..
	 */
	private String faxAlternativo;
	/**
	 * CEP do endereço..
	 */
	private String cep;
	/**
	 * Complemento do endereço.
	 */
	private String complemento;
	/**
	 * Endereço da Pessoa.
	 */
	private String endereco;
	/**
	 * Cidade do endereço..
	 */
	private String cidade;
	/**
	 * Provincia do endereço..
	 */
	private String provincia;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Pais.class )
	@JoinColumn( name = "fkPais" )
	private Pais pais;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Estado.class )
	@JoinColumn( name = "fkEstado" )
	private Estado estado;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Municipio.class )
	@JoinColumn( name = "fkMunicipio" )
	private Municipio municipio;
	/**
	 * Define o status em do regime especial para pagamento de TMF.
	 */
	@Column(name = "statusRegimeEspecial")
	private Integer statusRegimeEspecial = RE_PENDENTE;
	/**
	 * Define em dias o periodo para pagamento de TMF em regime especial.
	 */
	private Integer periodoRegimeEspecial;
	/**
	 * Define o período que a pessoa tem, após o periodo de apuração, para pagar o regime
	 * especial
	 */
	private Integer periodoPagamentoRegimeEspecial;
	/**
	 * Data em que a pessoa é habilitada para pagamento de TM em regime especial sera a
	 * partir de esta data que sera contado o periodo.
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataRegimeEspecial;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Porte.class )
	@JoinColumn( name = "fkPorte" )
	private Porte porte;

	/**
	 * í Retorna o valor do pkPessoa.
	 * 
	 * @return Integer
	 */
	public Integer getPkPessoa() {
		return this.pkPessoa;
	}

	/**
	 * Define o valor do atributo pkPessoa.
	 * 
	 * @param pkPessoa
	 *            Integer
	 */
	public void setPkPessoa( Integer pkPessoa ) {
		this.pkPessoa = pkPessoa;
	}

	public Integer getPeriodoPagamentoRegimeEspecial() {
		return periodoPagamentoRegimeEspecial;
	}

	public void setPeriodoPagamentoRegimeEspecial( Integer periodoPagamentoRegimeEspecial ) {
		this.periodoPagamentoRegimeEspecial = periodoPagamentoRegimeEspecial;
	}

	/**
	 * Retorna o valor do atributo/objeto user.
	 * 
	 * @return User
	 */
	public User getUser() {
		return user;
	}

	/**
	 * Define o valor do atributo/objeto user
	 * 
	 * @param user
	 */
	public void setUser( User user ) {
		this.user = user;
	}

	/**
	 * Retorna o valor do status.
	 * 
	 * @return Integer
	 */
	public Integer getStatus() {
		return this.status;
	}

	/**
	 * Define o valor do atributo status.
	 * 
	 * @param status
	 *            Integer
	 */
	public void setStatus( Integer status ) {
		this.status = status;
	}

	/**
	 * Retorna o valor do dataCadastro.
	 * 
	 * @return String
	 */
	public Date getDataCadastro() {
		return this.dataCadastro;
	}

	/**
	 * Define o valor do atributo dataCadastro.
	 * 
	 * @param dataCadastro
	 *            String
	 */
	public void setDataCadastro( Date dataCadastro ) {
		this.dataCadastro = dataCadastro;
	}

	/**
	 * Retorna o valor do nacionalidade.
	 * 
	 * @return String
	 */
	public String getNacionalidade() {
		return this.nacionalidade;
	}

	/**
	 * Define o valor do atributo nacionalidade.
	 * 
	 * @param nacionalidade
	 *            String
	 */
	public void setNacionalidade( String nacionalidade ) {
		this.nacionalidade = nacionalidade;
	}

	/**
	 * Retorna o valor do telefone.
	 * 
	 * @return String
	 */
	public String getTelefone() {
		return this.telefone;
	}

	/**
	 * Define o valor do atributo telefone.
	 * 
	 * @param telefone
	 *            String
	 */
	public void setTelefone( String telefone ) {
		this.telefone = telefone;
	}

	/**
	 * Retorna o valor do telefoneAternativo1.
	 * 
	 * @return String
	 */
	public String getTelefoneAlternativo1() {
		return this.telefoneAlternativo1;
	}

	/**
	 * Define o valor do atributo telefoneAternativo1.
	 * 
	 * @param telefoneAternativo1
	 *            String
	 */
	public void setTelefoneAlternativo1( String telefoneAlternativo1 ) {
		this.telefoneAlternativo1 = telefoneAlternativo1;
	}

	/**
	 * Retorna o valor do telefoneAlternativo2.
	 * 
	 * @return String
	 */
	public String getTelefoneAlternativo2() {
		return this.telefoneAlternativo2;
	}

	/**
	 * Define o valor do atributo telefoneAlternativo2.
	 * 
	 * @param telefoneAlternativo2
	 *            String
	 */
	public void setTelefoneAlternativo2( String telefoneAlternativo2 ) {
		this.telefoneAlternativo2 = telefoneAlternativo2;
	}

	/**
	 * Retorna o valor do email.
	 * 
	 * @return String
	 */
	public String getEmail() {
		return this.email;
	}

	/**
	 * Define o valor do atributo email.
	 * 
	 * @param email
	 *            String
	 */
	public void setEmail( String email ) {
		this.email = email;
	}

	/**
	 * Retorna o valor do emailAternativo.
	 * 
	 * @return String
	 */
	public String getEmailAlternativo() {
		return this.emailAlternativo;
	}

	/**
	 * Define o valor do atributo emailAternativo.
	 * 
	 * @param emailAternativo
	 *            String
	 */
	public void setEmailAlternativo( String emailAlternativo ) {
		this.emailAlternativo = emailAlternativo;
	}

	/**
	 * Retorna o valor do fax.
	 * 
	 * @return String
	 */
	public String getFax() {
		return this.fax;
	}

	/**
	 * Define o valor do atributo fax.
	 * 
	 * @param fax
	 *            String
	 */
	public void setFax( String fax ) {
		this.fax = fax;
	}

	/**
	 * Retorna o valor do faxAlternativo.
	 * 
	 * @return String
	 */
	public String getFaxAlternativo() {
		return this.faxAlternativo;
	}

	/**
	 * Define o valor do atributo faxAlternativo.
	 * 
	 * @param faxAlternativo
	 *            String
	 */
	public void setFaxAlternativo( String faxAlternativo ) {
		this.faxAlternativo = faxAlternativo;
	}

	/**
	 * Retorna o valor do cep.
	 * 
	 * @return String
	 */
	public String getCep() {
		return this.cep;
	}

	/**
	 * Define o valor do atributo cep.
	 * 
	 * @param cep
	 *            String
	 */
	public void setCep( String cep ) {
		this.cep = cep;
	}

	/**
	 * Retorna o valor do complemento.
	 * 
	 * @return String
	 */
	public String getComplemento() {
		return this.complemento;
	}

	/**
	 * Define o valor do atributo complemento.
	 * 
	 * @param complemento
	 *            String
	 */
	public void setComplemento( String complemento ) {
		this.complemento = complemento;
	}

	/**
	 * Retorna o valor do atributo/objeto cidade.
	 * 
	 * @return String
	 */
	public String getCidade() {
		return cidade;
	}

	/**
	 * Define o valor do atributo/objeto cidade.
	 * 
	 * @param cidade
	 */
	public void setCidade( String cidade ) {
		this.cidade = cidade;
	}

	/**
	 * Retorna o valor do atributo/objeto provincia.
	 * 
	 * @return String
	 */
	public String getProvincia() {
		return provincia;
	}

	/**
	 * Define o valor do atributo/objeto provincia.
	 * 
	 * @param provincia
	 */
	public void setProvincia( String provincia ) {
		this.provincia = provincia;
	}

	/**
	 * Define o valor do atributo/objeto municipio.
	 * 
	 * @param municipio
	 *            Municipio
	 */
	public void setMunicipio( Municipio municipio ) {
		this.municipio = municipio;
	}

	/**
	 * Retorna o valor do objeto municipio.
	 * 
	 * @return Municipio
	 */
	public Municipio getMunicipio() {
		return this.municipio;
	}

	/**
	 * Retorna o valor do atributo/objeto pais.
	 * 
	 * @return Pais
	 */
	public Pais getPais() {
		return pais;
	}

	/**
	 * Define o valor do atributo/objeto pais.
	 * 
	 * @param pais
	 */
	public void setPais( Pais pais ) {
		this.pais = pais;
	}

	/**
	 * Retorna o valor do atributo/objeto estado.
	 * 
	 * @return Estado
	 */
	public Estado getEstado() {
		return estado;
	}

	/**
	 * Define o valor do atributo/objeto estado.
	 * 
	 * @param estado
	 */
	public void setEstado( Estado estado ) {
		this.estado = estado;
	}

	/**
	 * Retorna o valor do atributo/objeto tipo.
	 * 
	 * @return Integer
	 */
	public Integer getTipo() {
		return tipo;
	}

	/**
	 * Define o valor do atributo/objeto tipo.
	 * 
	 * @param tipo
	 */
	public void setTipo( Integer tipo ) {
		this.tipo = tipo;
	}

	/**
	 * Retorna o valor do atributo/objeto numeroIMASUL>
	 * 
	 * @return String
	 */
//	public String getNumeroIMASUL() {
//		return numeroIMASUL;
//	}

	/**
	 * Define o valor do atributo/objeto numeroIMASUL.
	 * 
	 * @param numeroIMASUL
	 */
//	public void setNumeroIMASUL( String numeroIMASUL ) {
//		this.numeroIMASUL = numeroIMASUL;
//	}

	public Integer getPeriodoRegimeEspecial() {
		return periodoRegimeEspecial;
	}

	public void setPeriodoRegimeEspecial( Integer periodoRegimeEspecial ) {
		this.periodoRegimeEspecial = periodoRegimeEspecial;
	}

	public Integer getStatusRegimeEspecial() {
		return statusRegimeEspecial;
	}

	public void setStatusRegimeEspecial( Integer statusRegimeEspecial ) {
		this.statusRegimeEspecial = statusRegimeEspecial;
	}

	public Date getDataRegimeEspecial() {
		return dataRegimeEspecial;
	}

	public void setDataRegimeEspecial( Date dataRegimeEspecial ) {
		this.dataRegimeEspecial = dataRegimeEspecial;
	}

	public String getNomeStatusRegimeEspecial() {
		String nomeStatus = null;
		if ( this.statusRegimeEspecial == null ) {
			return "";
		}
		switch( this.statusRegimeEspecial.intValue() ) {
		case 0: {
			nomeStatus = "PENDENTE";
			break;
		}
		case 1: {
			nomeStatus = "APROVADO";
			break;
		}
		case 2: {
			nomeStatus = "CANCELADO";
			break;
		}
		case 3: {
			nomeStatus = "NAO SOLICITADO";
			break;
		}
		case 4: {
			nomeStatus = "SUSPENSO";
			break;
		}
		}
		return nomeStatus;
	}

	/**
	 * getNomeStatus Retorna o nome do status
	 * 
	 * @return String
	 */
	public String getNomeStatus() {
		String nomeStatus = null;
		switch( this.status.intValue() ) {
		case 0: {
			nomeStatus = "INADIMPLENTE";
			break;
		}
		case 1: {
			nomeStatus = "PENDENTE";
			break;
		}
		case 2: {
			nomeStatus = "ATIVO";
			break;
		}
		case 3: {
			nomeStatus = "NOTIFICADO";
			break;
		}
		case 4: {
			nomeStatus = "SUSPENSO";
			break;
		}
		case 5: {
			nomeStatus = "CAF_VENCIDO";
			break;
		}

		}

		return nomeStatus;
	}

	/**
	 * getNomeCidade Retorna o nome da cidade e entre parênteses o nome da província ou
	 * estado
	 * 
	 * @return String
	 */
	public String getNomeCidade() {
		if ( this.municipio == null ) {
			return this.cidade + " (" + this.provincia + ")";
		} else {
			return this.municipio.getNome() + " (" + this.estado.getUf() + ")";
		}
	}

	/**
	 * Retorna o nome da pessoa concatenado com o numero de identificacao.
	 * 
	 * @return String
	 */
	public String getNomeCompleto() {
		return this.getNumeroIdentificacao() + " - " + this.getNomePessoa();
	}

	/**
	 * getNomePessoa Retorna o nome da pessoa fisica ou juridica
	 * 
	 * @return String
	 */
	public abstract String getNomePessoa();

	public String getNomeTipo() {
		if ( this.tipo.intValue() == Pessoa.FISICA ) {
			return "PESSOA FÍSICA";
		} else if ( this.tipo.intValue() == Pessoa.JURIDICA ) {
			return "PESSOA JURÍDICA";
		} else {
			return "TÉCNICO";
		}
	}

	/**
	 * getTipoIdentificacao Retorna o tipo identificação da pessoa fisica(CPF ou
	 * Passaporte) ou juridica(CNPJ ou Identificação Estrangeira)
	 * 
	 * @return String
	 */
	public abstract Integer getTipoIdentificacao();

	/**
	 * getNomeTipoIdentificacao Retorna o nome do tipo identificação da pessoa fisica(CPF
	 * ou Passaporte) ou juridica(CNPJ ou Identificação Estrangeira)
	 * 
	 * @return String
	 */
	public String getNomeTipoIdentificacao() {
		if ( this.getTipoIdentificacao().equals( Integer.valueOf( Pessoa.CPF ) ) ) {
			return "CPF";
		} else if ( this.getTipoIdentificacao().equals( Integer.valueOf( Pessoa.PASSAPORTE ) ) ) {
			return "PASSAPORTE";
		} else if ( this.getTipoIdentificacao().equals( Integer.valueOf( Pessoa.CNPJ ) ) ) {
			return "CNPJ";
		} else if ( this.getTipoIdentificacao().equals( Integer.valueOf( Pessoa.ID_ESTRANGEIRA ) ) ) {
			return "IDENTIFICAÇÃO ESTRANGEIRA";
		}
		return null;
	}

	/**
	 * getNumeroIdentificacao Retorna o numero de identificação da pessoa fisica(CPF ou
	 * Passaporte) ou juridica(CNPJ ou Identificação Estrangeira)
	 * 
	 * @return String
	 */
	public abstract String getNumeroIdentificacao();
	/**
	 * @param endereco the endereco to set
	 */
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	/**
	 * Retorna o endereco completo da pessoa.
	 * 
	 * @return String
	 */
	public String getEndereco() {
		return endereco;
//		String endereco = this.tipoLogradouro + " " + this.nomeLogradouro + ", Nº " + this.numero;
//
//		if ( this.complemento != null ) {
//			endereco = endereco + ", " + this.complemento;
//		}
//
//		endereco = endereco + " - " + this.bairro;
//
//		if ( this.cep != null ) {
//			endereco = endereco + " - " + this.cep;
//		}
//
//		return endereco;
	}

	/**
	 * getAtividades Retorna uma lista com todos os objetos de pessoaAtividade e
	 * pessoaAtividadeImovel que tenham referencia para essa pessoa
	 * 
	 * @return List
	 */
	public List<PessoaAtividade> getAtividades() {
		Iterator<PessoaAtividade> iPessoaAtividade = PessoaAtividade.findByPessoa( pkPessoa );
		PessoaAtividade pessoaAtividade;
		List<PessoaAtividade> listaComum = new ArrayList<PessoaAtividade>();
		while ( iPessoaAtividade.hasNext() ) {
			pessoaAtividade = iPessoaAtividade.next();
			listaComum.add( pessoaAtividade );
		}
		return listaComum;
	}

	/**
	 * getCAF Retorna o CAF da pessoa
	 * 
	 * @throws FacadeErrorException
	 * @return String
	 */
	public Caf getCaf() {
		return Caf.findByPessoa( this.pkPessoa );
	}

	public void setPorte( Porte porte ) {
		this.porte = porte;
	}

	public Porte getPorte() {
		return porte;
	}

	/**
	 * getNumeroCAF Retorna o CAF da pessoa
	 * 
	 * @throws FacadeErrorException
	 * @return String
	 */
	public String getNumeroCAF() {
		Caf caf = Caf.findByPessoa( this.pkPessoa );
		if ( caf != null ) {
			return caf.getNumero();
		} else {
			return "";
		}
	}

	/**
	 * Retorna o objeto que contem o user informado.
	 * 
	 * @param fkUser
	 * @return Pessoa
	 */
	public static Pessoa findByUser( Integer fkUser ) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "fkUser", fkUser );
		return QueryUtil.getSingleResultFromNamedQuery( "findPessoaByUser", criteria );
	}

	public static Pessoa findByCpf( String Cpf ) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "Cpf", Cpf );
		return QueryUtil.getSingleResultFromNamedQuery( "findPessoaByCpf", criteria );
	}

	/**
	 * Retorna o CTE da pessoa
	 * 
	 * @return Cte
	 */
	public Cte getCte() {
		return Cte.findByPessoa( this.pkPessoa );
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkPessoa = [" + this.pkPessoa + "], status = [" + this.status + "], dataCadastro = ["
				+ this.dataCadastro + "], nacionalidade = [" + this.nacionalidade + "], telefone = ["
				+ this.telefone + "], telefoneAlternativo1 = [" + this.telefoneAlternativo1
				+ "], telefoneAlternativo2 = [" + this.telefoneAlternativo2 + "], email = [" + this.email
				+ "], emailAlternativo = [" + this.emailAlternativo + "], fax = [" + this.fax
				+ "], faxAlternativo = [" + this.faxAlternativo + "], cep = [" + this.cep
				+ "], endereco ["+getEndereco()+" ] "
				+ this.complemento + "]";
//				+ "], tipoLogradouro = [" + this.tipoLogradouro + "], nomeLogradouro = ["
//				+ this.nomeLogradouro + "], numero = [" + this.numero + "], complemento = ["
//				+ this.complemento + "], bairro = [" + this.bairro + "]";
	}

	/**
	 * findAll Retorna as pessoas que atendem aos filtros passados por parâmetro
	 * 
	 * @param filter
	 *            Filter Traz os filtros de pesquisa
	 * @return PageIterator
	 */
	public static PageIterator<? extends Pessoa> buscaTodos( Filter filter ) {
		Map<String, FilterCriteria> parameters = filter.getParameters();

		FilterCriteria tipo = (FilterCriteria) parameters.get( "tipo" );
		filter.getParameters().remove( "tipo" );
		if ( tipo.getValue().equals( "PF" ) ) {
			return PessoaFisica.findAllPlus( filter );
		} else {
			if ( tipo.getValue().equals( "PJ" ) ) {
				return PessoaJuridica.findAll( filter );
			}
		}
		return null;
	}

	/**
	 * findAll Retorna as pessoas que atendem aos filtros passados por parâmetro
	 * 
	 * @param filter
	 *            Filter Traz os filtros de pesquisa
	 * @return PageIterator
	 */
	public static PageIterator<Pessoa> findAllRegimeEspecial( Filter filter ) {
		Map<String, FilterCriteria> parameters = filter.getParameters();

		String qry = " Select p From Pessoa p ";
		boolean where = false;
		boolean fisica = false;
		boolean juridica = false;

		FilterCriteria tipo = (FilterCriteria) parameters.get( "tipo" );
		FilterCriteria nome = (FilterCriteria) parameters.get( "nome" );
		FilterCriteria razaoSocial = (FilterCriteria) parameters.get( "razaoSocial" );
		FilterCriteria numeroIdentificacao = (FilterCriteria) parameters.get( "numeroIdentificacao" );
		FilterCriteria statusRegimeEspecial = (FilterCriteria) parameters.get( "statusRegimeEspecial" );

		FilterCriteria pkPessoa = (FilterCriteria) parameters.get( "pkPessoa" );

		if ( ( pkPessoa != null ) && ( !pkPessoa.equals( "" ) ) ) {
			if ( !where ) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " p.pkPessoa = :pkPessoa ";
		}

		if ( ( ( nome != null ) && ( !nome.equals( "" ) ) )
				|| ( ( razaoSocial != null ) && ( !razaoSocial.equals( "" ) ) ) ) {
			/** SE FOR FILTRADO POR NOME * */
			if ( ( nome != null ) && ( !nome.equals( "" ) ) ) {
				fisica = true;
				qry = qry + ", PessoaFisica pf ";
				if ( !where ) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry + " p.pkPessoa = pf.pkPessoa " + " And pf.nome like :nome ";
			}

			/** SE FOR FILTRADO POR RAZAO SOCIAL * */
			if ( ( razaoSocial != null ) && ( !razaoSocial.equals( "" ) ) ) {
				qry = qry + ", PessoaJuridica pj ";
				if ( !where ) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry + " p.pkPessoa = pj.pkPessoa " + " And pj.razaoSocial like :razaoSocial ";
			}

		}

		if ( ( tipo != null ) && ( !tipo.equals( "" ) ) ) {

			/** SE FOR FILTRADO POR TIPO * */
			if ( ( tipo.getValue().equals( "cpf" ) ) || ( tipo.getValue().equals( "passaporte" ) ) ) {
				if ( !fisica && !where ) {
					qry = qry + ", PessoaFisica pf ";
				}
				if ( !where ) {
					qry = qry + " Where ";
					if ( !fisica ) {
						qry = qry + " p.pkPessoa = pj.pkPessoa ";
						fisica = true;
					}
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry + tipo.getValue() + " is not null ";
			} else {
				if ( !juridica && !where ) {
					qry = qry + ", PessoaJuridica pj ";
				}
				if ( !where ) {
					qry = qry + " Where ";
					if ( !juridica ) {
						qry = qry + " p.pkPessoa = pj.pkPessoa ";
						juridica = true;
					}
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry + tipo.getValue() + " is not null ";
			}

			/** SE FOR FILTRADO POR CPF/CNPJ/IDENTIFICACAO ESTRANGEIRA * */
			if ( ( numeroIdentificacao != null ) && ( !numeroIdentificacao.equals( "" ) ) ) {

				if ( ( tipo.getValue().equals( "cpf" ) ) || ( tipo.getValue().equals( "passaporte" ) ) ) {
					if ( !fisica && !where ) {
						qry = qry + ", PessoaFisica pf ";
					}
					if ( !where ) {
						qry = qry + " Where ";
						if ( !fisica ) {
							qry = qry + " p.pkPessoa = pj.pkPessoa ";
							fisica = true;
						}
						where = true;
					} else {
						qry = qry + " And ";
					}
				} else {
					if ( !juridica && !where ) {
						qry = qry + ", PessoaJuridica pj ";
					}
					if ( !where ) {
						qry = qry + " Where ";
						if ( !juridica ) {
							qry = qry + " p.pkPessoa = pj.pkPessoa ";
							juridica = true;
						}
						where = true;
					} else {
						qry = qry + " And ";
					}
					qry = qry + "pf." + tipo.getValue() + " = :" + tipo.getValue();

				}
			}
		}
		if ( statusRegimeEspecial != null && !statusRegimeEspecial.getValue().equals( "" ) ) {

			if ( !where ) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " p.statusRegimeEspecial = :statusRegimeEspecial";
		}

		return new PageIterator<Pessoa>( Pessoa.class, filter, qry, "p" );
	}

	/**
	 * Retorna o objeto que possua o numero de identificação informado.
	 * 
	 * @param numero
	 * @return Pessoa
	 */
	public static Pessoa getPessoaByIdentificacao( String numero ) {
		Pessoa pessoa = null;
		if ( numero.length() == 14 ) {
			pessoa = PessoaFisica.findByIdentificacao( numero );
		} else {
			pessoa = PessoaJuridica.findByIdentificacao( numero );
		}
		return pessoa;
	}

	/**
	 * Retorna o objeto que possua o numero de identificação informado.
	 * 
	 * @param numero
	 *            String
	 * @param tipo
	 *            int
	 * @return Pessoa
	 */
	public static Pessoa findByIdentificacao( String numero, int tipo ) {
		Pessoa pessoa = null;

		switch( tipo ) {
		case Pessoa.CPF:
			pessoa = PessoaFisica.findByIdentificacao( numero );
			break;
		case Pessoa.PASSAPORTE:
			pessoa = PessoaFisica.findByIdentificacao( numero );
			break;
		case Pessoa.CNPJ:
			pessoa = PessoaJuridica.findByIdentificacao( numero );
			break;
		}

		return pessoa;
	}

	/**
	 * Retorna o objeto que possua a primary key informada.
	 * 
	 * @param pkPessoa
	 * @return Pessoa
	 */
	public static Pessoa findPessoaByPrimaryKey( Integer pkPessoa ) {
		return (Pessoa) QueryUtil.find( Pessoa.class, pkPessoa );
	}

	public List<CarimboEletronico> getCarimboEletronicoDestinatariosVigentes() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "pkPessoa", this.pkPessoa );
		criteria.put( "dataEmissao", this.getCaf().getDataUltimaRevalidacao() );
		return QueryUtil.getResultListFromNamedQuery( "Pessoa.getCarimboEletronicoDestinatariosVigentes", criteria );
	}

	public static List<Pessoa> getListaEmail( Integer pkPessoa ) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "pkPessoa", pkPessoa );
		// criteria.put("dataEmissao", this.getCaf().getDataUltimaRevalidacao());
		return QueryUtil.getResultListFromNamedQuery( "listaEmail", criteria );
	}
	
	public boolean isTecnico(){
		if(this.tipo != null && this.tipo == Pessoa.TECNICO)
			return true;
		else
			return false;
	}
}

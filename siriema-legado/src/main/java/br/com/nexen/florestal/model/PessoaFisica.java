package br.com.nexen.florestal.model;

import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade PessoaFisica.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a especialização de pessoa para pessoa física. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Marcela
 * @version 1.0
 */

@Entity
@DiscriminatorValue("0")
@NamedQueries( {
		@NamedQuery( name = "PessoaFisica.getProcurador", query = "Select pf2 From PessoaFisica pf, PessoaFisica pf2, RelacaoPessoa rp"
				+ " Where rp.representado.pkPessoa = pf.pkPessoa"
				+ " And rp.tipoRelacao = :tipoRelacao"
				+ " And rp.representante.pkPessoa = pf2.pkPessoa" ),
		@NamedQuery( name = "findPessoaFisicaByCPF", query = "Select pf From PessoaFisica pf Where pf.cpf = :cpf" ),
		@NamedQuery( name = "findPessoaFisicaByPassaporte", query = "Select pf From PessoaFisica pf Where pf.passaporte = :passaporte" ),
		@NamedQuery( name = "findPessoaFisicaByPassaporteInt", query = "Select pf From PessoaFisica pf Where pf.passaporte = :passaporte" ),
		@NamedQuery(name="findTecnicoByCentroInformacao", query="select pf From PessoaFisica pf Where pf.propriedadesTecnico.centroInformacao.pkCentroInformacao = :pkCentroInformacao")} )
public class PessoaFisica extends Pessoa {

	/**
	 * 
	 */
	private static final long serialVersionUID = 853138500800466427L;

	/**
	 * Nome da pessoa..
	 */
	private String nome;

	/**
	 * CPF da pessoa.
	 */
	private String cpf;

	/**
	 * Número do passaporte da pessoa.
	 */
	private String passaporte;

	/**
	 * Data de Emissão do passaporte da pessoa.
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataPassaporte;

	/**
	 * Objeto de referencia..
	 */
	private String profissao;

	/**
	 * Orgao de emissao do RG da pessoa..
	 */
	private String orgaoEmissor;

	@ManyToOne( targetEntity = Estado.class )
	@JoinColumn( name = "fkEstadoEmissor" )
	private Estado estadoEmissor;

	/**
	 * RG da pessoa..
	 */
	private String rg;

	/**
	 * Sexo da pessoa.
	 */
	private Integer sexo;

	/**
	 * Sexo
	 */
	public static final int MASCULINO = 0;

	/**
	 * Sexo
	 */
	public static final int FEMININO = 1;

	/**
	 * Estado civil da pessoa.
	 */
	private Integer estadoCivil;

	/**
	 * Estado Civil
	 */
	public static final int SOLTEIRO = 0;

	/**
	 * Estado Civil
	 */
	public static final int CASADO = 1;

	/**
	 * Estado Civil
	 */
	public static final int SEPARADO = 2;

	/**
	 * Estado Civil
	 */
	public static final int DIVORCIADO = 3;

	/**
	 * Estado Civil
	 */
	public static final int VIUVO = 4;

	/**
	 * Estado Civil
	 */
	public static final int UNIAO_ESTAVEL = 5;

	/**
	 * Data de nascimento da pessoa..
	 */

	@Temporal( TemporalType.TIMESTAMP )
	private Date dataNascimento;

	private String naturalidade;

	/**
	 * Numero do Conselho Profissional da pessoa..
	 */
	private String numeroConselhoProfissional;

	/**
	 * Objeto de referencia..
	 */
	@ManyToOne( targetEntity = ConselhoProfissional.class )
	@JoinColumn( name = "fkconselhoprofissional" )
	private ConselhoProfissional conselhoProfissional;

	/**
	 * Objeto de referencia..
	 */
	@ManyToOne( targetEntity = Estado.class )
	@JoinColumn( name = "fkEstadoEmissorConselhoProfissional" )
	private Estado estadoEmissorConselhoProfissional;
	
	@Embedded
	private PropriedadesTecnico propriedadesTecnico;

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	public String getCpfPassaporteNome() {
		if ( this.cpf != null ) {
			return this.cpf + " - " + this.nome;
		} else {
			return this.passaporte + " - " + this.nome;
		}
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            String
	 */
	public void setNome( String nome ) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor do cpf.
	 * 
	 * @return String
	 */
	public String getCpf() {
		return this.cpf;
	}

	/**
	 * Define o valor do atributo cpf.
	 * 
	 * @param cpf
	 *            String
	 */
	public void setCpf( String cpf ) {
		this.cpf = cpf;
	}

	public Date getDataPassaporte() {
		return dataPassaporte;
	}

	public void setDataPassaporte( Date dataPassaporte ) {
		this.dataPassaporte = dataPassaporte;
	}

	public String getPassaporte() {
		return passaporte;
	}

	public void setPassaporte( String passaporte ) {
		this.passaporte = passaporte;
	}

	/**
	 * Retorna o valor do rg.
	 * 
	 * @return String
	 */
	public String getRg() {
		return this.rg;
	}

	/**
	 * Define o valor do atributo rg.
	 * 
	 * @param rg
	 *            String
	 */
	public void setRg( String rg ) {
		this.rg = rg;
	}

	/**
	 * Retorna o orgao de emissao do rg.
	 * 
	 * @return String
	 */
	public String getOrgaoEmissor() {
		return orgaoEmissor;
	}

	/**
	 * Define o valor do atributo orgao de emissao do RG.
	 * 
	 * @param orgaoEmissor
	 *            String
	 */
	public void setOrgaoEmissor( String orgaoEmissor ) {
		this.orgaoEmissor = orgaoEmissor;
	}

	/**
	 * Retorna o objeto Estado de emissao do rg.
	 * 
	 * @return Estado
	 */
	public Estado getEstadoEmissor() {
		return estadoEmissor;
	}

	/**
	 * Define o valor do atributo estadoEmissao do RG.
	 * 
	 * @param estadoEmissor
	 *            Estado
	 */
	public void setEstadoEmissor( Estado estadoEmissor ) {
		this.estadoEmissor = estadoEmissor;
	}

	public Integer getSexo() {
		return sexo;
	}

	public void setSexo( Integer sexo ) {
		this.sexo = sexo;
	}

	/**
	 * Retorna o valor do estadoCivil.
	 * 
	 * @return Integer
	 */
	public Integer getEstadoCivil() {
		return this.estadoCivil;
	}

	/**
	 * Define o valor do atributo estadoCivil.
	 * 
	 * @param estadoCivil
	 *            Integer
	 */
	public void setEstadoCivil( Integer estadoCivil ) {
		this.estadoCivil = estadoCivil;
	}

	/**
	 * Retorna o valor do dataNascimento.
	 * 
	 * @return String
	 */
	public Date getDataNascimento() {
		return this.dataNascimento;
	}

	public String getProfissao() {
		return profissao;
	}

	public void setProfissao( String profissao ) {
		this.profissao = profissao;
	}

	public String getNomeSexo() {
		String nomeSexo = "";
		switch( this.getSexo().intValue() ) {
		case 0:
			nomeSexo = "MASCULINO";
			break;
		case 1:
			nomeSexo = "FEMININO";
			break;
		}
		return nomeSexo;
	}

	public String getNomeEstadoCivil() {
		String nomeEstadoCivil = "";
		switch( this.getEstadoCivil().intValue() ) {
		case 0:
			nomeEstadoCivil = "SOLTEIRO";
			break;
		case 1:
			nomeEstadoCivil = "CASADO";
			break;
		case 2:
			nomeEstadoCivil = "SEPARADO";
			break;
		case 3:
			nomeEstadoCivil = "DIVORCIADO";
			break;
		case 4:
			nomeEstadoCivil = "VIÚVO";
			break;
		case 5:
			nomeEstadoCivil = "UNIÃO ESTÁVEL";
			break;
		}
		return nomeEstadoCivil;
	}

	/**
	 * getRgCompleto Retorna uma string com Rg - Orgao emisso - Estado emissor
	 * 
	 * @return String
	 */
	public String getRgCompleto() {
		return this.rg + " (" + this.orgaoEmissor + " - " + this.estadoEmissor + ")";
	}

	public String getNaturalidade() {
		return naturalidade;
	}

	public void setNaturalidade( String naturalidade ) {
		this.naturalidade = naturalidade;
	}

	public int getCpfPassaporte() {
		if ( this.cpf != null ) {
			return Pessoa.CPF;
		} else {
			return Pessoa.PASSAPORTE;
		}
	}

	public String getNumCpfPassaporte() {
		if ( this.cpf != null )
			return this.cpf;
		else
			return this.passaporte;
	}

	public PessoaFisica getProcurador() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "fkRepresentado", getPkPessoa() );
		criteria.put( "tipoRelacao", RelacaoPessoa.PROCURADOR );

		return QueryUtil.getSingleResultFromNamedQuery( "PessoaFisica.getProcurador", criteria );
	}

	/**
	 * Define o valor do atributo dataNascimento.
	 * 
	 * @param dataNascimento
	 *            String
	 */
	public void setDataNascimento( Date dataNascimento ) {
		this.dataNascimento = dataNascimento;
	}

	/**
	 * getTipoIdentificacao Retorna o tipo identificação da pessoa fisica(CPF ou
	 * Passaporte) ou juridica(CNPJ ou Identificação Estrangeira)
	 * 
	 * @return String
	 */
	public Integer getTipoIdentificacao() {
		return this.getCpfPassaporte();
	}

	/**
	 * getNumeroIdentificacao Retorna o numero de identificação da pessoa
	 * fisica(CPF ou Passaporte) ou juridica(CNPJ ou Identificação Estrangeira)
	 * 
	 * @return String
	 */
	public String getNumeroIdentificacao() {
		return this.getNumCpfPassaporte();
	}

	public String getNomePessoa() {
		return this.getNome();
	}

	/**
	 * Retorna o objeto Estado de emissao do Conselho Profissional.
	 * 
	 * @return Estado
	 */
	public Estado getEstadoEmissorConselhoProfissional() {
		return estadoEmissorConselhoProfissional;
	}

	/**
	 * Define o valor do atributo estadoEmissao do Conselho Profissional.
	 * 
	 * @param estadoEmissorConselhoProfissional
	 *            Estado
	 */
	public void setEstadoEmissorConselhoProfissional( Estado estadoEmissorConselhoProfissional ) {
		this.estadoEmissorConselhoProfissional = estadoEmissorConselhoProfissional;
	}

	/**
	 * Retorna o Numero do Conselho Profissional.
	 * 
	 * @return String
	 */
	public String getNumeroConselhoProfissional() {
		return numeroConselhoProfissional;
	}

	/**
	 * Define o valor do atributo Numero do Conselho Profissional.
	 * 
	 * @param numeroConselhoProfissional
	 *            String
	 */
	public void setNumeroConselhoProfissional( String numeroConselhoProfissional ) {
		this.numeroConselhoProfissional = numeroConselhoProfissional;
	}

	/**
	 * Retorna o Objeto Conselho Profissional.
	 * 
	 * @return ConselhoProfissional
	 */
	public ConselhoProfissional getConselhoProfissional() {
		return conselhoProfissional;
	}

	/**
	 * Define o valor do atributo Conselho Profissional.
	 * 
	 * @param conselhoProfissional
	 *            ConselhoProfissional
	 */
	public void setConselhoProfissional( ConselhoProfissional conselhoProfissional ) {
		this.conselhoProfissional = conselhoProfissional;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkPessoaFisica = [" + getPkPessoa() + "], nome = [" + this.nome + "], cpf = [" + this.cpf
				+ "],  rg = [" + this.rg + "] orgaoEmissor = [" + this.orgaoEmissor + "], estadoCivil = ["
				+ this.estadoCivil + "], dataNascimento = [" + this.dataNascimento + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PessoaFisica> findAll() {
		String order = "nome";
		return QueryUtil.<PessoaFisica> findAll( PessoaFisica.class, order ).listIterator();
	}

	/**
	 * findAll Retorna as pessoas que atendem aos filtros passados por parâmetro
	 * 
	 * @param filter
	 *            Filter Traz os filtros de pesquisa
	 * @return PageIterator
	 */
	public static PageIterator<PessoaFisica> findAll( Filter filter ) {
		Map<String, FilterCriteria> parameters = filter.getParameters();

		String qry = " Select pf From PessoaFisica pf ";
		boolean where = false;
		FilterCriteria tipo = (FilterCriteria) parameters.get( "tipo" );
		FilterCriteria tipoIdentificacao = (FilterCriteria) parameters.get( "tipoIdentificacao" );
		parameters.remove( "tipoIdentificacao" );
		FilterCriteria nome = (FilterCriteria) parameters.get( "nome" );
		FilterCriteria numeroIdentificacao = (FilterCriteria) parameters.get( "numeroIdentificacao" );
		FilterCriteria numeroImasul = (FilterCriteria) parameters.get( "numeroImasul" );

		/** SE FOR FILTRADO POR NOME * */
		if ( ( nome != null ) && ( !nome.equals( "" ) ) ) {
			if ( !where ) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " pf.nome like concat('%',concat(:nome,'%')) ";
		}

		/** SE FOR FILTRADO POR TIPO * */
		if ( ( tipo != null ) && ( !tipo.equals( "" ) ) ) {
			if ( !where ) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " pf.tipo = :tipo ";
		}

		/** SE FOR FILTRADO PELO NUMERO ÓRGÃO AMBIENTAL * */
		if ( ( numeroImasul != null ) && ( !numeroImasul.equals( "" ) ) ) {
			if ( !where ) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " pf.numeroIMASUL = :numeroImasul ";
		}

		if ( ( tipoIdentificacao != null ) && ( !tipoIdentificacao.equals( "" ) ) ) {
			/** SE FOR FILTRADO POR TIPO * */
			if ( ( tipoIdentificacao.getValue().equals( "cpf" ) )
					|| ( tipoIdentificacao.getValue().equals( "passaporte" ) ) ) {
				if ( !where ) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}
				qry = qry + " pf." + tipoIdentificacao.getValue() + " is not null ";
			}

			/** SE FOR FILTRADO POR CPF/CNPJ/IDENTIFICACAO ESTRANGEIRA * */
			if ( ( numeroIdentificacao != null ) && ( !numeroIdentificacao.equals( "" ) ) ) {
				if ( ( tipoIdentificacao.getValue().equals( "cpf" ) ) ) {
					if ( !where ) {
						qry = qry + " Where ";
						where = true;
					} else {
						qry = qry + " And ";
					}
					qry = qry + " pf.cpf = :numeroIdentificacao ";
				} else if ( tipoIdentificacao.getValue().equals( "passaporte" ) ) {
					if ( !where ) {
						qry = qry + " Where ";
						where = true;
					} else {
						qry = qry + " And ";
					}
					qry = qry + " pf.passaporte = :numeroIdentificacao ";
				}
			}
		}

		return new PageIterator<PessoaFisica>( PessoaFisica.class, filter, qry, "pf" );
	}

	public static PageIterator<PessoaFisica> findAllPlus( Filter filter ) {
		return new PageIterator<PessoaFisica>( PessoaFisica.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PessoaFisica
	 */
	public static PessoaFisica findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( PessoaFisica.class, pk );
	}

	public static PageIterator<PessoaFisica> findByPrimaryKey( Filter filter ) {
		return new PageIterator<PessoaFisica>( PessoaFisica.class, filter );
	}

	/**
	 * Retorna a Pessoa Física pelo login (número de identificação, que pode ser
	 * o CPF ou PASSAPORTE)
	 * 
	 * @param identificacao
	 * @return
	 */
	public static PessoaFisica findByIdentificacao( String identificacao ) {
		PessoaFisica pessoaFisica = null;

		// procura pessoa física pelo CPF
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "cpf", identificacao );
		pessoaFisica = QueryUtil.<PessoaFisica>getSingleResultFromNamedQuery( "findPessoaFisicaByCPF", criteria );

		// procura pessoa física pelo numero do PASSAPORTE
		if ( pessoaFisica == null ) {
			criteria = new HashMap<String, Object>();
			criteria.put( "passaporte", identificacao );
			pessoaFisica = QueryUtil.<PessoaFisica>getSingleResultFromNamedQuery( "findPessoaFisicaByPassaporte", criteria );
		}
		return pessoaFisica;
	}

	public static PessoaFisica findByIdentificacao( Integer identificacao ) {
		PessoaFisica pessoaFisica = null;

		// procura pessoa física pelo CPF
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "cpf", identificacao );
		pessoaFisica = QueryUtil.<PessoaFisica>getSingleResultFromNamedQuery( "findPessoaFisicaByCPF", criteria );

		// procura pessoa física pelo numero do PASSAPORTE
		if ( pessoaFisica == null ) {
			criteria = new HashMap<String, Object>();
			criteria.put( "passaporte", identificacao );
			pessoaFisica = QueryUtil.<PessoaFisica>getSingleResultFromNamedQuery( "findPessoaFisicaByPassaporteInt", criteria );
		}
		return pessoaFisica;
	}
	
	/**
	 * Retorna o PessoaFisica por Centro de Informação conforme próxima Etapa do Processo
	 * @param pkCentroInformacao
	 * @return List
	 */
	public static List<PessoaFisica> findTecnicoByCentroInformacao(Integer pkCentroInformacao){
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pkCentroInformacao", pkCentroInformacao);
		return QueryUtil.getResultListFromNamedQuery("findTecnicoByCentroInformacao", criteria);
		
	}
	
	/**
	 * Retorna todos os objetos do tipo TECNICO.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PessoaFisica> findAllTecnico() {
		String order[] = { "nome" };
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("tipo", Pessoa.TECNICO);
		return QueryUtil.<PessoaFisica> findAll(PessoaFisica.class,map,order)
				.listIterator();
	}

	/**
	 * @return the propriedadesTecnico
	 */
	public PropriedadesTecnico getPropriedadesTecnico() {
		return propriedadesTecnico;
	}

	/**
	 * @param propriedadesTecnico the propriedadesTecnico to set
	 */
	public void setPropriedadesTecnico(PropriedadesTecnico propriedadesTecnico) {
		this.propriedadesTecnico = propriedadesTecnico;
	}
}

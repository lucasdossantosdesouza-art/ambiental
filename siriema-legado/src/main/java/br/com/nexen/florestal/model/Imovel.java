package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlTransient;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representaï¿½ï¿½o da entidade Imovel.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um imï¿½vel rural ou urbano .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Gabriela Mota
 * @version 1.0
 * @see Municipio
 * @see ImovelBacia
 * @see PessoaImovel
 * @see PoligonoImovel
 */

@Entity
@Table( name = "f_Imovel" )
@NamedQueries( {
		@NamedQuery( name = "Imovel.getPessoa", query = "Select p From PessoaImovel p "
				+ " Where p.imovel.pkImovel = :fkImovel" ),
		@NamedQuery( name = "findAllImovelByProprietario", query = "Select p.imovel From PessoaImovel p "
				+ "Where p.pessoa.pkPessoa = :pkPessoa" ),
		@NamedQuery( name = "Imovel.hasPendencia", query = "Select ie From EmpreendimentoImovel ie, Processo p, PendenciaProcesso pp "+ 
				" Where ie.empreendimento.pkEmpreendimento = p.empreendimento.pkEmpreendimento " +
				"    and pp.processo.pkProcesso = p.pkProcesso" +
				"    and pp.status = 0 " +
				"    and ie.imovel.pkImovel = :pkImovel " ) } )
public class Imovel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2149045946616247624L;

	/**
	 * Chave primária da entidade (artificial seqüêncial).
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkImovel;

	/**
	 * Nome do imóvel rural ou urbano.
	 */
	private String nome;

	/**
	 * Area total real do imovel rural ou urbano (ha).
	 */
	private Double areaTotal;

	/**
	 * área da Reserva Legal do imóvel rural (ha).
	 */
	private Double areaReservaLegal;

	/**
	 * área de Preservação Permanente do imóvel rural (ha).
	 */
	private Double areaPreservacaoPermanente;

	/**
	 * área de ASINDS (área sujeita a inundação sazonal) (ha).
	 */
	private Double asinds;

	/**
	 * ITR/Receita Federal do imovel.
	 */
	private String nirf;

	/**
	 * IPTU.
	 */
	private String inscricaoMunicipal;

	/**
	 * CCIR/INCRA.
	 */
	private String ccirIncra;

	/**
	 * Numero da Certificação do Incra.
	 */
	private String certificacaoIncra;

	/**
	 * Cidade do endereco
	 */
	private String cidade;

	/**
	 * Provincia do endereco
	 */
	private String provincia;

	private Integer versao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Municipio.class )
	@JoinColumn( name = "fkMunicipio" )
	private Municipio municipio;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Estado.class )
	@JoinColumn( name = "fkEstado" )
	private Estado estado;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Pais.class )
	@JoinColumn( name = "fkPais" )
	private Pais pais;

	/**
	 * Roteiro de acesso
	 */
	private String roteiroAcesso;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = RamoAtividade.class )
	@JoinColumn( name = "fkRamoAtividade" )
	private RamoAtividade ramoAtividade;

	/**
	 * Shape do Perimetro
	 */
	private String shapeFileSHP;

	private String shapeFileDBF;

	private String shapeFileSHX;
	
	@Column(name = "tipo")
	@Enumerated(EnumType.ORDINAL)
	private TipoImovel tipo;


	@ManyToOne( targetEntity = Projecao.class )
	@JoinColumn( name = "fkProjecao" )
	private Projecao projecao;
	
	@Lob
	private String outrosDadosPosse;
	
	/**
	 * Imóvel original a partir do qual este imoóvel foi copiado
	 */
	@ManyToOne( targetEntity = Imovel.class )
	@JoinColumn( name = "antecessor_id" )
	private Imovel antecessor;

	/**
	 * Retorna o valor do pkImovel.
	 * 
	 * @return Integer
	 */
	public Integer getPkImovel() {
		return this.pkImovel;
	}

	/**
	 * Define o valor do atributo pkImovel.
	 * 
	 * @param pkImovel
	 *            Integer
	 */
	public void setPkImovel( Integer pkImovel ) {
		this.pkImovel = pkImovel;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return this.nome;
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
	 * Retorna o valor do areaTotal.
	 * 
	 * @return Double
	 */
	public Double getAreaTotal() {
		return this.areaTotal;
	}

	/**
	 * Define o valor do atributo areaTotal.
	 * 
	 * @param areaTotal
	 *            Double
	 */
	public void setAreaTotal( Double areaTotal ) {
		this.areaTotal = areaTotal;
	}

	/**
	 * Retorna o valor da areaReservaLegal.
	 * 
	 * @return Double
	 */
	public Double getAreaReservaLegal() {
		return this.areaReservaLegal;
	}

	/**
	 * Define o valor do atributo areaReservaLegal.
	 * 
	 * @param areaReservaLegal
	 *            Double
	 */
	public void setAreaReservaLegal( Double areaReservaLegal ) {
		this.areaReservaLegal = areaReservaLegal;
	}

	/**
	 * Retorna o valor da areaPreservacaoPermanente.
	 * 
	 * @return Double
	 */
	public Double getAreaPreservacaoPermanente() {
		return this.areaPreservacaoPermanente;
	}

	/**
	 * Define o valor do atributo areaPreservacaoPermanente.
	 * 
	 * @param areaPreservacaoPermanente
	 *            Double
	 */
	public void setAreaPreservacaoPermanente( Double areaPreservacaoPermanente ) {
		this.areaPreservacaoPermanente = areaPreservacaoPermanente;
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
	@XmlTransient
	public Municipio getMunicipio() {
		return this.municipio;
	}

	/**
	 * Retorna o endereco completo do empreendimento
	 * 
	 * @return String
	 */
	public String getRoteiroAcesso() {
		return roteiroAcesso;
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
	 * @return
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
	 * Retorna o valor do atributo/objeto pais.
	 * 
	 * @return
	 */
	@XmlTransient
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
	@XmlTransient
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
	 * Retorna o valor do atributo/objeto ccirIncra.
	 * 
	 * @return String
	 */
	public String getCcirIncra() {
		return ccirIncra;
	}

	/**
	 * Define o valor do atributo/objeto ccirIncra.
	 * 
	 * @param ccirIncra
	 */
	public void setCcirIncra( String ccirIncra ) {
		this.ccirIncra = ccirIncra;
	}

	/**
	 * Retorna o valor do atributo/objeto certificacaoIncra.
	 * 
	 * @return String
	 */
	public String getCertificacaoIncra() {
		return certificacaoIncra;
	}

	/**
	 * Define o valor do atributo/objeto certificacaoIncra.
	 * 
	 * @param certificacaoIncra
	 */
	public void setCertificacaoIncra( String certificacaoIncra ) {
		this.certificacaoIncra = certificacaoIncra;
	}


	public Double getAsinds() {
		return asinds;
	}

	public void setAsinds( Double asinds ) {
		this.asinds = asinds;
	}


	/**
	 * Retorna o valor do atributo/objeto ramoAtividade
	 * 
	 * @return RamoAtividade
	 */
	public RamoAtividade getRamoAtividade() {
		return ramoAtividade;
	}

	/**
	 * Define o valor do atributo/objeto ramoAtividade
	 * 
	 * @param ramoAtividade
	 */
	public void setRamoAtividade( RamoAtividade ramoAtividade ) {
		this.ramoAtividade = ramoAtividade;
	}

	/**
	 * Retorna o proprietário do imóvel.
	 * 
	 * @return Pessoa
	 */
	@XmlTransient
	public Pessoa getPessoa() {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put( "fkImovel", this.getPkImovel() );
		PessoaImovel pessoaImovel =
				QueryUtil.<PessoaImovel> getSingleResultFromNamedQuery( "Imovel.getPessoa", criteria );
		if ( pessoaImovel != null )
			return pessoaImovel.getPessoa();
		else
			return null;
	}

	/**
	 * Retorna o nome do proprietário contatenado com sua identificaï¿½ï¿½o .
	 * 
	 * @return String
	 */
	public String getProprietario() {
		Pessoa pessoa = this.getPessoa();
		return pessoa.getNumeroIdentificacao() + " - " + pessoa.getNomePessoa();
	}

	/**
	 * Retorna o nome da cidade/municipio concatenado com o nome do
	 * estado/provincia.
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
	 * Retorna o nome do ramo de atividade principal do imovel.
	 * 
	 * @return String
	 */
	public String getNomeRamoAtividade() {
		return this.ramoAtividade.getNome();

	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkImovel = [" + this.pkImovel + "], nome = [" + this.nome + "], areaTotal = ["
				+ this.areaTotal + "], nirf = [" + this.nirf
				+ "], tipo = [" + this.tipo + "], roteiro = ["
				+ this.roteiroAcesso + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Imovel> findAll() {
		String order[] = { "nome" };
		return QueryUtil.<Imovel> findAll( Imovel.class, order ).listIterator();
	}

	/**
	 * Retorna os imóveis que atendem aos filtros passados por parametro
	 * 
	 * @param filter
	 * @return PageIterator
	 */
	public static PageIterator<Imovel> findAll( Filter filter ) {
		Map<String, FilterCriteria> parameters = filter.getParameters();
		Map<String, Object> map = new HashMap<String, Object>();
		PessoaFisica pf = null;
		PessoaJuridica pj = null;

		String qry = "Select i From Imovel i";
		boolean where = false;

		FilterCriteria filterCriteria = (FilterCriteria) parameters.get( "fkPessoa" );
		FilterCriteria filterCriteriaPais = (FilterCriteria) parameters.get( "fkPais" );
		FilterCriteria filterCriteriaTipo = (FilterCriteria) parameters.get( "tipo" );
		FilterCriteria tipoIdentificacao = (FilterCriteria) parameters.get( "tipoIdentificacao" );
		FilterCriteria nome = (FilterCriteria) parameters.get( "nome" );
		FilterCriteria cpf = (FilterCriteria) parameters.get( "cpf" );
		FilterCriteria cnpj = (FilterCriteria) parameters.get( "cnpj" );
		FilterCriteria passaporte = (FilterCriteria) parameters.get( "passaporte" );
		FilterCriteria identificacaoEstrangeira =
				(FilterCriteria) parameters.get( "identificacaoEstrangeira" );
		Integer fkPessoa = null;
		if ( filterCriteria != null ) {
			fkPessoa = (Integer) filterCriteria.getValue();
			if ( fkPessoa != null ) {
				if ( !where )
					qry = qry + " Where ";
				else
					qry = qry + " And ";
				where = true;

				qry =
						qry + "i.pkImovel in (" + "Select pi.imovel.pkImovel From PessoaImovel pi "
								+ " Where pi.pessoa.pkPessoa = :fkPessoa )";
				map.put( "fkPessoa", fkPessoa );
			}
		}

		/** SE FOR FILTRADO POR TIPO DE IDENTIFICACAO E POR PESSOA* */
		if ( ( tipoIdentificacao != null ) && ( !tipoIdentificacao.equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;

			if ( ( tipoIdentificacao.getValue().equals( "cpf" ) )
					|| ( tipoIdentificacao.getValue().equals( "passaporte" ) ) ) {
				if ( cpf != null ) {
					pf = PessoaFisica.findByIdentificacao( cpf.getValue().toString() );
					if ( pf != null ) {
						qry =
								qry + "i.pkImovel in (" + "Select pi.imovel.pkImovel From PessoaImovel pi "
										+ " Where pi.pessoa.pkPessoa = :fkPessoa )";
						map.put( "fkPessoa", pf.getPkPessoa() );
					}
				} else {
					pf = PessoaFisica.findByIdentificacao( passaporte.getValue().toString() );
					if ( pf != null ) {
						qry =
								qry + "i.pkImovel in (" + "Select pi.imovel.pkImovel From PessoaImovel pi "
										+ " Where pi.pessoa.pkPessoa = :fkPessoa )";
						map.put( "fkPessoa", pf.getPkPessoa() );
					}
				}
			} else {
				if ( cnpj != null ) {
					pj = PessoaJuridica.findByIdentificacao( cnpj.getValue().toString() );
					if ( pj != null ) {
						qry =
								qry + "i.pkImovel in (" + "Select pi.imovel.pkImovel From PessoaImovel pi "
										+ " Where pi.pessoa.pkPessoa = :fkPessoa )";
						map.put( "fkPessoa", pj.getPkPessoa() );
					}
				} else {
					pj = PessoaJuridica.findByIdentificacao( identificacaoEstrangeira.getValue().toString() );
					if ( pj != null ) {
						qry =
								qry + "i.pkImovel in (" + "Select pi.imovel.pkImovel From PessoaImovel pi "
										+ " Where pi.pessoa.pkPessoa = :fkPessoa )";
						map.put( "fkPessoa", pj.getPkPessoa() );
					}
				}
			}

		}
		/** SE FOR FILTRADO POR NOME * */
		if ( ( nome != null ) && ( !nome.equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " i.nome like :nome";
			map.put( "nome", "%" + nome.getValue() + "%" );
		}
		/** SE FOR FILTRADO POR PAIS * */
		if ( filterCriteriaPais != null && !filterCriteriaPais.getValue().equals( "" ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " i.pais.pkPais = :fkPais";
			map.put( "fkPais", filterCriteriaPais.getValue() );
		}
		/** SE FOR FILTRADO POR TIPO * */
		if ( filterCriteriaTipo != null ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " i.tipo = :tipo";
			map.put( "tipo", filterCriteriaTipo.getValue() );
		}
		return new PageIterator<Imovel>( Imovel.class, filter, qry, "i" );
	}

	/**
	 * Retorna os imï¿½veis que atendem aos filtros passados por parï¿½metro
	 * 
	 * @param filter
	 * @return PageIterator
	 */
	public static PageIterator<Imovel> findAllPlus( Filter filter ) {
		Map<String, FilterCriteria> parameters = filter.getParameters();
		filter.setAscending( false );
		FilterCriteria proprietario = (FilterCriteria) parameters.get( "fkPessoa" );
		FilterCriteria tipo = parameters.get( "tipo" );
		FilterCriteria nome = parameters.get( "nome" );
		FilterCriteria pais = parameters.get( "pais" );
		FilterCriteria estado = parameters.get( "estado" );
		FilterCriteria municipio = parameters.get( "municipio" );
		FilterCriteria cidade = parameters.get( "cidade" );
		FilterCriteria provincia = parameters.get( "provincia" );

		String qry = "Select i From Imovel i";
		boolean where = false;
		/**
		 * Pesquisa pelo nome do imovel
		 */
		if ( ( nome != null ) && ( !nome.equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " upper(i.nome) like concat(concat('%',:nome),'%')";
		}

		/**
		 * Se vier da página externa, deve trazer apenas os imóveis da pessoa
		 * logada
		 */
		if ( proprietario != null ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;

			qry =
					qry + "i.pkImovel in (" + "Select pi.imovel.pkImovel From PessoaImovel pi "
							+ " Where pi.pessoa.pkPessoa = :fkPessoa )";
		} else {

			/**
			 * Se vier da página interna, pode pesquisar pelo proprietario
			 * atraves da sua identificacao
			 */
			if ( ( tipo != null ) && ( !tipo.equals( "" ) ) ) {

				if ( !where )
					qry = qry + " Where ";
				else
					qry = qry + " And ";
				where = true;

				/** SE FOR FILTRADO POR TIPO * */
				if ( ( tipo.getValue().equals( "cpf" ) ) || ( tipo.getValue().equals( "passaporte" ) ) ) {
					qry =
							qry + "i.pkImovel in ("
									+ "Select pi.imovel.pkImovel From PessoaImovel pi, PessoaFisica pf "
									+ " Where pi.pessoa.pkPessoa = pf.pkPessoa" + " And pf."
									+ tipo.getValue() + " = :" + tipo.getValue() + ")";
				} else {
					qry =
							qry + "i.pkImovel in ("
									+ "Select pi.imovel.pkImovel From PessoaImovel pi, PessoaJuridica pj "
									+ " Where pi.pessoa.pkPessoa = pj.pkPessoa " + " And pj."
									+ tipo.getValue() + " = :" + tipo.getValue() + ")";
				}
				parameters.remove( "tipo" );
			}
		}

		/**
		 * Pesquisa pelo pais, cidade e estado
		 */
		if ( ( pais != null ) && ( !pais.equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " i.pais.pkPais = :pais";

		}

		if ( ( municipio != null ) && ( !municipio.equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " i.municipio.pkMunicipio = :municipio";

		}

		if ( ( estado != null ) && ( !estado.equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " i.estado.pkEstado = :estado";

		}

		if ( ( cidade != null ) && ( !cidade.equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " UPPER(i.cidade) like concat(concat('%',:cidade),'%')";

		}

		if ( ( provincia != null ) && ( !provincia.equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " UPPER(i.provincia) like concat(concat('%',:provincia),'%')";

		}

		return new PageIterator<Imovel>( Imovel.class, filter, qry, "i" );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Imovel
	 */
	public static Imovel findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( Imovel.class, pk );
	}

	public String getShapeFileSHP() {
		return shapeFileSHP;
	}

	public void setShapeFileSHP( String shapeFileSHP ) {
		this.shapeFileSHP = shapeFileSHP;
	}

	public String getShapeFileDBF() {
		return shapeFileDBF;
	}

	public void setShapeFileDBF( String shapeFileDBF ) {
		this.shapeFileDBF = shapeFileDBF;
	}

	public Projecao getProjecao() {
		return projecao;
	}

	public void setProjecao( Projecao projecao ) {
		this.projecao = projecao;
	}

	public String getShapeFileSHX() {
		return shapeFileSHX;
	}

	public void setShapeFileSHX( String shapeFileSHX ) {
		this.shapeFileSHX = shapeFileSHX;
	}


	public static List<Imovel> findByProprietario( Pessoa proprietario ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkPessoa", proprietario.getPkPessoa() );

		return QueryUtil.getResultListFromNamedQuery( "findAllImovelByProprietario", map );
	}
	
	public boolean hasPendencia(){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkImovel", this.pkImovel );

		List<Integer> resultados =  QueryUtil.getResultListFromNamedQuery( "Imovel.hasPendencia", map );
		return !resultados.isEmpty();
	}

	public String getNirf() {
		return nirf;
	}

	public void setNirf(String nirf) {
		this.nirf = nirf;
	}

	public String getIncricaoMunicipal() {
		return inscricaoMunicipal;
	}

	public void setIncricaoMunicipal(String inscricaoMunicipal) {
		this.inscricaoMunicipal = inscricaoMunicipal;
	}

	public TipoImovel getTipo() {
		return tipo;
	}

	public void setTipo(TipoImovel tipo) {
		this.tipo = tipo;
	}

	public void setRoteiroAcesso(String roteiroAcesso) {
		this.roteiroAcesso = roteiroAcesso;
	}

	public String getOutrosDadosPosse() {
		return outrosDadosPosse;
	}

	public void setOutrosDadosPosse(String outrosDadosPosse) {
		this.outrosDadosPosse = outrosDadosPosse;
	}

	/**
	 * @return the antecessor
	 */
	public Imovel getAntecessor() {
		return antecessor;
	}

	/**
	 * @param antecessor the antecessor to set
	 */
	public void setAntecessor(Imovel antecessor) {
		this.antecessor = antecessor;
	}

	public Integer getVersao() {
		return versao;
	}

	public void setVersao(Integer versao) {
		this.versao = versao;
	}
}
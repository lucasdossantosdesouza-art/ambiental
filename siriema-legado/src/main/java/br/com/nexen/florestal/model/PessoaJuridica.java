package br.com.nexen.florestal.model;

import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Query;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.apache.commons.lang.StringUtils;

import br.com.nexen.florestal.util.CalendarioUtil;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade PessoaJuridica.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a especialização de pessoa para pessoa
 * jurídica. .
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
@DiscriminatorValue("1")
@NamedQueries( {
		@NamedQuery(name = "findPessoaJuridicaByCNPJ", query = "Select pj From PessoaJuridica pj "
				+ "Where pj.cnpj = :cnpj"),
		@NamedQuery(name = "findPessoaJuridicaByIdentificacaoEstrangeiraAndTipoIdentificacaoEstrangeira", query = "Select pj From PessoaJuridica pj "
				+ "Where pj.identificacaoEstrangeira = :identificacaoEstrangeira "
				+ "and pj.tipoIdentificacaoEstrangeira like concat(concat('%',:tipoIdentificacaoEstrangeira),'%')"),
		@NamedQuery(name = "findPessoaJuridicaByIdentificacaoEstrangeira", query = "Select pj From PessoaJuridica pj "
				+ "Where pj.identificacaoEstrangeira = :identificacaoEstrangeira"),
		@NamedQuery(name = "PessoaFisica.getRepresentanteLegal",
		  query = "Select pf From PessoaJuridica pj, RelacaoPessoa rp, PessoaFisica pf"
				+ " Where pj.pkPessoa = :fkRepresentado"
				+ " And pj.pkPessoa = rp.representado.pkPessoa"
				+ " And rp.tipoRelacao = :tipoRelacao"
				+ " And rp.representante.pkPessoa = pf.pkPessoa"),
		@NamedQuery(name = "PessoaFisica.getRepresentanteLegal2",
	      query = "Select pf From PessoaJuridica pj, RelacaoPessoa rp, PessoaFisica pf"
				+ " Where pj.pkPessoa = :fkRepresentado"
				+ " And pj.pkPessoa = rp.representado.pkPessoa"
				+ " And rp.tipoRelacao = :tipoRelacao"
				+ " And pf.pkPessoa != :fkPessoaFisica "
				+ " And rp.representante.pkPessoa = pf.pkPessoa"),
		@NamedQuery(name = "PessoaJuridica.getPorte", query = " Select pjp.porteEmpresarial From PessoaJuridicaPorte pjp "
				+ " Where pjp.pessoaJuridica.pkPessoa = :pkPessoaJuridica "
				+ " And pjp.ano = :ano "),
		@NamedQuery(name = "PessoaJuridica.findByDocumento", query = "Select p From PessoaJuridica p Where (p.cnpj = :documento Or p.identificacaoEstrangeira = :documento)")
})
public class PessoaJuridica extends Pessoa {
	/**
	 *
	 */
	private static final long serialVersionUID = -4535777960847363670L;

	/**
	 * Razão social da empresa.
	 */
	private String razaoSocial;

	/**
	 * Nome fantasia da empresa.
	 */
	private String nomeFantasia;

	/**
	 * CNPJ da empresa..
	 */
	private String cnpj;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Estado.class)
	@JoinColumn(name = "fkUfInscricaoEstadual")
	private Estado ufInscricaoEstadual;

	/**
	 * Inscrição Estadual da empresa..
	 */
	private String inscricaoEstadual;

	/**
	 * Inscrição Estadual da empresa..
	 */
	private String inscricaoMunicipal;

	/**
	 * Data de início das atividades da empresa..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicioAtividade;

	/**
	 * Natureza Juridica
	 */
	@ManyToOne(targetEntity = NaturezaJuridica.class)
	@JoinColumn(name = "fkNaturezaJuridica", nullable=true)
	private NaturezaJuridica naturezaJuridica;

	/**
	 * Número do CNAE (Classificação Nacional de Atividades Econômicas) em que a
	 * empresa se enquadra. Ver:
	 * http://www.ibge.gov.br/concla/revisao2007.php?l=6.
	 */
	private String cnaeFiscal;

	/**
	 * identificação estrangeira da empresa associada ao imóvel..
	 */
	private String identificacaoEstrangeira;

	/**
	 * Tipo da identificação estrangeira da empresa associada ao imóvel.
	 */
	private String tipoIdentificacaoEstrangeira;

	private SituacaoPessoaJuridica situacaoPessoaJuridica;
	public enum SituacaoPessoaJuridica {

		ATIVA (0, "Ativa"), BAIXADA (1,"Baixada"), CANCELADA (2, "Cancelada"),
		PROVISORIA (3, "Provisória"), SUSPENSA (4, "Suspensa");
	
		private Integer id;
		private String valor;
		
		private SituacaoPessoaJuridica(int id, String valor){
			this.setId(id);
			this.setValor(valor);
		}

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getValor() {
			return valor;
		}

		public void setValor(String valor) {
			this.valor = valor;
		}
	}
	
	private PorteEmpresa porteEmpresa;
	public enum PorteEmpresa {
		
		   MICROEMPRESA_ME(0, "Microempresa (ME)"),
		   MICROEMPREENDEDORINDIVIDUAL_MEI(1, "Microempreendedor Individual (MEI)"),
		   EMPRESADEPEQUENOPORTE_EPP(2,"Empresa de Pequeno Porte (EPP)"),
		   DEMAIS(3,"Demais"),
		   EMPRESADEMEDIOPORTE(4,"Empresa de Médio Porte"),
		   EMPRESADEGRANDEPORTE(5, "Empresa de Grande Porte");
		   
		   
		   private PorteEmpresa(Integer id, String valor) {
				this.id = id;
				this.valor = valor;
			}

			private final Integer id;
			
			/**
			 * 
			 */
			private final String valor;

			/**
			 * 
			 */
			public String getValor() {
				return valor;
			}

			/**
			 * @return the id
			 */
			public Integer getId() {
				return id;
			}
	}
	/**
	 * Informa se a empresa é ou não optante do programa Simples Nacional.
	 */
	private Integer simplesNacional;

	public static final int NAO = 0;

	public static final int SIM = 1;

	/**
	 * Retorna o valor do razaoSocial.
	 *
	 * @return String
	 */
	public String getRazaoSocial() {
		return this.razaoSocial;
	}

	/**
	 * Define o valor do atributo razaoSocial.
	 *
	 * @param razaoSocial
	 *            String
	 */
	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}

	/**
	 * Retorna o valor do nomeFantasia.
	 *
	 * @return String
	 */
	public String getNomeFantasia() {
		return this.nomeFantasia;
	}

	/**
	 * Define o valor do atributo nomeFantasia.
	 *
	 * @param nomeFantasia
	 *            String
	 */
	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}

	/**
	 * Retorna o valor do cnpj.
	 *
	 * @return String
	 */
	public String getCnpj() {
		return this.cnpj;
	}

	/**
	 * Define o valor do atributo cnpj.
	 *
	 * @param cnpj
	 *            String
	 */
	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}


	/**
	 * Retorna o valor do atributo/objeto ufInscricaoEstadual.
	 *
	 * @return Estado
	 */
	public Estado getUfInscricaoEstadual() {
		return ufInscricaoEstadual;
	}

	/**
	 * Define o valor do atributo/objeto ufInscricaoEstadual.
	 *
	 * @param ufInscricaoEstadual
	 */
	public void setUfInscricaoEstadual(Estado ufInscricaoEstadual) {
		this.ufInscricaoEstadual = ufInscricaoEstadual;
	}



	/**
	 * Retorna o valor do inscricaoEstadual.
	 *
	 * @return String
	 */
	public String getInscricaoEstadual() {
		return this.inscricaoEstadual;
	}

	/**
	 * Define o valor do atributo inscricaoEstadual.
	 *
	 * @param inscricaoEstadual
	 *            String
	 */
	public void setInscricaoEstadual(String inscricaoEstadual) {
		this.inscricaoEstadual = inscricaoEstadual;
	}

	/**
	 * Retorna o valor do dataInicioAtividade.
	 *
	 * @return String
	 */
	public Date getDataInicioAtividade() {
		return this.dataInicioAtividade;
	}

	/**
	 * Define o valor do atributo dataInicioAtividade.
	 *
	 * @param dataInicioAtividade
	 *            String
	 */
	public void setDataInicioAtividade(Date dataInicioAtividade) {
		this.dataInicioAtividade = dataInicioAtividade;
	}

	/**
	 * Retorna o valor do cnaeFiscal.
	 *
	 * @return String
	 */
	public String getCnaeFiscal() {
		return this.cnaeFiscal;
	}

	/**
	 * Define o valor do atributo cnaeFiscal.
	 *
	 * @param cnaeFiscal
	 *            String
	 */
	public void setCnaeFiscal(String cnaeFiscal) {
		this.cnaeFiscal = cnaeFiscal;
	}

	/**
	 * Retorna o valor do identificacaoEstrangeira.
	 *
	 * @return String
	 */
	public String getIdentificacaoEstrangeira() {
		return this.identificacaoEstrangeira;
	}

	/**
	 * Define o valor do atributo identificacaoEstrangeira.
	 *
	 * @param identificacaoEstrangeira
	 *            String
	 */
	public void setIdentificacaoEstrangeira(String identificacaoEstrangeira) {
		this.identificacaoEstrangeira = identificacaoEstrangeira;
	}

	/**
	 * Retorna o valor do tipoIdentificacaoEstrangeira.
	 *
	 * @return String
	 */
	public String getTipoIdentificacaoEstrangeira() {
		return this.tipoIdentificacaoEstrangeira;
	}

	/**
	 * Define o valor do atributo tipoIdentificacaoEstrangeira.
	 *
	 * @param tipoIdentificacaoEstrangeira
	 *            String
	 */
	public void setTipoIdentificacaoEstrangeira(
			String tipoIdentificacaoEstrangeira) {
		this.tipoIdentificacaoEstrangeira = tipoIdentificacaoEstrangeira;
	}

	public String getCnpjIdEstrangeira() {
		if (StringUtils.isNotEmpty(this.cnpj)) {
			return this.cnpj;
		} else {
			return this.identificacaoEstrangeira;
		}
	}

	public SituacaoPessoaJuridica getSituacaoPessoaJuridica() {
		return situacaoPessoaJuridica;
	}

	public void setSituacaoPessoaJuridica(
			SituacaoPessoaJuridica situacaoPessoaJuridica) {
		this.situacaoPessoaJuridica = situacaoPessoaJuridica;
	}

	public PorteEmpresa getPorteEmpresa() {
		return porteEmpresa;
	}

	public void setPorteEmpresa(PorteEmpresa porteEmpresa) {
		this.porteEmpresa = porteEmpresa;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 *
	 * @return String
	 */
	public String toString() {
		return "pkPessoaJuridica = [" + getPkPessoa() + "], razaoSocial = ["
				+ this.razaoSocial + "], nomeFantasia = [" + this.nomeFantasia
				+ "], cnpj = [" + this.cnpj + "], inscricaoEstadual = ["
				+ this.inscricaoEstadual + "], dataInicioAtividade = ["
				+ this.dataInicioAtividade + "], naturezaJuridica = ["
				+ this.naturezaJuridica + "], cnaeFiscal = [" + this.cnaeFiscal
				+ "], identificacaoEstrangeira = ["
				+ this.identificacaoEstrangeira
				+ "], tipoIdentificacaoEstrangeira = ["
				+ this.tipoIdentificacaoEstrangeira + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 *
	 * @return Iterator
	 */
	public static Iterator<PessoaJuridica> findAll() {
		String order[] = { "razaoSocial" };
		return QueryUtil.findAll(PessoaJuridica.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 *
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PessoaJuridica
	 */
	public static PessoaJuridica findByPrimaryKey(Integer pk) {
		return (PessoaJuridica) QueryUtil.find(PessoaJuridica.class, pk);
	}

	public static PessoaJuridica findByPrimaryKey(Integer pk, EntityManager em) {
		return (PessoaJuridica) QueryUtil.find(PessoaJuridica.class, pk, em);
	}

	public static PageIterator<Pessoa> findAll(Filter filter) {
		return new PageIterator<Pessoa>(PessoaJuridica.class, filter);
	}

	public void setNaturezaJuridica(NaturezaJuridica naturezaJuridica) {
		this.naturezaJuridica = naturezaJuridica;
	}

	public String getInscricaoMunicipal() {
		return inscricaoMunicipal;
	}

	public void setInscricaoMunicipal(String inscricaoMunicipal) {
		this.inscricaoMunicipal = inscricaoMunicipal;
	}

	public NaturezaJuridica getNaturezaJuridica() {
		return naturezaJuridica;
	}

	public Integer getSimplesNacional() {
		return simplesNacional;
	}

	public void setSimplesNacional(Integer simplesNacional) {
		this.simplesNacional = simplesNacional;
	}

	public int getCnpjIdentificacao() {
		if (this.cnpj != null) {
			return Pessoa.CNPJ;
		} else {
			return Pessoa.ID_ESTRANGEIRA;
		}
	}

	public String getNumCnpjIdentificacao() {
		if (this.cnpj != null) {
			return this.cnpj;
		} else {
			return this.identificacaoEstrangeira;
		}
	}

	/**
	 * Retorna a Pessoa Jurídica pelo login (número de identificação, que pode
	 * ser o CNPJ ou IDENTIFICAÇÃO ESTRANGEIRA)
	 *
	 * @param identificacao
	 * @return
	 */
	public static PessoaJuridica findByIdentificacao(String identificacao) {
		PessoaJuridica pessoaJuridica = null;
		// procura pessoa jurídica pelo CNPJ
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("cnpj", identificacao);
		pessoaJuridica = QueryUtil.<PessoaJuridica>getSingleResultFromNamedQuery("findPessoaJuridicaByCNPJ", criteria);


		// procura pessoa jurídica pelo numero da IDENTIFICAÇÃO EXTRANGEIRA
		if (pessoaJuridica == null) {
			criteria = new HashMap<String, Object>();
			criteria.put("identificacaoEstrangeira", identificacao);
			pessoaJuridica = QueryUtil.<PessoaJuridica>getSingleResultFromNamedQuery("findPessoaJuridicaByIdentificacaoEstrangeira", criteria);
		}

		return pessoaJuridica;
	}

	/**
	 * Retorna a Pessoa Jurídica pelo login (número de identificação, que pode
	 * ser o CNPJ ou IDENTIFICAÇÃO ESTRANGEIRA)
	 *
	 * @param identificacao
	 * @return
	 */
	public static PessoaJuridica findByIdentificacao(String identificacao,
			EntityManager em) {
		PessoaJuridica pessoaJuridica = null;
		// procura pessoa jurídica pelo CNPJ
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("cnpj", identificacao);
		pessoaJuridica = QueryUtil.<PessoaJuridica>getSingleResultFromNamedQuery("findPessoaJuridicaByCNPJ", criteria, em);

		// procura pessoa jurídica pelo numero da IDENTIFICAÇÃO EXTRANGEIRA
		if (pessoaJuridica == null) {
			criteria = new HashMap<String, Object>();
			criteria.put("identificacaoEstrangeira", identificacao);
			pessoaJuridica = QueryUtil.<PessoaJuridica>getSingleResultFromNamedQuery(
					"findPessoaJuridicaByIdentificacaoEstrangeira", criteria,
					em);
		}

		return pessoaJuridica;
	}

	/**
	 * Retorna a Pessoa Jurídica pelo login (número de identificação, que pode
	 * ser o CNPJ ou IDENTIFICAÇÃO ESTRANGEIRA) e pelo
	 * TipoIdentificacaoEstrangeira
	 *
	 * @param identificacao
	 * @param tipoIdentificacaoEstrangeira
	 * @return
	 */
	public static PessoaJuridica findByIdentificacao(String identificacao,
			String tipoIdentificacaoEstrangeira) {
		PessoaJuridica pessoaJuridica = null;
		// procura pessoa jurídica pelo CNPJ
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("cnpj", identificacao);
		pessoaJuridica = QueryUtil.getSingleResultFromNamedQuery(
				"findPessoaJuridicaByCNPJ", criteria);

		// procura pessoa jurídica pelo numero da IDENTIFICAÇÃO EXTRANGEIRA
		if (pessoaJuridica == null) {
			criteria = new HashMap<String, Object>();
			criteria.put("identificacaoEstrangeira", identificacao);
			criteria.put("tipoIdentificacaoEstrangeira", tipoIdentificacaoEstrangeira);
			pessoaJuridica = QueryUtil
					.getSingleResultFromNamedQuery(
							"findPessoaJuridicaByIdentificacaoEstrangeiraAndTipoIdentificacaoEstrangeira",
							criteria);
		}

		return pessoaJuridica;
	}

	public PessoaFisica getRepresentanteLegal() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkRepresentado", getPkPessoa());
		criteria.put("tipoRelacao", new Integer(
				RelacaoPessoa.REPRESENTANTE_LEGAL));
		Iterator<PessoaFisica> pf = QueryUtil.<PessoaFisica>getResultListFromNamedQuery(
				"PessoaFisica.getRepresentanteLegal", criteria).listIterator();
		if(pf!=null && pf.hasNext()){
			return pf.next();
		}else{
			return null;
		}
	}

	public Integer getFkRepresentanteLegal() {
		Integer fkRepresentante = null;
		if (this.getRepresentanteLegal() != null) {
			fkRepresentante = this.getRepresentanteLegal().getPkPessoa();
		}

		return fkRepresentante;
	}

	public PessoaFisica getRepresentanteLegal2() {
		PessoaFisica representanteLegal = this.getRepresentanteLegal();
		if (representanteLegal != null) {
			Map<String, Object> criteria = new HashMap<String, Object>();
			criteria.put("fkRepresentado", getPkPessoa());
			criteria.put("tipoRelacao", new Integer(
					RelacaoPessoa.REPRESENTANTE_LEGAL));
			criteria.put("fkPessoaFisica", representanteLegal.getPkPessoa());
			return QueryUtil.getSingleResultFromNamedQuery(
					"PessoaFisica.getRepresentanteLegal2", criteria);
		} else {
			return null;
		}
	}

	public Integer getFkRepresentanteLegal2() {
		Integer fkRepresentante = null;
		if (this.getRepresentanteLegal2() != null) {
			fkRepresentante = this.getRepresentanteLegal2().getPkPessoa();
		}

		return fkRepresentante;
	}

	public PessoaFisica getProcurador() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkRepresentante", getPkPessoa());
		criteria.put("tipoRelacao", new Integer(RelacaoPessoa.PROCURADOR));
		return QueryUtil.getSingleResultFromNamedQuery(
				"PessoaFisica.getRepresentanteLegal", criteria);
	}

	public Integer getFkProcurador() {
		Integer fkRepresentante = null;
		if (this.getProcurador() != null) {
			fkRepresentante = this.getProcurador().getPkPessoa();
		}

		return fkRepresentante;
	}

	/**
	 * Apaga todas as atividades associadas a esse CTE
	 */
	public void removePortes(EntityManager em) {
		String qry = "Delete From PessoaJuridicaPorte Where pessoaJuridica.pkPessoaJuridica = :fkPessoaJuridica";
		Query query = em.createQuery(qry);
		query.setParameter("fkPessoaJuridica", getPkPessoa());
		query.executeUpdate();
	}

	/**
	 * Cria um objeto PessoaJuridicaPorte associando o porteWS a Pessoa Juridica
	 *
	 * @param porteWS
	 * @param broker
	 * @return PessoaJuridicaPorte
	 */
//	public PessoaJuridicaPorte adicionaPorteWS(br.com.nexen.florestal.webservice.binding.Porte porteWS) {
//		PessoaJuridicaPorte pessoaJuridicaPorte = null;
//		PorteEmpresarial porte = PorteEmpresarial.findByCodigo(porteWS.getCodigoPorte());
//
//		if (porte != null) {
//			pessoaJuridicaPorte = new PessoaJuridicaPorte();
//			pessoaJuridicaPorte.setPessoaJuridica(this);
//			pessoaJuridicaPorte.setPorte(porte);
//			if (porteWS.getAnoFinanceiro() != 0) {
//				pessoaJuridicaPorte.setAno(porteWS.getAnoFinanceiro());
//			}
//		}
//		return pessoaJuridicaPorte;
//	}

	/**
	 * Retorna o porte da pessoa em um determinado ano
	 *
	 * @param ano
	 * @return Porte
	 */
	// TODO COLOCAR ESSA LOGICA EM UM FACADE
	public Porte getPorte(Integer ano) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkPessoaJuridica", getPkPessoa());
		criteria.put("ano", ano);
		return QueryUtil.getSingleResultFromNamedQuery(
				"PessoaJuridica.getPorte", criteria);
	}

	public Porte getPorte(Integer ano, EntityManager em)
			throws FacadeWarnException {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkPessoaJuridica", getPkPessoa());
		criteria.put("ano", ano);
		return QueryUtil.getSingleResultFromNamedQuery(
				"PessoaJuridica.getPorte", criteria, em);
	}

	/**
	 * Retorna o porte da pessoa do ano atual
	 *
	 * @return String
	 */
	public String getPorteAnoAtual() {
		Integer ano = CalendarioUtil.getAnoAtual();
		Porte porte = this.getPorte(ano);

		if (porte != null) {
			return porte.getNome();
		}
		return "--";
	}

	/**
	 * getTipoIdentificacao Retorna o tipo identificação da pessoa fisica(CPF ou
	 * Passaporte) ou juridica(CNPJ ou Identificação Estrangeira)
	 *
	 * @return String
	 */
	public Integer getTipoIdentificacao() {
		return this.getCnpjIdentificacao();
	}

	/**
	 * getNumeroIdentificacao Retorna o numero de identificação da pessoa
	 * fisica(CPF ou Passaporte) ou juridica(CNPJ ou Identificação Estrangeira)
	 *
	 * @return String
	 */
	public String getNumeroIdentificacao() {
		return this.getNumCnpjIdentificacao();
	}

	public String getNomePessoa() {
		return this.getRazaoSocial();
	}

	public Iterator<NaturezaJuridica> naturezaJuridica(){
		return NaturezaJuridica.findAll(); 
	}
}


package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.AreaAbrangenciaAcao;
import br.gov.ms.imasul.siriema.domain.Periodicidade;
import br.gov.ms.imasul.siriema.domain.SituacaoAcao;
import br.gov.ms.imasul.siriema.domain.StatusAcaoEducacao;
import br.gov.ms.imasul.siriema.domain.TipoAcao;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa uma Ação de Educação Ambiental
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "AcaoEducacao.findAllExterno", query = "SELECT a FROM AcaoEducacao a WHERE a.proponente = :proponente ORDER BY a.titulo ASC")
})
@Table(name = "f_AcaoEducacao")
public class AcaoEducacao extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Título da Ação de Educação Ambiental
	 */
	private String titulo;

	/**
	 * Objetivo da Ação
	 */
	private String objetivo;
	
	/**
	 * Valor Estimado da ação.
	 */
	private Double valorEstimado;
	
	/**
	 * Data de Início da Ação de Educação Ambiental.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicio;

	/**
	 * Data de conclusão da Ação de Educação Ambiental
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataFim;

	/**
	 * Identifica se a Ação de Educação Ambiental é permanente.
	 */
	private Boolean permanente;

	/**
	 * Identifica se a Ação de Educação Ambiental é periódica.
	 */
	private Boolean periodica;

	/**
	 * Identifica se a Ação de Educação Ambiental é feita em parceria.
	 */
	private Boolean parceria;

	/**
	 * Fonte Financiadora da Ação de Educação Ambiental.
	 */
	private String fonteFinanciadora;

	/**
	 * Detalhamento da Ação de Educação Ambiental.
	 */
	private String detalhe;

	/**
	 * Campo onde se descreve os Resultados Obtidos da Ação de Educação Ambiental.
	 */
	private String resultadosObtidos;

	/**
	 * Equipe Técnica da Ação de Educação Ambiental.
	 */
	private String equipeTecnica;
		
	/**
	 * Sítio na Internet da Ação de Educação
	 */
	private String site;
		
	/**
	 * Local detalhado para abrangências Regionais e Internacionais da Ação de Educação
	 */
	private String local;
		
	/**
	 * Informações adicionais da Ação de Educação Ambiental.
	 */
	private String informacoesAdicionais;
		
	/**
	 * Descrição opcional da Justificativa.
	 */
	private String descricaoJustificativa;
	
	/**
	 * Identifica a Área de Abrangência de uma Ação de Educação Ambiental.
	 */
	@Column(name = "areaAbrangencia_id")
	@Enumerated(EnumType.ORDINAL)
	private AreaAbrangenciaAcao areaAbrangencia;

	/**
	 * Identifica a Justificativa de Cancelamento/Paralização da Ação de Educação Ambiental.
	 */
	@JoinColumn(name = "justificativaParalisacao_id")
	@ManyToOne(targetEntity = JustificativaParalisacaoAcao.class)
	private JustificativaParalisacaoAcao justificativaParalisacao;

	/**
	 * Identifica o Município de uma Ação de Educação Ambiental
	 */
	@JoinColumn(name = "municipoAbrangencia_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipoAbrangencia;

	/**
	 * Identifica a Periodicidade da Ação de Educação Ambiental.
	 */
	@Column(name = "periodicidade_id")
	@Enumerated(EnumType.ORDINAL)
	private Periodicidade periodicidade;

	/**
	 * Identifica a Pessoa Jurídica Proponente de uma Ação de Educação Ambiental
	 */
	@JoinColumn(name = "proponente_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa proponente;

	/**
	 * Identifica a Situação da Ação de Educação Ambiental.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoAcao situacao;
	
	/**
	 * Identifica o Status da Ação de Educação Ambiental.
	 */
	@Column(name = "status_id")
	@Enumerated(EnumType.ORDINAL)
	private StatusAcaoEducacao status;

	/**
	 * Identifica o Tipo de uma Ação de Educação Ambiental.
	 */
	@Column(name = "tipo_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoAcao tipo;
	
	/**
	 * Define a data que a ação foi cadastrada
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCadastro;

	/**
	 *
	 */
	public String getTitulo() {
		return this.titulo;
	}

	/**
	 *
	 */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	/**
	 *
	 */
	public String getObjetivo() {
		return this.objetivo;
	}

	/**
	 *
	 */
	public void setObjetivo(String objetivo) {
		this.objetivo = objetivo;
	}
	
	/**
	 * 
	 */
	public Double getValorEstimado() {
		return this.valorEstimado;
	}

	/**
	 * 
	 */
	public void setValorEstimado(Double valorEstimado) {
		this.valorEstimado = valorEstimado;
	}

	/**
	 *
	 */
	public Date getDataInicio() {
		return this.dataInicio;
	}

	/**
	 *
	 */
	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	/**
	 *
	 */
	public Date getDataFim() {
		return this.dataFim;
	}

	/**
	 *
	 */
	public void setDataFim(Date dataFim) {
		this.dataFim = dataFim;
	}

	/**
	 *
	 */
	public Boolean getPermanente() {
		return this.permanente;
	}

	/**
	 *
	 */
	public void setPermanente(Boolean permanente) {
		this.permanente = permanente;
	}

	/**
	 *
	 */
	public Boolean getPeriodica() {
		return this.periodica;
	}

	/**
	 *
	 */
	public void setPeriodica(Boolean periodica) {
		this.periodica = periodica;
	}

	/**
	 *
	 */
	public Boolean getParceria() {
		return this.parceria;
	}

	/**
	 *
	 */
	public void setParceria(Boolean parceria) {
		this.parceria = parceria;
	}

	/**
	 *
	 */
	public String getFonteFinanciadora() {
		return this.fonteFinanciadora;
	}

	/**
	 *
	 */
	public void setFonteFinanciadora(String fonteFinanciadora) {
		this.fonteFinanciadora = fonteFinanciadora;
	}

	/**
	 *
	 */
	public String getDetalhe() {
		return this.detalhe;
	}

	/**
	 *
	 */
	public void setDetalhe(String detalhe) {
		this.detalhe = detalhe;
	}

	/**
	 *
	 */
	public String getResultadosObtidos() {
		return this.resultadosObtidos;
	}

	/**
	 *
	 */
	public void setResultadosObtidos(String resultadosObtidos) {
		this.resultadosObtidos = resultadosObtidos;
	}

	/**
	 *
	 */
	public String getEquipeTecnica() {
		return this.equipeTecnica;
	}

	/**
	 *
	 */
	public void setEquipeTecnica(String equipeTecnica) {
		this.equipeTecnica = equipeTecnica;
	}
		
	/**
	 * 
	 */
	public String getSite() {
		return this.site;
	}

	/**
	 * 
	 */
	public void setSite(String site) {
		this.site = site;
	}
		
	/**
	 * 
	 */
	public String getLocal() {
		return this.local;
	}

	/**
	 * 
	 */
	public void setLocal(String local) {
		this.local = local;
	}
		
	/**
	 * 
	 */
	public String getInformacoesAdicionais() {
		return this.informacoesAdicionais;
	}

	/**
	 * 
	 */
	public void setInformacoesAdicionais(String informacoesAdicionais) {
		this.informacoesAdicionais = informacoesAdicionais;
	}
	
	/**
	 * 
	 */
	public String getDescricaoJustificativa() {
		return descricaoJustificativa;
	}
	
	/**
	 * 
	 */
	public void setDescricaoJustificativa(String descricaoJustificativa) {
		this.descricaoJustificativa = descricaoJustificativa;
	}

	/**
	 * 
	 */
	public AreaAbrangenciaAcao getAreaAbrangencia() {
		return this.areaAbrangencia;
	}

	/**
	 *
	 */
	public void setAreaAbrangencia(AreaAbrangenciaAcao areaAbrangencia) {
		this.areaAbrangencia = areaAbrangencia;
	}

	/**
	 *
	 */
	public JustificativaParalisacaoAcao getJustificativaParalisacao() {
		return this.justificativaParalisacao;
	}

	/**
	 *
	 */
	public void setJustificativaParalisacao(JustificativaParalisacaoAcao justificativaParalisacao) {
		this.justificativaParalisacao = justificativaParalisacao;
	}

	/**
	 *
	 */
	public Municipio getMunicipoAbrangencia() {
		return this.municipoAbrangencia;
	}

	/**
	 *
	 */
	public void setMunicipoAbrangencia(Municipio municipoAbrangencia) {
		this.municipoAbrangencia = municipoAbrangencia;
	}

	/**
	 *
	 */
	public Periodicidade getPeriodicidade() {
		return this.periodicidade;
	}

	/**
	 *
	 */
	public void setPeriodicidade(Periodicidade periodicidade) {
		this.periodicidade = periodicidade;
	}

	/**
	 *
	 */
	public Pessoa getProponente() {
		return this.proponente;
	}

	/**
	 *
	 */
	public void setProponente(Pessoa proponente) {
		this.proponente = proponente;
	}

	/**
	 *
	 */
	public SituacaoAcao getSituacao() {
		return this.situacao;
	}

	/**
	 *
	 */
	public void setSituacao(SituacaoAcao situacao) {
		this.situacao = situacao;
	}

	/**
	 *
	 */
	public TipoAcao getTipo() {
		return this.tipo;
	}

	/**
	 *
	 */
	public void setTipo(TipoAcao tipo) {
		this.tipo = tipo;
	}

	/**
	 * Entidade que representa uma Atividade de uma Ação de Educação Ambiental
	 */
	@OneToMany(mappedBy = "acaoEducacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AcaoEducacaoAtividade> acaoEducacaoAtividades = new ArrayList<AcaoEducacaoAtividade>();

	/**
	 *
	 */
	public List<AcaoEducacaoAtividade> getAcaoEducacaoAtividades() {
		return acaoEducacaoAtividades;
	}

	/**
	 * Entidade que representa as Imagens incluídas na Galeria do Ponto de Monitoramento.
	 */
	@OneToMany(mappedBy = "acaoEducacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AcaoEducacaoArquivo> acaoEducacaoArquivos = new ArrayList<AcaoEducacaoArquivo>();

	/**
	 *
	 */
	public List<AcaoEducacaoArquivo> getAcaoEducacaoArquivos() {
		return acaoEducacaoArquivos;
	}
		
	/**
	 * Entidade que representa um Parceiro de uma ação de Educação Ambiental
	 */
	@OneToMany(mappedBy = "acaoEducacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AcaoEducacaoParceiro> acaoEducacaoParceiros = new ArrayList<AcaoEducacaoParceiro>();
	
	/**
	 * 
	 */
	public List<AcaoEducacaoParceiro> getAcaoEducacaoParceiros() {
		return acaoEducacaoParceiros;
	}
		
	/**
	 * Entidade que representa as Empresas Parceiras de uma Ação de Educação Ambiental.
	 */
	@OneToMany(mappedBy = "acaoEducacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AcaoEducacaoParceria> acaoEducacaoParcerias = new ArrayList<AcaoEducacaoParceria>();

	/**
	 *
	 */
	public List<AcaoEducacaoParceria> getAcaoEducacaoParcerias() {
		return acaoEducacaoParcerias;
	}

	/**
	 * Entidade que representa o Público Alvo de uma Ação de Educação Ambiental.
	 */
	@OneToMany(mappedBy = "acaoEducacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AcaoEducacaoPublico> acaoEducacaoPublicos = new ArrayList<AcaoEducacaoPublico>();

	/**
	 *
	 */
	public List<AcaoEducacaoPublico> getAcaoEducacaoPublicos() {
		return acaoEducacaoPublicos;
	}

	/**
	 * Entidade que representa a Motivação de uma Ação de Educação Ambiental.
	 */
	@OneToMany(mappedBy = "acaoEducacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AcaoEducacaoMotivacao> acaoEducacaoMotivacoes = new ArrayList<AcaoEducacaoMotivacao>();

	/**
	 *
	 */
	public List<AcaoEducacaoMotivacao> getAcaoEducacaoMotivacoes() {
		return acaoEducacaoMotivacoes;
	}

	/**
	 * Entidade que representa a Temática de uma Ação de Educação Ambiental.
	 */
	@OneToMany(mappedBy = "acaoEducacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AcaoEducacaoTematica> acaoEducacaoTematicas = new ArrayList<AcaoEducacaoTematica>();

	/**
	 *
	 */
	public List<AcaoEducacaoTematica> getAcaoEducacaoTematicas() {
		return acaoEducacaoTematicas;
	}

	/**
	 * Entidade que representa as Bacias de uma Ação de Educação Ambiental.
	 */
	@OneToMany(mappedBy = "acaoEducacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AcaoEducacaoBacia> acaoEducacaoBacias = new ArrayList<AcaoEducacaoBacia>();

	/**
	 *
	 */
	public List<AcaoEducacaoBacia> getAcaoEducacaoBacias() {
		return acaoEducacaoBacias;
	}

	/**
	 * Entidade que representa o Bioma da Ação de Educação Ambiental.
	 */
	@OneToMany(mappedBy = "acaoEducacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AcaoEducacaoBioma> acaoEducacaoBiomas = new ArrayList<AcaoEducacaoBioma>();

	/**
	 *
	 */
	public List<AcaoEducacaoBioma> getAcaoEducacaoBiomas() {
		return acaoEducacaoBiomas;
	}
		
	/**
	 * Entidade que representa os Direcionamentos de uma Ação de Educação Ambiental.
	 */
	@OneToMany(mappedBy = "acaoEducacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AcaoEducacaoDirecionamento> acaoEducacaoDirecionamentos = new ArrayList<AcaoEducacaoDirecionamento>();
	
	/**
	 * 
	 */
	public List<AcaoEducacaoDirecionamento> getAcaoEducacaoDirecionamentos() {
		return acaoEducacaoDirecionamentos;
	}

	public Date getDataCadastro() {
		return dataCadastro;
	}

	public void setDataCadastro(Date dataCadastro) {
		this.dataCadastro = dataCadastro;
	}

	public StatusAcaoEducacao getStatus() {
		return status;
	}

	public void setStatus(StatusAcaoEducacao status) {
		this.status = status;
	}
		

}
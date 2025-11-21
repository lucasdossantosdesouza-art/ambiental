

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
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso;
import br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa uma Declaração de Uso de Recursos Hídricos.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "DeclaracaoUso.autocomplete", query = "SELECT a from DeclaracaoUso a Where a.numero LIKE :numero"),
	@NamedQuery(name = "DeclaracaoUso.findAllInterno", query = "SELECT a from DeclaracaoUso a Where a.situacao != br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.INCOMPLETA "
																+ "ORDER BY a.numero DESC"),
	@NamedQuery(name = "DeclaracaoUso.countAllInterno", query = "SELECT count(a) from DeclaracaoUso a Where a.situacao != br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.INCOMPLETA"),
	@NamedQuery(name = "DeclaracaoUso.findAllExterno", query = "SELECT a from DeclaracaoUso a Where a.requerente.id = :requerenteId "
			+ "And a.situacao != br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.RETIFICADA ORDER BY a.numero DESC"),
	@NamedQuery(name = "DeclaracaoUso.countAllExterno", query = "SELECT count(a) from DeclaracaoUso a Where a.requerente.id = :requerenteId and a.situacao != br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.RETIFICADA"),
	@NamedQuery(name = "DeclaracaoUso.findAllDeclaracoesGeradas", query = "SELECT a from DeclaracaoUso a Where a.declaracaoAntecessora = :antecessora"),
	@NamedQuery(name = "DeclaracaoUso.findAllByRequerenteAndTipoFinalidadeAndNotTipoPonto", query = "SELECT a from DeclaracaoUso a Where a.requerente = :requerente "
			+ "And a.tipoFinalidadeUso = :tipoFinalidadeUso And a.tipoPontoInterferencia != :tipoPontoInterferencia "
			+ "And a.situacao != br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.EM_RETIFICACAO "
			+ "And a.situacao != br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.RETIFICADA "
			+ "And a.situacao != br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.INCOMPLETA "
			+ "And a.situacao != br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.CANCELADA"),
	@NamedQuery(name = "DeclaracaoUso.findAllDeclaracaoUsoBySituacaoAprovado", query = "Select p.declaracaoUso From ProcessoOutorgaDeclaracaoUso p "
			+ "Where p.processoOutorga.situacaoOutorga = br.gov.ms.imasul.siriema.domain.SituacaoOutorga.DEFERIDO"),
	@NamedQuery(name = "DeclaracaoUso.findAllDURHsInsignificantes", query = "Select d From DeclaracaoUso d Where d.situacao in :situacoes "
			+ "and d.tipoPontoInterferencia in :tiposPontoInterferencia and d.pontoInterferencia.subBacia.id in :subBacias"),
	@NamedQuery(name = "DeclaracaoUso.findAllSujeitaAOutorgaAndUsaAgua", query = "Select d From DeclaracaoUso d Where d.situacao = :situacao "
			+ "and d.pontoInterferencia.usaAgua = :usaAgua and d.tipoPontoInterferencia in :tiposPontoInterferencia and d.pontoInterferencia.subBacia.id in :subBacias"),
	@NamedQuery(name = "DeclaracaoUso.findAllReferenciasDURH", query = "SELECT du from DeclaracaoUso du Where du.referencia = :durh and du.situacao = br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.RETIFICADA ORDER BY du.numero DESC"),
	@NamedQuery(name = "DeclaracaoUso.findLastDURHTransferidaByReferencia", query = "SELECT du from DeclaracaoUso du Where du.situacao = br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.TRANSFERIDA and du.referencia = :declaracaoUso ORDER BY du.versao DESC")
	
})
@Table(name = "f_DeclaracaoUso")
public class DeclaracaoUso extends BaseEntity {

	public DeclaracaoUso() {
		super();
		this.vazaoInsuficiente = false;
		this.aquiferoSemMunicipio = false;
	}

	public DeclaracaoUso(String numero) {
		super();
		this.numero = numero;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Data de Criação da Declaração de Uso armazenada automaticamente pelo sistema.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	/**
	 * Numeração sequencial gerada automaticamente pelo sistema seguindo o formato DURH00X.
	 */
	private String numero;

	/**
	 * Justificativa do cancelamento da Declaração de Uso.
	 */
	private String justificativa;

	/**
	 * Observações do aceite ou recusa da Declaração de Uso.
	 */
	private String observacoes;
	
	/**
	 * Codigo de Segurança de 16 digitos gerado na Conclusão do CAR.
	 */
	private String codigoSeguranca;
	
	/**
	 * Data de Envio da Declaração de Uso armazenada automaticamente pelo sistema.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEnvio;
		
	/**
	 * Data de Validação da Declaração de Uso armazenada automaticamente pelo sistema.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataValidacao;
	
	/**
	 * DURH de Origem da Declaração de uso.
	 */
	@JoinColumn(name = "durhOrigem_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso durhOrigem;
	
	/**
	 * Declaração de Uso antecessora.
	 */
	@JoinColumn(name = "declaracaoAntecessora_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso declaracaoAntecessora;
		
	/**
	 * Finalidade de Uso da Declaração de Uso de Recursos Hídricos.
	 */
	@JoinColumn(name = "finalidadeUso_id")
	@OneToOne(targetEntity = FinalidadeUso.class, cascade={CascadeType.REFRESH})
	private FinalidadeUso finalidadeUso;
		
	/**
	 * Ponto de Interferência da Declaração de Uso de Recursos Hídricos.
	 */
	@JoinColumn(name = "pontoInterferencia_id")
	@OneToOne(targetEntity = PontoInterferencia.class)
	private PontoInterferencia pontoInterferencia;
		
	/**
	 * Pessoa a qual a Declaração de Uso pertence.
	 */
	@JoinColumn(name = "requerente_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa requerente;
		
	/**
	 * responsável técnico pela Declaração de Uso.
	 */
	@JoinColumn(name = "responsavelTecnico_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelTecnico;
		
	/**
	 * Situação da Declaração de Uso.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoDeclaracaoUso situacao;

	@Column(name = "situacaoAnterior_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoDeclaracaoUso situacaoAnterior;
		
	/**
	 * técnico responsável pela última ação realizada na Declaração de Uso.
	 */
	@JoinColumn(name = "tecnicoAtualizacao_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnicoAtualizacao;
	
	/**
	 * Identifica o Tipo de Finalidade de Uso da Declaração de Uso.
	 */
	@Column(name = "tipoFinalidadeUso_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoFinalidadeUso tipoFinalidadeUso;
		
	/**
	 * Identifica o Tipo de Ponto de Interferência da Declaração de Uso.
	 */
	@Column(name = "tipoPontoInterferencia_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoPontoInterferencia tipoPontoInterferencia;

	@Transient
	private Boolean vazaoInsuficiente;
	
	@Transient
	private Boolean aquiferoSemMunicipio;

	/**
	 * Justificativa para marcar a Declaração de Uso como Insignificante.
	 */
	private String justificativaUsoInsignificante;
	
	@JoinColumn(name = "tecnicoUsoInsignificante_id")
	@OneToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnicoUsoInsignificante;
	
	/**
	 * Referência Declaracao de Uso Retificada.
	 */
	@JoinColumn(name = "referencia_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso referencia;
	
	/**
	 * 
	 */
	@SQLDate(message = " - A data informada Não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRetificacao;
	
	/**
	 * técnico responsável pela retificacão da declaracão de uso
	 */
	@JoinColumn(name = "responsavelRetificacao_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa responsavelRetificacao;
	
	private Integer versao;


	/**
	 * Hash de retorno da API do Blockchain, quando e incluido um registro na API do Blockchain
	 */
	private String hashBlockchain;


	@Transient
	private boolean adicionadoAPauta;

	@OneToMany(mappedBy = "declaracaoUso", cascade = { CascadeType.PERSIST, CascadeType.REMOVE }, orphanRemoval = true)
	private List<InteressadoDeclaracaoUso> interessadoDeclaracaoUsos = new ArrayList<InteressadoDeclaracaoUso>();

	public Boolean getAquiferoSemMunicipio() {
		return aquiferoSemMunicipio;
	}

	public void setAquiferoSemMunicipio(Boolean aquiferoSemMunicipio) {
		this.aquiferoSemMunicipio = aquiferoSemMunicipio;
	}

	public Boolean getVazaoInsuficiente() {
		return vazaoInsuficiente;
	}

	public void setVazaoInsuficiente(Boolean vazaoInsuficiente) {
		this.vazaoInsuficiente = vazaoInsuficiente;
	}

	/**
	 * 
	 */
	public Date getDataCriacao() {
		return this.dataCriacao;
	}

	/**
	 * 
	 */
	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	/**
	 * 
	 */
	public String getNumero() {
		return this.numero;
	}

	/**
	 * 
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}

	/**
	 * 
	 */
	public DeclaracaoUso getDeclaracaoAntecessora() {
		return this.declaracaoAntecessora;
	}

	/**
	 * 
	 */
	public void setDeclaracaoAntecessora(DeclaracaoUso declaracaoAntecessora) {
		this.declaracaoAntecessora = declaracaoAntecessora;
	}
		
	/**
	 * 
	 */
	public FinalidadeUso getFinalidadeUso() {
		return this.finalidadeUso;
	}

	/**
	 * 
	 */
	public void setFinalidadeUso(FinalidadeUso finalidadeUso) {
		this.finalidadeUso = finalidadeUso;
	}
		
	/**
	 * 
	 */
	public PontoInterferencia getPontoInterferencia() {
		return this.pontoInterferencia;
	}

	/**
	 * 
	 */
	public void setPontoInterferencia(PontoInterferencia pontoInterferencia) {
		this.pontoInterferencia = pontoInterferencia;
	}
		
	/**
	 * 
	 */
	public Pessoa getRequerente() {
		return this.requerente;
	}

	/**
	 * 
	 */
	public void setRequerente(Pessoa requerente) {
		this.requerente = requerente;
	}
		
	/**
	 * 
	 */
	public PessoaFisica getResponsavelTecnico() {
		return this.responsavelTecnico;
	}

	/**
	 * 
	 */
	public void setResponsavelTecnico(PessoaFisica responsavelTecnico) {
		this.responsavelTecnico = responsavelTecnico;
	}
		
	/**
	 * 
	 */
	public SituacaoDeclaracaoUso getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoDeclaracaoUso situacao) {
		this.situacao = situacao;
	}

	/**
	 * @return the tecnicoAtualizacao
	 */
	public PessoaFisica getTecnicoAtualizacao() {
		return tecnicoAtualizacao;
	}

	/**
	 * @param tecnicoAtualizacao the tecnicoAtualizacao to set
	 */
	public void setTecnicoAtualizacao(PessoaFisica tecnicoAtualizacao) {
		this.tecnicoAtualizacao = tecnicoAtualizacao;
	}

	/**
	 * @return the tipoFinalidadeUso
	 */
	public TipoFinalidadeUso getTipoFinalidadeUso() {
		return tipoFinalidadeUso;
	}

	/**
	 * @param tipoFinalidadeUso the tipoFinalidadeUso to set
	 */
	public void setTipoFinalidadeUso(TipoFinalidadeUso tipoFinalidadeUso) {
		this.tipoFinalidadeUso = tipoFinalidadeUso;
	}

	/**
	 * @return the tipoPontoInterferencia
	 */
	public TipoPontoInterferencia getTipoPontoInterferencia() {
		return tipoPontoInterferencia;
	}

	/**
	 * @param tipoPontoInterferencia the tipoPontoInterferencia to set
	 */
	public void setTipoPontoInterferencia(
			TipoPontoInterferencia tipoPontoInterferencia) {
		this.tipoPontoInterferencia = tipoPontoInterferencia;
	}

	public String getJustificativa() {
		return justificativa;
	}

	public void setJustificativa(String justificativa) {
		this.justificativa = justificativa;
	}

	public String getObservacoes() {
		return observacoes;
	}

	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}
	
	/**
	 * 
	 */
	public String getCodigoSeguranca() {
		return this.codigoSeguranca;
	}

	/**
	 * 
	 */
	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	/**
	 * Entidade que representa os Empreendimentos vinculados a uma Declaração de Uso de Recursos Hídricos.
	 */
	@OneToMany(mappedBy = "declaracaoUso", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<DeclaracaoUsoEmpreendimento> declaracaoUsoEmpreendimentos = new ArrayList<DeclaracaoUsoEmpreendimento>();
	
	/**
	 * 
	 */
	public List<DeclaracaoUsoEmpreendimento> getDeclaracaoUsoEmpreendimentos() {
		return declaracaoUsoEmpreendimentos;
	}
	
	/**
	 * Entidade responsavel pelas vazões de captação
	 */
	@OneToMany(mappedBy = "declaracaoUso", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ConfiguracaoVazaoCaptacao> configuracaoVazaoCaptacoes = new ArrayList<ConfiguracaoVazaoCaptacao>();
	
	/**
	 * 
	 */
	public List<ConfiguracaoVazaoCaptacao> getConfiguracaoVazaoCaptacoes() {
		return configuracaoVazaoCaptacoes;
	}

	/**
	 * Entidade responsavel pelos documentos inserido na Declaração
	 */
	@JoinColumn(name = "declaracaoUso_id")
	@OneToMany(mappedBy = "declaracaoUso", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<DocumentoDeclaracaoUso> documentosDeclaracaoUso;

	public List<DocumentoDeclaracaoUso> getDocumentosDeclaracaoUso() {
		return documentosDeclaracaoUso;
	}

	/**
	 * 
	 */
	public Date getDataEnvio() {
		return this.dataEnvio;
	}

	/**
	 * 
	 */
	public void setDataEnvio(Date dataEnvio) {
		this.dataEnvio = dataEnvio;
	}
		
	/**
	 * 
	 */
	public Date getDataValidacao() {
		return this.dataValidacao;
	}

	/**
	 * 
	 */
	public void setDataValidacao(Date dataValidacao) {
		this.dataValidacao = dataValidacao;
	}
	
	/**
	 * 
	 */
	public DeclaracaoUso getDurhOrigem() {
		return this.durhOrigem;
	}

	/**
	 * 
	 */
	public void setDurhOrigem(DeclaracaoUso durhOrigem) {
		this.durhOrigem = durhOrigem;
	}

	public String getJustificativaUsoInsignificante() {
		return justificativaUsoInsignificante;
	}

	public void setJustificativaUsoInsignificante(
			String justificativaUsoInsignificante) {
		this.justificativaUsoInsignificante = justificativaUsoInsignificante;
	}

	public PessoaFisica getTecnicoUsoInsignificante() {
		return tecnicoUsoInsignificante;
	}

	public void setTecnicoUsoInsignificante(PessoaFisica tecnicoUsoInsignificante) {
		this.tecnicoUsoInsignificante = tecnicoUsoInsignificante;
	}

	public DeclaracaoUso getReferencia() {
		return referencia;
	}

	public void setReferencia(DeclaracaoUso referencia) {
		this.referencia = referencia;
	}

	public Date getDataRetificacao() {
		return dataRetificacao;
	}

	public void setDataRetificacao(Date dataRetificacao) {
		this.dataRetificacao = dataRetificacao;
	}

	public Pessoa getResponsavelRetificacao() {
		return responsavelRetificacao;
	}

	public void setResponsavelRetificacao(Pessoa responsavelRetificacao) {
		this.responsavelRetificacao = responsavelRetificacao;
	}

	public Integer getVersao() {
		return versao;
	}

	public void setVersao(Integer versao) {
		this.versao = versao;
	}
	
	public Boolean isCaptacaoSuperficial() {
		return TipoPontoInterferencia.CAPTACAOSUPERFICIAL.equals(this.tipoPontoInterferencia);
	}
	
	public Boolean isLancamento() {
		return TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES.equals(this.tipoPontoInterferencia);
	}
	
	public Boolean isBarramento() {
		return TipoPontoInterferencia.BARRAMENTO.equals(this.tipoPontoInterferencia);
	}

	public Boolean isCaptacaoSubterranea() {
		return TipoPontoInterferencia.CAPTACAOSUBTERRANEA.equals(this.tipoPontoInterferencia);
	}

	public SituacaoDeclaracaoUso getSituacaoAnterior() {
		return situacaoAnterior;
	}

	public void setSituacaoAnterior(SituacaoDeclaracaoUso situacaoAnterior) {
		this.situacaoAnterior = situacaoAnterior;
	}

	public List<InteressadoDeclaracaoUso> getInteressadoDeclaracaoUsos() {
		return interessadoDeclaracaoUsos;
	}

	public void setInteressadoDeclaracaoUsos(List<InteressadoDeclaracaoUso> interessadoDeclaracaoUsos) {
		this.interessadoDeclaracaoUsos = interessadoDeclaracaoUsos;
	}

	public boolean getHasDocumento(){
		if(this.getDocumentosDeclaracaoUso() != null && !this.getDocumentosDeclaracaoUso().isEmpty()){
			return true;
		}else{
			return false;
		}
	}

	public boolean isAdicionadoAPauta() {
		return adicionadoAPauta;
	}

	public void setAdicionadoAPauta(boolean adicionadoAPauta) {
		this.adicionadoAPauta = adicionadoAPauta;
	}

	public boolean sitacaoDeclaracaoDeUsoValida() {
		switch (this.getSituacao()) {
			case ENVIADA: return true;
			case EM_SOLICITACAO: return true;
			case SUJEITA_A_OUTORGA: return true;
			case OUTORGADO: return true;
			case VALIDADA: return true;
			case PENDENTE: return true;
			case EM_RETIFICACAO: return true;
		}
		return false;
	}

	public String getHashBlockchain() {
		return hashBlockchain;
	}

	public void setHashBlockchain(String hashBlockchain) {
		this.hashBlockchain = hashBlockchain;
	}
}

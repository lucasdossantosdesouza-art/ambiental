package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.TipoRetificacao;
import com.fasterxml.jackson.annotation.*;
import org.javers.core.metamodel.annotation.DiffIgnore;

import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.domain.SituacaoProcesso;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os processos administrativos ambientais
 * @author Rayner Correa
 * @since 15/10/2013
 * @version 1.0
 */
@Entity
@Table(name = "f_ProcessoAdministrativo")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.CHAR, length = 5)
@DiscriminatorValue(value = "proce")
@NamedQueries({
	@NamedQuery(name = "ProcessoAdministrativo.findAllPapeisByPessoa", query = "Select pp From ProcessoAdministrativo pa," +
																			" ProcessoAdministrativoParticipe pap," +
																			" Papel pp, Pessoa p" +
																			" Where (pa = pap.processoAdministrativo) And (pp = pap.papel) And (pap.pessoa = p) And p = :pessoa"),
    @NamedQuery(name = "ProcessoAdministrativo.findByReferencia", query = "Select p From ProcessoAdministrativo p Where p.referencia = :processoAdministrativo "),
    @NamedQuery(name = "ProcessoAdministrativo.findAllProcessosAceite", query = "Select p From ProcessoAdministrativo p Where p.tramitacaoAtual.tecnico = :tecnico And p.tramitacaoAtual.dataAceite is not NULL"),
    @NamedQuery(name = "ProcessoAdministrativo.findAllProcessosNaoAceite", query = "Select t.processoAdministrativo From ProcessoAdministrativo p1, Tramitacao t"+
    																		" Where t.processoAdministrativo = p1"+
    																		" And t.dataAceite is NULL And t.tecnico = :tecnico "+
    																		" And t.situacao = br.gov.ms.imasul.siriema.domain.SituacaoTramitacao.PENDENTE"+
    																		" And t.dataSaida is NULL"),
    @NamedQuery(name = "ProcessoAdministrativo.findAllProcessosEncaminhados", query = "Select t.processoAdministrativo From ProcessoAdministrativo p, Tramitacao t"+
																			" Where t.processoAdministrativo = p"+
																			" And t.dataAceite is NULL And t.antecessora.tecnico = :tecnico" +
																			" And t.situacao = br.gov.ms.imasul.siriema.domain.SituacaoTramitacao.PENDENTE"),
	@NamedQuery(name = "ProcessoAdministrativo.findAllProcessosPendentesCI", query = "Select p From ProcessoAdministrativo p Where p.tipoProcesso.centroInformacaoInicial = :centroInformacao " +
																			" And p.situacaoProcesso = br.gov.ms.imasul.siriema.domain.SituacaoProcesso.PRE_PROCESSO"),
    @NamedQuery(name = "ProcessoAdministrativo.findAllByPessoaAndPapel", query= "Select p From ProcessoAdministrativoParticipe pa Join pa.processoAdministrativo p " +
    				    																		"where pa.pessoa = :pessoa and pa.papel = :papel ")
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class ProcessoAdministrativo extends BaseEntity {	
	
	/**
	 * 
	 */
	public ProcessoAdministrativo() {
		super();
		this.dataCriacao = new Date();
		this.situacaoProcesso = SituacaoProcesso.PRE_PROCESSO;
		this.ativo = true;
	}
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Número do processo na formatação 00000/AAAA. Ex: 00113/2012.
	 */
	private String numero;
	
	/**
	 * Número SPI (Sistema de Protocolo Integrado).
	 */
	private String numeroSPI;
		
	/**
	 * Data de Formação do Processo.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;
		
	/**
	 * Data de Inscrição do Processo.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicio;
	
	/**
	 * Data formação do processo.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataFormacao;
	
	/**
	 * Data de cancelamento do processo
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCancelamento;
	
	
	/**
	 * Data de confirmação do cancelamento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataConfirmacaoCancelamento;
	
	/**
	 * Justificativa do Cancelamento.
	 */
	private String justificativaCancelamento;
	
	/**
	 * Número do objeto AR
	 */
	private String numeroCorreio;
		
	/**
	 * Data de recebimento do AR
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRecebimentoAR;
		
	/**
	 * arquivo do AR digitalizado
	 */
	private String arquivoARDigitalizado;
	
	/**
	 * Atributo que diz se esse car está sendo editado após uma retificação.
	 */
	private Boolean emRetificacao;
	
	/**
	 * Referência Processo Administrativo Retificado.
	 */
	@JsonIgnore
	@JoinColumn(name = "referencia_id")
	@ManyToOne(targetEntity = ProcessoAdministrativo.class)
	private ProcessoAdministrativo referencia;
	
	/**
	 * Situação do Processo
	 */
	@Column(name = "situacaoProcesso_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoProcesso situacaoProcesso;
	
	/**
	 * 
	 */
	@JoinColumn(name = "tramitacaoAtual_id")
	@ManyToOne(targetEntity = Tramitacao.class)
	private Tramitacao tramitacaoAtual;
	
	/**
	 * Categoria que Pertence o processo Administrativo
	 */
	@Column(name = "categoria_id")
	@Enumerated(EnumType.ORDINAL)
	private CategoriaProcessoAdministrativo categoria;

	/**
	 * Tipos de Processo Administrativo
	 */
	@JoinColumn(name = "tipoProcesso_id")
	@ManyToOne(targetEntity = TipoProcessoAdministrativo.class)
	private TipoProcessoAdministrativo tipoProcesso;
	
	/**
	 * Técnico responsável pelo cancelamento do processo administrativo
	 */
	@JoinColumn(name = "responsavelCancelamento_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelCancelamento;
	
	/**
	 * Reprersenta o técnico que formou o processo
	 */
	@JoinColumn(name = "responsavelFormacao_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelFormacao;
	
	/**
	 * Técnico responsável pelo recebimento de AR
	 */
	@JoinColumn(name = "responsavelAR_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelAR;
	
	/**
	 * Entidade que representa os Pareceres de Um Processo Administrativo.
	 */
	@OneToMany(mappedBy = "processoAdministrativo", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
	private List<ParecerProcessoAdministrativo> parecerProcessoAdministrativos = new ArrayList<ParecerProcessoAdministrativo>();

	/**
	 * 
	 */
	private Boolean abertoRetificacao;
		
	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRetificacao;
	
	/**
	 * Pessoa responsável pela retificação do processo administrativo.
	 */
	@JoinColumn(name = "responsavelRetificacao_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa responsavelRetificacao;
	
	/**
	 * Indica se o CAR está ativo
	 */
	private Boolean ativo;
	
	/**
	 * 
	 */
	public List<ParecerProcessoAdministrativo> getParecerProcessoAdministrativos() {
		return parecerProcessoAdministrativos;
	}
	
	/**
	 * Entidade que representa a Tramitação do Processo Administrativo.
	 */
	@OneToMany(mappedBy = "processoAdministrativo", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
	@JsonBackReference(value = "processoTramicaoReference")
	private List<Tramitacao> tramitacoes = new ArrayList<Tramitacao>();

	/**
	 * Data da última edição.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEdicao;

	/**
	 * Data da Exclusão.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	protected Date dataExclusao;

	/**
	 *
	 */
	@JoinColumn(name = "tecnicoLiberacaoRetificacao_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa tecnicoLiberacaoRetificacao;

	/**
	 *
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataLiberacaoRetificacao;

	/**
	 *
	 */
	@JoinColumn(name = "pessoaExclusao_id")
	@ManyToOne(targetEntity = Pessoa.class)
	protected Pessoa pessoaExclusao;

	/**
	 * Tipo Retificação
	 */
	@Column(name = "tipoRetificacao_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoRetificacao tipoRetificacao;

	public Date getDataExclusao() {
		return dataExclusao;
	}

	public void setDataExclusao(Date dataExclusao) {
		this.dataExclusao = dataExclusao;
	}
	/**
	 *
	 */

	public Pessoa getPessoaExclusao() {
		return pessoaExclusao;
	}

	public void setPessoaExclusao(Pessoa pessoaExclusao) {
		this.pessoaExclusao = pessoaExclusao;
	}

	/**
	 * 
	 */
	public List<Tramitacao> getTramitacoes() {
		return tramitacoes;
	}
	
	/**
	 * 
	 */
	public ProcessoAdministrativo getReferencia() {
		return referencia;
	}

	public void setReferencia(ProcessoAdministrativo referencia) {
		this.referencia = referencia;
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
	public String getNumeroSPI() {
		return this.numeroSPI;
	}

	/**
	 * 
	 */
	public void setNumeroSPI(String numeroSPI) {
		this.numeroSPI = numeroSPI;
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
	public Date getDataInicio() {
		return this.dataInicio;
	}

	/**
	 * 
	 */
	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}
	
	public TipoProcessoAdministrativo getTipoProcesso() {
		return tipoProcesso;
	}
	
	public void setTipoProcesso(TipoProcessoAdministrativo tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}
	
	public CategoriaProcessoAdministrativo getCategoria() {
		return categoria;
	}
	
	public void setCategoria(CategoriaProcessoAdministrativo categoria) {
		this.categoria = categoria;
	}
	
	/**
	 * Entidade que representa os participantes que estão envolvidos em um processo administrativo.
	 */
	@OneToMany(mappedBy = "processoAdministrativo", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE} , orphanRemoval = true)
	private List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes = new ArrayList<ProcessoAdministrativoParticipe>();
	
	/**
	 * 
	 */
	public List<ProcessoAdministrativoParticipe> getProcessoAdministrativoParticipes() {
		return processoAdministrativoParticipes;
	}
	
	/**
	 * Entidade que representa os Pendencias de um processo administrativo
	 */
	@DiffIgnore
	@OneToMany(mappedBy = "processoAdministrativo", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<ProcessoAdministrativoPendencia> processoAdministrativoPendencias = new ArrayList<ProcessoAdministrativoPendencia>();
	
	/**
	 * 
	 */
	public List<ProcessoAdministrativoPendencia> getProcessoAdministrativoPendencias() {
		return processoAdministrativoPendencias;
	}
	
	/**
	 * Entidade que representa os Documentos associados a um Processo Administrativo.
	 */
	//	Se adicionar o orphanRemoval = true, removerá os documentos quando um car retificado for concluído
	@OneToMany(mappedBy = "processoAdministrativo", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos = new ArrayList<ProcessoAdministrativoDocumento>();
	
	/**
	 * Entidade que representa os Ofícios de Pendência de um processo administrativo
	 */
	@OneToMany(mappedBy = "processoAdministrativo", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<OficioPendencia> oficioPendencias = new ArrayList<OficioPendencia>();
	
	/**
	 * 
	 */
	public List<ProcessoAdministrativoDocumento> getProcessoAdministrativoDocumentos() {
		return processoAdministrativoDocumentos;
	}

	public List<ProcessoAdministrativoDocumento> setProcessoAdministrativoDocumentos(List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos) {
		return this.processoAdministrativoDocumentos = processoAdministrativoDocumentos;
	}

	/**
	 * 
	 */
	public SituacaoProcesso getSituacaoProcesso() {
		return this.situacaoProcesso;
	}

	/**
	 * 
	 */
	public void setSituacaoProcesso(SituacaoProcesso SituacaoProcesso) {
		this.situacaoProcesso = SituacaoProcesso;
	}

	public Tramitacao getTramitacaoAtual() {
		return tramitacaoAtual;
	}

	public void setTramitacaoAtual(Tramitacao tramitacaoAtual) {
		this.tramitacaoAtual = tramitacaoAtual;
	}
	
	/**
	 * Entidade que representa os boletos gerados de um processo administrativo.
	 */
	@DiffIgnore
	@OneToMany(mappedBy = "processoAdministrativo", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
	private List<ProcessoAdministrativoBoleto> processoAdministrativoBoletos = new ArrayList<ProcessoAdministrativoBoleto>();
	
	/**
	 * 
	 */
	public List<ProcessoAdministrativoBoleto> getProcessoAdministrativoBoletos() {
		return processoAdministrativoBoletos;
	}

	public Date getDataFormacao() {
		return dataFormacao;
	}

	public void setDataFormacao(Date dataFormacao) {
		this.dataFormacao = dataFormacao;
	}

	public PessoaFisica getResponsavelFormacao() {
		return responsavelFormacao;
	}

	public void setResponsavelFormacao(PessoaFisica responsavelFormacao) {
		this.responsavelFormacao = responsavelFormacao;
	}
	
	public Pessoa getRequerente(){
		Pessoa requerente = new PessoaFisica();
		for (ProcessoAdministrativoParticipe pap : getProcessoAdministrativoParticipes()) {
			if (pap.isRequerente()){
				requerente = pap.getPessoa();
				break;
			}
		}
		return requerente;
	}

	public Pessoa getRequerenteTransferencia(){
		Pessoa requerente = null;
		for (ProcessoAdministrativoParticipe pap : getProcessoAdministrativoParticipes()) {
			if (pap.isRequerenteTransferencia()){
				requerente = pap.getPessoa();
				break;
			}
		}
		return requerente;
	}

	public PessoaFisica getResponsavelCancelamento() {
		return responsavelCancelamento;
	}
	
	public void setResponsavelCancelamento(PessoaFisica responsavelCancelamento) {
		this.responsavelCancelamento = responsavelCancelamento;
	}
	
	public Date getDataCancelamento() {
		return dataCancelamento;
	}
	
	public void setDataCancelamento(Date dataCancelamento) {
		this.dataCancelamento = dataCancelamento;
	}
	
	public Date getDataConfirmacaoCancelamento() {
		return dataConfirmacaoCancelamento;
	}
	
	public void setDataConfirmacaoCancelamento(Date dataConfirmacaoCancelamento) {
		this.dataConfirmacaoCancelamento = dataConfirmacaoCancelamento;
	}

	public String getJustificativaCancelamento() {
		return justificativaCancelamento;
	}

	public void setJustificativaCancelamento(String justificativaCancelamento) {
		this.justificativaCancelamento = justificativaCancelamento;
	}

	public Date getDataRecebimentoAR() {
		return dataRecebimentoAR;
	}

	public void setDataRecebimentoAR(Date dataRecebimentoAR) {
		this.dataRecebimentoAR = dataRecebimentoAR;
	}

	public String getArquivoARDigitalizado() {
		return arquivoARDigitalizado;
	}

	public void setArquivoARDigitalizado(String arquivoARDigitalizado) {
		this.arquivoARDigitalizado = arquivoARDigitalizado;
	}

	public PessoaFisica getResponsavelAR() {
		return responsavelAR;
	}

	public void setResponsavelAR(PessoaFisica responsavelAR) {
		this.responsavelAR = responsavelAR;
	}
	
	public String getNumeroCorreio() {
		return numeroCorreio;
	}
	
	public void setNumeroCorreio(String numeroCorreio) {
		this.numeroCorreio = numeroCorreio;
	}

	public Boolean getAbertoRetificacao() {
		return abertoRetificacao;
	}

	public void setAbertoRetificacao(Boolean abertoRetificacao) {
		this.abertoRetificacao = abertoRetificacao;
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
	
	public void setEmRetificacao(Boolean emRetificacao) {
		this.emRetificacao = emRetificacao;
	}
	
	public Boolean isEmRetificacao() {
		return (this.emRetificacao != null && this.emRetificacao);
	}
	
	public List<OficioPendencia> getOficioPendencias() {
		return oficioPendencias;
	}
	
	public Boolean getAtivo() {
		return this.ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public void setProcessoAdministrativoParticipes(List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes) {
		this.processoAdministrativoParticipes = processoAdministrativoParticipes;
	}

	public void setTramitacoes(List<Tramitacao> tramitacoes) {
		this.tramitacoes = tramitacoes;
	}

	public Date getDataEdicao() { return dataEdicao; }

	public void setDataEdicao(Date dataEdicao) { this.dataEdicao = dataEdicao; }

	public Pessoa getTecnicoLiberacaoRetificacao() {
		return tecnicoLiberacaoRetificacao;
	}

	public void setTecnicoLiberacaoRetificacao(Pessoa tecnicoLiberacaoRetificacao) {
		this.tecnicoLiberacaoRetificacao = tecnicoLiberacaoRetificacao;
	}

	public Date getDataLiberacaoRetificacao() {
		return dataLiberacaoRetificacao;
	}

	public void setDataLiberacaoRetificacao(Date dataLiberacaoRetificacao) {
		this.dataLiberacaoRetificacao = dataLiberacaoRetificacao;
	}

	public TipoRetificacao getTipoRetificacao() {
		return tipoRetificacao;
	}

	public void setTipoRetificacao(TipoRetificacao tipoRetificacao) {
		this.tipoRetificacao = tipoRetificacao;
	}
}
		
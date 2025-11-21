package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Pendencias de um processo administrativo
 */
@Entity
@Table(name = "f_ProcessoAdministrativoPendencia")
@NamedQueries({
	@NamedQuery(name = "ProcessoAdministrativoPendencia.findAllByProcessoAdministrativo", query = "Select a1 From ProcessoAdministrativoPendencia a1 Where a1.processoAdministrativo = :processoAdministrativo"),
	@NamedQuery(name = "ProcessoAdministrativoPendencia.findAllByProcessoAdministrativoAndTipo", query = "Select a1 From ProcessoAdministrativoPendencia a1 "
			+ "Where a1.processoAdministrativo = :processoAdministrativo And a1.tipo = :tipo"),
	@NamedQuery(name = "ProcessoAdministrativoPendencia.findAllByProcessoAdministrativoAndTipoAndSituacao", query = "Select a1 From ProcessoAdministrativoPendencia a1 "
			+ "Where a1.processoAdministrativo = :processoAdministrativo And a1.tipo = :tipo And a1.situacao = :situacao"),
	@NamedQuery(name = "ProcessoAdministrativoPendencia.findAllByProcessoAdministrativoAndSituacao", query = "Select a1 From ProcessoAdministrativoPendencia a1 "
			+ "Where a1.processoAdministrativo = :processoAdministrativo And a1.situacao = :situacao"),
	@NamedQuery(name = "ProcessoAdministrativoPendencia.findAllByOficio", query = "Select a1 From ProcessoAdministrativoPendencia a1 Where a1.oficio = :oficio and a1.processoAdministrativo.ativo  = true"),
	@NamedQuery(name = "ProcessoAdministrativoPendencia.findAllFromCARBySituacao", query = "select pap from ProcessoAdministrativoPendencia pap, CAR car, ProcessoAdministrativo pa"+
																					"	where pa.id = car.id" +
																					" and pa.id = pap.processoAdministrativo.id" +
																			        " and car.situacaoCar = br.gov.ms.imasul.siriema.domain.SituacaoCar.INSCRITO " +
																					" and pap.situacao = :situacao " +
																					" and pap.prazo is not null" +
																					" and pa.ativo = true"),
	@NamedQuery(name = "ProcessoAdministrativoPendencia.findAllByTecnico", query = "Select a1 From ProcessoAdministrativoPendencia a1 "
																				 + "Where a1.processoAdministrativo.tramitacaoAtual.tecnico = :tecnico "
																				 + "And a1.situacao = :situacao And a1.processoAdministrativo.ativo = true"),
	@NamedQuery(name = "ProcessoAdministrativoPendencia.findAllByProcessoAndSituacaoAndTipo", query = "Select pap From ProcessoAdministrativoPendencia pap "
																				 + "Where pap.processoAdministrativo = :processoAdministrativo "
																				 + "And pap.situacao = :situacao And pap.tipo = :tipo"),
	@NamedQuery(name = "ProcessoAdministrativoPendencia.findPendenciaDocumentalTCRAEByProcessoAdministrativo", query = "Select pap From ProcessoAdministrativoPendencia pap "
																				 + "Where pap.processoAdministrativo = :processoAdministrativo "
																				 + "And pap.tipo = :tipo And pap.situacao = :situacao"),
	@NamedQuery(name = "ProcessoAdministrativoPendencia.findAllByProcessoAdministrativoAndSituacaoAndIsNotDocumentalTcrae", query = "Select pap From ProcessoAdministrativoPendencia pap "
																				 + "Where pap.processoAdministrativo = :processoAdministrativo "
																				 + "And pap.tipo != :tipo And pap.situacao = :situacao")

})
public class ProcessoAdministrativoPendencia extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Título da pendência.
	 */
	private String titulo;
		
	/**
	 * Data da criação da pendência.
	 */
	@SQLDate(message = "Data da criação da pendência. - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;
	
	/**
	 * Data do Recebimento do número do Objeto AR
	 */
	@SQLDate(message = "Data do Recebimento - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRecebimentoAR;
	
	/**
	 * Data de cancelamento ou resolução da pendência, dependendo do status atual.
	 */
	@SQLDate(message = "Data da finalização da pendência. - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataFinalizacao;
		
	/**
	 * Descrição da pendência.
	 */
	private String descricao;
	
	/**
	 * Número do correio que garante o recebimento
	 */
	private String numeroObjeto;
	
	/**
	 * Ordem da Pendência
	 */
	private Integer ordem;
	
	/**
	 * Prazo da Pendência
	 */
	private Integer prazo;
	
	/**
	 * Documento que mostra o porque da pendencia.
	 */
	private String arquivo;
		
	/**
	 * Pendencias do processo
	 */
	@JoinColumn(name = "processoAdministrativo_id")
	@ManyToOne(targetEntity = ProcessoAdministrativo.class)
	private ProcessoAdministrativo processoAdministrativo;
				
	/**
	 * Tecnico responsável pela criação da pendencia do processo administrativo
	 */
	@JoinColumn(name = "responsavelCriacao_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelCriacao;
	
	
	/**
	 * Tecnico responsável pelo recebimento da AR da pendencia do processoAdministrativo 
	 */
	@JoinColumn(name = "responsavelRecebimentoAR_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelRecebimentoAR;
				
	/**
	 * Situação da Pendencia do processo
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoPendencia situacao;
	
	/**
	 * Tipo da pendência do processo
	 */
	@Column(name = "tipo_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoPendenciaProcessoAdministrativo tipo;
	
	/**
	 * Define a pendencia do ofício
	 */
	@JoinColumn(name = "oficio_id")
	@ManyToOne(targetEntity = OficioPendencia.class)
	private OficioPendencia oficio;
	
	public ProcessoAdministrativoPendencia() {
		this.dataCriacao = new Date();
	}
	
	public ProcessoAdministrativoPendencia(ProcessoAdministrativo processo) {
		this();
		this.processoAdministrativo = processo;
	}
	
	public ProcessoAdministrativoPendencia(ProcessoAdministrativo processo, OficioPendencia oficio) {
		this(processo);
		this.oficio = oficio;
	}
	
	public ProcessoAdministrativoPendencia(ProcessoAdministrativo processo, TipoPendenciaProcessoAdministrativo tipo) {
		this(processo);
		this.tipo = tipo;
	}
	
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
	public Date getDataFinalizacao() {
		return this.dataFinalizacao;
	}

	/**
	 * 
	 */
	public void setDataFinalizacao(Date dataFinalizacao) {
		this.dataFinalizacao = dataFinalizacao;
	}
	
	
	/**
	 * 
	 */
	public Date getDataRecebimentoAR() {
		return this.dataRecebimentoAR;
	}

	/**
	 * 
	 */
	public void setDataRecebimentoAR(Date dataRecebimentoAR) {
		this.dataRecebimentoAR = dataRecebimentoAR;
	}
	
	/**
	 * 
	 */
	public String getNumeroObjeto() {
		return this.numeroObjeto;
	}

	/**
	 * 
	 */
	public void setNumeroObjeto(String numeroObjeto) {
		this.numeroObjeto = numeroObjeto;
	}
	
	/**
	 * 
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
	/**
	 * 
	 */
	public String getArquivo() {
		return this.arquivo;
	}

	/**
	 * 
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}
		
	/**
	 * 
	 */
	public ProcessoAdministrativo getProcessoAdministrativo() {
		return this.processoAdministrativo;
	}

	/**
	 * 
	 */
	public void setProcessoAdministrativo(ProcessoAdministrativo processoAdministrativo) {
		this.processoAdministrativo = processoAdministrativo;
	}
	
	/**
	 * @return the responsavelCriacao
	 */
	public PessoaFisica getResponsavelCriacao() {
		return responsavelCriacao;
	}

	/**
	 * @param responsavelCriacao the responsavelCriacao to set
	 */
	public void setResponsavelCriacao(PessoaFisica responsavelCriacao) {
		this.responsavelCriacao = responsavelCriacao;
	}

	/**
	 * @return the responsavelRecebimentoAR
	 */
	public PessoaFisica getResponsavelRecebimentoAR() {
		return responsavelRecebimentoAR;
	}

	/**
	 * @param responsavelRecebimentoAR the responsavelRecebimentoAR to set
	 */
	public void setResponsavelRecebimentoAR(PessoaFisica responsavelRecebimentoAR) {
		this.responsavelRecebimentoAR = responsavelRecebimentoAR;
	}

	/**
	 * 
	 */
	public SituacaoPendencia getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoPendencia situacao) {
		this.situacao = situacao;
	}

	/**
	 * @return the tipo
	 */
	public TipoPendenciaProcessoAdministrativo getTipo() {
		return tipo;
	}

	/**
	 * @param tipo the tipo to set
	 */
	public void setTipo(TipoPendenciaProcessoAdministrativo tipo) {
		this.tipo = tipo;
	}
	
	public OficioPendencia getOficio() {
		return oficio;
	}
	
	public void setOficio(OficioPendencia oficio) {
		this.oficio = oficio;
	}

	public Integer getOrdem() {
		return ordem;
	}

	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}
	
	public Integer getPrazo() {
		return prazo;
	}
	
	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
	}
	
	public Date getVencimento() {
		if (prazo != null) {
			return DateUtil.add(dataCriacao, prazo, tipo.getUnidadePrazo());
		} else {
			return null;
		}
	}
}
		
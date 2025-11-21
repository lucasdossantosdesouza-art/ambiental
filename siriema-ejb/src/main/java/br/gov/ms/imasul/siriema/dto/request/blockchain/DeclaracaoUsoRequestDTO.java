package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.OneToMany;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso;
import br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.*;

public class DeclaracaoUsoRequestDTO {

	private Integer id;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	private String numero;

	private String justificativa;

	private String observacoes;

	private String codigoSeguranca;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEnvio;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataValidacao;

	private FinalidadeUsoRequestDTO finalidadeUso;
		
	private PontoInterferenciaRequestDTO pontoInterferencia;
		
	private PessoaRequestDTO requerente;
		
	private PessoaFisicaRequestDTO responsavelTecnico;
		
	/**
	 * Situa??o da Declara??o de Uso.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoDeclaracaoUso situacao;

	@Column(name = "situacaoAnterior_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoDeclaracaoUso situacaoAnterior;
		
	private PessoaFisicaRequestDTO tecnicoAtualizacao;
	
	@Column(name = "tipoFinalidadeUso_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoFinalidadeUso tipoFinalidadeUso;
		
	@Column(name = "tipoPontoInterferencia_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoPontoInterferencia tipoPontoInterferencia;

	private String justificativaUsoInsignificante;
	
	private PessoaFisicaRequestDTO tecnicoUsoInsignificante;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRetificacao;
	
	private PessoaRequestDTO responsavelRetificacao;
	
	private Integer versao;

	private String hashBlockchain;

	private List<InteressadoDeclaracaoUsoRequestDTO> interessadoDeclaracaoUsos = new ArrayList<InteressadoDeclaracaoUsoRequestDTO>();

	@OneToMany(mappedBy = "declaracaoUso", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ConfiguracaoVazaoCaptacaoRequestDTO> configuracaoVazaoCaptacoes = new ArrayList<ConfiguracaoVazaoCaptacaoRequestDTO>();
	
	private List<DocumentoDeclaracaoUsoRequestDTO> documentosDeclaracaoUso;


	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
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

	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	public Date getDataEnvio() {
		return dataEnvio;
	}

	public void setDataEnvio(Date dataEnvio) {
		this.dataEnvio = dataEnvio;
	}

	public Date getDataValidacao() {
		return dataValidacao;
	}

	public void setDataValidacao(Date dataValidacao) {
		this.dataValidacao = dataValidacao;
	}

	public FinalidadeUsoRequestDTO getFinalidadeUso() {
		return finalidadeUso;
	}

	public void setFinalidadeUso(FinalidadeUsoRequestDTO finalidadeUso) {
		this.finalidadeUso = finalidadeUso;
	}

	public PontoInterferenciaRequestDTO getPontoInterferencia() {
		return pontoInterferencia;
	}

	public void setPontoInterferencia(PontoInterferenciaRequestDTO pontoInterferencia) {
		this.pontoInterferencia = pontoInterferencia;
	}

	public PessoaRequestDTO getRequerente() {
		return requerente;
	}

	public void setRequerente(PessoaRequestDTO requerente) {
		this.requerente = requerente;
	}

	public PessoaFisicaRequestDTO getResponsavelTecnico() {
		return responsavelTecnico;
	}

	public void setResponsavelTecnico(PessoaFisicaRequestDTO responsavelTecnico) {
		this.responsavelTecnico = responsavelTecnico;
	}

	public SituacaoDeclaracaoUso getSituacao() {
		return situacao;
	}

	public void setSituacao(SituacaoDeclaracaoUso situacao) {
		this.situacao = situacao;
	}

	public SituacaoDeclaracaoUso getSituacaoAnterior() {
		return situacaoAnterior;
	}

	public void setSituacaoAnterior(SituacaoDeclaracaoUso situacaoAnterior) {
		this.situacaoAnterior = situacaoAnterior;
	}

	public PessoaFisicaRequestDTO getTecnicoAtualizacao() {
		return tecnicoAtualizacao;
	}

	public void setTecnicoAtualizacao(PessoaFisicaRequestDTO tecnicoAtualizacao) {
		this.tecnicoAtualizacao = tecnicoAtualizacao;
	}

	public TipoFinalidadeUso getTipoFinalidadeUso() {
		return tipoFinalidadeUso;
	}

	public void setTipoFinalidadeUso(TipoFinalidadeUso tipoFinalidadeUso) {
		this.tipoFinalidadeUso = tipoFinalidadeUso;
	}

	public TipoPontoInterferencia getTipoPontoInterferencia() {
		return tipoPontoInterferencia;
	}

	public void setTipoPontoInterferencia(TipoPontoInterferencia tipoPontoInterferencia) {
		this.tipoPontoInterferencia = tipoPontoInterferencia;
	}

	public String getJustificativaUsoInsignificante() {
		return justificativaUsoInsignificante;
	}

	public void setJustificativaUsoInsignificante(String justificativaUsoInsignificante) {
		this.justificativaUsoInsignificante = justificativaUsoInsignificante;
	}

	public PessoaFisicaRequestDTO getTecnicoUsoInsignificante() {
		return tecnicoUsoInsignificante;
	}

	public void setTecnicoUsoInsignificante(PessoaFisicaRequestDTO tecnicoUsoInsignificante) {
		this.tecnicoUsoInsignificante = tecnicoUsoInsignificante;
	}

	public Date getDataRetificacao() {
		return dataRetificacao;
	}

	public void setDataRetificacao(Date dataRetificacao) {
		this.dataRetificacao = dataRetificacao;
	}

	public PessoaRequestDTO getResponsavelRetificacao() {
		return responsavelRetificacao;
	}

	public void setResponsavelRetificacao(PessoaRequestDTO responsavelRetificacao) {
		this.responsavelRetificacao = responsavelRetificacao;
	}

	public Integer getVersao() {
		return versao;
	}

	public void setVersao(Integer versao) {
		this.versao = versao;
	}

	public String getHashBlockchain() {
		return hashBlockchain;
	}

	public void setHashBlockchain(String hashBlockchain) {
		this.hashBlockchain = hashBlockchain;
	}

	public List<InteressadoDeclaracaoUsoRequestDTO> getInteressadoDeclaracaoUsos() {
		return interessadoDeclaracaoUsos;
	}

	public void setInteressadoDeclaracaoUsos(List<InteressadoDeclaracaoUsoRequestDTO> interessadoDeclaracaoUsos) {
		this.interessadoDeclaracaoUsos = interessadoDeclaracaoUsos;
	}

	public List<ConfiguracaoVazaoCaptacaoRequestDTO> getConfiguracaoVazaoCaptacoes() {
		return configuracaoVazaoCaptacoes;
	}

	public void setConfiguracaoVazaoCaptacoes(List<ConfiguracaoVazaoCaptacaoRequestDTO> configuracaoVazaoCaptacoes) {
		this.configuracaoVazaoCaptacoes = configuracaoVazaoCaptacoes;
	}

	public List<DocumentoDeclaracaoUsoRequestDTO> getDocumentosDeclaracaoUso() {
		return documentosDeclaracaoUso;
	}

	public void setDocumentosDeclaracaoUso(List<DocumentoDeclaracaoUsoRequestDTO> documentosDeclaracaoUso) {
		this.documentosDeclaracaoUso = documentosDeclaracaoUso;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}

package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.Date;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;

public class OficioPendenciaRequestDTO {

	private Date dataCriacao;
	
	private Date dataRecebimento;
		
	private Date dataEnvio;

	private Date dataResposta;

	private Date dataRecebimentoAR;

	private Date dataVencimento;

	private Date dataEncerramento;

	private String numero;
	
	private Integer prazo;
	
	private String observacao;
	
	private String observacaoEncerramento;
	
	private String numeroCorreio;
		
	private String arquivoARDigitalizado;
	
	private Boolean prazoProrrogavel;
		
	private String justificativaDilacao;
	
	private PessoaFisicaRequestDTO responsavelCriacao;
	
	private PessoaFisicaRequestDTO responsavelEnvio;
	
	private PessoaFisicaRequestDTO responsavelRecebimentoAR;
				
	@Enumerated(EnumType.ORDINAL)
	private SituacaoOficioPendencia situacao;
	
	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public Date getDataRecebimento() {
		return dataRecebimento;
	}

	public void setDataRecebimento(Date dataRecebimento) {
		this.dataRecebimento = dataRecebimento;
	}

	public Date getDataEnvio() {
		return dataEnvio;
	}

	public void setDataEnvio(Date dataEnvio) {
		this.dataEnvio = dataEnvio;
	}

	public Date getDataResposta() {
		return dataResposta;
	}

	public void setDataResposta(Date dataResposta) {
		this.dataResposta = dataResposta;
	}

	public Date getDataRecebimentoAR() {
		return dataRecebimentoAR;
	}

	public void setDataRecebimentoAR(Date dataRecebimentoAR) {
		this.dataRecebimentoAR = dataRecebimentoAR;
	}

	public Date getDataVencimento() {
		return dataVencimento;
	}

	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}

	public Date getDataEncerramento() {
		return dataEncerramento;
	}

	public void setDataEncerramento(Date dataEncerramento) {
		this.dataEncerramento = dataEncerramento;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public Integer getPrazo() {
		return prazo;
	}

	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public String getObservacaoEncerramento() {
		return observacaoEncerramento;
	}

	public void setObservacaoEncerramento(String observacaoEncerramento) {
		this.observacaoEncerramento = observacaoEncerramento;
	}

	public String getNumeroCorreio() {
		return numeroCorreio;
	}

	public void setNumeroCorreio(String numeroCorreio) {
		this.numeroCorreio = numeroCorreio;
	}

	public String getArquivoARDigitalizado() {
		return arquivoARDigitalizado;
	}

	public void setArquivoARDigitalizado(String arquivoARDigitalizado) {
		this.arquivoARDigitalizado = arquivoARDigitalizado;
	}

	public Boolean getPrazoProrrogavel() {
		return prazoProrrogavel;
	}

	public void setPrazoProrrogavel(Boolean prazoProrrogavel) {
		this.prazoProrrogavel = prazoProrrogavel;
	}

	public String getJustificativaDilacao() {
		return justificativaDilacao;
	}

	public void setJustificativaDilacao(String justificativaDilacao) {
		this.justificativaDilacao = justificativaDilacao;
	}

	public PessoaFisicaRequestDTO getResponsavelCriacao() {
		return responsavelCriacao;
	}

	public void setResponsavelCriacao(PessoaFisicaRequestDTO responsavelCriacao) {
		this.responsavelCriacao = responsavelCriacao;
	}

	public PessoaFisicaRequestDTO getResponsavelEnvio() {
		return responsavelEnvio;
	}

	public void setResponsavelEnvio(PessoaFisicaRequestDTO responsavelEnvio) {
		this.responsavelEnvio = responsavelEnvio;
	}

	public PessoaFisicaRequestDTO getResponsavelRecebimentoAR() {
		return responsavelRecebimentoAR;
	}

	public void setResponsavelRecebimentoAR(PessoaFisicaRequestDTO responsavelRecebimentoAR) {
		this.responsavelRecebimentoAR = responsavelRecebimentoAR;
	}

	public SituacaoOficioPendencia getSituacao() {
		return situacao;
	}

	public void setSituacao(SituacaoOficioPendencia situacao) {
		this.situacao = situacao;
	}

}
		
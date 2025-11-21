package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.domain.SituacaoProcessoDocumento;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.Date;

public class ProcessoDocumentoRequestDTO {

	/**
	 * Versão digital do documento.
	 */
	private String arquivo;

	/**
	 * Documento desse ProcessoDocumento
	 */
	private DocumentoRequestDTO documento;

	/**
	 * Data de recebimento do documento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRecebimento;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;
	/**
	 * Técnico responsável pelo cadastro do documento
	 */
	private PessoaFisicaRequestDTO tecnico;

	private PessoaRequestDTO pessoaGRF;

	private SituacaoProcessoDocumento status;

	private boolean prioritarioOrdenacao;


	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public DocumentoRequestDTO getDocumento() {
		return documento;
	}

	public void setDocumento(DocumentoRequestDTO documento) {
		this.documento = documento;
	}

	public Date getDataRecebimento() {
		return dataRecebimento;
	}

	public void setDataRecebimento(Date dataRecebimento) {
		this.dataRecebimento = dataRecebimento;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public PessoaFisicaRequestDTO getTecnico() {
		return tecnico;
	}

	public void setTecnico(PessoaFisicaRequestDTO tecnico) {
		this.tecnico = tecnico;
	}

	public PessoaRequestDTO getPessoaGRF() {
		return pessoaGRF;
	}

	public void setPessoaGRF(PessoaRequestDTO pessoaGRF) {
		this.pessoaGRF = pessoaGRF;
	}

	public SituacaoProcessoDocumento getStatus() {
		return status;
	}

	public void setStatus(SituacaoProcessoDocumento status) {
		this.status = status;
	}

	public boolean isPrioritarioOrdenacao() {
		return prioritarioOrdenacao;
	}

	public void setPrioritarioOrdenacao(boolean prioritarioOrdenacao) {
		this.prioritarioOrdenacao = prioritarioOrdenacao;
	}
}
		
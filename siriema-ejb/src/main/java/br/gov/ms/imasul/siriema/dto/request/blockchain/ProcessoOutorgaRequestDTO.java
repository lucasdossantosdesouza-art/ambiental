package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.*;
import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;

public class ProcessoOutorgaRequestDTO {

	private Integer id;

	private Integer passoAtual;

	private String hashBlockchain;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCumprimento;

	@Enumerated(EnumType.ORDINAL)
	private SituacaoOutorga situacaoOutorga;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAprovacao;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataLiberacao;

	private PessoaRequestDTO responsavelLiberacao;

	private String numeroProtocoloSPI;

	private Boolean possuiProtocoloSPI;

	private PessoaRequestDTO responsavelAprovacao;

	private Boolean arquivosCopiado;

	private List<ProcessoOutorgaDeclaracaoUsoRequestDTO> outorgaDeclaracoesUso = new ArrayList<ProcessoOutorgaDeclaracaoUsoRequestDTO>();


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getPassoAtual() {
		return passoAtual;
	}

	public void setPassoAtual(Integer passoAtual) {
		this.passoAtual = passoAtual;
	}

	public String getHashBlockchain() {
		return hashBlockchain;
	}

	public void setHashBlockchain(String hashBlockchain) {
		this.hashBlockchain = hashBlockchain;
	}

	public Date getDataCumprimento() {
		return dataCumprimento;
	}

	public void setDataCumprimento(Date dataCumprimento) {
		this.dataCumprimento = dataCumprimento;
	}

	public SituacaoOutorga getSituacaoOutorga() {
		return situacaoOutorga;
	}

	public void setSituacaoOutorga(SituacaoOutorga situacaoOutorga) {
		this.situacaoOutorga = situacaoOutorga;
	}

	public Date getDataAprovacao() {
		return dataAprovacao;
	}

	public void setDataAprovacao(Date dataAprovacao) {
		this.dataAprovacao = dataAprovacao;
	}

	public Date getDataLiberacao() {
		return dataLiberacao;
	}

	public void setDataLiberacao(Date dataLiberacao) {
		this.dataLiberacao = dataLiberacao;
	}

	public PessoaRequestDTO getResponsavelLiberacao() {
		return responsavelLiberacao;
	}

	public void setResponsavelLiberacao(PessoaRequestDTO responsavelLiberacao) {
		this.responsavelLiberacao = responsavelLiberacao;
	}

	public PessoaRequestDTO getResponsavelAprovacao() {
		return responsavelAprovacao;
	}

	public void setResponsavelAprovacao(PessoaRequestDTO responsavelAprovacao) {
		this.responsavelAprovacao = responsavelAprovacao;
	}

	public List<ProcessoOutorgaDeclaracaoUsoRequestDTO> getOutorgaDeclaracoesUso() {
		return outorgaDeclaracoesUso;
	}

	public void setOutorgaDeclaracoesUso(List<ProcessoOutorgaDeclaracaoUsoRequestDTO> outorgaDeclaracoesUso) {
		this.outorgaDeclaracoesUso = outorgaDeclaracoesUso;
	}

	public String getNumeroProtocoloSPI() {
		return numeroProtocoloSPI;
	}

	public void setNumeroProtocoloSPI(String numeroProtocoloSPI) {
		this.numeroProtocoloSPI = numeroProtocoloSPI;
	}

	public Boolean getPossuiProtocoloSPI() {
		return possuiProtocoloSPI;
	}

	public void setPossuiProtocoloSPI(Boolean possuiProtocoloSPI) {
		this.possuiProtocoloSPI = possuiProtocoloSPI;
	}

	public Boolean getArquivosCopiado() {
		return arquivosCopiado;
	}

	public void setArquivosCopiado(Boolean arquivosCopiado) {
		this.arquivosCopiado = arquivosCopiado;
	}

}
package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.Date;
import javax.persistence.*;
import br.gov.ms.imasul.siriema.domain.SituacaoPortariaOutorga;
import br.gov.ms.imasul.siriema.domain.TipoPortariaOutorga;
import br.gov.ms.imasul.siriema.domain.TipoRelatorioOutorga;

public class PortariaOutorgaRequestDTO {

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEmissao;
		
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataValidade;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCancelamento;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRevogacao;

	private String numero;
	
	private Integer prazoVigencia;

	private ProcessoOutorgaRequestDTO outorga;
				
	@Enumerated(EnumType.ORDINAL)
	private SituacaoPortariaOutorga situacao;
				
	private PessoaRequestDTO tecnico;
				
	@Enumerated(EnumType.ORDINAL)
	private TipoPortariaOutorga tipo;
	
	@Enumerated(EnumType.ORDINAL)
	private TipoRelatorioOutorga tipoRelatorioOutorga;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataVencimento;

	private String motivoVencimento;

	private String arquivo;
				
	private String codigoSeguranca;


	public Date getDataEmissao() {
		return dataEmissao;
	}

	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	public Date getDataValidade() {
		return dataValidade;
	}

	public void setDataValidade(Date dataValidade) {
		this.dataValidade = dataValidade;
	}

	public Date getDataCancelamento() {
		return dataCancelamento;
	}

	public void setDataCancelamento(Date dataCancelamento) {
		this.dataCancelamento = dataCancelamento;
	}

	public Date getDataRevogacao() {
		return dataRevogacao;
	}

	public void setDataRevogacao(Date dataRevogacao) {
		this.dataRevogacao = dataRevogacao;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public Integer getPrazoVigencia() {
		return prazoVigencia;
	}

	public void setPrazoVigencia(Integer prazoVigencia) {
		this.prazoVigencia = prazoVigencia;
	}

	public ProcessoOutorgaRequestDTO getOutorga() {
		return outorga;
	}

	public void setOutorga(ProcessoOutorgaRequestDTO outorga) {
		this.outorga = outorga;
	}

	public SituacaoPortariaOutorga getSituacao() {
		return situacao;
	}

	public void setSituacao(SituacaoPortariaOutorga situacao) {
		this.situacao = situacao;
	}

	public PessoaRequestDTO getTecnico() {
		return tecnico;
	}

	public void setTecnico(PessoaRequestDTO tecnico) {
		this.tecnico = tecnico;
	}

	public TipoPortariaOutorga getTipo() {
		return tipo;
	}

	public void setTipo(TipoPortariaOutorga tipo) {
		this.tipo = tipo;
	}

	public TipoRelatorioOutorga getTipoRelatorioOutorga() {
		return tipoRelatorioOutorga;
	}

	public void setTipoRelatorioOutorga(TipoRelatorioOutorga tipoRelatorioOutorga) {
		this.tipoRelatorioOutorga = tipoRelatorioOutorga;
	}

	public Date getDataVencimento() {
		return dataVencimento;
	}

	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}

	public String getMotivoVencimento() {
		return motivoVencimento;
	}

	public void setMotivoVencimento(String motivoVencimento) {
		this.motivoVencimento = motivoVencimento;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}
}

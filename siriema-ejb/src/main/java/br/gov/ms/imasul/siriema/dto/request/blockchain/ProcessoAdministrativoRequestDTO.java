package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.domain.SituacaoProcesso;

public class ProcessoAdministrativoRequestDTO {
	
	private String numero;
	
	private String numeroSPI;
		
	private Date dataCriacao;
		
	private Date dataInicio;

	private Date dataFormacao;

	private Date dataCancelamento;

	private Date dataConfirmacaoCancelamento;

	private String justificativaCancelamento;

	private String numeroCorreio;

	private Date dataRecebimentoAR;

	private String arquivoARDigitalizado;

	private Boolean emRetificacao;

	@Enumerated(EnumType.ORDINAL)
	private SituacaoProcesso situacaoProcesso;

	private TramitacaoRequestDTO tramitacaoAtual;

	@Enumerated(EnumType.ORDINAL)
	private CategoriaProcessoAdministrativo categoria;

	private TipoProcessoAdministrativoRequestDTO tipoProcesso;

	private PessoaFisicaRequestDTO responsavelCancelamento;

	private PessoaFisicaRequestDTO responsavelFormacao;

	private PessoaFisicaRequestDTO responsavelAR;

	private List<ParecerProcessoAdministrativoRequestDTO> parecerProcessoAdministrativos = new ArrayList<ParecerProcessoAdministrativoRequestDTO>();

	private Boolean abertoRetificacao;

	private Date dataRetificacao;

	private PessoaRequestDTO responsavelRetificacao;

	private Boolean ativo;


	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getNumeroSPI() {
		return numeroSPI;
	}

	public void setNumeroSPI(String numeroSPI) {
		this.numeroSPI = numeroSPI;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Date getDataFormacao() {
		return dataFormacao;
	}

	public void setDataFormacao(Date dataFormacao) {
		this.dataFormacao = dataFormacao;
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

	public String getNumeroCorreio() {
		return numeroCorreio;
	}

	public void setNumeroCorreio(String numeroCorreio) {
		this.numeroCorreio = numeroCorreio;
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

	public Boolean getEmRetificacao() {
		return emRetificacao;
	}

	public void setEmRetificacao(Boolean emRetificacao) {
		this.emRetificacao = emRetificacao;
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

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public PessoaRequestDTO getResponsavelRetificacao() {
		return responsavelRetificacao;
	}

	public void setResponsavelRetificacao(PessoaRequestDTO responsavelRetificacao) {
		this.responsavelRetificacao = responsavelRetificacao;
	}
	public SituacaoProcesso getSituacaoProcesso() {
		return situacaoProcesso;
	}

	public void setSituacaoProcesso(SituacaoProcesso situacaoProcesso) {
		this.situacaoProcesso = situacaoProcesso;
	}

	public TramitacaoRequestDTO getTramitacaoAtual() {
		return tramitacaoAtual;
	}

	public void setTramitacaoAtual(TramitacaoRequestDTO tramitacaoAtual) {
		this.tramitacaoAtual = tramitacaoAtual;
	}

	public CategoriaProcessoAdministrativo getCategoria() {
		return categoria;
	}

	public void setCategoria(CategoriaProcessoAdministrativo categoria) {
		this.categoria = categoria;
	}

	public TipoProcessoAdministrativoRequestDTO getTipoProcesso() {
		return tipoProcesso;
	}

	public void setTipoProcesso(TipoProcessoAdministrativoRequestDTO tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}

	public PessoaFisicaRequestDTO getResponsavelCancelamento() {
		return responsavelCancelamento;
	}

	public void setResponsavelCancelamento(PessoaFisicaRequestDTO responsavelCancelamento) {
		this.responsavelCancelamento = responsavelCancelamento;
	}

	public PessoaFisicaRequestDTO getResponsavelFormacao() {
		return responsavelFormacao;
	}

	public void setResponsavelFormacao(PessoaFisicaRequestDTO responsavelFormacao) {
		this.responsavelFormacao = responsavelFormacao;
	}

	public PessoaFisicaRequestDTO getResponsavelAR() {
		return responsavelAR;
	}

	public void setResponsavelAR(PessoaFisicaRequestDTO responsavelAR) {
		this.responsavelAR = responsavelAR;
	}

	public List<ParecerProcessoAdministrativoRequestDTO> getParecerProcessoAdministrativos() {
		return parecerProcessoAdministrativos;
	}

	public void setParecerProcessoAdministrativos(List<ParecerProcessoAdministrativoRequestDTO> parecerProcessoAdministrativos) {
		this.parecerProcessoAdministrativos = parecerProcessoAdministrativos;
	}
}
		
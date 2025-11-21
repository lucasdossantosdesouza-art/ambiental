package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.entity.Processo;

import static javax.persistence.DiscriminatorType.STRING;
import static javax.persistence.InheritanceType.JOINED;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

public class ProcessoRequestDTO {

	/**
	 * Número do processo..
	 */
	private String numero;

	/**
	 * Numero spi (Sistema de Protocolo Integrado do Estado)
	 */
	private String spi;

	/**
	 * Data de Formação do Processo
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataFormacao;

	/**
	 * Status do Processo
	 */
	@Enumerated( EnumType.ORDINAL )
	private Processo.StatusProcesso statusProcesso = Processo.StatusProcesso.Ativo;


	@Enumerated(EnumType.ORDINAL)
	private Processo.StatusPagamento statusPagamento;

	/**
	 * Define o objeto de referencia.
	 */
	
	private EmpreendimentoRequestDTO empreendimento;
	
	private TipoProcessoRequestDTO tipoProcesso;

	private CaminhoRequestDTO caminho;

	private List<PessoaProcessoRequestDTO> processoAdministrativoParticipes = new ArrayList<PessoaProcessoRequestDTO>();

	private Boolean cienciaAlteracaoNome;

	private List<ProcessoDocumentoRequestDTO> processoAdministrativoDocumentos = new ArrayList<ProcessoDocumentoRequestDTO>();

	private List<LicenciamentoAmbientalRequestDTO> licenciamentoAmbiental = new ArrayList<LicenciamentoAmbientalRequestDTO>();
	
	private PessoaRequestDTO pessoa;


	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getSpi() {
		return spi;
	}

	public void setSpi(String spi) {
		this.spi = spi;
	}

	public Date getDataFormacao() {
		return dataFormacao;
	}

	public void setDataFormacao(Date dataFormacao) {
		this.dataFormacao = dataFormacao;
	}

	public Processo.StatusProcesso getStatusProcesso() {
		return statusProcesso;
	}

	public void setStatusProcesso(Processo.StatusProcesso statusProcesso) {
		this.statusProcesso = statusProcesso;
	}

	public Processo.StatusPagamento getStatusPagamento() {
		return statusPagamento;
	}

	public void setStatusPagamento(Processo.StatusPagamento statusPagamento) {
		this.statusPagamento = statusPagamento;
	}

	public EmpreendimentoRequestDTO getEmpreendimento() {
		return empreendimento;
	}

	public void setEmpreendimento(EmpreendimentoRequestDTO empreendimento) {
		this.empreendimento = empreendimento;
	}

	public TipoProcessoRequestDTO getTipoProcesso() {
		return tipoProcesso;
	}

	public void setTipoProcesso(TipoProcessoRequestDTO tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}

	public CaminhoRequestDTO getCaminho() {
		return caminho;
	}

	public void setCaminho(CaminhoRequestDTO caminho) {
		this.caminho = caminho;
	}

	public List<PessoaProcessoRequestDTO> getProcessoAdministrativoParticipes() {
		return processoAdministrativoParticipes;
	}

	public void setProcessoAdministrativoParticipes(List<PessoaProcessoRequestDTO> processoAdministrativoParticipes) {
		this.processoAdministrativoParticipes = processoAdministrativoParticipes;
	}

	public Boolean getCienciaAlteracaoNome() {
		return cienciaAlteracaoNome;
	}

	public void setCienciaAlteracaoNome(Boolean cienciaAlteracaoNome) {
		this.cienciaAlteracaoNome = cienciaAlteracaoNome;
	}

	public List<ProcessoDocumentoRequestDTO> getProcessoAdministrativoDocumentos() {
		return processoAdministrativoDocumentos;
	}

	public void setProcessoAdministrativoDocumentos(List<ProcessoDocumentoRequestDTO> processoAdministrativoDocumentos) {
		this.processoAdministrativoDocumentos = processoAdministrativoDocumentos;
	}

	public List<LicenciamentoAmbientalRequestDTO> getLicenciamentoAmbiental() {
		return licenciamentoAmbiental;
	}

	public void setLicenciamentoAmbiental(List<LicenciamentoAmbientalRequestDTO> licenciamentoAmbiental) {
		this.licenciamentoAmbiental = licenciamentoAmbiental;
	}

	public PessoaRequestDTO getPessoa() {
		return pessoa;
	}

	public void setPessoa(PessoaRequestDTO pessoa) {
		this.pessoa = pessoa;
	}
}
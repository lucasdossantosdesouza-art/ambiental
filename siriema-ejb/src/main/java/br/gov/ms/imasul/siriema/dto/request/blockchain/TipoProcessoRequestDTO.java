package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.CategoriaTipoProcesso;
import br.gov.ms.imasul.siriema.domain.Cobranca;
import br.gov.ms.imasul.siriema.domain.EmissaoLicenca;

public class TipoProcessoRequestDTO {

	/**
	 * Nome do tipo de processo.
	 */
	private String nome;
	
	/**
	 * Descrição do tipo de processo.
	 */
	private String descricao;
	
	/**
	 * Prazo para formação do processo (em dias).
	 */
	private Integer prazoFormacao;
	
	/**
	 * Prazo entre a formação do processo e a sua finalização (em dias).
	 */
	private Integer prazoFormacaoFinalizacao;
		
	/**
	 * Prazo de validade do certificado do processo (em dias).
	 */
	private Integer prazoCertificado;
	
	/**
	 * Define se o tipo de processo tem dependência do CAF(0) ou do CTE(1).
	 */
	private Integer dependencia;
		
	/**
	 * Sigla do tipo de processo.
	 */
	private String sigla;
	
	public static final int CAF = 0;

	public static final int CTE = 1;

	/**
	 * Identifica a categoria do Tipo de Processo.
	 */
	@Enumerated(EnumType.ORDINAL)
	public CategoriaTipoProcesso categoria;
				
	/**
	 * Tipo de cobrança para o tipo de processo.
	 */
	@Enumerated(EnumType.ORDINAL)
	private Cobranca cobranca;
				
	/**
	 * Tipo de emissão de licença para o tipo de processo.
	 */
	@Enumerated(EnumType.ORDINAL)
	private EmissaoLicenca emissaoLicenca;


	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Integer getPrazoFormacao() {
		return prazoFormacao;
	}

	public void setPrazoFormacao(Integer prazoFormacao) {
		this.prazoFormacao = prazoFormacao;
	}

	public Integer getPrazoFormacaoFinalizacao() {
		return prazoFormacaoFinalizacao;
	}

	public void setPrazoFormacaoFinalizacao(Integer prazoFormacaoFinalizacao) {
		this.prazoFormacaoFinalizacao = prazoFormacaoFinalizacao;
	}

	public Integer getPrazoCertificado() {
		return prazoCertificado;
	}

	public void setPrazoCertificado(Integer prazoCertificado) {
		this.prazoCertificado = prazoCertificado;
	}

	public Integer getDependencia() {
		return dependencia;
	}

	public void setDependencia(Integer dependencia) {
		this.dependencia = dependencia;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public static int getCAF() {
		return CAF;
	}

	public static int getCTE() {
		return CTE;
	}

	public CategoriaTipoProcesso getCategoria() {
		return categoria;
	}

	public void setCategoria(CategoriaTipoProcesso categoria) {
		this.categoria = categoria;
	}

	public Cobranca getCobranca() {
		return cobranca;
	}

	public void setCobranca(Cobranca cobranca) {
		this.cobranca = cobranca;
	}

	public EmissaoLicenca getEmissaoLicenca() {
		return emissaoLicenca;
	}

	public void setEmissaoLicenca(EmissaoLicenca emissaoLicenca) {
		this.emissaoLicenca = emissaoLicenca;
	}
}
		
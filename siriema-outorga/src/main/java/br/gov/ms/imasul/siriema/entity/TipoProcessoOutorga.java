package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.TipoCobrancaProcesso;
import br.gov.ms.imasul.siriema.domain.TipoRelatorioOutorga;

/**
 * Entidade que representa um Tipo de Processo de Outorga de Uso de Água.
 */
@Entity
@Table(name = "f_TipoProcessoOutorga")
@DiscriminatorValue(value="outor")
@NamedQueries({
		@NamedQuery(name = "TipoProcessoOutorga.findBySigla", query = "Select t From TipoProcessoOutorga t Where t.sigla = :sigla")
})
public class TipoProcessoOutorga extends TipoProcessoAdministrativo {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Prazo de Validade da Outorga (anos)
	 */
	private Integer prazoValidadeOutorga;
	
	/**
	 * Prazo de Cumprimento da Outorga (dias)
	 */
	private Integer prazoCumprimento;
	
	/**
	 * Campo a ser preenchido com quantidade em UFERMS do valor do relatório do Técnico.
	 */
	private Double valorRelatorioTecnico;
		
	/**
	 * Campo a ser preenchido com valor do custo administrativo em percentual.
	 */
	private Double percentualCustoAdministrativo;
		
	/**
	 * Campo a ser preenchido com a quantidade de técnicos.
	 */
	private Integer numeroTecnicosAnalise;
		
	/**
	 * Campo a ser preenchido com número de horas que o trabalho da realização da análise.
	 */
	private Double numeroHorasAnalise;
		
	/**
	 * Campo a ser preenchido com quantidade em UFERMS do custo da hora do técnico.
	 */
	private Double custoHoraTecnicos;
		
	/**
	 * 
	 */
	private Boolean usarNumeroDURHs;
	
	/**
	 * Tipo de Cobrança
	 */
	@Column(name = "tipoCobranca_id")
	@Enumerated(EnumType.ORDINAL)
	public TipoCobrancaProcesso tipoCobranca;
	
	/**
	 * Tipo de Relatório Outorga
	 */
	@Column(name = "tipoRelatorioOutorga_id")
	@Enumerated(EnumType.ORDINAL)
	public TipoRelatorioOutorga tipoRelatorio;

	private Integer prioridadeOrdenacao;
	
	public TipoRelatorioOutorga getTipoRelatorio() {
		return tipoRelatorio;
	}
	
	public void setTipoRelatorio(TipoRelatorioOutorga tipoRelatorioOutorga) {
		this.tipoRelatorio = tipoRelatorioOutorga;
	}

	/**
	 * 
	 */
	public TipoCobrancaProcesso getTipoCobranca() {
		return this.tipoCobranca;
	}
	
	/**
	 * 
	 */
	public Integer getPrazoValidadeOutorga() {
		return this.prazoValidadeOutorga;
	}

	/**
	 * 
	 */
	public void setPrazoValidadeOutorga(Integer prazoValidadeOutorga) {
		this.prazoValidadeOutorga = prazoValidadeOutorga;
	}
	
	/**
	 * 
	 */
	public Double getValorRelatorioTecnico() {
		return this.valorRelatorioTecnico;
	}

	/**
	 * 
	 */
	public void setValorRelatorioTecnico(Double valorRelatorioTecnico) {
		this.valorRelatorioTecnico = valorRelatorioTecnico;
	}
		
	/**
	 * 
	 */
	public Double getPercentualCustoAdministrativo() {
		return this.percentualCustoAdministrativo;
	}

	/**
	 * 
	 */
	public void setPercentualCustoAdministrativo(Double percentualCustoAdministrativo) {
		this.percentualCustoAdministrativo = percentualCustoAdministrativo;
	}
		
	/**
	 * 
	 */
	public Integer getNumeroTecnicosAnalise() {
		return this.numeroTecnicosAnalise;
	}

	/**
	 * 
	 */
	public void setNumeroTecnicosAnalise(Integer numeroTecnicosAnalise) {
		this.numeroTecnicosAnalise = numeroTecnicosAnalise;
	}
		
	/**
	 * 
	 */
	public Double getNumeroHorasAnalise() {
		return this.numeroHorasAnalise;
	}

	/**
	 * 
	 */
	public void setNumeroHorasAnalise(Double numeroHorasAnalise) {
		this.numeroHorasAnalise = numeroHorasAnalise;
	}
		
	/**
	 * 
	 */
	public Double getCustoHoraTecnicos() {
		return this.custoHoraTecnicos;
	}

	/**
	 * 
	 */
	public void setCustoHoraTecnicos(Double custoHoraTecnicos) {
		this.custoHoraTecnicos = custoHoraTecnicos;
	}
		
	/**
	 * 
	 */
	public Boolean getUsarNumeroDURHs() {
		return this.usarNumeroDURHs;
	}

	/**
	 * 
	 */
	public void setUsarNumeroDURHs(Boolean usarNumeroDURHs) {
		this.usarNumeroDURHs = usarNumeroDURHs;
	}

	/**
	 * 
	 */
	public void setTipoCobranca(TipoCobrancaProcesso tipoCobranca) {
		this.tipoCobranca = tipoCobranca;
	}
	
	/**
	 * Condicionantes Gerais de um Tipo De Processo Outorga.
	 */
	@OneToMany(mappedBy = "tipoProcessoOutorga", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<TipoProcessoCondicionanteGeralOutorga> tipoProcessoCondicionanteGeralOutorgas = new ArrayList<TipoProcessoCondicionanteGeralOutorga>();
		
	/**
	 * 
	 */
	public List<TipoProcessoCondicionanteGeralOutorga> getTipoProcessoCondicionanteGeralOutorgas() {
		return tipoProcessoCondicionanteGeralOutorgas;
	}
	
	/**
	 * Entidade que representa um tipo de usuário do processo outorga
	 */
	@OneToMany(mappedBy = "tipoProcessoOutorga", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<ConfiguracaoUsoOutorga> configuracaoUsoOutorgas = new ArrayList<ConfiguracaoUsoOutorga>();
	
	/**
	 * 
	 */
	public List<ConfiguracaoUsoOutorga> getConfiguracaoUsoOutorgas() {
		return configuracaoUsoOutorgas;
	}
		
	/**
	 * 
	 */
	@OneToMany(mappedBy = "tipoProcessoOutorga", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<GrupoPontoOutorga> grupoPontoOutorgas = new ArrayList<GrupoPontoOutorga>();
	
	/**
	 * 
	 */
	public List<GrupoPontoOutorga> getGrupoPontoOutorgas() {
		return grupoPontoOutorgas;
	}
		
	/**
	 * Entidade que representa Documentos exigidos por um Tipo de Processo
	 */
	@OneToMany(mappedBy = "tipoProcessoOutorga", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<TipoProcessoOutorgaDocumento> tipoProcessoOutorgaDocumentos = new ArrayList<TipoProcessoOutorgaDocumento>();
	
	/**
	 * 
	 */
	public List<TipoProcessoOutorgaDocumento> getTipoProcessoOutorgaDocumentos() {
		return tipoProcessoOutorgaDocumentos;
	}
		
	/**
	 * Entidade que representa os Tipos de Pontos de Interferência configurados para o Tipo de Processo de Outorga.
	 */
	@OneToMany(mappedBy = "tipoProcessoOutorga", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<ConfiguracaoOutorgaPonto> configuracaoOutorgaPontos = new ArrayList<ConfiguracaoOutorgaPonto>();
	
	/**
	 * 
	 */
	public List<ConfiguracaoOutorgaPonto> getConfiguracaoOutorgaPontos() {
		return configuracaoOutorgaPontos;
	}
	
	/**
	 * 
	 */
	@OneToMany(mappedBy = "tipoProcessoOutorga", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<DependenciaTipoProcessoOutorga> dependenciaTipoProcessoOutorgas = new ArrayList<DependenciaTipoProcessoOutorga>();
	
	/**
	 * 
	 */
	public List<DependenciaTipoProcessoOutorga> getDependenciaTipoProcessoOutorgas() {
		return dependenciaTipoProcessoOutorgas;
	}

	public Integer getPrazoCumprimento() {
		return prazoCumprimento;
	}

	public void setPrazoCumprimento(Integer prazoCumprimento) {
		this.prazoCumprimento = prazoCumprimento;
	}

	public Integer getPrioridadeOrdenacao() {
		return prioridadeOrdenacao;
	}

	public void setPrioridadeOrdenacao(Integer prioridadeOrdenacao) {
		this.prioridadeOrdenacao = prioridadeOrdenacao;
	}
}
		
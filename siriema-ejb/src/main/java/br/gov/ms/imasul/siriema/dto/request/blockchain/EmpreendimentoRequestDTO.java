package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.entity.*;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

public class EmpreendimentoRequestDTO {

	/**
	 * Nome do empreendimento..
	 */
	private String nome;

	/**
	 * Valor do investimento..
	 */
	private Double investimento;

	/**
	 * ShapeFile SHP da Unidade de Converção..
	 */
	private String shapeFileSHP;
	/**
	 * ShapeFile DBF da Unidade de Converção..
	 */
	private String shapeFileDBF;

	private String shapeFileSHX;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoEmpreendimento.class)
	@JoinColumn(name = "fkTipoEmpreendimento")
	private TipoEmpreendimento tipoEmpreendimento = new TipoEmpreendimento();

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = SituacaoEmpreendimento.class)
	@JoinColumn(name = "fkSituacaoEmpreendimento")
	private SituacaoEmpreendimento situacaoEmpreendimento;

	private Boolean active;

	/**
	 * Área do imóvel informada no formulário.
	 */
	private Double areaInformada;

	/**
	 * Área do imóvel calculada através do shapefile informado no formulário.
	 */
	private Double areaCalculada;

	@OneToMany(mappedBy = "empreendimento")
	private List<ProcessoEmpreendimento> processosEmpreendimento = new ArrayList<>();

	private boolean possuiProcessoForaDoSiriema;

	private Boolean contemObrasLineares;

	/**
	 * Entidade que identifica os Imóveis que o Empreendimento faz parte.
	 */
	private List<EmpreendimentoImovelRequestDTO> empreendimentoImoveis = new ArrayList<EmpreendimentoImovelRequestDTO>();

	/**
	 * Entidade que representa as Bacias e Sub-Bacias que o Empreendimento faz parte.
	 */
	private List<EmpreendimentoBaciaRequestDTO> empreendimentoBacias = new ArrayList<EmpreendimentoBaciaRequestDTO>();

	/**
	 * Entidade que identifica os Municípios que o Empreendimento faz parte.
	 */
	private List<EmpreendimentoMunicipioRequestDTO> empreendimentoMunicipios = new ArrayList<EmpreendimentoMunicipioRequestDTO>();

	/**
	 * Entidade que identifica os Municípios que o Empreendimento faz parte.
	 */
	private List<PessoaEmpreendimentoRequestDTO> pessoaEmpreendimentos = new ArrayList<PessoaEmpreendimentoRequestDTO>();


	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Double getInvestimento() {
		return investimento;
	}

	public void setInvestimento(Double investimento) {
		this.investimento = investimento;
	}

	public String getShapeFileSHP() {
		return shapeFileSHP;
	}

	public void setShapeFileSHP(String shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	public String getShapeFileDBF() {
		return shapeFileDBF;
	}

	public void setShapeFileDBF(String shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	public String getShapeFileSHX() {
		return shapeFileSHX;
	}

	public void setShapeFileSHX(String shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}

	public TipoEmpreendimento getTipoEmpreendimento() {
		return tipoEmpreendimento;
	}

	public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
		this.tipoEmpreendimento = tipoEmpreendimento;
	}

	public SituacaoEmpreendimento getSituacaoEmpreendimento() {
		return situacaoEmpreendimento;
	}

	public void setSituacaoEmpreendimento(SituacaoEmpreendimento situacaoEmpreendimento) {
		this.situacaoEmpreendimento = situacaoEmpreendimento;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Double getAreaInformada() {
		return areaInformada;
	}

	public void setAreaInformada(Double areaInformada) {
		this.areaInformada = areaInformada;
	}

	public Double getAreaCalculada() {
		return areaCalculada;
	}

	public void setAreaCalculada(Double areaCalculada) {
		this.areaCalculada = areaCalculada;
	}

	public List<ProcessoEmpreendimento> getProcessosEmpreendimento() {
		return processosEmpreendimento;
	}

	public void setProcessosEmpreendimento(List<ProcessoEmpreendimento> processosEmpreendimento) {
		this.processosEmpreendimento = processosEmpreendimento;
	}

	public boolean isPossuiProcessoForaDoSiriema() {
		return possuiProcessoForaDoSiriema;
	}

	public void setPossuiProcessoForaDoSiriema(boolean possuiProcessoForaDoSiriema) {
		this.possuiProcessoForaDoSiriema = possuiProcessoForaDoSiriema;
	}

	public Boolean getContemObrasLineares() {
		return contemObrasLineares;
	}

	public void setContemObrasLineares(Boolean contemObrasLineares) {
		this.contemObrasLineares = contemObrasLineares;
	}

	public List<EmpreendimentoImovelRequestDTO> getEmpreendimentoImoveis() {
		return empreendimentoImoveis;
	}

	public void setEmpreendimentoImoveis(List<EmpreendimentoImovelRequestDTO> empreendimentoImoveis) {
		this.empreendimentoImoveis = empreendimentoImoveis;
	}

	public List<EmpreendimentoBaciaRequestDTO> getEmpreendimentoBacias() {
		return empreendimentoBacias;
	}

	public void setEmpreendimentoBacias(List<EmpreendimentoBaciaRequestDTO> empreendimentoBacias) {
		this.empreendimentoBacias = empreendimentoBacias;
	}

	public List<EmpreendimentoMunicipioRequestDTO> getEmpreendimentoMunicipios() {
		return empreendimentoMunicipios;
	}

	public void setEmpreendimentoMunicipios(List<EmpreendimentoMunicipioRequestDTO> empreendimentoMunicipios) {
		this.empreendimentoMunicipios = empreendimentoMunicipios;
	}

	public List<PessoaEmpreendimentoRequestDTO> getPessoaEmpreendimentos() {
		return pessoaEmpreendimentos;
	}

	public void setPessoaEmpreendimentos(List<PessoaEmpreendimentoRequestDTO> pessoaEmpreendimentos) {
		this.pessoaEmpreendimentos = pessoaEmpreendimentos;
	}
}
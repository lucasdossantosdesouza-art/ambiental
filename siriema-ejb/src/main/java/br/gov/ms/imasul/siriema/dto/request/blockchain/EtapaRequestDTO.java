package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.entity.ValorParametro;
import br.gov.ms.imasul.siriema.domain.TipoEncaminhamentoEtapa;
import br.gov.ms.imasul.siriema.domain.TipoEtapa;

public class EtapaRequestDTO {

	/**
	 * Nome da etapa..
	 */
	private String nome;

	/**
	 * Prazo m?ximo em que o processo pode permanecer em uma etapa (em dias)..
	 */
	private Integer prazo;

	/**
	 * Ativo..
	 */
	private Boolean ativo;

	/**
	 * Posi??o de X..
	 */
	private Integer posx;

	/**
	 * Posi??o de Y..
	 */
	private Integer posy;

	/**
	 * P?blico..
	 */
	private Boolean publico;

	/**
	 * Descri??o da vers?o..
	 */
	private Integer versao;

	/**
	 * Descri??o da etapa..
	 */
	private String descricao;

	
	/**
	 * Representa os Tipos de Encaminhamento para a etapa
	 */
	@Enumerated(EnumType.ORDINAL)
	private TipoEncaminhamentoEtapa tipoEncaminhamento;
				
	/**
	 * Tipos de Etapa de Uma Tramita??o de um Processo Administrativo
	 */
	@Enumerated(EnumType.ORDINAL)
	private TipoEtapa tipo;
				
	/**
	 * Valor Parametro dessa Etapa
	 */
	private ValorParametro valorParametro;


	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getPrazo() {
		return prazo;
	}

	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public Integer getPosx() {
		return posx;
	}

	public void setPosx(Integer posx) {
		this.posx = posx;
	}

	public Integer getPosy() {
		return posy;
	}

	public void setPosy(Integer posy) {
		this.posy = posy;
	}

	public Boolean getPublico() {
		return publico;
	}

	public void setPublico(Boolean publico) {
		this.publico = publico;
	}

	public Integer getVersao() {
		return versao;
	}

	public void setVersao(Integer versao) {
		this.versao = versao;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public TipoEncaminhamentoEtapa getTipoEncaminhamento() {
		return tipoEncaminhamento;
	}

	public void setTipoEncaminhamento(TipoEncaminhamentoEtapa tipoEncaminhamento) {
		this.tipoEncaminhamento = tipoEncaminhamento;
	}

	public TipoEtapa getTipo() {
		return tipo;
	}

	public void setTipo(TipoEtapa tipo) {
		this.tipo = tipo;
	}

	public ValorParametro getValorParametro() {
		return valorParametro;
	}

	public void setValorParametro(ValorParametro valorParametro) {
		this.valorParametro = valorParametro;
	}
}

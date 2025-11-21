package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.RazaoCancelamentoCompensacao;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoTemporariedadeTCRAE;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.UnidadeConservacao;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import java.util.Date;

public class AlternativaCompensacaoCarRequestDTO {

	private Integer id;

	/**
	 * Quantidade de cotas que será utilizada na compensação.
	 */
	private Double quantidadeCotas;
		
	/**
	 * Tamanho da Área em hectare (ha).
	 */
	private Double tamanhoArea;
	
	/**
	 * Certidão de Habilitação de Imóvel para Compensação de Reserva Legal.
	 */
	private String certidaoHabilitacao;

	/**
	 * 
	 */
	@Column(name = "tipoAlternativaCompensacaoCar_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar;
				
	/**
	 * 
	 */
	@JoinColumn(name = "unidadeConservacao_id")
	@ManyToOne(targetEntity = UnidadeConservacao.class)
	private UnidadeConservacao unidadeConservacao;
	/**
	 *
	 */

	private Integer duracao;

	@Enumerated(EnumType.ORDINAL)
	private TipoTemporariedadeTCRAE tipoTemporariedadeTCRAE;
	
	/**
	 * 
	 */
	@JoinColumn(name = "bioma_id")
	@ManyToOne(targetEntity = Bioma.class)
	private Bioma bioma;

	public Bioma getBioma() {
		return bioma;
	}

	public void setBioma(Bioma bioma) {
		this.bioma = bioma;
	}

	public Double getQuantidadeCotas() {
		return quantidadeCotas;
	}

	public void setQuantidadeCotas(Double quantidadeCotas) {
		this.quantidadeCotas = quantidadeCotas;
	}

	/**
	 * 
	 */
	public Double getTamanhoArea() {
		return this.tamanhoArea;
	}

	/**
	 * 
	 */
	public void setTamanhoArea(Double tamanhoArea) {
		this.tamanhoArea = tamanhoArea;
	}

	/**
	 * 
	 */
	public TipoAlternativaCompensacaoCar getTipoAlternativaCompensacaoCar() {
		return this.tipoAlternativaCompensacaoCar;
	}

	/**
	 * 
	 */
	public void setTipoAlternativaCompensacaoCar(TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		this.tipoAlternativaCompensacaoCar = tipoAlternativaCompensacaoCar;
	}
					
	/**
	 * 
	 */
	public UnidadeConservacao getUnidadeConservacao() {
		return this.unidadeConservacao;
	}

	/**
	 * 
	 */
	public void setUnidadeConservacao(UnidadeConservacao unidadeConservacao) {
		this.unidadeConservacao = unidadeConservacao;
	}
	
	/**
	 * 
	 */
	public String getCertidaoHabilitacao() {
		return certidaoHabilitacao;
	}

	/**
	 * 
	 */
	public void setCertidaoHabilitacao(String certidaoHabilitacao) {
		this.certidaoHabilitacao = certidaoHabilitacao;
	}

	public void setDuracao(Integer duracao) {
		this.duracao = duracao;
	}
	public Integer getDuracao(){
		return duracao;
	}

	public void setTipoTemporariedadeTCRAE(TipoTemporariedadeTCRAE tipoTemporariedadeTCRAE) {
		this.tipoTemporariedadeTCRAE = tipoTemporariedadeTCRAE;
	}

	public TipoTemporariedadeTCRAE getTipoTemporariedadeTCRAE() {
		return tipoTemporariedadeTCRAE;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
		
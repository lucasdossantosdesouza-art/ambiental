package br.gov.ms.imasul.siriema.wrapper;

import java.io.Serializable;
import java.util.Date;

import br.gov.ms.imasul.siriema.entity.ReferenciaLegal;
import br.gov.ms.imasul.siriema.entity.TipoArrecadacaoBoleto;

public class CobrancaWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Double valorBrutoCobrar;
	
	private Integer numeroParcelas;
	
	private Date dataVencimento;
	
	private Double porcentagemDesconto;
	
	private Double valorLiquidoCobrar;
	
	private TipoArrecadacaoBoleto tipoArrecadacaoBoleto;
	
	private ReferenciaLegal referenciaLegal;
	
	private String descricao;
	
	private Double valorDesconto;
	
	private Double valorLiquidoCobrarEmReais;

	public Double getValorBrutoCobrar() {
		return valorBrutoCobrar;
	}

	public void setValorBrutoCobrar(Double valorBrutoCobrar) {
		this.valorBrutoCobrar = valorBrutoCobrar;
	}

	public Integer getNumeroParcelas() {
		return numeroParcelas;
	}

	public void setNumeroParcelas(Integer numeroParcelas) {
		this.numeroParcelas = numeroParcelas;
	}

	public Date getDataVencimento() {
		return dataVencimento;
	}

	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}

	public Double getPorcentagemDesconto() {
		return porcentagemDesconto;
	}

	public void setPorcentagemDesconto(Double porcentagemDesconto) {
		this.porcentagemDesconto = porcentagemDesconto;
	}

	public Double getValorLiquidoCobrar() {
		return valorLiquidoCobrar;
	}

	public void setValorLiquidoCobrar(Double valorLiquidoCobrar) {
		this.valorLiquidoCobrar = valorLiquidoCobrar;
	}

	public TipoArrecadacaoBoleto getTipoArrecadacaoBoleto() {
		return tipoArrecadacaoBoleto;
	}

	public void setTipoArrecadacaoBoleto(TipoArrecadacaoBoleto tipoArrecadacaoBoleto) {
		this.tipoArrecadacaoBoleto = tipoArrecadacaoBoleto;
	}

	public ReferenciaLegal getReferenciaLegal() {
		return referenciaLegal;
	}

	public void setReferenciaLegal(ReferenciaLegal referenciaLegal) {
		this.referenciaLegal = referenciaLegal;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Double getValorDesconto() {
		return valorDesconto;
	}

	public void setValorDesconto(Double valorDesconto) {
		this.valorDesconto = valorDesconto;
	}

	public Double getValorLiquidoCobrarEmReais() {
		return valorLiquidoCobrarEmReais;
	}

	public void setValorLiquidoCobrarEmReais(Double valorLiquidoCobrarEmReais) {
		this.valorLiquidoCobrarEmReais = valorLiquidoCobrarEmReais;
	}
}

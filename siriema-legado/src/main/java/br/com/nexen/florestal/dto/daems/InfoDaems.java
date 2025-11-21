package br.com.nexen.florestal.dto.daems;
import java.io.Serializable;

public class InfoDaems implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -976549958496969087L;
	
	private String id;
	
	private String versao;
	
	private String inscricaoEstadualEditada;
	
	private String razaoSocial;
	
	private String tributo;
	
	private String referencia;
	
	private String vencimentoEditado;
	
	private String periodo;
	
	private String dataPagamento;
	
	private String valorPrincipal;
	
	private String valorPrincipalEditado;
	
	private String valorMultaEditado;
	
	private String valorJurosEditado;
	
	private String valorCorrecaoMonetariaEditado; 
	
	private String valorTotalEditado;
	
	private String numeroTarjaEditada;
	
	private HistoricoDaems historicos;
	
	private String erro;
	
	private String inscricaoEstadual;
	
	private String referenciaEditada;
	
	private String dataPagamentoEditada;
	
	private String cnpjCpfEditada;
	
	private String mensagemPagDinheiro;
	
	private String linhaDigitavelsemDv;
	
	private String linhaDigitavelcomDv;
	
	private String codigoMunicipio;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	public String getVersao() {
		return versao;
	}

	public void setVersao(String versao) {
		this.versao = versao;
	}

	public String getInscricaoEstadualEditada() {
		return inscricaoEstadualEditada;
	}

	public void setInscricaoEstadualEditada(String inscricaoEstadualEditada) {
		this.inscricaoEstadualEditada = inscricaoEstadualEditada;
	}

	public String getRazaoSocial() {
		return razaoSocial;
	}

	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}

	public String getTributo() {
		return tributo;
	}

	public void setTributo(String tributo) {
		this.tributo = tributo;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getVencimentoEditado() {
		return vencimentoEditado;
	}

	public void setVencimentoEditado(String vencimentoEditado) {
		this.vencimentoEditado = vencimentoEditado;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getDataPagamento() {
		return dataPagamento;
	}

	public void setDataPagamento(String dataPagamento) {
		this.dataPagamento = dataPagamento;
	}

	public String getValorPrincipal() {
		return valorPrincipal;
	}

	public void setValorPrincipal(String valorPrincipal) {
		this.valorPrincipal = valorPrincipal;
	}

	public String getValorPrincipalEditado() {
		return valorPrincipalEditado;
	}

	public void setValorPrincipalEditado(String valorPrincipalEditado) {
		this.valorPrincipalEditado = valorPrincipalEditado;
	}

	public String getValorMultaEditado() {
		return valorMultaEditado;
	}

	public void setValorMultaEditado(String valorMultaEditado) {
		this.valorMultaEditado = valorMultaEditado;
	}

	public String getValorJurosEditado() {
		return valorJurosEditado;
	}

	public void setValorJurosEditado(String valorJurosEditado) {
		this.valorJurosEditado = valorJurosEditado;
	}

	public String getValorCorrecaoMonetariaEditado() {
		return valorCorrecaoMonetariaEditado;
	}

	public void setValorCorrecaoMonetariaEditado(
			String valorCorrecaoMonetariaEditado) {
		this.valorCorrecaoMonetariaEditado = valorCorrecaoMonetariaEditado;
	}

	public String getValorTotalEditado() {
		return valorTotalEditado;
	}

	public void setValorTotalEditado(String valorTotalEditado) {
		this.valorTotalEditado = valorTotalEditado;
	}

	public String getNumeroTarjaEditada() {
		return numeroTarjaEditada;
	}

	public void setNumeroTarjaEditada(String numeroTarjaEditada) {
		this.numeroTarjaEditada = numeroTarjaEditada;
	}

	public HistoricoDaems getHistoricos() {
		return historicos;
	}

	public void setHistoricos(HistoricoDaems historicos) {
		this.historicos = historicos;
	}

	public String getErro() {
		return erro;
	}

	public void setErro(String erro) {
		this.erro = erro;
	}

	public String getInscricaoEstadual() {
		return inscricaoEstadual;
	}

	public void setInscricaoEstadual(String inscricaoEstadual) {
		this.inscricaoEstadual = inscricaoEstadual;
	}

	public String getReferenciaEditada() {
		return referenciaEditada;
	}

	public void setReferenciaEditada(String referenciaEditada) {
		this.referenciaEditada = referenciaEditada;
	}

	public String getDataPagamentoEditada() {
		return dataPagamentoEditada;
	}

	public void setDataPagamentoEditada(String dataPagamentoEditada) {
		this.dataPagamentoEditada = dataPagamentoEditada;
	}

	public String getCnpjCpfEditada() {
		return cnpjCpfEditada;
	}

	public void setCnpjCpfEditada(String cnpjCpfEditada) {
		this.cnpjCpfEditada = cnpjCpfEditada;
	}

	public String getMensagemPagDinheiro() {
		return mensagemPagDinheiro;
	}

	public void setMensagemPagDinheiro(String mensagemPagDinheiro) {
		this.mensagemPagDinheiro = mensagemPagDinheiro;
	}

	public String getLinhaDigitavelsemDv() {
		return linhaDigitavelsemDv;
	}

	public void setLinhaDigitavelsemDv(String linhaDigitavelsemDv) {
		this.linhaDigitavelsemDv = linhaDigitavelsemDv;
	}

	public String getLinhaDigitavelcomDv() {
		return linhaDigitavelcomDv;
	}

	public void setLinhaDigitavelcomDv(String linhaDigitavelcomDv) {
		this.linhaDigitavelcomDv = linhaDigitavelcomDv;
	}

	public String getCodigoMunicipio() {
		return codigoMunicipio;
	}

	public void setCodigoMunicipio(String codigoMunicipio) {
		this.codigoMunicipio = codigoMunicipio;
	}
	
	
}
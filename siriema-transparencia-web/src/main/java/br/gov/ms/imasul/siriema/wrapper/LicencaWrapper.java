package br.gov.ms.imasul.siriema.wrapper;

import br.gov.ms.imasul.siriema.util.MD5Util;
import br.gov.ms.sgi.crud.entity.IBaseEntity;

public class LicencaWrapper implements IBaseEntity{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String tipoDeEmpreendimentoAtividade;
	private String numeroProcesso;
	private String numeroLicenca;
	private String caminhoRelatorio;
	private String numeracaoAnual;
	private Integer idLicenca;
	private Boolean possueShapeFile;
	private String numeroDocumentoPessoa;
	private String codigoSeguranca;
	private String nomeIdenticadorPessoa;
	    	 
	
	public String getTipoDeEmpreendimentoAtividade() {
		return tipoDeEmpreendimentoAtividade;
	}
	public void setTipoDeEmpreendimentoAtividade(String tipoDeEmpreendimentoAtividade) {
		this.tipoDeEmpreendimentoAtividade = tipoDeEmpreendimentoAtividade;
	}
	public String getNumeroProcesso() {
		return numeroProcesso;
	}
	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}
	public String getNumeroLicenca() {
		return numeroLicenca;
	}
	public void setNumeroLicenca(String numeroLicenca) {
		this.numeroLicenca = numeroLicenca;
	}
	public String getCaminhoRelatorio() {
		return caminhoRelatorio;
	}
	public void setCaminhoRelatorio(String caminhoRelatorio) {
		this.caminhoRelatorio = caminhoRelatorio;
	}
	public String getNumeracaoAnual() {
		return numeracaoAnual;
	}
	public void setNumeracaoAnual(String numeracaoAnual) {
		this.numeracaoAnual = numeracaoAnual;
	}
	public Integer getIdLicenca() {
		return idLicenca;
	}
	public void setIdLicenca(Integer idLicenca) {
		this.idLicenca = idLicenca;
	}
	public Boolean getPossueShapeFile() {
		return possueShapeFile;
	}
	public void setPossueShapeFile(Boolean possueShapeFile) {
		this.possueShapeFile = possueShapeFile;
	}
	
	public String getNumeroDocumentoPessoa() {
		return numeroDocumentoPessoa;
	}
	public void setNumeroDocumentoPessoa(String numeroDocumentoPessoa) {
		this.numeroDocumentoPessoa = numeroDocumentoPessoa;
	}
	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}
	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}
	
	public String getNomeIdenticadorPessoa() {
		return nomeIdenticadorPessoa;
	}
	public void setNomeIdenticadorPessoa(String nomeIdenticadorPessoa) {
		this.nomeIdenticadorPessoa = nomeIdenticadorPessoa;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idLicenca == null) ? 0 : idLicenca.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		LicencaWrapper other = (LicencaWrapper) obj;
		if (idLicenca == null) {
			if (other.idLicenca != null)
				return false;
		} else if (!idLicenca.equals(other.idLicenca))
			return false;
		return true;
	}
	
	@Override
	public Integer getId() {
		return idLicenca;
	}
	@Override
	public void setId(Integer id) {
		this.idLicenca = id;
	}
	@Override
	public boolean isPersistent() {
		return false;
	}
	@Override
	public boolean equalsIgnoreId(IBaseEntity obj) {
		return false;
	}
	@Override
	public String hashMD5() {
		return MD5Util.generate(new StringBuilder()
				.append(this.getClass().getSimpleName())
				.append(hashCode())
					.toString());
	}
	
}

package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;

import br.gov.ms.imasul.siriema.integracao.wrapper.enums.TipoImovelEnum;

public class ImovelWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ImovelWrapper(String idPai, TipoImovelEnum tipo,
			Integer fracaoIdeal, String nome, Integer codigoMunicipio,
			String cep, String descricaoAcesso, String zonaLocalizacao,
			String email, String telefone, Double modulosFiscais,
			EnderecoCorrespondenciaWrapper enderecoCorrespondencia,
			String codigoProjetoAssentamento, String dataCriacaoAssentamento) {
		super();
		this.idPai = idPai;
		this.tipo = tipo;
		this.fracaoIdeal = fracaoIdeal;
		this.nome = nome;
		this.codigoMunicipio = codigoMunicipio;
		this.cep = cep;
		this.descricaoAcesso = descricaoAcesso;
		this.zonaLocalizacao = zonaLocalizacao;
		this.email = email;
		this.telefone = telefone;
		this.modulosFiscais = modulosFiscais;
		this.enderecoCorrespondencia = enderecoCorrespondencia;
		this.codigoProjetoAssentamento = codigoProjetoAssentamento;
		this.dataCriacaoAssentamento = dataCriacaoAssentamento;
	}

	public ImovelWrapper() {
	}

	private String idPai;
	
	private TipoImovelEnum tipo;
	
	private Integer fracaoIdeal;
	
	private String nome;
	
	private Integer codigoMunicipio;
	
	private String cep;
	
	private String descricaoAcesso;
	
	private String zonaLocalizacao;
	
	private String email;
	
	private String telefone;
	
	private Double modulosFiscais;
	
	private EnderecoCorrespondenciaWrapper enderecoCorrespondencia;
	
	private String codigoProjetoAssentamento;
	
	private String dataCriacaoAssentamento;

	public String getIdPai() {
		return idPai;
	}

	public void setIdPai(String idPai) {
		this.idPai = idPai;
	}

	public TipoImovelEnum getTipo() {
		return tipo;
	}

	public void setTipo(TipoImovelEnum tipo) {
		this.tipo = tipo;
	}

	public Integer getFracaoIdeal() {
		return fracaoIdeal;
	}

	public void setFracaoIdeal(Integer fracaoIdeal) {
		this.fracaoIdeal = fracaoIdeal;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getCodigoMunicipio() {
		return codigoMunicipio;
	}

	public void setCodigoMunicipio(Integer codigoMunicipio) {
		this.codigoMunicipio = codigoMunicipio;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public String getDescricaoAcesso() {
		return descricaoAcesso;
	}

	public void setDescricaoAcesso(String descricaoAcesso) {
		this.descricaoAcesso = descricaoAcesso;
	}

	public String getZonaLocalizacao() {
		return zonaLocalizacao;
	}

	public void setZonaLocalizacao(String zonaLocalizacao) {
		this.zonaLocalizacao = zonaLocalizacao;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public Double getModulosFiscais() {
		return modulosFiscais;
	}

	public void setModulosFiscais(Double modulosFiscais) {
		this.modulosFiscais = modulosFiscais;
	}

	public EnderecoCorrespondenciaWrapper getEnderecoCorrespondencia() {
		return enderecoCorrespondencia;
	}

	public void setEnderecoCorrespondencia(
			EnderecoCorrespondenciaWrapper enderecoCorrespondencia) {
		this.enderecoCorrespondencia = enderecoCorrespondencia;
	}

	public String getCodigoProjetoAssentamento() {
		return codigoProjetoAssentamento;
	}

	public void setCodigoProjetoAssentamento(String codigoProjetoAssentamento) {
		this.codigoProjetoAssentamento = codigoProjetoAssentamento;
	}

	public String getDataCriacaoAssentamento() {
		return dataCriacaoAssentamento;
	}

	public void setDataCriacaoAssentamento(String dataCriacaoAssentamento) {
		this.dataCriacaoAssentamento = dataCriacaoAssentamento;
	}
}

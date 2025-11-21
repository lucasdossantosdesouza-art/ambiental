package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import br.gov.ms.imasul.siriema.entity.Orgao;

public class PassivoInfracaoCarRequestDTO {

	private Integer id;

	/**
	 * Número do Auto de Infração.
	 */
	private String numero;
		
	/**
	 * Ano de emissão.
	 */
	private String anoEmissao;

	/**
	 * Órgão Emissor do Auto de Infração.
	 */
	@JoinColumn(name = "orgao_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgao;
				
	/**
	 * 
	 */
	public String getNumero() {
		return this.numero;
	}

	/**
	 * 
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}
		
	/**
	 * 
	 */
	public String getAnoEmissao() {
		return this.anoEmissao;
	}

	/**
	 * 
	 */
	public void setAnoEmissao(String anoEmissao) {
		this.anoEmissao = anoEmissao;
	}

	/**
	 * 
	 */
	public Orgao getOrgao() {
		return this.orgao;
	}

	/**
	 * 
	 */
	public void setOrgao(Orgao orgao) {
		this.orgao = orgao;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
		
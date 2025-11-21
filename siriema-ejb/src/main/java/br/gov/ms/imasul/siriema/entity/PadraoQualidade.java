package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Padrões de Qualidade, definidos como os valores
 * de referência que devem ser atingidos para alcançar determinado nível de
 * qualidade.
 */
@Entity
@Table(name = "f_PadraoQualidade")
@Unique(attributes = "nome", message = "Já existe um Padrão de Qualidade com o mesmo nome.")
public class PadraoQualidade extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Padrão de Qualidade.
	 */
	private String nome;
	
	/**
	 * Valor Limite de DBO em mg/l
	 */
	private Double dboLim;

	/**
	 * 
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * 
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * 
	 */
	public Double getDboLim() {
		return this.dboLim;
	}

	/**
	 * 
	 */
	public void setDboLim(Double dboLim) {
		this.dboLim = dboLim;
	}
}

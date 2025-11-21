package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Lob;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "f_condicionantegeral")
@AttributeOverride(name = "id", column = @Column(name = "pkCondicionanteGeral"))
public class CondicionanteGeral extends BaseEntity{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Número da condicionante a ser exibido na licença ambiental..
	 */

	private Integer numero;

	/**
	 * Título da condicionate..
	 */
	private String titulo;

	/**
	 * Conteúdo legal da condicionate..
	 */

	@Lob
	private String texto;

	public Integer getPkCondicionanteGeral() {
		return id;
	}

	public void setPkCondicionanteGeral(Integer pkCondicionanteGeral) {
		this.id = pkCondicionanteGeral;
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}
	
}

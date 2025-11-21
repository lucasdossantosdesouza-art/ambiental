package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Eventos que podem ser Realizados durante as Etapas de Tramitação do Processo Administrativo
 */
@Entity
@Table(name = "f_Evento")
@AttributeOverride(name = "id", column = @Column(name = "pkEvento"))
public class Evento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String nome;
		
	/**
	 * Nome do Class.
	 */
	private String classe;
		
	/**
	 * Eventos desse Parametro
	 */
	@JoinColumn(name = "fkParametro")
	@OneToOne(targetEntity = Parametro.class)
	private Parametro eventoParametro;
				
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
	public String getClasse() {
		return this.classe;
	}

	/**
	 * 
	 */
	public void setClasse(String classe) {
		this.classe = classe;
	}
		
	/**
	 * 
	 */
	public Parametro getEventoParametro() {
		return this.eventoParametro;
	}

	/**
	 * 
	 */
	public void setEventoParametro(Parametro eventoParametro) {
		this.eventoParametro = eventoParametro;
	}
					
}
		
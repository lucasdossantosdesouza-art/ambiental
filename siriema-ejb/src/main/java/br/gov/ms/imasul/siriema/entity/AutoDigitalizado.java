
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Autos de Infração digitalizados.
 */
@Entity
@Table(name = "f_AutoDigitalizado")
@NamedQueries({
	@NamedQuery(name = "AutoDigitalizado.findAllByAutoInfracao", query = "Select a1 From AutoDigitalizado a1 Where a1.autoInfracao = :autoInfracao")
})
public class AutoDigitalizado extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Número de série do Auto de Infração.
	 */
	private String numeroSerie;
		
	/**
	 * Arquivo correspondente ao Auto de Infração digitalizado.
	 */
	private String arquivo;
		
	/**
	 * Auto de Infração referente ao arquivo digitalizado.
	 */
	@JoinColumn(name = "autoInfracao_id")
	@ManyToOne(targetEntity = AutoInfracao.class)
	private AutoInfracao autoInfracao;
				
	/**
	 * 
	 */
	public String getNumeroSerie() {
		return this.numeroSerie;
	}

	/**
	 * 
	 */
	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}
		
	/**
	 * 
	 */
	public String getArquivo() {
		return this.arquivo;
	}

	/**
	 * 
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}
		
	/**
	 * 
	 */
	public AutoInfracao getAutoInfracao() {
		return this.autoInfracao;
	}

	/**
	 * 
	 */
	public void setAutoInfracao(AutoInfracao autoInfracao) {
		this.autoInfracao = autoInfracao;
	}
					
}
		
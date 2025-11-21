package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * @author Marcela
 * @version 1.0
 */

@Entity
@Table( name = "f_RamoAtividade" )
@NamedQueries({
	@NamedQuery(name = "RamoAtividade.findAllByRamoAtividadeId", query = "SELECT a FROM RamoAtividade a WHERE a.ramoAtividade.id = :id And a.id != a.ramoAtividade.id"),
	@NamedQuery(name = "RamoAtividade.findRootNodes", query = "SELECT a FROM RamoAtividade a WHERE a.ramoAtividade is NULL"),
	@NamedQuery(name = "RamoAtividade.findAllLeaves", query = "SELECT ra FROM RamoAtividade ra WHERE ra.id NOT IN (SELECT b.ramoAtividade.id FROM RamoAtividade b) ORDER BY ra.nome")
})
@AttributeOverride(name = "id", column = @Column(name = "pkRamoAtividade"))
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class RamoAtividade extends BaseEntity {

	private static final long serialVersionUID = 1L;

	/**
	 * Nome da ramo de atividade a qual pertence um imóvel.
	 */
	private String nome;

	private String codigo;

	@ManyToOne( targetEntity = RamoAtividade.class )
	@JoinColumn( name = "fkRamoAtividade" )
	private RamoAtividade ramoAtividade;

	
	/**
	 * @return the pkRamoAtividade
	 */
	public Integer getPkRamoAtividade() {
		return id;
	}


	/**
	 * @param pkRamoAtividade the pkRamoAtividade to set
	 */
	public void setPkRamoAtividade(Integer pkRamoAtividade) {
		this.id = pkRamoAtividade;
	}


	/**
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}


	/**
	 * @param nome the nome to set
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}


	/**
	 * @return the codigo
	 */
	public String getCodigo() {
		return codigo;
	}


	/**
	 * @param codigo the codigo to set
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}


	/**
	 * @return the ramoAtividade
	 */
	public RamoAtividade getRamoAtividade() {
		return ramoAtividade;
	}


	/**
	 * @param ramoAtividade the ramoAtividade to set
	 */
	public void setRamoAtividade(RamoAtividade ramoAtividade) {
		this.ramoAtividade = ramoAtividade;
	}


	public String getNomeCompleto() {
		String nomeCompleto = "";
		if ( this.codigo != null ) {
			nomeCompleto = this.codigo + ". ";
		}
		nomeCompleto = nomeCompleto + this.nome;
		RamoAtividade ramoAtividade = this;
		while ( ramoAtividade.getRamoAtividade().getPkRamoAtividade() != ramoAtividade.getRamoAtividade().getRamoAtividade().getPkRamoAtividade() ) {
			ramoAtividade = ramoAtividade.getRamoAtividade();
			nomeCompleto = ramoAtividade.getCodigo() + "." + nomeCompleto;
		}
		return nomeCompleto;
	}

}

package br.gov.ms.imasul.siriema.entity;
	
import java.util.Collection;

import javax.persistence.AttributeOverride;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
*
*/

@Entity
@Table(name = "f_ReferenciaLegal")
@AttributeOverride(name = "id", column = @Column(name = "pkReferenciaLegal"))
@NamedQueries({
	@NamedQuery(name = "ReferenciaLegal.findIdAndName", query = "select rl From ReferenciaLegal rl Where rl.situacao = :p0"),
	@NamedQuery(name = "ReferenciaLegal.findAllByNome", query = "SELECT r FROM ReferenciaLegal r WHERE r.nome LIKE :nome"),
	@NamedQuery(name = "ReferenciaLegal.findAllByCodigo", query = "SELECT rl FROM ReferenciaLegal rl WHERE rl.codigo LIKE :codigo and rl.situacao=1")
})
public class ReferenciaLegal extends BaseEntity{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome da referência legal..
	 */
	private String nome;
	
	/**
	 * Texto da referência legal..
	 */
	@Lob 
	@Basic (fetch = FetchType.EAGER)
	private String texto;
	
	
	/**
	 * Define a Coleção de objetos de referencia.
	 */
	@Transient
	private Collection<TipoProcessoReferenciaLegal> tipoProcessoReferenciaLegaeis;
	
	private Boolean situacao;
	
	private String codigo; 
	
	public ReferenciaLegal(){
		
	}
	
	public ReferenciaLegal(Integer id, String nome, String codigo){
		this.id = id;
		this.nome = nome;
		this.codigo = codigo;
	}
			
   /**
   * Retorna o valor do pkTipoProcessoReferenciaLegal.
   * @return Integer
   */		
    public Integer getPkReferenciaLegal() {
		return id;
	}
	
   /**
   * Define o valor do atributo pkTipoProcessoReferenciaLegal.
   */
    public void setPkReferenciaLegal(Integer pkTipoProcessoReferenciaLegal) {
		this.id =  pkTipoProcessoReferenciaLegal;
	}

	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getTexto() {
		return texto;
	}
	
	public void setTexto(String texto) {
		this.texto = texto;
	}
	
	public Collection<TipoProcessoReferenciaLegal> getTipoProcessoReferenciaLegaeis() {
		return tipoProcessoReferenciaLegaeis;
	}
	
	public void setTipoProcessoReferenciaLegaeis(
			Collection<TipoProcessoReferenciaLegal> tipoProcessoReferenciaLegaeis) {
		this.tipoProcessoReferenciaLegaeis = tipoProcessoReferenciaLegaeis;
	}

	public Boolean getSituacao() {
		return situacao;
	}

	public void setSituacao(Boolean situacao) {
		this.situacao = situacao;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	
	
	
}

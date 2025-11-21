
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.PrePersist;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.util.Slugify;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Papéis que uma Pessoa pode assumir.
 */
@Entity
@Table(name = "f_Papel")
@AttributeOverride(name = "id", column = @Column(name = "pkPapel"))
@NamedQueries({ 
	@NamedQuery(name="Papel.findByCodigo", query="Select p From Papel p Where p.codigo like :codigo")
})
public class Papel extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome do Papel.
	 */
	private String nome;
		
	/**
	 * Descrição do Papel.
	 */
	private String descricao;
		
	/**
	 * Identifica se a Pessoa para exercer esse Papel necessita ter realizado anteriormente o CAF ou CTE.
	 */
	private Boolean dependencia;
		
	/**
	 * Identificador único do Papel, gerado automaticamente na criação do Papel e nunca poderá ser alterado.
	 */
	private String codigo;
	
	@Transient
	private int ordem;
		
	/**
	 * Constante que identifica o código do Papel referente ao Requerente.
	 */
	public static final String REQUERENTE = "REQUERENTE";

	/**
	 * Constante que identifica o código do Papel referente ao Requerente da Transferência.
	 */
	public static final String REQUERENTE_TRANSFERENCIA = "REQUERENTE TRANSFERÊNCIA";
		
	/**
	 * Constante que identifica o código do Papel referente ao Responsável Técnico.
	 */
	public static final String RESPONSAVEL_TECNICO = "RESPONSÁVEL TÉCNICO";

	/**
	 * Constante que identifica o código do Papel referente ao Requerente.
	 */
	public static final String PROCURADOR = "PROCURADOR";

	/**
	 * Constante que identifica o código do Papel referente ao Requerente que tambem é responsável técnico.
	 */
	public static final String REQUERENTERESPONSAVEL_TECNICO = "REQUERENTE/RESPONSÁVEL TÉCNICO";
	
	/**
	 * Constante que identifica o código do Papel referente ao Procurador que tambem é responsável técnico.
	 */
	public static final String PROCURADORRESPONSAVEL_TECNICO = "PROCURADOR/RESPONSÁVEL TÉCNICO";
	
	public Papel(String nome) {
		this.nome = nome;
	}
	
	public Papel() {
	}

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
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
	/**
	 * 
	 */
	public Boolean getDependencia() {
		return this.dependencia;
	}

	/**
	 * 
	 */
	public void setDependencia(Boolean dependencia) {
		this.dependencia = dependencia;
	}
		
	/**
	 * 
	 */
	public String getCodigo() {
		return this.codigo;
	}

	/**
	 * 
	 */
	@PrePersist
	private void setCodigo() {
		this.codigo = Slugify.toSlug(this.nome, "_");
	}
		
}
		
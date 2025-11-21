package br.gov.ms.imasul.siriema.entity;



import javax.persistence.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as atividades isentas.
 */
@Entity
@AttributeOverride(name = "id", column = @Column(name = "pkatividadeIsentas"))
@Table(name = "f_AtividadeIsentas")
@NamedQueries({
	@NamedQuery(name = "AtividadeIsenta.findAllByAtividadeIsentaId", query = "SELECT a from AtividadeIsentas a Where a.atividadesIsentas.id = :id And a.id != a.atividadesIsentas.id and a.ativo = :ativo"),
	@NamedQuery(name = "AtividadeIsenta.findRootNodes", query = "SELECT a from AtividadeIsentas a Where a.id = a.atividadesIsentas.id")
})
public class AtividadeIsentas extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome da atividade isenta
	 */
	private String nome;
		
	/**
	 * Nome do tipo de processo.
	 */
	private String codigo;
	
	/**
	 * Identifica se a Atividade está ativa ou inativa.
	 */
	private Boolean ativo;
	
	/**
	 *  Objeto da entidade AtividadeIsentas
	 */
	@JoinColumn(name = "fkatividadeIsentas")
	@ManyToOne(targetEntity = AtividadeIsentas.class)
	private AtividadeIsentas atividadesIsentas;
				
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
	public String getCodigo() {
		return this.codigo;
	}

	/**
	 * 
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
		
	/**
	 * 
	 */
	public AtividadeIsentas getAtividadesIsentas() {
		return this.atividadesIsentas;
	}

	/**
	 * 
	 */
	public void setAtividadesIsentas(AtividadeIsentas atividadesIsentas) {
		this.atividadesIsentas = atividadesIsentas;
	}
	
	public String getNomeCompleto() {
		String nomeCompleto = "";
		if ( this.codigo != null ) {
			nomeCompleto = this.codigo + ". ";
		}
		nomeCompleto = nomeCompleto + this.nome;
		
		return nomeCompleto;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}
					
}
		
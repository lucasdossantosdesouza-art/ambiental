package br.gov.ms.imasul.siriema.entity;

import java.util.*;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a Declaracao de Atividade Isenta de uma pessoa
 */
@Entity
@Table(name = "f_DeclaracaoAtividadeIsentas")
@AttributeOverride(name = "id", column = @Column(name = "pkDeclaracaoAtividadeIsentas"))
@NamedQueries({
	@NamedQuery(name = "DeclaracaoAtividadeIsenta.findAllByPessoa", query = "SELECT dec FROM DeclaracaoAtividadeIsentas dec"
			+ " WHERE dec.pessoa = :pessoa ORDER BY dec.numeroAnual DESC"),
	@NamedQuery(name = "DeclaracaoAtividadeIsentas.findByCodigoSeguranca", query = "SELECT dec FROM DeclaracaoAtividadeIsentas dec"
			+ " WHERE dec.codigoSeguranca = :codigoSeguranca")
})
public class DeclaracaoAtividadeIsentas extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Numero da declaracao de atividades isentas
	 */
	private String numero;
		
	/**
	 * Data da declaração
	 */
	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataDeclaracao;
		
	/**
	 * 
	 */
	private String codigoSeguranca;
		
	/**
	 *  identifica a qual a atividade isenta da declaracao
	 */
	@JoinColumn(name = "fkAtividadeIsentas")
	@ManyToOne(targetEntity = AtividadeIsentas.class)
	private AtividadeIsentas atividadeIsentas;
				
	/**
	 *  identifica a qual pessoa pertence a declaracao
	 */
	@JoinColumn(name = "fkPessoa")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoa;
				
	/**
	 * Associação que identifica o status da declaracao de atividade isenta
	 */
	@Column(name = "status")
	@Enumerated(EnumType.ORDINAL)
	private StatusDeclaracaoAtividadeIsenta statusDeclaracao;
	
	@Column(name = "numeroAnual", insertable = false , updatable = false)
	private String numeroAnual;
	
	public Integer getPkDeclaracaoAtividadeIsentas() {
		return id;
	}

	public void setPkDeclaracaoAtividadeIsentas( Integer pkDeclaracaoAtividadeIsentas ) {
		this.id = pkDeclaracaoAtividadeIsentas;
	}
				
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
	public Date getDataDeclaracao() {
		return this.dataDeclaracao;
	}

	/**
	 * 
	 */
	public void setDataDeclaracao(Date dataDeclaracao) {
		this.dataDeclaracao = dataDeclaracao;
	}
		
	/**
	 * 
	 */
	public String getCodigoSeguranca() {
		return this.codigoSeguranca;
	}

	/**
	 * 
	 */
	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}
		
	/**
	 * 
	 */
	public AtividadeIsentas getAtividadeIsentas() {
		return this.atividadeIsentas;
	}

	/**
	 * 
	 */
	public void setAtividadeIsentas(AtividadeIsentas atividadeIsentas) {
		this.atividadeIsentas = atividadeIsentas;
	}
					
	/**
	 * 
	 */
	public Pessoa getPessoa() {
		return this.pessoa;
	}

	/**
	 * 
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public StatusDeclaracaoAtividadeIsenta getStatusDeclaracao() {
		return statusDeclaracao;
	}

	public void setStatusDeclaracao(StatusDeclaracaoAtividadeIsenta statusDeclaracao) {
		this.statusDeclaracao = statusDeclaracao;
	}

	public String getNumeroAnual() {
		return numeroAnual;
	}				
}
		
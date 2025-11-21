
package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Pendências encontradas na validação da Declaração de Uso de Recursos Hídricos.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "Pendencia.findAllByDeclaracaoUsoId", query = "SELECT a from Pendencia a Where a.declaracaoUso.id = :id"),
	@NamedQuery(name = "Pendencia.findAllAbertaByDeclaracaoUsoId", query = "SELECT a from Pendencia a Where a.declaracaoUso.id = :id and a.situacao = :situacao")
})
@Table(name = "f_Pendencia")
public class Pendencia extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Data de Criação da Pendência armazenada automaticamente pelo sistema.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	/**
	 * Descrição da Pendência.
	 */
	private String descricao;

	/**
	 * Título da Pendência.
	 */
	private String titulo;

	/**
	 * Declaração de Uso na qual a Pendência está se referindo.&#xD;&#xA;
	 */
	@JoinColumn(name = "declaracaoUso_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso declaracaoUso;
		
	/**
	 * Situação da Pendência.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoPendencia situacao;
		
	/**
	 * Técnico responsável pela última ação realizada na Pendência.
	 */
	@JoinColumn(name = "tecnicoAtualizacao_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnicoAtualizacao;
		
	/**
	 * 
	 */
	public Date getDataCriacao() {
		return this.dataCriacao;
	}

	/**
	 * 
	 */
	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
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
	public String getTitulo() {
		return this.titulo;
	}

	/**
	 * 
	 */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	/**
	 * 
	 */
	public DeclaracaoUso getDeclaracaoUso() {
		return this.declaracaoUso;
	}

	/**
	 * 
	 */
	public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}
		
	/**
	 */
	public SituacaoPendencia getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoPendencia situacao) {
		this.situacao = situacao;
	}

	/**
	 * @return the tecnicoAtualizacao
	 */
	public PessoaFisica getTecnicoAtualizacao() {
		return tecnicoAtualizacao;
	}

	/**
	 * @param tecnicoAtualizacao the tecnicoAtualizacao to set
	 */
	public void setTecnicoAtualizacao(PessoaFisica tecnicoAtualizacao) {
		this.tecnicoAtualizacao = tecnicoAtualizacao;
	}	
}
	
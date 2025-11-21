
package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade representando as Modalidades pré-definidas para as autorizações de  pesca amadora/desportiva. Exemplo: Desembarcada, Embarcada, Pesca e Solte e Subaquatica.
 */
@Entity
@Table(name = "f_Modalidade")
@Unique(attributes = "nome", message = "Não é possivel incluir uma modalidade com mesmo nome!")
public class Modalidade extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome da Modalidade de Pesca.
	 */
	private String nome;
	
	/**
	 * 
	 */
	@OneToMany(mappedBy = "modalidade", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<ModalidadePeriodo> modalidadePeriodos = new ArrayList<ModalidadePeriodo>();

	private Boolean ativo = false;

	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAtivoInativo;

	@JoinColumn(name = "responsavelAtivoInativo_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa responsavelAtivoInativo;

	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAtualizacao;

	@JoinColumn(name = "responsavelAtualizacao_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa responsavelAtualizacao;
	
	/**
	 * 
	 */
	public List<ModalidadePeriodo> getModalidadePeriodos() {
		return modalidadePeriodos;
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

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public Date getDataAtivoInativo() {
		return dataAtivoInativo;
	}

	public void setDataAtivoInativo(Date dataAtivoInativo) {
		this.dataAtivoInativo = dataAtivoInativo;
	}

	public Pessoa getResponsavelAtivoInativo() {
		return responsavelAtivoInativo;
	}

	public void setResponsavelAtivoInativo(Pessoa responsavelAtivoInativo) {
		this.responsavelAtivoInativo = responsavelAtivoInativo;
	}

	public Date getDataAtualizacao() {
		return dataAtualizacao;
	}

	public void setDataAtualizacao(Date dataAtualizacao) {
		this.dataAtualizacao = dataAtualizacao;
	}

	public Pessoa getResponsavelAtualizacao() {
		return responsavelAtualizacao;
	}

	public void setResponsavelAtualizacao(Pessoa responsavelAtualizacao) {
		this.responsavelAtualizacao = responsavelAtualizacao;
	}
}
		
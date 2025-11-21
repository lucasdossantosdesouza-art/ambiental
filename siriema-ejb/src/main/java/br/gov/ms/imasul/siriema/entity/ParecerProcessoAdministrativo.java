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

import br.gov.ms.imasul.siriema.domain.TipoParecer;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Pareceres de Um Processo Administrativo.
 */
@Entity
@Table(name = "f_ParecerProcessoAdministrativo")
@NamedQueries({
	@NamedQuery(name = "ParecerProcessoAdministrativo.findAllByPessoa", query = "Select a1 From ParecerProcessoAdministrativo a1 Where a1.pessoa = :pessoa"),
	@NamedQuery(name = "ParecerProcessoAdministrativo.findAllByProcessoAdministrativo", query = "Select a2 From ParecerProcessoAdministrativo a2 Where a2.processoAdministrativo = :processoAdministrativo")
})
public class ParecerProcessoAdministrativo extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Data do parecer.
	 */
	@SQLDate(message = "Informe a data do parecer - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date data;
		
	/**
	 * Arquivo do parecer.
	 */
	private String arquivo;
		
	/**
	 * Texto do parecer.
	 */
	private String observacao;
		
	/**
	 * Identifica se o Parecer esta ativo ou não
	 */
	private Boolean ativo;
	
	/**
	 * Parecer é público ou não?
	 */
	private Boolean publico;
		
	/**
	 * Pessoa responsável pelo parecer do processo
	 */
	@JoinColumn(name = "pessoa_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoa;
				
	/**
	 * Processo do parecer
	 */
	@JoinColumn(name = "processoAdministrativo_id")
	@ManyToOne(targetEntity = ProcessoAdministrativo.class)
	private ProcessoAdministrativo processoAdministrativo;
				
	/**
	 * Tipo do parecer do Processo Administrativo
	 */
	@Column(name = "tipo_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoParecer tipo;
				
	/**
	 * 
	 */
	public Date getData() {
		return this.data;
	}

	/**
	 * 
	 */
	public void setData(Date data) {
		this.data = data;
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
	public String getObservacao() {
		return this.observacao;
	}

	/**
	 * 
	 */
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}
		
	/**
	 * 
	 */
	public Boolean getAtivo() {
		return this.ativo;
	}

	/**
	 * 
	 */
	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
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
					
	/**
	 * 
	 */
	public ProcessoAdministrativo getProcessoAdministrativo() {
		return this.processoAdministrativo;
	}

	/**
	 * 
	 */
	public void setProcessoAdministrativo(ProcessoAdministrativo processoAdministrativo) {
		this.processoAdministrativo = processoAdministrativo;
	}
					
	/**
	 * 
	 */
	public TipoParecer getTipo() {
		return this.tipo;
	}

	/**
	 * 
	 */
	public void setTipo(TipoParecer tipo) {
		this.tipo = tipo;
	}

	public Boolean getPublico() {
		return publico;
	}

	public void setPublico(Boolean publico) {
		this.publico = publico;
	}
					
}
		
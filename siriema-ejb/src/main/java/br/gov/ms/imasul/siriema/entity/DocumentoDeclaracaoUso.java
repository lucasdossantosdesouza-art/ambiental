package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import java.util.Date;

/**
 * 
 */
@Entity
@Table(name = "f_DocumentoDeclaracaoUso")
public class DocumentoDeclaracaoUso extends BaseEntity {

	public DocumentoDeclaracaoUso() {
		super();
	}

	public DocumentoDeclaracaoUso(String arquivo, String descricao) {
		super();
		this.arquivo = arquivo;
		this.descricao = descricao;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private String arquivo;
		
	/**
	 * 
	 */
	private String descricao;
		
	/**
	 * 
	 */
	@JoinColumn(name = "declaracaoUso_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso declaracaoUso;

	/**
	 *
	 */
	@JoinColumn(name = "pessoaresponsavel_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoaResponsavel;

	/**
	 *
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataDeAnexo;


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
	public DeclaracaoUso getDeclaracaoUso() {
		return this.declaracaoUso;
	}

	/**
	 * 
	 */
	public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}

	public Pessoa getPessoaResponsavel() {
		return pessoaResponsavel;
	}
	/**
	 *
	 */

	public void setPessoaResponsavel(Pessoa pessoaResponsavel) {
		this.pessoaResponsavel = pessoaResponsavel;
	}

	public Date getDataDeAnexo() {
		return dataDeAnexo;
	}

	public void setDataDeAnexo(Date dataDeAnexo) {
		this.dataDeAnexo = dataDeAnexo;
	}
}
		
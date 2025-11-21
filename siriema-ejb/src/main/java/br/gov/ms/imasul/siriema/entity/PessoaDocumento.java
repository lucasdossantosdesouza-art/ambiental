package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a associação de pessoa com documentos(tipos de documentos) 
 */
@Entity
@Table(name = "f_PessoaDocumento")
@NamedQueries({
	@NamedQuery(name = "PessoaDocumento.findAllByPessoaAlteracaoCadastral", query = "Select a1 From PessoaDocumento a1 Where a1.pessoaAlteracaoCadastral = :pessoaAlteracaoCadastral"),
	@NamedQuery(name = "PessoaDocumento.findAllByPessoa", query = "Select a2 From PessoaDocumento a2 Where a2.pessoa = :pessoa"),
	@NamedQuery(name = "PessoaDocumento.findAtuaisByPessoa", query = "Select a2 From PessoaDocumento a2 Where a2.atual = TRUE And a2.pessoa = :pessoa"),
	@NamedQuery(name = "PessoaDocumento.findDocumentoAtualByPessoa", query = "Select a2 From PessoaDocumento a2 Where a2.pessoa = :pessoa "
			+ "And a2.atual = :atual And a2.documento = :documento")
})
public class PessoaDocumento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Arquivo correspondente a troca de nome ou razão social
	 */
	private String arquivo;
		
	/**
	 * Entidade que representa os Documentos associados a um Tipo de Empreendimento em um Tipo de Processo.
	 */
	@JoinColumn(name = "documento_id")
	@ManyToOne(targetEntity = Documento.class)
	private Documento documento;
				
	/**
	 * Entidade que representa a Pessoa, seja ela Física ou Jurídica, que possue relação com ÓRGÃO AMBIENTAL.
	 */
	@JoinColumn(name = "pessoa_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoa;
				
	/**
	 * Documentos pertecentes ao histórico de alteração cadastral de pessoa.
	 */
	@JoinColumn(name = "pessoaAlteracaoCadastral_id")
	@ManyToOne(targetEntity = PessoaAlteracaoCadastral.class)
	private PessoaAlteracaoCadastral pessoaAlteracaoCadastral;
	
	
	/**
	 * Data em que foi realizada a alteração do documento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataDocumento;
		
	/**
	 * Representa se o documento é o documento válido ou não
	 */
	private Boolean atual;
	
	/**
	 * 
	 */
	public PessoaDocumento() {
	}
	
	/**
	 * 
	 */
	public PessoaDocumento(Pessoa pessoa, Documento documento) {
		this(pessoa,documento,null);
	}

	public PessoaDocumento(Pessoa pessoa, Documento documento, Boolean atual) {
		this.pessoa = pessoa;
		this.documento = documento;
		this.atual = atual;
	}
	
	public PessoaDocumento(Documento d) {
		this.documento = d;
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
	public Documento getDocumento() {
		return this.documento;
	}

	/**
	 * 
	 */
	public void setDocumento(Documento documento) {
		this.documento = documento;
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
	public PessoaAlteracaoCadastral getPessoaAlteracaoCadastral() {
		return this.pessoaAlteracaoCadastral;
	}

	/**
	 * 
	 */
	public void setPessoaAlteracaoCadastral(PessoaAlteracaoCadastral pessoaAlteracaoCadastral) {
		this.pessoaAlteracaoCadastral = pessoaAlteracaoCadastral;
	}
					
	public Date getDataDocumento() {
		return dataDocumento;
	}

	public void setDataDocumento(Date dataDocumento) {
		this.dataDocumento = dataDocumento;
	}

	public Boolean getAtual() {
		return atual;
	}

	public void setAtual(Boolean atual) {
		this.atual = atual;
	}

	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private Pessoa owner;
		private List<Documento> members;
		
		public CollectionBuilder owner(Pessoa owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Documento> members) {
			this.members = members;
			return this;
		}
		
		public List<PessoaDocumento> build() {
			List<PessoaDocumento> list = new ArrayList<PessoaDocumento>();
			for (Documento member : this.members) {
				list.add(new PessoaDocumento(owner, member));
			}
			return list;
		}

	}
	
}
		
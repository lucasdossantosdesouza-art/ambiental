package br.com.nexen.florestal.model;

import br.com.nexen.xfweb.util.QueryUtil;
import org.apache.log4j.Logger;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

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
			+ "And a2.atual = :atual And a2.documento = :documento"),
	@NamedQuery(name = "PessoaDocumento.findPessoaDocumentoByDescricaoDocumentoEPessoaEAtual", query = "Select a2 From PessoaDocumento a2 JOIN a2.documento doc Where a2.pessoa = :pessoa "
			+ "And a2.atual = :atual And a2.documento = :documento")
})
public class PessoaDocumento implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected static final Logger log = Logger.getRootLogger();

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected Integer id;

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public boolean isPersistent() {
		return (id != null);
	}
	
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

	public static PessoaDocumento findDocumentoAtualByPessoa(Pessoa pessoa, Documento documento) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("pessoa", pessoa);
		criteria.put("documento", documento);
		criteria.put("atual", true);

		return QueryUtil.getSingleResultFromNamedQuery(
				"findDocumentoAtualByPessoa", criteria);
	}


}
		
package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.CodigoDocumentoTCRAE;
import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "f_Documento")
@NamedQueries({
	@NamedQuery(name = "Documento.findAllRequeridoPF", query = "Select a1 From Documento a1 Where a1.requeridoPF = 1"),
	@NamedQuery(name = "Documento.findAllRequeridoPJ", query = "Select a1 From Documento a1 Where a1.requeridoPJ = 1"),
	@NamedQuery(name = "Documento.findOneByNome", query = "Select a1 From Documento a1 Where a1.nome = :nome"),
	@NamedQuery(name = "Documento.findOneByCodigo", query = "Select a1 From Documento a1 Where a1.codigoDocumento = :codigoDocumento and a1.codigoDocumento is not null"),
	@NamedQuery(name = "Documento.findAllByRequeridoPFAndDocumentoReferente", query = "Select d From Documento d, ReferenciaDocumento rd "
																					+ "Where d = rd.documento And d.requeridoPF = true "
																					+ "And rd.documentoReferente = :documentoReferente"),
	@NamedQuery(name = "Documento.findAllByRequeridoPJAndDocumentoReferente", query = "Select d From Documento d, ReferenciaDocumento rd "
																					+ "Where d = rd.documento And d.requeridoPJ = true "
																					+ "And rd.documentoReferente = :documentoReferente"),
	@NamedQuery(name = "Documento.findAllByDocumentoReferenteOrderedByDocumentoNome", query = "Select d From Documento d, ReferenciaDocumento rd "
																					+ "Where d = rd.documento And rd.documentoReferente = :documentoReferente "
																					+ "Order by d.nome")
})
@AttributeOverride(name = "id", column = @Column(name = "pkDocumento"))
@Unique(attributes = "nome", message = "Já existe um Documento com o nome informado.")
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class Documento extends BaseEntity implements Comparable<Documento> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do documento
	 */
	private String nome;

	/**
	 * Descrição do documento
	 */
	@Lob
	@Basic(fetch = FetchType.EAGER)
	private String descricao;

	@JsonIgnore
	@Transient
	private String messageAllowTypes;

	@JsonIgnore
	@Transient
	private String erAllowTypes;

	/**
	 * Arquivo modelo para o Documento.
	 */
	@JsonIgnore
	private String arquivoModelo;

	@JsonIgnore
	private String codigoDocumento;

	@JsonIgnore
	private Boolean requeridoPF = false;
	@JsonIgnore
	private Boolean requeridoPJ = false;
	/**
	 * Natureza Juridica do Documento
	 */
	@JoinColumn(name = "naturezaJuridica_id")
	@ManyToOne(targetEntity = NaturezaJuridica.class)
	private NaturezaJuridica naturezaJuridica;

	/**
	 * Entidade que representa os formatos possiveis de cada documento
	 */
	@JsonIgnore
	@OneToMany(mappedBy = "documento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	@JsonBackReference(value = "documento_DocumentoTipoArquivos")
	private List<DocumentoTipoArquivo> documentoTipoArquivos = new ArrayList<DocumentoTipoArquivo>();

	/**
	 * Entidade que representa os objetos de DocumentoReferente que estão envolvidos em um Documento
	 */
	@JsonIgnore
	@OneToMany(mappedBy = "documento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE }, orphanRemoval = true)
	@JsonBackReference(value = "documento_ReferenciaDocumento")
	private List<ReferenciaDocumento> referenciaDocumentos = new ArrayList<ReferenciaDocumento>();

	public Integer getPkDocumento() {
		return id;
	}
	/**
	 * @param pkDocumento the pkDocumento to set
	 */
	public void setPkDocumento(Integer pkDocumento) {
		this.id = pkDocumento;
	}
	/**
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}
	/**
	 * @param nome the nome to set
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}
	/**
	 * @return the descricao
	 */
	public String getDescricao() {
		return descricao;
	}
	/**
	 * @param descricao the descricao to set
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	/**
	 * @return the requeridoPF
	 */
	public Boolean getRequeridoPF() {
		return requeridoPF;
	}
	/**
	 * @param requeridoPF the requeridoPF to set
	 */
	public void setRequeridoPF(Boolean requeridoPF) {
		this.requeridoPF = requeridoPF;
	}
	/**
	 * @return the requeridoPJ
	 */
	public Boolean getRequeridoPJ() {
		return requeridoPJ;
	}
	/**
	 * @param requeridoPJ the requeridoPJ to set
	 */
	public void setRequeridoPJ(Boolean requeridoPJ) {
		this.requeridoPJ = requeridoPJ;
	}

	/**
	 * @return the arquivoModelo
	 */
	public String getArquivoModelo() {
		return arquivoModelo;
	}

	/**
	 * @param arquivoModelo the arquivoModelo to set
	 */
	public void setArquivoModelo(String arquivoModelo) {
		this.arquivoModelo = arquivoModelo;
	}

	/**
	 *
	 */
	public List<DocumentoTipoArquivo> getDocumentoTipoArquivos() {
		return documentoTipoArquivos;
	}

	/**
	 *
	 */
	public NaturezaJuridica getNaturezaJuridica() {
		return this.naturezaJuridica;
	}

	/**
	 *
	 */
	public void setNaturezaJuridica(NaturezaJuridica naturezaJuridica) {
		this.naturezaJuridica = naturezaJuridica;
	}

	/**
	 * 
	 */
	public List<ReferenciaDocumento> getReferenciaDocumentos() {
		return referenciaDocumentos;
	}
	
	public String getMessageAllowTypes() {
		return messageAllowTypes;
	}
	
	public void setMessageAllowTypes(String messageAllowTypes) {
		this.messageAllowTypes = messageAllowTypes;
	}
	
	public String getErAllowTypes() {
		return erAllowTypes;
	}
	
	public void setErAllowTypes(String erAllowTypes) {
		this.erAllowTypes = erAllowTypes;
	}
	@Override
	public int compareTo(Documento o) {
		if(this.getPkDocumento() != null && o.getPkDocumento() != null){
			return this.getPkDocumento().toString().compareTo(o.getPkDocumento().toString());
		}else{
			return this.toString().compareTo(o.toString());
		}
	}

	public String getCodigoDocumento() {
		return codigoDocumento;
	}

	public void setCodigoDocumento(String codigoDocumento) {
		this.codigoDocumento = codigoDocumento;
	}

	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	public boolean ehDocumentoTCRAE(Documento documento) {
		if (documento != null && documento.getCodigoDocumento() != null) {
			List<String> codigos = new ArrayList<>();
			for (CodigoDocumentoTCRAE codigoDocumentoTCRAE : CodigoDocumentoTCRAE.values()) {
				codigos.add(codigoDocumentoTCRAE.getCodigo());
			}
			return codigos.contains(documento.getCodigoDocumento());
		}
		return false;
	}

}

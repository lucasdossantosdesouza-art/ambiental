
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.TipoCartorio;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Entidade que representa os dados cartoriais do Imóvel.
 */
@Entity
@Table(name = "f_CartorioImovel")
@NamedQueries({
	@NamedQuery(name = "CartorioImovel.findAllByImovel", query = "Select a1 From CartorioImovel a1 Where a1.imovelCartorio = :imovel")
})
@AttributeOverride(name = "id", column = @Column(name = "pkCartorioImovel"))
public class CartorioImovel extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome do Cartório da Escritura do Imóvel.
	 */
	private String cartorio;
		
	/**
	 * Número da Matrícula/Registro da Escritura do Imóvel.
	 */
	private String numero;
		
	/**
	 * Livro da Escritura do Imóvel.
	 */
	private String livro;
		
	/**
	 * Folha do Livro da Escritura do Imóvel.
	 */
	private String folha;
		
	/**
	 * Área Total Documentada em hectare (ha) na Escritura do Imóvel.
	 */
	private Double areaTotalDocumentada;
	
	/**
	 * Número de inscrição do Imóvel no Cadastro de Imóvel Rural do INCRA.
	 */
	private String ccir;
		
	/**
	 * Imóvel a qual os dados cartoriais se referem.
	 */
	@JoinColumn(name = "fkImovel")
	@ManyToOne(targetEntity = Imovel.class)
	private Imovel imovelCartorio;
				
	/**
	 * Identifica o Município da Comarca do Cartório.
	 */
	@JoinColumn(name = "fkMunicipio")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipioComarca;
				
	/**
	 * Identifica o Tipo de Cartório que o Imóvel foi registrado.
	 */
	@Column(name = "tipoCartorio")
	@Enumerated(EnumType.ORDINAL)
	private TipoCartorio tipoCartorio;

	@Transient
	private Boolean delete;
	
	/**
	 * 
	 */
	public String getCartorio() {
		return this.cartorio;
	}

	/**
	 * 
	 */
	public void setCartorio(String cartorio) {
		this.cartorio = cartorio;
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
	public String getLivro() {
		return this.livro;
	}

	/**
	 * 
	 */
	public void setLivro(String livro) {
		this.livro = livro;
	}
		
	/**
	 * 
	 */
	public String getFolha() {
		return this.folha;
	}

	/**
	 * 
	 */
	public void setFolha(String folha) {
		this.folha = folha;
	}
		
	/**
	 * 
	 */
	public Double getAreaTotalDocumentada() {
		return this.areaTotalDocumentada;
	}

	/**
	 * 
	 */
	public void setAreaTotalDocumentada(Double areaTotalDocumentada) {
		this.areaTotalDocumentada = areaTotalDocumentada;
	}
		
	/**
	 * 
	 */
	@JsonIgnore
	public Imovel getImovelCartorio() {
		return this.imovelCartorio;
	}

	/**
	 * 
	 */
	public void setImovelCartorio(Imovel imovelCartorio) {
		this.imovelCartorio = imovelCartorio;
	}
					
	/**
	 * 
	 */
	public Municipio getMunicipioComarca() {
		return this.municipioComarca;
	}

	/**
	 * 
	 */
	public void setMunicipioComarca(Municipio municipioComarca) {
		this.municipioComarca = municipioComarca;
	}
					
	/**
	 * 
	 */
	public TipoCartorio getTipoCartorio() {
		return this.tipoCartorio;
	}

	/**
	 * 
	 */
	public void setTipoCartorio(TipoCartorio tipoCartorio) {
		this.tipoCartorio = tipoCartorio;
	}

	public String getCcir() {
		return ccir;
	}

	public void setCcir(String ccir) {
		this.ccir = ccir;
	}

	public Boolean getDelete() {
		return delete;
	}

	public void setDelete(Boolean delete) {
		this.delete = delete;
	}
}
		
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Lob;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table( name = "f_blocodetalhamento" )
@AttributeOverride(name = "id", column = @Column(name = "pkBlocoDetalhamento"))
public class BlocoDetalhamento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do bloco de detalhamento.
	 */
	@Column( length = 80 )
	private String nome;

	/**
	 * Descrição do bloco de detalhamento.
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String descricao;

	/**
	 * Model do Bloco de Detalhamento.
	 */
	@Column( length = 80 )
	private String model;

	/**
	 * Model do Bloco de Detalhamento.
	 */
	@Column( length = 80 )
	private String persistFacade;

	@Column( length = 80 )
	private String loadFacade;

	@Column( length = 80 )
	private String deleteFacade;

	/**
	 * Url da página do Bloco de Detalhamento..
	 */
	@Column( length = 80 )
	private String url;

	public Integer getPkBlocoDetalhamento() {
		return id;
	}

	public void setPkBlocoDetalhamento(Integer pkBlocoDetalhamento) {
		this.id = pkBlocoDetalhamento;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getPersistFacade() {
		return persistFacade;
	}

	public void setPersistFacade(String persistFacade) {
		this.persistFacade = persistFacade;
	}

	public String getLoadFacade() {
		return loadFacade;
	}

	public void setLoadFacade(String loadFacade) {
		this.loadFacade = loadFacade;
	}

	public String getDeleteFacade() {
		return deleteFacade;
	}

	public void setDeleteFacade(String deleteFacade) {
		this.deleteFacade = deleteFacade;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}
	
}

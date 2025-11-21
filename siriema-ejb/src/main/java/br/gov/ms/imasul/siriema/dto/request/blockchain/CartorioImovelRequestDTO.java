package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.TipoCartorio;
import br.gov.ms.imasul.siriema.entity.Municipio;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class CartorioImovelRequestDTO {


	private Integer id;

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
	 * Identifica o Município da Comarca do Cartório.
	 */
	@JoinColumn(name = "fkMunicipio")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipioComarca;
				
	/**
	 * Identifica o Tipo de Cartório que o Imóvel foi registrado.
	 */
	@Enumerated(EnumType.ORDINAL)
	private TipoCartorio tipoCartorio;


	public String getCartorio() {
		return cartorio;
	}

	public void setCartorio(String cartorio) {
		this.cartorio = cartorio;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getLivro() {
		return livro;
	}

	public void setLivro(String livro) {
		this.livro = livro;
	}

	public String getFolha() {
		return folha;
	}

	public void setFolha(String folha) {
		this.folha = folha;
	}

	public Double getAreaTotalDocumentada() {
		return areaTotalDocumentada;
	}

	public void setAreaTotalDocumentada(Double areaTotalDocumentada) {
		this.areaTotalDocumentada = areaTotalDocumentada;
	}

	public String getCcir() {
		return ccir;
	}

	public void setCcir(String ccir) {
		this.ccir = ccir;
	}

	public Municipio getMunicipioComarca() {
		return municipioComarca;
	}

	public void setMunicipioComarca(Municipio municipioComarca) {
		this.municipioComarca = municipioComarca;
	}

	public TipoCartorio getTipoCartorio() {
		return tipoCartorio;
	}

	public void setTipoCartorio(TipoCartorio tipoCartorio) {
		this.tipoCartorio = tipoCartorio;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
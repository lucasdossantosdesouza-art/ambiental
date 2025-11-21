package br.com.nexen.florestal.model;

import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table( name = "CARLegado" )
@NamedQueries( {
		@NamedQuery( name = "CarLegado.findByIdEmpreendimento",
				query = "Select car From CARLegado car Where car.idEmpreendimento = :idEmpreendimento" )
        } )
public class CARLegado implements Serializable {

	private static final long serialVersionUID = 1814615165055824120L;

	@Id
	private Integer id;

	private Integer idCar;

	@Column(name="numeroCar")
	private String numero;

	private String nomeImovel;

	@Column(name="areaTotalCar")
	private Double areaTotal;

	@Column( name = "idEmpreendimento" )
	private Integer idEmpreendimento;

	@Column( name = "situacaoCar" )
	private String situacaoCar;


	public String getSituacaoCar() {
		return situacaoCar;
	}

	public void setSituacaoCar(String situacaoCar) {
		this.situacaoCar = situacaoCar;
	}



	public CARLegado(){
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public Double getAreaTotal() {
		return areaTotal;
	}

	public void setAreaTotal(Double areaTotal) {
		this.areaTotal = areaTotal;
	}

	public Integer getIdEmpreendimento() {
		return idEmpreendimento;
	}

	public void setIdEmpreendimento(Integer idEmpreendimento) {
		this.idEmpreendimento = idEmpreendimento;
	}

	public Integer getIdCar() {
		return idCar;
	}

	public void setIdCar(Integer idCar) {
		this.idCar = idCar;
	}

	public String getNomeImovel() {
		return nomeImovel;
	}

	public void setNomeImovel(String nomeImovel) {
		this.nomeImovel = nomeImovel;
	}

	public static PageIterator<CARLegado> findByIdEmpreendimento(Filter filter) {
		return new PageIterator<CARLegado>(CARLegado.class, filter);
	}

}
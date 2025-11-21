package br.gov.ms.imasul.siriema.gis.rio.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "ambiental_aresta", schema = "hidrico")
public class Aresta implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "gid")
	private Integer id;
	
	@JoinColumn(name = "nodoorigem", updatable = false, insertable = false)
	private Nodo origem;
	
	@JoinColumn(name = "nododestino", updatable = false, insertable = false)
	private Nodo destino;
	
	@JoinColumn(name = "idrio", updatable = false, insertable = false)
	private TrechoRio rio;
	
	@Transient
	private boolean visited;
	
	public Aresta() {
		
	}

	public Aresta(Integer id, Nodo origem, Nodo destino, TrechoRio rio) {
		this.id = id;
		this.origem = new Nodo(origem.getId(), origem.getCoordenada(), origem.getFilhos(), Boolean.FALSE);
		this.destino = destino;
		this.rio = rio;
	}

	public Aresta(Integer id) {
		this.id = id;
	}
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Nodo getOrigem() {
		return origem;
	}

	public void setOrigem(Nodo origem) {
		this.origem = origem;
	}

	public Nodo getDestino() {
		return destino;
	}

	public void setDestino(Nodo destino) {
		this.destino = destino;
	}

	public TrechoRio getRio() {
		return rio;
	}

	public void setRio(TrechoRio rio) {
		this.rio = rio;
	}
	
	public boolean isVisited() {
		return visited;
	}
	
	public void setVisited(boolean visited) {
		this.visited = visited;
	}
}

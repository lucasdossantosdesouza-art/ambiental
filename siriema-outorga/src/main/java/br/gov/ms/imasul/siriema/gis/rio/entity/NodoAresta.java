package br.gov.ms.imasul.siriema.gis.rio.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "ambiental_nodo_aresta", schema = "hidrico")
public class NodoAresta implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "gid")	
	private Integer id;
	
	@JoinColumn(name = "idnodo", updatable = false, insertable = false)
	@ManyToOne(targetEntity = Nodo.class)
	private Nodo nodo;
	
	@JoinColumn(name = "idaresta", updatable = false, insertable = false)
	@ManyToOne(targetEntity = Aresta.class)
	private Aresta aresta;
	
	public NodoAresta() {
	}
	
	public NodoAresta(Integer id, Nodo nodo, Aresta aresta) {
		this.id = id;
		Boolean test = nodo.getConcluido() != Boolean.FALSE;
		this.nodo = new Nodo(nodo.getId(), nodo.getCoordenada(), nodo.getFilhos(), test);
		this.aresta = new Aresta(aresta.getId(), aresta.getOrigem(), aresta.getDestino(), aresta.getRio());
	}

	public NodoAresta(Integer id) {
		this.id = id;
	}
	
	public Nodo getNodo() {
		return nodo;
	}

	public void setNodo(Nodo nodo) {
		this.nodo = nodo;
	}

	public Aresta getAresta() {
		return aresta;
	}

	public void setAresta(Aresta aresta) {
		this.aresta = aresta;
	}
	
	public Integer getId() {
		return id;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
}

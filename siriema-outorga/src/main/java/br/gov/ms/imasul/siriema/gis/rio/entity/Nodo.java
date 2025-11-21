package br.gov.ms.imasul.siriema.gis.rio.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;


@Entity
@Table(name = "ambiental_nodo", schema = "hidrico")
public class Nodo implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "gid")
	private Integer id;
	
	
	private String coordenada;
	
	@OneToMany(mappedBy = "nodo", cascade = { CascadeType.PERSIST, CascadeType.REMOVE})
	private List<NodoAresta> filhos = new ArrayList<NodoAresta>();
	
	@Transient
	private Boolean concluido;
	
	public Nodo() {
		this.concluido = false;
	}

	public Nodo(Integer id, String coordenada, List<NodoAresta> filhos, Boolean concluido) {
		this();
		this.id = id;
		this.coordenada = coordenada;
		this.filhos = filhos;
		this.concluido = concluido;
	}



	public Nodo(Integer id, String coordenada){
		this();
		this.id = id;
		this.coordenada = coordenada;
	}
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCoordenada() {
		return coordenada;
	}

	public void setCoordenadas(String coordenada) {
		this.coordenada = coordenada;
	}
	
	public List<NodoAresta> getFilhos() {
		return filhos;
	}
	
	public void setConcluido(Boolean concluido) {
		this.concluido = concluido;
	}
	
	public Boolean getConcluido() {
		return concluido;
	}
	
	public List<Aresta> getArestasFilhas(){
		List<Aresta> arestas = new ArrayList<Aresta>();
		for(NodoAresta na: filhos){
			arestas.add(na.getAresta());
		}
		return arestas;
	}
}

package br.gov.ms.imasul.siriema.gis.rio.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.util.GeoUtil;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.io.ParseException;

@Entity
@Table(name="ambiental_rio", schema = "hidrico")
public class TrechoRio implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public TrechoRio() {
		super();
	}

	public TrechoRio(Object[] obj) {
		this.id = obj[0] !=null ? (Integer)obj[0] : null;
		this.nome  = obj[1] != null ? (String)obj[1] : "";
		this.the_geom = obj[2] != null ? (String)obj[2] : ""; 
		this.comprimento = obj[3] != null ? (Double)obj[3] : 0d;
	}
	
	public TrechoRio(Integer id, String nome, String theGeom, Double comprimento) {
		this.id = id.intValue();
		this.nome  = nome;
		this.the_geom = theGeom; 
		this.comprimento = comprimento;
	}

	public TrechoRio(Integer id, String nome, String theGeom, Double comprimento, String subbacia, Integer nextdownid) {
		this.id = id.intValue();
		this.nome  = nome;
		this.the_geom = theGeom;
		this.comprimento = comprimento;
		this.subbacia = subbacia;
		this.nextdownid = nextdownid;
	}

	@Id
	@Column(name = "gid")
	private Integer id;
	
	@Column(name = "name", updatable = false, insertable = false)
	private String nome;

	@Column(name = "subbacia", updatable = false, insertable = false)
	private String subbacia;

	@Column(name = "nextdownid", updatable = false, insertable = false)
	private Integer nextdownid;

	@Transient
	private TrechoRio proximo;

	@Transient
	private String subbaciaproximo;
	
	private String the_geom;
	
	private Double comprimento;
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public TrechoRio getProximo() {
		return proximo;
	}

	public void setProximo(TrechoRio proximo) {
		this.proximo = proximo;
	}

	public String getThe_geom() {
		return the_geom;
	}

	public void setThe_geom(String the_geom) {
		this.the_geom = the_geom;
	}

	public Double getComprimento() {
		return comprimento;
	}

	public void setComprimento(Double comprimento) {
		this.comprimento = comprimento;
	}
	
	public Geometry getTheGeom(){
		try {
			return new GeoUtil().getGeometry(this.getThe_geom());
		} catch (ParseException e) {
			return null;
		}
	}

	public String getSubbacia() {
		return subbacia;
	}

	public void setSubbacia(String subbacia) {
		this.subbacia = subbacia;
	}

	public Integer getNextdownid() {
		return nextdownid;
	}

	public void setNextdownid(Integer nextdownid) {
		this.nextdownid = nextdownid;
	}

	public String getSubbaciaproximo() {
		return subbaciaproximo;
	}

	public void setSubbaciaproximo(String subbaciaproximo) {
		this.subbaciaproximo = subbaciaproximo;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
	
		TrechoRio other = (TrechoRio) obj;
		
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}
}

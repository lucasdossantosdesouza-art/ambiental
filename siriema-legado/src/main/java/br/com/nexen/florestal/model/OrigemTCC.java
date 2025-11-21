package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

@Entity
@Table(name = "f_OrigemTCC")
public class OrigemTCC implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7446547490564321767L;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkOrigemTCC;

	private String nome;

	private Integer prazo;

	private Integer prazoAreaSuperior;

	private Integer prazoAreaEntre;

	private Integer prazoAreaInferior;

	private Integer dependenciaArea;

	public static int SIM = 1;

	public static int NAO = 0;

	public Integer getDependenciaArea() {
		return dependenciaArea;
	}

	public void setDependenciaArea(Integer dependenciaArea) {
		this.dependenciaArea = dependenciaArea;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getPrazo() {
		return prazo;
	}

	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
	}

	public Integer getPrazoAreaSuperior() {
		return prazoAreaSuperior;
	}

	public void setPrazoAreaSuperior(Integer prazoAreaSuperior) {
		this.prazoAreaSuperior = prazoAreaSuperior;
	}

	public Integer getPrazoAreaEntre() {
		return prazoAreaEntre;
	}

	public void setPrazoAreaEntre(Integer prazoAreaEntre) {
		this.prazoAreaEntre = prazoAreaEntre;
	}

	public Integer getPrazoAreaInferior() {
		return prazoAreaInferior;
	}

	public void setPrazoAreaInferior(Integer prazoAreaInferior) {
		this.prazoAreaInferior = prazoAreaInferior;
	}

	public Integer getPkOrigemTCC() {
		return pkOrigemTCC;
	}

	public void setPkOrigemTCC(Integer pkOrigemTCC) {
		this.pkOrigemTCC = pkOrigemTCC;
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return OrigemTCC
	 */
	public static OrigemTCC findByPrimaryKey(Integer pk) {
		return (OrigemTCC) QueryUtil.find(OrigemTCC.class, pk);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<OrigemTCC> findAll(Filter filter) {
		return new PageIterator<OrigemTCC>(OrigemTCC.class, filter);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<OrigemTCC> findAll() {
		String order[] = { "nome" };
		return QueryUtil.findAll(OrigemTCC.class, order).listIterator();
	}

	public Integer getPrazoTCC(String area) {

		if (this.dependenciaArea.equals(OrigemTCC.SIM)) {
			double areaReal = NumberUtil.convertToDouble(area).doubleValue();
			if (areaReal >= 5000) {
				return this.prazoAreaSuperior;
			} else if (areaReal >= 1000 && areaReal < 5000) {
				return this.prazoAreaEntre;
			} else {
				return this.prazoAreaInferior;
			}
		} else {
			return this.prazo;
		}
	}

}

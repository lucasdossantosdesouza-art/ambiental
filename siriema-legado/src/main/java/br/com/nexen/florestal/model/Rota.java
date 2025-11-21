package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;

/**
 * <p>
 * Title: Model de representação da entidade Rota.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Gabriela
 * @version 1.0
 * @see Trecho
 * @see CarimboEletronico
 */
@Entity
@Table(name = "f_Rota")
public class Rota implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2820697298741714484L;

	/**
	 * .
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkRota;

	/**
	 * .
	 */
	private Integer ordem;

	/**
	 * .
	 */
	private Integer rodado;

	/**
	 * .
	 */
	private Integer NAO;

	/**
	 * .
	 */
	private Integer SIM;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Trecho.class)
	@JoinColumn(name = "fkTrecho")
	private Trecho trecho;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = CarimboEletronico.class)
	@JoinColumn(name = "fkCarimboEletronico")
	private CarimboEletronico carimboEletronico;

	/**
	 * Retorna o valor do pkRota.
	 * 
	 * @return Integer
	 */
	public Integer getPkRota() {
		return this.pkRota;
	}

	/**
	 * Define o valor do atributo pkRota.
	 * 
	 * @param pkRota
	 *            Integer
	 */
	public void setPkRota(Integer pkRota) {
		this.pkRota = pkRota;
	}

	/**
	 * Retorna o valor do ordem.
	 * 
	 * @return Integer
	 */
	public Integer getOrdem() {
		return this.ordem;
	}

	/**
	 * Define o valor do atributo ordem.
	 * 
	 * @param ordem
	 *            Integer
	 */
	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}

	/**
	 * Retorna o valor do rodado.
	 * 
	 * @return Integer
	 */
	public Integer getRodado() {
		return this.rodado;
	}

	/**
	 * Define o valor do atributo rodado.
	 * 
	 * @param rodado
	 *            Integer
	 */
	public void setRodado(Integer rodado) {
		this.rodado = rodado;
	}

	/**
	 * Retorna o valor do NAO.
	 * 
	 * @return Integer
	 */
	public Integer getNAO() {
		return this.NAO;
	}

	/**
	 * Define o valor do atributo NAO.
	 * 
	 * @param NAO
	 *            Integer
	 */
	public void setNAO(Integer NAO) {
		this.NAO = NAO;
	}

	/**
	 * Retorna o valor do SIM.
	 * 
	 * @return Integer
	 */
	public Integer getSIM() {
		return this.SIM;
	}

	/**
	 * Define o valor do atributo SIM.
	 * 
	 * @param SIM
	 *            Integer
	 */
	public void setSIM(Integer SIM) {
		this.SIM = SIM;
	}


	/**
	 * Define o valor do atributo/objeto trecho.
	 * 
	 * @param trecho
	 *            Trecho
	 */
	public void setTrecho(Trecho trecho) {
		this.trecho = trecho;
	}

	/**
	 * Retorna o valor do objeto trecho.
	 * 
	 * @return Trecho
	 */
	public Trecho getTrecho() {
		return this.trecho;
	}

	/**
	 * Define o valor do atributo/objeto carimboEletronico.
	 * 
	 * @param carimboEletronico
	 *            CarimboEletronico
	 */
	public void setCarimboEletronico(CarimboEletronico carimboEletronico) {
		this.carimboEletronico = carimboEletronico;
	}

	/**
	 * Retorna o valor do objeto carimboEletronico.
	 * 
	 * @return CarimboEletronico
	 */
	public CarimboEletronico getCarimboEletronico() {
		return this.carimboEletronico;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkRota = [" + this.pkRota + "], ordem = [" + this.ordem
				+ "], rodado = [" + this.rodado + "], NAO = [" + this.NAO
				+ "], SIM = [" + this.SIM + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Rota> findAll() {
		String order[] = { "ordem" };
		return QueryUtil.findAll(Rota.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Rota
	 */
	public static Rota findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Rota.class, pk);
	}

}

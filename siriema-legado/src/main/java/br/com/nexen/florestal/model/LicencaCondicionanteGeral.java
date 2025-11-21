package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade LicencaCondicionanteGeral.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa a relacao entre uma licenca e suas
 * condicionante gerais .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Ronaldo Florence
 * @version 1.0
 * @see CondicionanteGeral
 * @see Licenca
 */

@Entity
@Table(name = "f_licencacondicionantegeral")
public class LicencaCondicionanteGeral {

	/**
	 * .
	 */

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkLicencaCondicionanteGeral;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = CondicionanteGeral.class)
	@JoinColumn(name = "fkcondicionanteGeral")
	private CondicionanteGeral condicionanteGeral;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Licenca.class)
	@JoinColumn(name = "fklicenca")
	private Licenca licenca;

	/**
	 * Retorna o valor do pkLicencaCondicionanteGeral.
	 * 
	 * @return Integer
	 */
	public Integer getPkLicencaCondicionanteGeral() {
		return this.pkLicencaCondicionanteGeral;
	}

	/**
	 * Define o valor do atributo pkLicencaCondicionanteGeral.
	 * 
	 * @param pkLicencaCondicionanteGeral
	 *            Integer
	 */
	public void setPkLicencaCondicionanteGeral(
			Integer pkLicencaCondicionanteGeral) {
		this.pkLicencaCondicionanteGeral = pkLicencaCondicionanteGeral;
	}

	/**
	 * Define o valor do atributo/objeto condicionanteGeral.
	 * 
	 * @param condicionanteGeral
	 *            CondicionanteGeral
	 */
	public void setCondicionanteGeral(CondicionanteGeral condicionanteGeral) {
		this.condicionanteGeral = condicionanteGeral;
	}

	/**
	 * Retorna o valor do objeto condicionanteGeral.
	 * 
	 * @return CondicionanteGeral
	 */
	public CondicionanteGeral getCondicionanteGeral() {
		return this.condicionanteGeral;
	}

	/**
	 * Define o valor do atributo/objeto licenca.
	 * 
	 * @param licenca
	 *            Licenca
	 */
	public void setLicenca(Licenca licenca) {
		this.licenca = licenca;
	}

	/**
	 * Retorna o valor do objeto licenca.
	 * 
	 * @return Licenca
	 */
	public Licenca getLicenca() {
		return this.licenca;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkLicencaCondicionanteGeral = ["
				+ this.pkLicencaCondicionanteGeral + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<LicencaCondicionanteGeral> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll(LicencaCondicionanteGeral.class, order)
				.listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<LicencaCondicionanteGeral> findAll(Filter filter) {
		return new PageIterator<LicencaCondicionanteGeral>(
				LicencaCondicionanteGeral.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return LicencaCondicionanteGeral
	 */
	public static LicencaCondicionanteGeral findByPrimaryKey(Integer pk) {
		return QueryUtil.find(LicencaCondicionanteGeral.class, pk);
	}

}

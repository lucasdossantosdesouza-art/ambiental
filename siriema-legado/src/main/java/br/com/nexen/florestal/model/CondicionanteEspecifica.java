package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade CondicionanteEspecifica.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Esssa entidade representa uma condicionante específica de um
 * processo. .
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
 * @see Licenca
 * @see Processo
 */

@Entity
@Table(name = "f_condicionanteespecifica")
@NamedQueries({
		@NamedQuery(name = "findCondicionanteEspecificaByNumeroAndProcessoUpdate", query = "Select c From CondicionanteEspecifica c "
				+ " Where c.numero = :numero And c.processo.pkProcesso = :pkProcesso And c.pkCondicionanteEspecifica <> :pkCondicionanteEspecifica"),
		@NamedQuery(name = "findCondicionanteEspecificaByNumeroAndLicencaUpdate", query = "Select c From CondicionanteEspecifica c "
					+ " Where c.numero = :numero And c.licenca.pkLicenca = :pkLicenca And c.pkCondicionanteEspecifica <> :pkCondicionanteEspecifica"),
		@NamedQuery(name = "findCondicionanteEspecificaByNumeroAndProcesso", query = "Select c From CondicionanteEspecifica c "
				+ " Where c.numero = :numero And c.processo.pkProcesso = :pkProcesso"),
		@NamedQuery(name = "findCondicionanteEspecificaByNumeroAndLicenca", query = "Select c From CondicionanteEspecifica c "
					+ " Where c.numero = :numero And c.licenca.pkLicenca = :pkLicenca"),
		@NamedQuery(name = "findCondicionanteEspecificaByProcesso", query = "Select c From CondicionanteEspecifica c "
				+ " Where c.processo.pkProcesso = :pkProcesso"), })
public class CondicionanteEspecifica {

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkCondicionanteEspecifica;

	/**
	 * Número da condicionante a ser exibido na licença ambiental..
	 */
	private Integer numero;
	
	/**
	 * Título da condicionate..
	 */
	private String titulo;

	/**
	 * Conteúdo legal da condicionate..
	 */
	@Lob
	private String texto;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Licenca.class)
	@JoinColumn(name = "fklicenca")
	private Licenca licenca;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkprocesso")
	private Processo processo;

	/**
	 * Técnico que cadastrou a condicionante especifica
	 */
	@ManyToOne(targetEntity = PessoaFisica.class)
	@JoinColumn(name = "fktecnico")
	private PessoaFisica tecnico;

	/**
	 * Retorna o valor do pkCondicionanteEspecifica.
	 * 
	 * @return Integer
	 */
	public Integer getPkCondicionanteEspecifica() {
		return this.pkCondicionanteEspecifica;
	}

	/**
	 * Define o valor do atributo pkCondicionanteEspecifica.
	 * 
	 * @param pkCondicionanteEspecifica
	 *            Integer
	 */
	public void setPkCondicionanteEspecifica(Integer pkCondicionanteEspecifica) {
		this.pkCondicionanteEspecifica = pkCondicionanteEspecifica;
	}

	/**
	 * Retorna o valor do numero.
	 * 
	 * @return Integer
	 */
	public Integer getNumero() {
		return this.numero;
	}

	/**
	 * Define o valor do atributo numero.
	 * 
	 * @param numero
	 *            Integer
	 */
	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	/**
	 * @return the titulo
	 */
	public String getTitulo() {
		return titulo;
	}

	/**
	 * @param titulo the titulo to set
	 */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	/**
	 * Retorna o valor do texto.
	 * 
	 * @return String
	 */
	public String getTexto() {
		return this.texto;
	}

	/**
	 * Define o valor do atributo texto.
	 * 
	 * @param texto
	 *            String
	 */
	public void setTexto(String texto) {
		this.texto = texto;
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
	 * Define o valor do atributo/objeto processo.
	 * 
	 * @param processo
	 *            Processo
	 */
	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	/**
	 * Retorna o valor do objeto processo.
	 * 
	 * @return Processo
	 */
	public Processo getProcesso() {
		return this.processo;
	}

	/**
	 * @return the tecnico
	 */
	public PessoaFisica getTecnico() {
		return tecnico;
	}

	/**
	 * @param tecnico the tecnico to set
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkCondicionanteEspecifica = [" + this.pkCondicionanteEspecifica + "], numero = ["
				+ this.numero + "], texto = [" + this.texto + "], fklicenca = ["
				+ (this.licenca != null ? this.licenca.getPkLicenca().toString() : "")
				+ "], processo = ["
				+ (this.processo != null ? this.processo.getPkProcesso().toString() : "") + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<CondicionanteEspecifica> findAll() {
		String order[] = { "numero" };
		return QueryUtil.findAll(CondicionanteEspecifica.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<CondicionanteEspecifica> findAll(Filter filter) {
		return new PageIterator<CondicionanteEspecifica>(CondicionanteEspecifica.class, filter);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CondicionanteEspecifica
	 */
	public static CondicionanteEspecifica findByPrimaryKey(Integer pk) {
		return QueryUtil.find(CondicionanteEspecifica.class, pk);
	}

	/**
	 * Método para verificar se existe um registro igual. Método para
	 * atualização.
	 * 
	 * @param numero
	 * @param pkCondicionanteEspecifica
	 * @param pkProcesso
	 * @return CondicionanteEspecifica
	 */
	public static CondicionanteEspecifica findByNumeroAndProcessoUpdate(Integer numero,
			Integer pkCondicionanteEspecifica, Integer pkProcesso) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("numero", numero);
		parametros.put("pkCondicionanteEspecifica", pkCondicionanteEspecifica);
		parametros.put("pkProcesso", pkProcesso);
		return QueryUtil.getSingleResultFromNamedQuery("findCondicionanteEspecificaByNumeroAndProcessoUpdate",
				parametros);
	}

	/**
	 * Método para verificar se existe um registro igual. Método para
	 * atualização.
	 * 
	 * @param numero
	 * @param pkCondicionanteEspecifica
	 * @param pkLicenca
	 * @return CondicionanteEspecifica
	 */
	public static CondicionanteEspecifica findByNumeroAndLicencaUpdate(Integer numero,
			Integer pkCondicionanteEspecifica, Integer pkLicenca) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("numero", numero);
		parametros.put("pkCondicionanteEspecifica", pkCondicionanteEspecifica);
		parametros.put("pkLicenca", pkLicenca);
		return QueryUtil.getSingleResultFromNamedQuery("findCondicionanteEspecificaByNumeroAndLicencaUpdate",
				parametros);
	}

	/**
	 * Método que retorna todas as condicionantes especificas com um determinado
	 * numero em um determinado processo.
	 * 
	 * @param numero
	 * @param pkProcesso
	 * @return CondicionanteEspecifica
	 */
	public static CondicionanteEspecifica findByNumeroProcesso(Integer numero, Integer pkProcesso) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("numero", numero);
		parametros.put("pkProcesso", pkProcesso);
		return QueryUtil.getSingleResultFromNamedQuery("findCondicionanteEspecificaByNumeroAndProcesso", parametros);
	}

	/**
	 * Método que retorna todas as condicionantes especificas com um determinado
	 * numero em uma determinada Licenca ja emitida.
	 * 
	 * @param numero
	 * @param pkLicenca
	 * @return CondicionanteEspecifica
	 */
	public static CondicionanteEspecifica findByNumeroLicenca(Integer numero, Integer pkLicenca) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("numero", numero);
		parametros.put("pkLicenca", pkLicenca);
		return QueryUtil.getSingleResultFromNamedQuery("findCondicionanteEspecificaByNumeroAndLicenca", parametros);
	}
	
	
	/**
	 * Método para recuperar as condicionantes pelo processo
	 * 
	 * @param pkProcesso
	 * @return List<CondicionanteEspecifica>
	 */
	public static List<CondicionanteEspecifica> findByProcesso(Integer pkProcesso) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("pkProcesso", pkProcesso);
		return QueryUtil.getResultListFromNamedQuery("findCondicionanteEspecificaByProcesso",
				parametros);
	}
	
	/**
	 * Método para recuperar as condicionantes pelo processo
	 * 
	 * @param pkProcesso
	 * @return List<CondicionanteEspecifica>
	 */
	public static List<CondicionanteEspecifica> findByProcesso(Integer pkProcesso, EntityManager em) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("pkProcesso", pkProcesso);
		return QueryUtil.getResultListFromNamedQuery("findCondicionanteEspecificaByProcesso",
				parametros, em);
	}
	
	/**
	 * Método que retorna todas as condicionantes especificas com um determinado numero em um determinado processo.
	 * 
	 * @param numero
	 * @param pkCondicionanteEspecifica
	 * @return CondicionanteEspecifica
	 */
	public static PageIterator<CondicionanteEspecifica> findCondicionanteEspecificaByLicenca (Filter filter) {
		String qry = "Select c From CondicionanteEspecifica c " +
					 " Where c.licenca.pkLicenca = :pkLicenca ";
		return new PageIterator<CondicionanteEspecifica>(CondicionanteEspecifica.class, filter, qry, "c");
	}
	
}
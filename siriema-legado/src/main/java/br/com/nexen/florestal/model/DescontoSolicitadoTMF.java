package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade DescontoSolicitadoTMF.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a solicitação de um desconto da TMF .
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
 * @see DescontoTMF
 * @see TipoDescontoTMF
 * @see Caf
 */

@Entity
@Table(name = "f_DescontoSolicitadoTMF")
@NamedQueries( {
		@NamedQuery(name = "findDescontoSolicitadoTMFByCaf", query = "Select ds From DescontoSolicitadoTMF ds "
				+ "Where ds.caf.pkCaf = :fkCaf And ds.status = :status "),

		@NamedQuery(name = "findDescontoSolicitadoTMFByFkCafAndStatusAndAnoReferencia", query = "Select ds From DescontoSolicitadoTMF ds "
				+ "Where ds.caf.pkCaf = :fkCaf And ds.status = :status And ds.anoReferencia = :anoReferencia"),

		@NamedQuery(name = "findDescontoSolicitadoTMFByFkCafAndAnoReferencia", query = "Select ds From DescontoSolicitadoTMF ds "
				+ "Where ds.caf.pkCaf = :fkCaf And ds.anoReferencia = :anoReferencia") })
public class DescontoSolicitadoTMF implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4885219649120323284L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkDescontoSolicitadoTMF;

	/**
	 * Valor do desconto dado a pessoa..
	 */
	private Double valor;

	/**
	 * Representa o status do desconto solicitado.
	 */
	private Integer status;

	/**
	 * .
	 */
	public final static int PENDENTE = 0;

	/**
	 * .
	 */
	public final static int APROVADO = 1;

	/**
	 * .
	 */
	public final static int PREAPROVADO = 2;

	@ManyToOne(targetEntity = User.class)
	@JoinColumn(name = "fkUserAprovacao")
	private User userAprovacao;

	private String justificativa;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoDescontoTMF.class)
	@JoinColumn(name = "fkTipoDescontoTMF")
	private TipoDescontoTMF tipoDescontoTMF;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Caf.class)
	@JoinColumn(name = "fkCaf")
	private Caf caf;

	/**
	 * Defini o atributo anoReferencia
	 */
	private Integer anoReferencia;

	/**
	 * Retorna o valor do pkDescontoSolicitadoTMF.
	 * 
	 * @return Integer
	 */
	public Integer getPkDescontoSolicitadoTMF() {
		return this.pkDescontoSolicitadoTMF;
	}

	/**
	 * Define o valor do atributo pkDescontoSolicitadoTMF.
	 * 
	 * @param pkDescontoSolicitadoTMF
	 *            Integer
	 */
	public void setPkDescontoSolicitadoTMF(Integer pkDescontoSolicitadoTMF) {
		this.pkDescontoSolicitadoTMF = pkDescontoSolicitadoTMF;
	}

	/**
	 * Retorna o valor do valor.
	 * 
	 * @return String
	 */
	public Double getValor() {
		return this.valor;
	}

	/**
	 * Define o valor do atributo valor.
	 * 
	 * @param valor
	 *            String
	 */
	public void setValor(Double valor) {
		this.valor = valor;
	}

	/**
	 * Retorna o valor do status.
	 * 
	 * @return Integer
	 */
	public Integer getStatus() {
		return this.status;
	}

	/**
	 * Define o valor do atributo status.
	 * 
	 * @param status
	 *            Integer
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * Define o valor do atributo/objeto tipoDescontoTMF.
	 * 
	 * @param tipoDescontoTMF
	 *            TipoDescontoTMF
	 */
	public void setTipoDescontoTMF(TipoDescontoTMF tipoDescontoTMF) {
		this.tipoDescontoTMF = tipoDescontoTMF;
	}

	/**
	 * Retorna o valor do objeto tipoDescontoTMF.
	 * 
	 * @return TipoDescontoTMF
	 */
	public TipoDescontoTMF getTipoDescontoTMF() {
		return this.tipoDescontoTMF;
	}

	/**
	 * Define o valor do atributo/objeto caf.
	 * 
	 * @param caf
	 *            Caf
	 */
	public void setCaf(Caf caf) {
		this.caf = caf;
	}

	/**
	 * Retorna o valor do objeto caf.
	 * 
	 * @return Caf
	 */
	public Caf getCaf() {
		return this.caf;
	}

	public String getJustificativa() {
		return justificativa;
	}

	public void setJustificativa(String justificativa) {
		this.justificativa = justificativa;
	}

	public User getUserAprovacao() {
		return userAprovacao;
	}

	public void setUserAprovacao(User userAprovacao) {
		this.userAprovacao = userAprovacao;
	}

	public Integer getAnoReferencia() {
		return anoReferencia;
	}

	public void setAnoReferencia(Integer anoReferencia) {
		this.anoReferencia = anoReferencia;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkDescontoSolicitadoTMF = [" + this.pkDescontoSolicitadoTMF + "], valor = ["
				+ this.valor + "], status = [" + this.status + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<DescontoSolicitadoTMF> findAll() {
		String order[] = { "valor" };
		return QueryUtil.<DescontoSolicitadoTMF> findAll(DescontoSolicitadoTMF.class, order)
				.listIterator();
	}

	public static PageIterator<Caf> findAll(Filter filter) {

		String qry = "Select c From Caf c ";
		boolean where = false;
		Map<String, FilterCriteria> parameters = filter.getParameters();
		filter.setAscending(false);
		FilterCriteria tipo = parameters.get("tipo");
		parameters.remove("tipo");
		FilterCriteria anoReferencia = parameters.get("anoReferencia");
		FilterCriteria nome = parameters.get("nome");
		FilterCriteria razaoSocial = parameters.get("razaoSocial");
		FilterCriteria cpf = parameters.get("cpf");
		FilterCriteria cnpj = parameters.get("cnpj");
		FilterCriteria passaporte = parameters.get("passaporte");
		FilterCriteria identificacaoEstrangeira = parameters.get("identificacaoEstrangeira");
		FilterCriteria numero = parameters.get("numero");

		if (((nome != null) && (!nome.equals("")))
				|| ((razaoSocial != null) && (!razaoSocial.equals("")))) {
			/** SE FOR FILTRADO POR NOME * */
			if ((nome != null) && (!nome.equals(""))) {
				qry = qry + " Where c.pessoa.pkPessoa in (Select pe.pkPessoa From PessoaFisica pe"
						+ " Where nome like concat(concat('%',:nome),'%')) ";
				where = true;

			}

			/** SE FOR FILTRADO POR RAZAO SOCIAL * */
			if ((razaoSocial != null) && (!razaoSocial.equals(""))) {
				if (!where)
					qry = qry + " Where ";
				else
					qry = qry + " and ";
				where = true;
				qry = qry + " c.pessoa.pkPessoa in (Select pe.pkPessoa From PessoaJuridica pe "
						+ " Where pe.razaoSocial like concat(concat('%',:razaoSocial),'%')) ";
			}
		}

		if ((tipo != null) && (!tipo.equals(""))) {

			if (!where)
				qry = qry + " Where ";
			else
				qry = qry + " and ";
			where = true;

			if ((tipo.getValue().equals("cpf")) || (tipo.getValue().equals("passaporte")))

				qry = qry + "c.pessoa.pkPessoa in (Select pe.pkPessoa From PessoaFisica pe "
						+ " Where pe." + tipo.getValue() + " is not null ";
			else
				qry = qry + "c.pessoa.pkPessoa in (Select pe.pkPessoa From PessoaJuridica pe "
						+ " Where pe." + tipo.getValue() + " is not null ";

			if (cpf != null) {
				qry = qry + " and " + " pe.cpf = :cpf )";
			} else if (passaporte != null) {
				qry = qry + " and " + " pe.passaporte = :passaporte )";
			} else if (cnpj != null) {
				qry = qry + " and " + " pe.cnpj = :cnpj )";
			} else if (identificacaoEstrangeira != null) {
				qry = qry + " and " + " pe.identificacaoEstrangeira = :identificacaoEstrangeira )";
			} else {
				qry = qry + ") ";
			}
		}

		if ((numero != null) && (!numero.equals(""))) {
			/** SE FOR FILTRADO PELO NUMERO ÓRGÃO AMBIENTAL * */
			String n = numero.getValue().toString();
			int tamanho = n.length();
			for (int i = 0; i < 6 - tamanho; i++) {
				n = "0" + n;
			}
			if (!where)
				qry = qry + " Where ";
			else
				qry = qry + " and ";
			where = true;
			qry = qry + "pessoa.numeroIMASUL = :numero";
		}

		if ((anoReferencia != null) && (!anoReferencia.equals(""))) {
			if (!where)
				qry = qry + " Where ";
			else
				qry = qry + " and ";
			where = true;
			qry = qry + " c.pkCaf in (Select dsTMF.caf.pkCaf from DescontoSolicitadoTMF dsTMF "
					+ " Where dsTMF.anoReferencia = :anoReferencia) ";
		}

		return new PageIterator<Caf>(Caf.class, filter, qry, "c");
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return DescontoSolicitadoTMF
	 */
	public static DescontoSolicitadoTMF findByPrimaryKey(Integer pk) {
		return QueryUtil.find(DescontoSolicitadoTMF.class, pk);
	}

	public static DescontoSolicitadoTMF findByCaf(Integer pk) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkCaf", pk);
		criteria.put("status", DescontoSolicitadoTMF.APROVADO);
		return QueryUtil.getSingleResultFromNamedQuery("findDescontoSolicitadoTMFByCaf", criteria);
	}

	public static PageIterator<DescontoSolicitadoTMF> findAllDescontos(Filter filter) {
		return new PageIterator<DescontoSolicitadoTMF>(DescontoSolicitadoTMF.class, filter);
	}

	public static PageIterator<DescontoSolicitadoTMF> findDescontosNaoPendentes(Filter filter) {
		Map<String, FilterCriteria> parameters = filter.getParameters();

		FilterCriteria fkCaf = parameters.get("fkCaf");
		FilterCriteria anoRef = parameters.get("anoReferencia");

		String qry = "Select ds From DescontoSolicitadoTMF ds "
				+ " Where ds.status in (:pendente, :preaprovado) ";

		FilterCriteria status = new FilterCriteria();

		status.setField("pendente");
		status.setValue(DescontoSolicitadoTMF.PENDENTE);
		filter.getParameters().put("pendente", status);

		status = new FilterCriteria();
		status.setField("preaprovado");
		status.setValue(DescontoSolicitadoTMF.PREAPROVADO);
		filter.getParameters().put("preaprovado", status);

		if ((fkCaf != null) && (!fkCaf.equals(""))) {
			/** SE FOR FILTRADO PELO NUMERO DO CAF * */
			qry = qry + " And ";
			qry = qry + " ds.caf.pkCaf = :fkCaf ";
		}

		if (anoRef != null && !anoRef.equals("")) {
			qry = qry + " And ";
			qry = qry + "ds.anoReferencia = :anoReferencia";
		}
		return new PageIterator<DescontoSolicitadoTMF>(DescontoSolicitadoTMF.class, filter, qry,
				"ds");
	}

	/**
	 * getNomeStatus Retorna o nome do status
	 * 
	 * @return String
	 */
	public String getNomeStatus() {
		String nomeStatus = null;
		if (this.status.intValue() == DescontoSolicitadoTMF.PENDENTE) {
			nomeStatus = "PENDENTE";
		} else if (this.status.intValue() == DescontoSolicitadoTMF.APROVADO) {
			nomeStatus = "APROVADO";
		} else {
			nomeStatus = "PRÉ-APROVADO";
		}
		return nomeStatus;
	}

	/**
	 * Retorna os descontoSolicitadoTMF pela fkCaf, status e anoReferencia.
	 * 
	 * @param fkCaf
	 * @param status
	 * @param anoReferencia
	 * @return Iterator DescontoSolicitadoTMF
	 */
	public static Iterator<DescontoSolicitadoTMF> findDescontoSolicitadoTMFByFkCafAndStatusAndAnoReferencia(
			Caf caf, int status, Integer anoReferencia) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkCaf", caf.getPkCaf());
		map.put("status", status);
		map.put("anoReferencia", anoReferencia);
		return QueryUtil.<DescontoSolicitadoTMF> getResultListFromNamedQuery(
				"findDescontoSolicitadoTMFByFkCafAndStatusAndAnoReferencia", map).listIterator();
	}

	public static Iterator<DescontoSolicitadoTMF> findDescontoSolicitadoTMFByFkCafAndAnoReferencia(
			Integer fkCaf, Integer anoReferencia) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkCaf", fkCaf);
		map.put("anoReferencia", anoReferencia);
		return QueryUtil.<DescontoSolicitadoTMF> getResultListFromNamedQuery(
				"findDescontoSolicitadoTMFByFkCafAndAnoReferencia", map).listIterator();
	}

}

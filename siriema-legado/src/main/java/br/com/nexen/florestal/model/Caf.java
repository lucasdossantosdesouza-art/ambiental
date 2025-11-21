package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.util.DateUtil;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Caf.
 * </p>
 * <p>
 * Description: Essa entidade representa o CAF (Cadastro de Atividade Florestal)
 * da pessoa física ou jurídica. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia Calmon.
 * @version 1.0
 * @see Pessoa
 */

@Entity
@Table(name = "f_Caf")
@NamedQueries( {
		@NamedQuery(name = "Caf.possuiDescontos", query = "Select d From DescontoSolicitadoTMF d "
				+ "Where d.caf.pkCaf = :pkCaf " + " And d.status in (:pendente, :preaprovado)"),
		@NamedQuery(name = "CAF.getDescontoSolicitado", query = "Select d From DescontoSolicitadoTMF d Where d.caf.pkCaf = :fkCaf"),
		@NamedQuery(name = "Caf.possuiDescontosNoAno", query = "Select d From DescontoSolicitadoTMF d "
				+ " Where d.caf.pkCaf = :pkCaf "
				+ " And d.anoReferencia = :anoReferencia "
				+ " And d.status in (:pendente, :preaprovado)"),
		@NamedQuery(name = "Caf.PossuiDescontosPreAprovado", query = "Select d From DescontoSolicitadoTMF d "
				+ "Where d.caf.pkCaf = :pkCaf "
				+ " And d.anoReferencia = :anoReferencia "
				+ " And d.status = :preaprovado "),
		@NamedQuery(name = "findCafByCodigoSeguranca", query = "Select c From Caf c "
				+ " Where c.codigoSeguranca = :codigoSeguranca"),
		@NamedQuery(name = "findCafByPessoa", query = "Select c From Caf c Where c.pessoa.pkPessoa = :fkPessoa")

})
public class Caf implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2613998048459611682L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkCaf;

	/**
	 * Códido utilizado para autenticação dos documentos emitidos pelo sistema.
	 */
	private String codigoSeguranca;

	/**
	 * Representa o status do CAF.
	 */
	private Integer status;

	/**
	 * Número do CAF. Valor gerado automaticamente pelo sistema, através de uma
	 * sequência..
	 */
	private String numero;

	/**
	 * Valor atual da taxa do CAF. Este campo é preenchido automaticamente ao
	 * fim do processo de solicitação ou alteração de CAF..
	 */
	private String valor;

	/**
	 * Data de registro do CAF. Este campo é preenchido automaticamente pelo
	 * sistema, com a data em que o CAF foi aprovado..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRegistro;

	/**
	 * Data de validade do CAF, gerada automaticamente pelo sistema através do
	 * cadastro ou revalidação do CAF. Cálculo: último dia útil do mês de março
	 * do ano seguinte à data da última revalidação (que é igual à data de
	 * registro, inicialmente)..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataValidade;

	/**
	 * Data da última revalidação do CAF. Campo necessário para calcular a
	 * próxima data de validade do CAF. Quando o CAF é solicitado, a data da
	 * última revalidação será igual à data de registro..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataUltimaRevalidacao;

	/**
	 * Representa o status da pessoa no processo de cadastramento do CAF onde a
	 * taxa foi paga, mas sua solicitação ainda não foi aprovada por um técnico
	 * da SEMA..
	 */

	public static final int PENDENTE = 0;

	/**
	 * Representa o status em que a pessoa está autorizada a acessar o sistema e
	 * realizar movimentações em suas contas correntes florestais.
	 */

	public static final int ATIVO = 1;

	/**
	 * Representa o status da pessoa no processo de cadastramento do CAF onde
	 * sua solicitação foi analisada por um técnico da SEMA, que identificou
	 * pendências. As pendências estarão listadas no processo que gerou o CAF..
	 */

	public static final int NOTIFICADO = 2;

	/**
	 * Representa o status da pessoa quando está suspensa temporariamente de
	 * suas atividades florestais. Neste status, a pessoa não tem permissão para
	 * acessar o sistema..
	 */

	public static final int SUSPENSO = 3;

	/**
	 * Representa o status da pessoa quando a data de validade de seu CAF
	 * expirou e não foi efetuada a revalidação.
	 */

	public static final int VENCIDO = 4;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	public Caf(Pessoa pessoa) throws FacadeErrorException {
		try {
			SimpleDateFormat dfDate = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			Date dataRegistro = dfDate.parse(DateUtil.getCurrentDateTime());
			this.setDataRegistro(dataRegistro);
			this.setStatus(Integer.valueOf(Caf.PENDENTE));
			this.setPessoa(pessoa);
		} catch (ParseException ex) {
			throw new FacadeErrorException("Erro de formatação na data de registro do CAF!"
					+ "\nProcure o administrador do sistema.");
		}
	}

	public Caf() {
	}

	/**
	 * Retorna o valor do pkCaf.
	 * 
	 * @return Integer
	 */
	public Integer getPkCaf() {
		return this.pkCaf;
	}

	/**
	 * Define o valor do atributo pkCaf.
	 * 
	 * @param pkCaf
	 *            Integer
	 */
	public void setPkCaf(Integer pkCaf) {
		this.pkCaf = pkCaf;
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
	 * Retorna o valor do numero.
	 * 
	 * @return String
	 */
	public String getNumero() {
		return this.numero;
	}

	/**
	 * Define o valor do atributo numero.
	 * 
	 * @param numero
	 *            String
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}

	/**
	 * Retorna o valor do valor.
	 * 
	 * @return String
	 */
	public String getValor() {
		return this.valor;
	}

	/**
	 * Define o valor do atributo valor.
	 * 
	 * @param valor
	 *            String
	 */
	public void setValor(String valor) {
		this.valor = valor;
	}

	/**
	 * Retorna o valor do dataRegistro.
	 * 
	 * @return String
	 */
	public Date getDataRegistro() {
		return this.dataRegistro;
	}

	/**
	 * Define o valor do atributo dataRegistro.
	 * 
	 * @param dataRegistro
	 *            String
	 */
	public void setDataRegistro(Date dataRegistro) {
		this.dataRegistro = dataRegistro;
	}

	/**
	 * Retorna o valor do dataValidade.
	 * 
	 * @return String
	 */
	public Date getDataValidade() {
		return this.dataValidade;
	}

	/**
	 * Define o valor do atributo dataValidade.
	 * 
	 * @param dataValidade
	 *            String
	 */
	public void setDataValidade(Date dataValidade) {
		this.dataValidade = dataValidade;
	}

	/**
	 * Retorna o valor do dataUltimaRevalidacao.
	 * 
	 * @return String
	 */
	public Date getDataUltimaRevalidacao() {
		return this.dataUltimaRevalidacao;
	}

	/**
	 * Retorna o valor da dataRegistro Formatado para dd/mm/yyyy.
	 * 
	 * @return String
	 */
	public String getStringDataRegistroFormatada() {
		SimpleDateFormat dfDate = new SimpleDateFormat("dd/MM/yyyy");
		String dataFormatada;
		if (getDataRegistro() != null) {
			dataFormatada = dfDate.format(dataRegistro);
		} else {
			dataFormatada = "";
		}
		return dataFormatada;
	}

	/**
	 * Retorna o valor da dataValidade Formatado para dd/mm/yyyy.
	 * 
	 * @return String
	 */
	public String getStringDataValidadeFormatada() {
		SimpleDateFormat dfDate = new SimpleDateFormat("dd/MM/yyyy");
		String dataFormatada;
		if (getDataValidade() != null) {
			dataFormatada = dfDate.format(dataValidade);
		} else {
			dataFormatada = "";
		}
		return dataFormatada;
	}

	/**
	 * Retorna o valor da dataUltimaRevalidacao Formatado para dd/mm/yyyy.
	 * 
	 * @return String
	 */
	public String getStringDataUltimaRevalidacaoFormatada() {
		SimpleDateFormat dfDate = new SimpleDateFormat("dd/MM/yyyy");
		String dataFormatada;
		if (getDataUltimaRevalidacao() != null) {
			dataFormatada = dfDate.format(dataUltimaRevalidacao);
		} else {
			dataFormatada = "";
		}
		return dataFormatada;
	}

	/**
	 * Define o valor do atributo dataUltimaRevalidacao.
	 * 
	 * @param dataUltimaRevalidacao
	 *            String
	 */
	public void setDataUltimaRevalidacao(Date dataUltimaRevalidacao) {
		this.dataUltimaRevalidacao = dataUltimaRevalidacao;
	}

	/**
	 * Define o valor do atributo/objeto pessoa.
	 * 
	 * @param pessoa
	 *            Pessoa
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	/**
	 * Retorna o valor do objeto pessoa.
	 * 
	 * @return Pessoa
	 */
	public Pessoa getPessoa() {
		return this.pessoa;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkCaf = [" + this.pkCaf + "], status = [" + this.status + "], numero = ["
				+ this.numero + "], valor = [" + this.valor + "], dataRegistro = ["
				+ this.dataRegistro + "], dataValidade = [" + this.dataValidade
				+ "], dataUltimaRevalidacao = [" + this.dataUltimaRevalidacao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Caf> findAll() {
		String order[] = { "status" };
		return QueryUtil.findAll(Caf.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Caf
	 */
	public static Caf findByPrimaryKey(Integer pk) {
		return QueryUtil.<Caf> find(Caf.class, pk);
	}

	/**
	 * Retorna se o CAF da pessoa esta valido
	 * 
	 * @return boolean
	 */
	public boolean isCAFValido() {
		return new Date().before(dataValidade);
	}

	/**
	 * Retorna o próximo valor do CAF
	 * 
	 * @param broker
	 * @return
	 * @TODO: Esse método deve estar em uma classe de geracao de sequencias
	 */
	public static synchronized String getNextCAF() {
		String nextCaf = "";
		String qryMaxCAF = "Select c From Caf c Where "
				+ " c.numero = (Select MAX(c2.numero) From Caf c2)";

		Caf caf = QueryUtil.<Caf> getSingleResult(qryMaxCAF, null);

		int lastCaf = Integer.valueOf(caf.getNumero());
		nextCaf = String.valueOf(++lastCaf);

		int num = nextCaf.length();
		if (num < 6) {
			// completa com zeros a esquerda.
			for (int i = 0; i < (6 - num); i++) {
				nextCaf = "0" + nextCaf;
			}
		}
		return nextCaf;
	}

	/**
	 * getDataRevalidacao Retorna a nova data de validade do CAF - usa a data de
	 * registro atual e muda o ano para +1, o mes para março e o dia para o
	 * último dia útil de março
	 * 
	 * @throws FacadeErrorException
	 * @return String
	 */
	public Date getDataRevalidacaoCAF(Date dataValidade) throws FacadeErrorException {

		Calendar calendar = Calendar.getInstance(new Locale("pt", "br"));
		calendar.setTime(dataValidade);
		calendar.add(Calendar.YEAR, 1);
		calendar.set(Calendar.MONTH, Calendar.MARCH);
		calendar.set(Calendar.DAY_OF_MONTH, 31);
		if (calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
			calendar.set(Calendar.DAY_OF_MONTH, 29);
		} else if (calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
			calendar.set(Calendar.DAY_OF_MONTH, 30);
		}
		dataValidade = calendar.getTime();

		return dataValidade;
	}

	/**
	 * Retorna o DescontoSolicitadoTMF associado a este CAF
	 * 
	 * @return DescontoSolicitadoTMF
	 */
	public DescontoSolicitadoTMF getDescontoSolicitadoTMF() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkCaf", this.pkCaf);
		return QueryUtil.getSingleResultFromNamedQuery("CAF.getDescontoSolicitado", map);
	}

	public static PageIterator<Caf> findAll(Filter filter) {

		String qry = "Select c From Caf c ";
		boolean where = false;
		Map<String, FilterCriteria> parameters = filter.getParameters();
		filter.setAscending(false);
		FilterCriteria tipo = parameters.get("tipo");
		parameters.remove("tipo");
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
						+ " Where pe.nome like concat(concat('%',:nome),'%') )";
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
						+ " Where pe.razaoSocial like :razaoSocial)";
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
				qry = qry + " and " + " pe.cpf = :cpf) ";
			} else if (passaporte != null) {
				qry = qry + " and " + " pe.passaporte = :passaporte) ";
			} else if (cnpj != null) {
				qry = qry + " and " + " pe.cnpj = :cnpj) ";
			} else if (identificacaoEstrangeira != null) {
				qry = qry + " and " + " pe.identificacaoEstrangeira = :identificacaoEstrangeira) ";
			} else {
				qry = qry + ") ";
			}
		}

		if ((numero != null) && (!numero.equals(""))) {
			/** SE FOR FILTRADO PELO NUMERO IMASUL * */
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
			qry = qry + " c.pessoa.numeroIMASUL = :numero";
		}

		return new PageIterator<Caf>(Caf.class, filter, qry, "c");
	}

	/**
	 * Retorna o valor do dataRegistro.
	 * 
	 * @return String
	 */
	public Date getStringDataRegistro() {
		return this.dataRegistro;
	}

	/**
	 * Retorna o valor do dataValidade.
	 * 
	 * @return String
	 */
	public Date getStringDataValidade() {
		return this.dataValidade;
	}

	/**
	 * Retorna o valor do DataUltimoRevalidacao.
	 * 
	 * @return String
	 */
	public Date getStringDataUltimaRevalidacao() {
		return this.dataUltimaRevalidacao;

	}

	/**
	 * getNomeStatus Retorna o nome do status
	 * 
	 * @return String
	 */
	public String getNomeStatus() {
		String nomeStatus = null;
		switch (this.status.intValue()) {
		case Caf.PENDENTE: {
			nomeStatus = "PENDENTE";
			break;
		}
		case Caf.ATIVO: {
			nomeStatus = "ATIVO";
			break;
		}
		case Caf.NOTIFICADO: {
			nomeStatus = "NOTIFICADO";
			break;
		}
		case Caf.SUSPENSO: {
			nomeStatus = "SUSPENSO";
			break;
		}
		case Caf.VENCIDO: {
			nomeStatus = "CAF_VENCIDO";
			break;
		}

		}

		return nomeStatus;
	}

	/**
	 * Retorna se esse CAF possui um desconto solicitado
	 * 
	 * @return True se possui e False se não possui
	 */
	public Boolean possuiDescontosSolicitadosPendentes() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkCaf", this.pkCaf);
		map.put("pendente", DescontoSolicitadoTMF.PENDENTE);
		map.put("preaprovado", DescontoSolicitadoTMF.PREAPROVADO);
		Iterator<DescontoSolicitadoTMF> descontos = QueryUtil
				.<DescontoSolicitadoTMF> getResultListFromNamedQuery("Caf.possuiDescontos", map)
				.listIterator();
		if (descontos.hasNext()) {
			return true;
		}
		return false;
	}

	/**
	 * 
	 * @param anoReferencia
	 * @return
	 */
	public Boolean possuiDescontosSolicitadosPendentes(Integer anoReferencia) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkCaf", this.pkCaf);
		map.put("pendente", DescontoSolicitadoTMF.PENDENTE);
		map.put("preaprovado", DescontoSolicitadoTMF.PREAPROVADO);
		map.put("anoReferencia", anoReferencia);
		Iterator<DescontoSolicitadoTMF> descontos = QueryUtil
				.<DescontoSolicitadoTMF> getResultListFromNamedQuery("Caf.possuiDescontosNoAno",
						map).listIterator();
		if (descontos.hasNext()) {
			return true;
		}
		return false;
	}

	public Boolean possuiDescontosSolicitadosPreAprovado() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkCaf", this.pkCaf);
		map.put("preaprovado", DescontoSolicitadoTMF.PREAPROVADO);
		Iterator<DescontoSolicitadoTMF> descontos = QueryUtil
				.<DescontoSolicitadoTMF> getResultListFromNamedQuery(
						"Caf.PossuiDescontosPreAprovado", map).listIterator();
		if (descontos.hasNext()) {
			return true;
		}
		return false;
	}

	public String getNomeStatusDescontos() {
		String nomeStatus = null;
		Boolean pendente = this.possuiDescontosSolicitadosPendentes();
		if (pendente) {
			nomeStatus = "PENDENTE";
		} else {
			nomeStatus = "APROVADO";
		}
		if (this.possuiDescontosSolicitadosPreAprovado()) {
			nomeStatus = "PRÉ APROVADO";
		}
		return nomeStatus;
	}

	public static Integer getCafByIdentificacao(String numero) {
		if (numero.length() == 14) {
			PessoaFisica pf = PessoaFisica.findByIdentificacao(numero);
			if (pf.getCaf() != null) {
				return pf.getCaf().getPkCaf();
			}
		} else {
			PessoaJuridica pj = PessoaJuridica.findByIdentificacao(numero);
			if (pj.getCaf() != null) {
				return pj.getCaf().getPkCaf();
			}
		}
		return null;
	}

	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	public static Caf findByCodigoSeguranca(String codigo) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("codigoSeguranca", codigo);
		return QueryUtil.getSingleResultFromNamedQuery("findCafByCodigoSeguranca", map);
	}

	public static Caf findByPessoa(Integer pkPessoa) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkPessoa", pkPessoa);
		return QueryUtil.getSingleResultFromNamedQuery("findCafByPessoa", map);
	}
}

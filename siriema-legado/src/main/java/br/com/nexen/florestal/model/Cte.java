package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Query;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.florestal.util.CalendarioUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.util.QueryBuilder;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade Cte.
 * </p>
 * <p>
 * Description: Essa entidade representa o CTE (Cadastro Técnico Estadual) da
 * pessoa física ou jurídica. .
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
 * @see CteAtividadePotencialmentePoluidora
 * @see Pessoa
 */

@Entity
@Table(name = "f_Cte")
@NamedQueries( {
		@NamedQuery(name = "findCteByPessoa", query = "Select c From Cte c Where c.pessoa.pkPessoa = :fkPessoa"),
		@NamedQuery(name = "Cte.getAtividadesPotencialmentePoluidorasVigentes", query = "Select app From CteAtividadePotencialmentePoluidora app" + " Where app.cte.pkCte = :fkCte "
				+ " And ((app.dataInicioAtividadeDeclaradaIBAMA <= :dataAtual " + " And app.dataFimAtividadeDeclaradaIBAMA is null)" + " Or (app.dataInicioAtividadeDeclaradaIBAMA <= :dataAtual"
				+ " And app.dataFimAtividadeDeclaradaIBAMA >= :dataAtual" + " )) "),
		@NamedQuery(name = "findAllCteByStatus", query = "Select c From Cte c Where c.status = :status"),
		@NamedQuery(name = "findAllCteByNotStatusAndDataValidade", query = "Select c From Cte c " + " Where c.status != :status " + " And c.dataValidade <= :dataValidade "),
		@NamedQuery(name = "Cte.getAtividadesIniciadasAposData", query = "Select app From CteAtividadePotencialmentePoluidora app" + " Where app.cte.pkCte = :fkCte "
				+ " And app.dataInicioAtividadeDeclaradaIBAMA >= :dataInicioAtividadeDeclaradaIBAMA"),
		@NamedQuery(name = "Cte.getTodosAprovados", query = "Select cd From CTEDocumento cd " + " Where cd.cte.pkCte = :fkCte"),
		@NamedQuery(name = "findAllCteByStatusAndDataValidade", query = "Select c From Cte c Where c.status=:status" + " And c.dataValidade < :dataValidade "),
		@NamedQuery(name = "findCteByCodigoSeguranca", query = "Select c From Cte c Where c.codigoSeguranca = :codigoSeguranca"),

		@NamedQuery(name = "findAllPagamentoCteByStatusAndCte", query = "Select pc From PagamentoCTE pc " + " Where pc.status = :status " + " And pc.cte.pkCte = :fkCte ") })
public class Cte implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7822480386020095429L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkCte;

	/**
	 * Códido utilizado para autenticação dos documentos emitidos pelo sistema.
	 */
	private String codigoSeguranca;

	/**
	 * Representa o status do CTE.
	 */
	private Integer status;

	/**
	 * Data de registro do CTE. Este campo é preenchido automaticamente pelo
	 * sistema, com a data em que o CTE foi aprovado..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRegistro;

	/**
	 * Data de validade do CTE, gerada automaticamente pelo sistema através do
	 * cadastro ou revalidação do CTE. Cálculo: último dia útil do mês de março
	 * do ano seguinte à data da última revalidação (que é igual à data de
	 * registro, inicialmente)..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataValidade;

	/**
	 * Data da última revalidação do CTE. Campo necessário para calcular a
	 * próxima data de validade do CTE. Quando o CTE é solicitado, a data da
	 * última revalidação será igual à data de registro..
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataUltimaRevalidacao;

	/**
	 * Data da última atualização do CTE no IBAMA.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataUltimaAtualizacao;

	/**
	 * Representa o status da pessoa no processo de cadastramento do CTE onde a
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
	 * Representa o status da pessoa quando possui irregularidades junto ao
	 * IMASUL ou ao IBAMA.
	 */
	public static final int IRREGULAR = 2;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * Define o número do CTF da pessoa de acordo com seu cadastro no CTF/IBAMA
	 */
	private String numeroCTF;

	/**
	 * Define a data de publicacao do decreto do CTE. É utilizada no momento do
	 * cálculo da multa por não cadastramento no CTE.
	 */
	public static final String DATA_PUBLICACAO_DECRETO = "01/09/2008";

	/**
	 * Retorna o valor do pkCte.
	 * 
	 * @return Integer
	 */
	public Integer getPkCte() {
		return this.pkCte;
	}

	/**
	 * Define o valor do atributo pkCte.
	 * 
	 * @param pkCte
	 *            Integer
	 */
	public void setPkCte(Integer pkCte) {
		this.pkCte = pkCte;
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
	 * Retorna o valor do atributo numeroCTF.
	 * 
	 * @return String
	 */
	public String getNumeroCTF() {
		return numeroCTF;
	}

	/**
	 * Define o valor do atributo numeroCTF.
	 * 
	 * @param numeroCTF
	 *            String
	 */
	public void setNumeroCTF(String numeroCTF) {
		this.numeroCTF = numeroCTF;
	}

	public Iterator<CteAtividadePotencialmentePoluidora> getAtividadesPotencialmentePoluidorasVigentes(String dataAtual) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkCte", this.pkCte);
		criteria.put("dataAtual", dataAtual);
		return QueryUtil.<CteAtividadePotencialmentePoluidora> getResultListFromNamedQuery("Cte.getAtividadesPotencialmentePoluidorasVigentes", criteria).listIterator();
	}

	public Iterator<CteAtividadePotencialmentePoluidora> getAtividadesPotencialmentePoluidorasVigentes(String dataAtual, EntityManager em) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkCte", this.pkCte);
		criteria.put("dataAtual", dataAtual);
		return QueryUtil.<CteAtividadePotencialmentePoluidora> getResultListFromNamedQuery("Cte.getAtividadesPotencialmentePoluidorasVigentes", criteria, em).listIterator();
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkCte = [" + this.pkCte + "], status = [" + this.status + "], dataRegistro = [" + this.dataRegistro + "], dataValidade = [" + this.dataValidade + "], dataUltimaRevalidacao = ["
				+ this.dataUltimaRevalidacao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Cte> findAll() {
		String order[] = { "status" };
		return QueryUtil.findAll(Cte.class, order).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe com status igual a "ATIVO".
	 * 
	 * @return Iterator
	 */
	public static Iterator<Cte> findAllAtivos() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("status", Cte.ATIVO);
		return QueryUtil.<Cte> getResultListFromNamedQuery("findAllCteByStatus", criteria).listIterator();
	}

	public static Iterator<Cte> findAllAtivos(EntityManager em) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("status", Cte.ATIVO);
		return QueryUtil.<Cte> getResultListFromNamedQuery("findAllCteByStatus", criteria, em).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe com status igual a "ATIVO".
	 * 
	 * @return Iterator
	 */
	public static Iterator<Cte> findAllAprovados() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("status", Cte.PENDENTE);
		return QueryUtil.<Cte> getResultListFromNamedQuery("findAllCteByStatus", criteria).listIterator();
	}

	public static Iterator<Cte> findAllAprovados(EntityManager em) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("status", Cte.PENDENTE);
		return QueryUtil.<Cte> getResultListFromNamedQuery("findAllCteByStatus", criteria, em).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe com data de revalidacao igual ao
	 * ultimo dia util de marco do ano atual.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Cte> findAllNaoRevalidados() throws FacadeErrorException {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Date dataRevalidacao = sdf.parse(Cte.getDataProximaRevalidacao());
			Map<String, Object> criteria = new HashMap<String, Object>();
			criteria.put("status", Cte.PENDENTE);
			criteria.put("dataValidade", sdf.format(dataRevalidacao));
			return QueryUtil.<Cte> getResultListFromNamedQuery("findAllCteByNotStatusAndDataValidade", criteria).listIterator();
		} catch (ParseException e) {
			throw new FacadeErrorException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		}
	}

	/**
	 * Retorna as atividades iniciadas apos uma determinada data.
	 * 
	 * @return Iterator
	 */
	public Iterator<CteAtividadePotencialmentePoluidora> getAtividadesIniciadasAposData(Date data) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkCte", this.pkCte);
		criteria.put("dataInicioAtividadeDeclaradaIBAMA", data);
		return QueryUtil.<CteAtividadePotencialmentePoluidora> getResultListFromNamedQuery("Cte.getAtividadesIniciadasAposData", criteria).listIterator();
	}

	/**
	 * Retorna as atividades iniciadas apos uma determinada data.
	 * 
	 * @return Iterator
	 */
	public Iterator<CteAtividadePotencialmentePoluidora> getAtividadesIniciadasAposData(String data, EntityManager em) {
		return QueryUtil.<CteAtividadePotencialmentePoluidora> findAll(CteAtividadePotencialmentePoluidora.class, em, "").listIterator();
	}

	/**
	 * Retorna o último dia útil do trimestre da publicação do decreto do CTE
	 * 
	 * @return Date
	 */
	public static Date getDataLimiteCadastramento(String dataPublicacaoDecreto) throws FacadeInfoException {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Date dataReferencia = sdf.parse(dataPublicacaoDecreto);
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(dataReferencia);
			int trimestre = CalendarioUtil.getTrimestreMes(calendar.get(Calendar.MONTH));
			int ano = calendar.get(Calendar.YEAR);
			int mes = CalendarioUtil.getUltimoMesTrimestre(trimestre);
			calendar.set(Calendar.MONTH, mes);
			calendar.set(Calendar.YEAR, ano);
			Date dataLimite = calendar.getTime();
			dataLimite = CalendarioUtil.getUltimoDiaUtil(dataLimite);
			return dataLimite;
		} catch (ParseException e) {
			throw new FacadeInfoException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		}

	}

	public static PageIterator<Cte> findAll(Filter filter) {
		return new PageIterator<Cte>(Cte.class, filter);
	}

	public static PageIterator<Cte> findAllPlus(Filter filter) {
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
		String qry = "Select c From Cte c";
		boolean where = false;

		if (((nome != null) && (!nome.equals(""))) || ((razaoSocial != null) && (!razaoSocial.equals("")))) {
			/** SE FOR FILTRADO POR NOME * */
			if ((nome != null) && (!nome.equals(""))) {
				qry = qry + " Where c.pessoa.pkPessoa in (Select pe.pkPessoa From PessoaFisica pe" + " Where pe.nome like concat(concat('%',:nome),'%') )";
				where = true;
			}

			/** SE FOR FILTRADO POR RAZAO SOCIAL * */
			if ((razaoSocial != null) && (!razaoSocial.equals(""))) {
				if (!where)
					qry = qry + " Where ";
				else
					qry = qry + " and ";
				where = true;
				qry = qry + " c.pessoa.pkPessoa in (Select pe.pkPessoa From PessoaJuridica pe " + " Where pe.razaoSocial like concat(concat('%',:razaoSocial),'%') )";
			}
		}

		if ((tipo != null) && (!tipo.equals(""))) {

			if (!where)
				qry = qry + " Where ";
			else
				qry = qry + " and ";
			where = true;

			if ((tipo.getValue().equals("cpf")) || (tipo.getValue().equals("passaporte")))

				qry = qry + "c.pessoa.pkPessoa in (Select pe.pkPessoa From PessoaFisica pe " + " Where pe." + tipo.getValue() + " is not null ";
			else
				qry = qry + "c.pessoa.pkPessoa in (Select pe.pkPessoa From PessoaJuridica pe " + " Where pe." + tipo.getValue() + " is not null ";

			if (cpf != null) {
				qry = qry + " and " + " pe.cpf = :cpf )";
			} else if (passaporte != null) {
				qry = qry + " and " + " pe.passaporte = :passaporte )";
			} else if (cnpj != null) {
				qry = qry + " and " + " pe.cnpj = :cnpj )";
			} else if (identificacaoEstrangeira != null) {
				qry = qry + " and " + " pe.identificacaoEstrangeira = :identificacaoEstrangeira )";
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

		return new PageIterator<Cte>(Cte.class, filter, qry, "c");
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Cte
	 */
	public static Cte findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Cte.class, pk);
	}

	/**
	 * Retorna o próximo valor do CTE
	 * 
	 * @param broker
	 * @return
	 */
	public static synchronized String getNextCTE(EntityManager em) {
		String qryMaxCAF = "Select c From Cte c Where " + " c.numero = (Select MAX(c2.numero) From " + " Cte c2)";

		Cte cte = QueryUtil.<Cte> getSingleResult(qryMaxCAF, null, em);

		int lastCte = Integer.valueOf(cte.numeroCTF);

		String nextCte = String.valueOf(++lastCte);

		int num = nextCte.length();
		if (num < 6) {
			// completa com zeros a esquerda.
			for (int i = 0; i < (6 - num); i++) {
				nextCte = "0" + nextCte;
			}
		}
		return nextCte;
	}

	public static synchronized String getNextCTE() {
		String qryMaxCAF = "Select c From Cte c Where " + " c.numero = (Select MAX(c2.numero) From " + " Cte c2)";

		Cte cte = QueryUtil.<Cte> getSingleResult(qryMaxCAF, null);

		int lastCte = Integer.valueOf(cte.numeroCTF);

		String nextCte = String.valueOf(++lastCte);

		int num = nextCte.length();
		if (num < 6) {
			// completa com zeros a esquerda.
			for (int i = 0; i < (6 - num); i++) {
				nextCte = "0" + nextCte;
			}
		}
		return nextCte;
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
	 * Retorna o valor da dataUltimaAtualizacao Formatado para dd/mm/yyyy.
	 * 
	 * @return String
	 */
	public String getStringDataUltimaAtualizacaoFormatada() {
		SimpleDateFormat dfDate = new SimpleDateFormat("dd/MM/yyyy");
		String dataFormatada;
		if (getDataUltimaAtualizacao() != null) {
			dataFormatada = dfDate.format(dataUltimaAtualizacao);
		} else {
			dataFormatada = "";
		}
		return dataFormatada;
	}

	/**
	 * getNomeStatus Retorna o nome do status
	 * 
	 * @return String
	 */
	public String getNomeStatus() {
		String nomeStatus = null;
		switch (this.status.intValue()) {
		case Cte.PENDENTE: {
			nomeStatus = "PENDENTE";
			break;
		}
		case Cte.ATIVO: {
			nomeStatus = "ATIVO";
			break;
		}
		case Cte.IRREGULAR: {
			nomeStatus = "IRREGULAR";
			break;
		}
		}

		return nomeStatus;
	}

	public String getColorStatus() {
		String color = null;
		switch (this.status.intValue()) {
		case Cte.PENDENTE: {
			color = "#ffe400";
			break;
		}
		case Cte.ATIVO: {
			color = "#009900";
			break;
		}
		case Cte.IRREGULAR: {
			color = "#b80707";
			break;
		}
		}

		return color;
	}

	public String getImageStatus() {
		String image = null;
		switch (this.status.intValue()) {
		case Cte.PENDENTE: {
			image = "<img src=\"../../core/theme/Default/Icons/button_important_orange.gif\" " + "height=\"12\" width=\"12\">";
			break;
		}
		case Cte.IRREGULAR: {
			image = "<img src=\"../../core/theme/Default/Icons/button_important_red.gif\"" + " height=\"12\" width=\"12\">";
			break;
		}

		}

		return image;
	}

	/**
	 * getDataRevalidacao Retorna a nova data de validade do CTE - usa a data de
	 * registro atual e muda o ano para +1, o mes para março e o dia para o
	 * último dia útil de março
	 * 
	 * @throws FacadeErrorException
	 * @return String
	 */
	public static Date getDataRevalidacao(Date dataValidade) throws FacadeErrorException {
		Calendar calendar = Calendar.getInstance();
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
	 * getDataProximaRevalidacao Retorna a data da proxima revalidacao do CTE
	 * (proximo último dia útil de março) considerando a data atual
	 * 
	 * @throws FacadeErrorException
	 * @return String
	 */
	public static String getDataProximaRevalidacao() throws FacadeErrorException {
		Date dataRevalidacao = null;
		Date dataAtual = new Date();
		SimpleDateFormat dfDate = new SimpleDateFormat("dd/MM/yyyy");

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(dataAtual);
		if (calendar.get(Calendar.MONTH) > Calendar.MARCH) {
			calendar.add(Calendar.YEAR, 1);
		}
		calendar.set(Calendar.MONTH, Calendar.MARCH);
		calendar.set(Calendar.DAY_OF_MONTH, 31);
		if (calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
			calendar.set(Calendar.DAY_OF_MONTH, 29);
		} else if (calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
			calendar.set(Calendar.DAY_OF_MONTH, 30);
		}
		dataRevalidacao = calendar.getTime();
		return dfDate.format(dataRevalidacao);
	}

	/**
	 * 
	 * @return
	 * 
	 *         Todo: TIRAR REGRA DE APRESENTACAO DESSE METODO
	 */
	public String getTodosAprovados() {
		boolean aprovados = true;

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkCte", this.pkCte);
		Iterator<CTEDocumento> iDocumentos = QueryUtil.<CTEDocumento> getResultListFromNamedQuery("Cte.getTodosAprovados", criteria).listIterator();
		while (iDocumentos.hasNext()) {
			CTEDocumento documento = iDocumentos.next();
			if (documento.getStatus() == CTEDocumento.PENDENTE) {
				aprovados = false;
			}
		}
		if (aprovados) {
			return "<script>document.getElementById(\"btnAprovar\").disabled = false;</script>";
		} else {
			return "<script>document.getElementById(\"btnAprovar\").disabled = true;</script>";
		}
	}

	/**
	 * Apaga todas as atividades associadas a esse CTE
	 * 
	 * Todo: DEVE FICAR NO FACADE
	 */
	public void removeAtividades(EntityManager em) {

		String qry = "Delete From CteAtividadePotencialmentePoluidora cta Where cta.cte.pkCte = :fkCte";
		Map<String, Object> map = new HashMap<String, Object>();

		map.put("fkCte", this.pkCte);
		Query query = QueryBuilder.buildQuery(qry, map, em);
		query.executeUpdate();
	}

	/**
	 * Verifica se existe cobranca para o periodo informado, de acordo com a
	 * data de solicitacao do CTE
	 * 
	 * @param ano
	 * @param trimestre
	 * @return Boolean
	 */
	public Boolean hasBoleto(Integer ano, Integer trimestre) throws FacadeInfoException {
		Date dataReferencia = new Date();
		Date dataRegistro = this.getDataRegistro();

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(dataReferencia);

		calendar.set(Calendar.YEAR, ano);
		calendar.set(Calendar.MONTH, CalendarioUtil.getUltimoMesTrimestre(trimestre));
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		dataReferencia = calendar.getTime();
		dataReferencia = CalendarioUtil.getUltimoDiaUtil(dataReferencia);

		if (dataRegistro.before(dataReferencia)) {
			return true;
		}
		return false;
	}

	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	public Date getDataUltimaAtualizacao() {
		return dataUltimaAtualizacao;
	}

	public void setDataUltimaAtualizacao(Date dataUltimaAtualizacao) {
		this.dataUltimaAtualizacao = dataUltimaAtualizacao;
	}

	/**
	 * Este método retorna os CTEs que tiveram a sua data de validade
	 * ultrapassada de acordo com a data atual
	 * 
	 * @return Iterator
	 */
	public static Iterator<Cte> getCTEsVencidos() {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String dataAtual = sdf.format(new Date());

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("status", Cte.ATIVO);
		criteria.put("dataValidade", dataAtual);
		return QueryUtil.<Cte> getResultListFromNamedQuery("findAllCteByStatusAndDataValidade", criteria).listIterator();
	}

	/**
	 * Este método é responsável por retornar se o Cte está regular em relação
	 * ao seu vencimento
	 * 
	 * @return Boolean
	 */
	public Boolean isRegularVencimento() throws FacadeInfoException {
		Date dataAtual = new Date();
		if (dataAtual.after(dataValidade)) {
			return false;
		}
		return true;
	}

	/**
	 * Este método é responsável por retornar se o Cte está regular em relação
	 * ao pagamento.
	 * 
	 * @return Boolean
	 */
	public Boolean isRegularPagamento() throws FacadeInfoException {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("status", PagamentoCTE.ATRASADO);
		criteria.put("fkCte", this.pkCte);
		Iterator<PagamentoCTE> iPagamentos = QueryUtil.<PagamentoCTE> getResultListFromNamedQuery("findAllPagamentoCteByStatusAndCte", criteria).listIterator();
		if (iPagamentos.hasNext()) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * Este método é responsável por retornar todos os CTEs cujo status seja
	 * igual a "IRREGULAR"
	 * 
	 * @return Iterator
	 */
	public static Iterator<Cte> getCTEsIrregulares() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("status", Cte.IRREGULAR);
		return QueryUtil.<Cte> getResultListFromNamedQuery("findAllCteByStatus", criteria).listIterator();
	}

	/**
	 * Este método é responsável por retornar todos os pagamentos do Cte cujo
	 * status esteja atrasado.
	 * 
	 * @return Iterator
	 */
	public Iterator<PagamentoCTE> getPagamentosCTEAtrasados() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("status", PagamentoCTE.ATRASADO);
		criteria.put("fkCte", this.pkCte);
		return QueryUtil.<PagamentoCTE> getResultListFromNamedQuery("findAllPagamentoCteByStatusAndCte", criteria).listIterator();

	}

	public Iterator<CTEDocumento> getDocumentosCTEPendentes() {
		return CTEDocumento.findByCteAndStatus(this, CTEDocumento.PENDENTE);
	}

	public static Cte findByCodigoSeguranca(String codigo) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("codigoSeguranca", codigo);
		return QueryUtil.getSingleResultFromNamedQuery("findCteByCodigoSeguranca", criteria);
	}

	public static Cte findByPessoa(Integer pkPessoa) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkPessoa", pkPessoa);
		return QueryUtil.getSingleResultFromNamedQuery("findCteByPessoa", map);
	}

}

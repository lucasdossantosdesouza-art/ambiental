package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.florestal.util.ConversaoReposicaoUtil;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.TextRandom;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade CarimboEletronico.
 * </p>
 * <p>
 * Project: CFLORESTAL - Sistema de Controle Florestal. SEMARH - Sistema de
 * Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa um carimbo eletronico de controle de
 * produto florestal .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Danilo Mota, Ronaldo Florence, Weber Souza
 * @version 1.0
 * @see Entidade
 * @see DocumentoReposicao
 * @see CarimboProduto
 * @see Entidade
 * @see DocumentoProducao
 */
@Entity
@Table(name = "f_CarimboEletronico")
@NamedQueries( {
		@NamedQuery(name = "CarimboEletronico.getCarimbosProdutos", query = "Select cp From CarimboProduto cp Where cp.carimboEletronico.pkCarimboEletronico = :pkCarimboEletronico"),
		@NamedQuery(name = "findCarimboEletronicoByCodigoSeguranca", query = "Select ce From CarimboEletronico ce Where ce.codigoSeguranca = :codigoSeguranca"),
		@NamedQuery(name = "findAllCarimboEletronicoByDataEmissao", query = "Select ce From CarimboEletronico ce Where ce.documentoProducao.pessoa.pkPessoa = :pkEntidade"
				+ " And ce.dataEmissaoNotaFiscal >= :dataInicial And ce.dataEmissaoNotaFiscal <=:dataFinal") })
public class CarimboEletronico implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5852540731338845452L;

	/**
	 * Esse campo representa a chave primária da entidade.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkCarimboEletronico;

	/**
	 * Esse campo representa o código de segurança do carimbo eletronico.
	 */
	@Column(length = 24)
	private String codigoSeguranca;

	/**
	 * Esse campo representa o número da nota fiscal.
	 */
	@Column(length = 20)
	private String notaFiscal;

	/**
	 * Esse campo representa a data de emissão da nota fiscal.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEmissaoNotaFiscal;

	/**
	 * Esse campo representa o status da nota fiscal (livre ou usada).
	 */
	@Enumerated(EnumType.ORDINAL)
	private StatusNotaFiscal statusNotaFiscal;

	/**
	 * Esse campo representa a data de emissão do carimbo eletrônico.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEmissao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = DocumentoReposicao.class)
	@JoinColumn(name = "fkDocumentoReposicao")
	private DocumentoReposicao documentoReposicao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa entidadeDestinatario;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = DocumentoProducao.class)
	@JoinColumn(name = "fkDocumentoProducao")
	private DocumentoProducao documentoProducao;

	public enum Status {
		Pendente, Aprovado, Cancelado, Bloqueado, Recebido
	}

	public enum StatusNotaFiscal {
		Livre, Usada
	}

	private Integer impressao;

	private Status status;

	/**
	 * Retorna o valor do codigoSeguranca.
	 * 
	 * @return String
	 */
	public String getCodigoSeguranca() {
		return this.codigoSeguranca;
	}

	/**
	 * Define o valor do atributo codigoSeguranca.
	 * 
	 * @param codigoSeguranca
	 *            String
	 */
	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	/**
	 * Retorna o valor do notaFiscal.
	 * 
	 * @return String
	 */
	public String getNotaFiscal() {
		return this.notaFiscal;
	}

	/**
	 * Define o valor do atributo notaFiscal.
	 * 
	 * @param notaFiscal
	 *            String
	 */
	public void setNotaFiscal(String notaFiscal) {
		this.notaFiscal = notaFiscal;
	}

	/**
	 * Retorna o valor do dataEmissaoNotaFiscal.
	 * 
	 * @return String
	 */
	public Date getDataEmissaoNotaFiscal() {
		return this.dataEmissaoNotaFiscal;
	}

	/**
	 * Define o valor do atributo dataEmissaoNotaFiscal.
	 * 
	 * @param dataEmissaoNotaFiscal
	 *            String
	 */
	public void setDataEmissaoNotaFiscal(Date dataEmissaoNotaFiscal) {
		this.dataEmissaoNotaFiscal = dataEmissaoNotaFiscal;
	}

	/**
	 * Retorna o valor do dataEmissao.
	 * 
	 * @return String
	 */
	public Date getDataEmissao() {
		return this.dataEmissao;
	}

	/**
	 * Define o valor do atributo dataEmissao.
	 * 
	 * @param dataEmissao
	 *            String
	 */
	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	/**
	 * Retorna o valor do pkCarimboEletronico.
	 * 
	 * @return Integer
	 */
	public Integer getPkCarimboEletronico() {
		return this.pkCarimboEletronico;
	}

	/**
	 * Define o valor do atributo pkCarimboEletronico.
	 * 
	 * @param pkCarimboEletronico
	 *            Integer
	 */
	public void setPkCarimboEletronico(Integer pkCarimboEletronico) {
		this.pkCarimboEletronico = pkCarimboEletronico;
	}

	/**
	 * Define o valor do atributo/objeto documentoReposicao.
	 * 
	 * @param documentoReposicao
	 *            DocumentoReposicao
	 */
	public void setDocumentoReposicao(DocumentoReposicao documentoReposicao) {
		this.documentoReposicao = documentoReposicao;
	}

	/**
	 * Retorna o valor do objeto documentoReposicao.
	 * 
	 * @return DocumentoReposicao
	 */
	public DocumentoReposicao getDocumentoReposicao() {
		return this.documentoReposicao;
	}

	/**
	 * Define o valor do atributo/objeto documentoProducao.
	 * 
	 * @param documentoProducao
	 *            DocumentoProducao
	 */
	public void setDocumentoProducao(DocumentoProducao documentoProducao) {
		this.documentoProducao = documentoProducao;
	}

	/**
	 * Retorna o valor do objeto documentoProducao.
	 * 
	 * @return DocumentoProducao
	 */
	public DocumentoProducao getDocumentoProducao() {
		return this.documentoProducao;
	}

	public Pessoa getEntidadeDestinatario() {
		return entidadeDestinatario;
	}

	public Integer getImpressao() {
		return impressao;
	}

	public Status getStatus() {
		return status;
	}

	public StatusNotaFiscal getStatusNotaFiscal() {
		return statusNotaFiscal;
	}

	/**
	 * Retorna o resultado da coleção de CarimboProduto.
	 * 
	 * @return Integer
	 */
	public Iterator<CarimboProduto> getCarimboProdutos() {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("pkCarimboEletronico", this.pkCarimboEletronico);
		return QueryUtil.<CarimboProduto> getResultListFromNamedQuery(
				"CarimboEletronico.getCarimbosProdutos", map).listIterator();
	}

	public void setEntidadeDestinatario(Pessoa entidadeDestinatario) {
		this.entidadeDestinatario = entidadeDestinatario;
	}

	public void setImpressao(Integer impressao) {
		this.impressao = impressao;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public void setStatusNotaFiscal(StatusNotaFiscal statusNotaFiscal) {
		this.statusNotaFiscal = statusNotaFiscal;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {

		return "codigoSeguranca = [" + this.codigoSeguranca
				+ "], notaFiscal = [" + this.notaFiscal
				+ "], dataEmissaoNotaFiscal = [" + this.dataEmissaoNotaFiscal
				+ "], dataEmissao = [" + this.dataEmissao
				+ "], pkCarimboEletronico = [" + this.pkCarimboEletronico + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<CarimboEletronico> findAll() {
		String order[] = { "codigoSeguranca" };
		return QueryUtil.findAll(CarimboEletronico.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CarimboEletronico
	 */
	public static CarimboEletronico findByPrimaryKey(Integer pk) {
		return QueryUtil.find(CarimboEletronico.class, pk);
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return CarimboEletronico
	 */
	public static CarimboEletronico findByCodigoSeguranca(String codigo) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("codigoSeguranca", codigo);
		return QueryUtil.getSingleResultFromNamedQuery(
				"findCarimboEletronicoByCodigoSeguranca", map);
	}

	/**
	 * Retorna o objeto desta classe pelo Remetente mais a nota fiscal.
	 * 
	 * @param cpfCnpj
	 *            String cpf ou cnpj da entidade emitente
	 * @param notaFiscal
	 *            String numero da nota fiscal emitida
	 * @return CarimboEletronico carimbo correspondente
	 */
	public static CarimboEletronico findByNotaFiscal(String cpfCnpj,
			String notaFiscal) {
		/**
		 * Encontra a Entidade
		 */
		Pessoa remetente = Pessoa.getPessoaByIdentificacao(cpfCnpj);
		if (remetente == null) {
			return null;
		} else {

			Map<String, Object> mainCriteria = new HashMap<String, Object>();
			mainCriteria.put("notaFiscal", notaFiscal);
			mainCriteria.put("documentoProducao.entidade.pkEntidade", remetente
					.getPkPessoa());

			return QueryUtil.<CarimboEletronico> find(CarimboEletronico.class,
					mainCriteria);

		}
	}

	private static int getDigitoRandom() {
		int y = 0 + (int) (Math.random() * 9);
		return y;
	}

	/**
	 * Valida se o código de segurança está válido com base na expressão e se
	 * existe um carimbo registrado para o código.
	 * 
	 * @param codigoSeguranca
	 *            String
	 * @return boolean
	 */
	public static boolean validaCodigoSeguranca(String codigoSeguranca) {
		/**
		 * primeira validação da expressao
		 */
		if (!CarimboEletronico.checkCodigoSeguranca(codigoSeguranca)) {
			return false;
		}
		/**
		 * segunda validação, verifiando se existe na base de dados
		 */
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("codigoSeguranca", codigoSeguranca);
		CarimboEletronico carimboEletronico = QueryUtil.find(
				CarimboEletronico.class, criteria);
		return carimboEletronico == null;
	}

	/**
	 * Valida o código de segurança de acordo a expressão de validação
	 * 
	 * @param codigoSeguranca
	 *            String
	 * @return boolean
	 */
	public static boolean checkCodigoSeguranca(String codigoSeguranca) {
		try {
			// java.lang.System.out.println(codigoSeguranca.length());
			if (codigoSeguranca.length() != 16) {
				return false;
			}
			String[] digito = codigoSeguranca.split("");
			/**
			 * Função de Validação
			 */
			int X = Integer.parseInt(digito[1]);

			int Y = Integer.parseInt(digito[5]);
			int K = Integer.parseInt(digito[8]);
			int Z = Integer.parseInt(digito[12]);

			int R = Integer.parseInt(digito[16]);

			int iR = Math.abs((X - Y * K) + Z);
			int R2 = Integer.parseInt(String.valueOf(iR).substring(0, 1));
			return R == R2;
		} catch (NumberFormatException ex) {
			ex.printStackTrace();
			return false;
		}
	}

	public static String gerarCodigoSeguranca() throws Exception {
		String codigo = null;
		try {
			/**
			 * Gera array com GUID de 16 posições
			 */
			String guid = null;

			TextRandom randPassowrd = new TextRandom(15, // tamanho
					false, // permite duplicar caracteres
					false, // permite misturar maiusculas e minúsculas
					TextRandom.IS_ALPHANUM);
			guid = randPassowrd.getNewPassword();
			String[] digito = guid.split("");

			// (X-Y*K)/Z = R
			/**
			 * Função de Validação
			 */
			int X = getDigitoRandom();
			int Y = getDigitoRandom();
			int K = getDigitoRandom();
			int Z = getDigitoRandom();
			int R = Math.abs((X - Y * K) + Z);

			/**
			 * Modifica posições chave
			 */
			digito[0] = String.valueOf(X); // 1º
			digito[4] = String.valueOf(Y); // 5º
			digito[7] = String.valueOf(K); // 8º
			digito[11] = String.valueOf(Z); // 12º
			digito[15] = String.valueOf(R).substring(0, 1); // 16ª

			codigo = "";
			for (int i = 0; i < digito.length; i++) {
				codigo += digito[i];
			}
			return codigo;
		} catch (Exception ex) {
			throw ex;
		}
	}

	public Double getQuantidadeTotalProdutos(Unidade unidade) {
		double total = 0.0d;
		Iterator<CarimboProduto> iProdutos = this.getCarimboProdutos();
		while (iProdutos.hasNext()) {
			CarimboProduto cProduto = iProdutos.next();
			// verifica se a unidade do produto é igual ao parametro
			if (cProduto.getUnidade().getPkUnidade().equals(
					unidade.getPkUnidade())) {
				total += cProduto.getQuantidade();
			} else {
				/**
				 * Pega a unidade M3
				 */
				Map<String, Object> criteria = new HashMap<String, Object>();
				criteria.put("simbolo", "M3");
				Unidade unidadeDestino = QueryUtil
						.find(Unidade.class, criteria);

				total += ConversaoReposicaoUtil.converter(
						cProduto.getProduto(), cProduto.getUnidade(), cProduto
								.getProduto(), unidadeDestino, cProduto
								.getQuantidade());
			}
		}
		return total;
	}

	/**
	 * Retorna uma colecao de objetos desta classe pelo Remetente, mais um
	 * periodo.
	 * 
	 * @param cpfCnpj
	 *            String cpf ou cnpj da entidade emitente
	 * @param dataInicial
	 *            String data inicial do periodo
	 * @param dataFinal
	 *            String data final do periodo
	 * @return Collection colecao de carimbos correspondentes
	 */
	// NÃO DEVERIA DESCONSIDERAR OS CANCELADOS?
	public static Iterator<CarimboEletronico> findByRemetentePeriodo(
			Integer fkRemetente, Date dataInicial, Date dataFinal) {

		Map<String, Object> mainCriteria = new HashMap<String, Object>();
		mainCriteria.put("pkEntidade", fkRemetente);

		mainCriteria.put("dataInicial", dataInicial);
		mainCriteria.put("dataFinal", dataFinal);

		return QueryUtil.<CarimboEletronico> getResultListFromNamedQuery(
				"findAllCarimboEletronicoByDataEmissao", mainCriteria)
				.listIterator();

	}

	public static CarimboEletronico findByNotaFiscalStatusNotaFiscalEntidadeDocumentoProducao(
			String notaFiscal, StatusNotaFiscal status, Pessoa pessoa) {
		Map<String, Object> nCriteria = new HashMap<String, Object>();
		nCriteria.put("notaFiscal", notaFiscal);
		nCriteria.put("statusNotaFiscal", StatusNotaFiscal.Usada.ordinal());
		nCriteria
				.put("documentoProducao.pessoa.pkPessoa", pessoa.getPkPessoa());
		return QueryUtil.find(CarimboEletronico.class, nCriteria);
	}

	public static PageIterator<CarimboEletronico> findAll(Filter filter) {
		return new PageIterator<CarimboEletronico>(CarimboEletronico.class,
				filter);
	}

}

package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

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

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade TMF.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a taxa cobrada sobre a Movimentação de
 * Produtos e Sub-Produtos Florestais. Ela é emitida a cada nota fiscal para
 * transporte. .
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
 * @see ProdutoTMF
 * @see Caf
 * @see Caf
 * @see DescontoTMF
 */

@Entity
@Table(name = "f_TMF")
@NamedQueries( {
		@NamedQuery(name = "findTMFByApuracao", query = "Select tm From TMF tm "
				+ " Where tm.apuracao.pkApuracao = :fkApuracao"),
		@NamedQuery(name = "findTMFByRemetenteNumeroNotaFiscalStatusImpressao", query = "Select tm From TMF tm "
				+ " Where tm.remetente.pkCaf = :fkRemetente"
				+ " AND tm.numeroNotaFiscal =:numeroNotaFiscal"
				+ " AND tm.statusImpressao =:statusImpressao"),
		@NamedQuery(name = "findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressaoAndPkTMF", query = "Select tmf From TMF tmf "
				+ " Where tmf.remetente.pkCaf = :fkRemetente and tmf.numeroNotaFiscal LIKE concat(concat('%',:numeroNotaFiscal),'%')"
				+ "and tmf.statusImpressao <> :statusImpressao and tmf.pkTMF <> :pkTMF"),
		@NamedQuery(name = "findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressao", query = "Select tmf From TMF tmf "
				+ " Where tmf.remetente.pkCaf = :fkRemetente and tmf.numeroNotaFiscal LIKE concat(concat('%',:numeroNotaFiscal),'%')"
				+ "and tmf.statusImpressao <> :statusImpressao"),
		@NamedQuery(name = "TMF.getProdutos", query = "Select pt From ProdutoTMF pt Where pt.tMF.pkTMF = :fkTMF"),
		@NamedQuery(name = "findAllTMFByTipoPagamentoAndPeriodoAndDestinatario", query = "Select t From TMF t Where t.destinatario.pkCaf = :fkDestinatario"
				+ " And t.dataNotaFiscal >= :dataInicio"
				+ " And t.dataNotaFiscal <= :dataFim"
				+ " And t.tipoPagamento = :tipoPagamento"),

})
public class TMF implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2779039646599655586L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkTMF;

	/**
	 * .
	 */
	private String numeroNotaFiscal;

	/**
	 * .
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataNotaFiscal;
	/**
	 * Valor total de produtos para emissão da TMF.
	 */
	private Double valorTotalProdutos;
	/**
	 * Valor total do desconto para emissão da TMF.
	 */
	private Double valorTotalDesconto;
	/**
	 * Valor devido a ser pago nessa TMF.
	 */
	private Double valorDevido;
	/**
	 * Data da emissão da TMF.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEmissao;
	/**
	 * Data da impressão do DAEMS dessa TMF.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataImpressao;
	/**
	 * Status da impressao da TMF.
	 */
	@Enumerated(EnumType.ORDINAL)
	private StatusImpressao statusImpressao;

	/**
	 * ENUM do Status de Impressao
	 * 
	 * @author Ronaldo
	 * 
	 */
	public enum StatusImpressao {
		PENDENTE("Pendente"), AUTORIZADO_REMETENTE("Autorizado pelo Remetente"), IMPRESSO_DESTINATARIO(
				"Impresso Pelo Destinatário"), IMPRESSO_REMETENTE("Impresso Pelo Remetente"), CANCELADA(
				"Cancelada");

		private final String nome;

		private StatusImpressao(String nome) {
			this.nome = nome;
		}

		public String getNome() {
			return this.nome;
		}
	}

	/**
	 * Status do pagamento da TMF.
	 */
	@Enumerated(EnumType.ORDINAL)
	private StatusPagamento statusPagamento;

	/**
	 * ENUM do Status de Pagamento
	 * 
	 * @author Ronaldo
	 * 
	 */
	public enum StatusPagamento {
		NAO_PAGO("Não Pago"), PAGO("Pago"), NAO_INFORMADO("Não Informado"), PAGO_DUPLICIDADE("Pagamento em duplicidade");

		private final String nome;

		private StatusPagamento(String nome) {
			this.nome = nome;
		}

		public String getNome() {
			return this.nome;
		}
	}

	@Enumerated(EnumType.ORDINAL)
	private StatusEntrega statusEntrega = StatusEntrega.Pendente;

	public enum StatusEntrega {
		Pendente, Entregue, Denunciado, Confirmado, Cancelado
	};

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Caf.class)
	@JoinColumn(name = "fkDestinatario")
	private Caf destinatario;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Caf.class)
	@JoinColumn(name = "fkRemetente")
	private Caf remetente;
	/**
	 * Define o objeto de referencia.
	 */

	@ManyToOne(targetEntity = Caf.class)
	@JoinColumn(name = "fkEmissor")
	private Caf emissor;
	/**
	 * Representa se o registro bloqueado ou não para impressão.
	 */
	@Enumerated(EnumType.ORDINAL)
	private StatusBloqueio statusBloqueio;

	public enum StatusBloqueio {
		Desbloqueada, Bloqueada
	}

	/**
	 * Representa o numero da DAEMS paga pelo contribuinte.
	 */
	private String numeroDAEMS;
	/**
	 * Representa a data de pagamento da DAEMS.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPagamento;
	/**
	 * Representa o valor paga na DAEMS.
	 */
	private Double valorPago;

	/**
	 * Representa a TMF original ou a TMF ajustada.
	 */
	@ManyToOne(targetEntity = TMF.class)
	@JoinColumn(name = "fkTmf")
	private TMF tmf;
	/**
	 * Representa se a TMF é a original ou a ajustada.
	 */
	private Integer tipoTMF;
	/**
	 * TMF original.
	 */
	public static final int ORIGINAL = 0;
	/**
	 * TMF ajustada.
	 */
	public static final int AJUSTADA = 1;

	/**
	 * Representa a forma de pagamento dessa TMF, se pos paga ou a vista
	 */
	private Integer tipoPagamento;

	public static final int A_VISTA = 1;

	/**
	 * TMF pos pagamento.
	 */
	public static final int POS_PAGA = 2;
	/**
	 * TMF apurada significa que uma apuracao ja foi gerada para essa TMF
	 */
	public static final int APURADA = 3;

	/**
	 * Entidade que representa a TMF de apuracao caso essa seja uma TMF pos paga
	 */
	@ManyToOne(targetEntity = Apuracao.class)
	@JoinColumn(name = "fkApuracao")
	private Apuracao apuracao;

	@ManyToOne(targetEntity = DocumentoProducao.class)
	@JoinColumn(name = "fkDocumentoProducao")
	private DocumentoProducao documentoProducao;

	public DocumentoProducao getDocumentoProducao() {
		return documentoProducao;
	}

	public void setDocumentoProducao(DocumentoProducao documentoProducao) {
		this.documentoProducao = documentoProducao;
	}

	public DocumentoReposicao getDocumentoReposicao() {
		return documentoReposicao;
	}

	public void setDocumentoReposicao(DocumentoReposicao documentoReposicao) {
		this.documentoReposicao = documentoReposicao;
	}

	@ManyToOne(targetEntity = DocumentoReposicao.class)
	@JoinColumn(name = "fkDocumentoReposicao")
	private DocumentoReposicao documentoReposicao;

	/**
	 * Retorna o valor do pkTMF.
	 * 
	 * @return Integer
	 */
	public Integer getPkTMF() {
		return this.pkTMF;
	}

	/**
	 * Define o valor do atributo pkTMF.
	 * 
	 * @param pkTMF
	 *            Integer
	 */
	public void setPkTMF(Integer pkTMF) {
		this.pkTMF = pkTMF;
	}

	/**
	 * Retorna o valor do numeroNotaFiscal.
	 * 
	 * @return String
	 */
	public String getNumeroNotaFiscal() {
		return this.numeroNotaFiscal;
	}

	/**
	 * Retorna o valor do numeroNotaFiscal considerando apenas os 12 ultimos
	 * caracteres.
	 * 
	 * @return String
	 */
	public String getNumeroNotaFiscalSimplificado() {
		return this.numeroNotaFiscal.substring(8, 20);
	}

	/**
	 * Define o valor do atributo numeroNotaFiscal.
	 * 
	 * @param numeroNotaFiscal
	 *            String
	 */
	public void setNumeroNotaFiscal(String numeroNotaFiscal) {
		this.numeroNotaFiscal = numeroNotaFiscal;
	}

	/**
	 * Retorna o valor do dataNotaFiscal.
	 * 
	 * @return String
	 */
	public Date getDataNotaFiscal() {
		return this.dataNotaFiscal;
	}

	/**
	 * Define o valor do atributo dataNotaFiscal.
	 * 
	 * @param dataNotaFiscal
	 *            String
	 */
	public void setDataNotaFiscal(Date dataNotaFiscal) {
		this.dataNotaFiscal = dataNotaFiscal;
	}

	/**
	 * Retorna o valor do valorTotalProdutos.
	 * 
	 * @return Double
	 */
	public Double getValorTotalProdutos() {
		return this.valorTotalProdutos;
	}

	/**
	 * Define o valor do atributo valorTotalProdutos.
	 * 
	 * @param valorTotalProdutos
	 *            Double
	 */
	public void setValorTotalProdutos(Double valorTotalProdutos) {
		this.valorTotalProdutos = valorTotalProdutos;
	}

	/**
	 * Retorna o valor do valorTotalDesconto.
	 * 
	 * @return Double
	 */
	public Double getValorTotalDesconto() {
		return this.valorTotalDesconto;
	}

	/**
	 * Define o valor do atributo valorTotalDesconto.
	 * 
	 * @param valorTotalDesconto
	 *            Double
	 */
	public void setValorTotalDesconto(Double valorTotalDesconto) {
		this.valorTotalDesconto = valorTotalDesconto;
	}

	/**
	 * Retorna o valor do valorDevido.
	 * 
	 * @return Double
	 */
	public Double getValorDevido() {
		return this.valorDevido;
	}

	/**
	 * Define o valor do atributo valorDevido.
	 * 
	 * @param valorDevido
	 *            Double
	 */
	public void setValorDevido(Double valorDevido) {
		this.valorDevido = valorDevido;
	}

	/**
	 * Retorna o valor do dataImpressao.
	 * 
	 * @return Date
	 */
	public Date getDataImpressao() {
		return this.dataImpressao;
	}

	/**
	 * Define o valor do atributo dataImpressao.
	 * 
	 * @param dataImpressao
	 *            Date
	 */
	public void setDataImpressao(Date dataImpressao) {
		this.dataImpressao = dataImpressao;
	}

	/**
	 * Retorna o valor do statusImpressao.
	 * 
	 * @return Integer
	 */
	public StatusImpressao getStatusImpressao() {
		return this.statusImpressao;
	}

	/**
	 * Define o valor do atributo statusImpressao.
	 * 
	 * @param statusImpressao
	 *            Integer
	 */
	public void setStatusImpressao(StatusImpressao statusImpressao) {
		this.statusImpressao = statusImpressao;
	}

	/**
	 * Retorna o valor do statusPagamento.
	 * 
	 * @return Integer
	 */
	public StatusPagamento getStatusPagamento() {
		return this.statusPagamento;
	}

	/**
	 * Define o valor do atributo statusPagamento.
	 * 
	 * @param statusPagamento
	 *            Integer
	 */
	public void setStatusPagamento(StatusPagamento statusPagamento) {
		this.statusPagamento = statusPagamento;
	}

	/**
	 * Define o valor do atributo/objeto destinatario.
	 * 
	 * @param destinatario
	 *            Caf
	 */
	public void setRemetente(Caf remetente) {
		this.remetente = remetente;
	}

	/**
	 * Retorna o valor do objeto destinatario.
	 * 
	 * @return Caf
	 */
	public Caf getRemetente() {
		return this.remetente;
	}

	/**
	 * Define o valor do atributo/objeto destinatario.
	 * 
	 * @param destinatario
	 *            Caf
	 */
	public void setDestinatario(Caf destinatario) {
		this.destinatario = destinatario;
	}

	/**
	 * Retorna o valor do objeto destinatario.
	 * 
	 * @return Caf
	 */
	public Caf getDestinatario() {
		return this.destinatario;
	}

	/**
	 * Retorna o valor do objeto statusBloqueado.
	 * 
	 * @return Integer
	 */
	public StatusBloqueio getStatusBloqueio() {
		return statusBloqueio;
	}

	/**
	 * Define o valor do atributo statusBloqueado.
	 * 
	 * @param Integer
	 *            statusBloqueado
	 */
	public void setStatusBloqueio(StatusBloqueio statusBloqueio) {
		this.statusBloqueio = statusBloqueio;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkTMF = [" + this.pkTMF + "], numeroNotaFiscal = [" + this.numeroNotaFiscal
				+ "], dataNotaFiscal = [" + this.dataNotaFiscal + "], valorTotalProdutos = ["
				+ this.valorTotalProdutos + "], valorTotalDesconto = [" + this.valorTotalDesconto
				+ "], valorDevido = [" + this.valorDevido + "], dataImpressao = ["
				+ this.dataImpressao + "], statusImpressao = [" + this.statusImpressao + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */

	public Date getDataEmissao() {
		return dataEmissao;
	}

	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	public Caf getEmissor() {
		return emissor;
	}

	public void setEmissor(Caf emissor) {
		this.emissor = emissor;
	}

	public String formatarNumero() {
		Integer numero = new Integer(this.numeroNotaFiscal);
		return numero.toString();
	}

	/**
	 * Retorna a data de pagamento da DAEMS.
	 * 
	 * @return String
	 */
	public Date getDataPagamento() {
		return dataPagamento;
	}

	/**
	 * Define a data de pagamento da DAEMS.
	 * 
	 * @param dataPagamento
	 *            String
	 */
	public void setDataPagamento(Date dataPagamento) {
		this.dataPagamento = dataPagamento;
	}

	/**
	 * Retorna o numero de identificacao da DAEMS.
	 * 
	 * @return String
	 */
	public String getNumeroDAEMS() {
		return numeroDAEMS;
	}

	/**
	 * Define o numero de identificacao da DAEMS.
	 * 
	 * @param numeroDAEMS
	 *            String
	 */
	public void setNumeroDAEMS(String numeroDAEMS) {
		this.numeroDAEMS = numeroDAEMS;
	}

	/**
	 * Retorna o valor pago da DAEMS.
	 * 
	 * @return String
	 */
	public Double getValorPago() {
		return valorPago;
	}

	/**
	 * Define o valor pago na DAEMS.
	 * 
	 * @param valorPago
	 *            String
	 */
	public void setValorPago(Double valorPago) {
		this.valorPago = valorPago;
	}

	public Integer getTipoTMF() {
		return tipoTMF;
	}

	public void setTipoTMF(Integer tipoTMF) {
		this.tipoTMF = tipoTMF;
	}

	public TMF getTmf() {
		return tmf;
	}

	public void setTmf(TMF tmf) {
		this.tmf = tmf;
	}

	public void setStatusEntrega(StatusEntrega statusEntrega) {
		this.statusEntrega = statusEntrega;
	}

	public StatusEntrega getStatusEntrega() {
		return statusEntrega;
	}

	public void setTipoPagamento(Integer tipoPagamento) {
		this.tipoPagamento = tipoPagamento;
	}

	public Integer getTipoPagamento() {
		return tipoPagamento;
	}

	public void setApuracao(Apuracao apuracao) {
		this.apuracao = apuracao;
	}

	public Apuracao getApuracao() {
		return apuracao;
	}

	public static Iterator<TMF> findAll() {
		String order[] = { "numeroNotaFiscal" };
		return QueryUtil.<TMF> findAll(TMF.class, order).listIterator();
	}

	public Iterator<ProdutoTMF> getProdutos() {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkTMF", this.pkTMF);
		return QueryUtil.<ProdutoTMF> getResultListFromNamedQuery("TMF.getProdutos", criteria)
				.listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<TMF> findAll(Filter filter) {
		String qry = "Select tm From TMF tm ";
		boolean where = false;

		Map<String, FilterCriteria> parameters = filter.getParameters();
		FilterCriteria idRem = null;
		FilterCriteria idDes = null;
		Pessoa remetente = null;
		Pessoa destinatario = null;

		/**
		 * caso localize pelo remetente
		 */
		if (parameters.containsKey("cpfRem") && !parameters.get("cpfRem").equals("")) {
			idRem = parameters.get("cpfRem");
			remetente = PessoaFisica.findByIdentificacao(idRem.getValue().toString());
			parameters.remove("cpfRem");
		} else if (parameters.containsKey("passaporteRem")
				&& !parameters.get("passaporteRem").equals("")) {
			idRem = parameters.get("passaporteRem");
			remetente = PessoaFisica.findByIdentificacao(idRem.getValue().toString());
			parameters.remove("passaporteRem");
		} else if (parameters.containsKey("cnpjRem") && !parameters.get("cnpjRem").equals("")) {
			idRem = parameters.get("cnpjRem");
			remetente = PessoaJuridica.findByIdentificacao(idRem.getValue().toString());
			parameters.remove("cnpjRem");
		} else if (parameters.containsKey("identificacaoEstrangeiraRem")
				&& !parameters.get("identificacaoEstrangeiraRem").equals("")) {
			idRem = parameters.get("identificacaoEstrangeiraRem");
			remetente = PessoaJuridica.findByIdentificacao(idRem.getValue().toString());
			parameters.remove("identificacaoEstrangeiraRem");
		}
		if (remetente != null && remetente.getCaf() != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.remetente.pkCaf = :fkRemetente ";
			FilterCriteria filterCriteria = new FilterCriteria();
			filterCriteria.setField("fkRemetente");
			filterCriteria.setValue(remetente.getCaf().getPkCaf());
			filter.getParameters().put("fkRemetente", filterCriteria);
		} else if (idRem != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.remetente is null ";
		}

		/**
		 * caso localize pelo destinatario
		 */
		if (parameters.containsKey("cpfDes") && !parameters.get("cpfDes").equals("")) {
			idDes = parameters.get("cpfDes");
			destinatario = PessoaFisica.findByIdentificacao(idDes.getValue().toString());
			parameters.remove("cpfDes");
		} else if (parameters.containsKey("passaporteDes")
				&& !parameters.get("passaporteDes").equals("")) {
			idDes = parameters.get("passaporteDes");
			destinatario = PessoaFisica.findByIdentificacao(idDes.getValue().toString());
			parameters.remove("passaporteDes");
		} else if (parameters.containsKey("cnpjDes") && !parameters.get("cnpjDes").equals("")) {
			idDes = parameters.get("cnpjDes");
			destinatario = PessoaJuridica.findByIdentificacao(idDes.getValue().toString());
			parameters.remove("cnpjDes");
		} else if (parameters.containsKey("identificacaoEstrangeiraDes")
				&& !parameters.get("identificacaoEstrangeiraDes").equals("")) {
			idDes = parameters.get("identificacaoEstrangeiraDes");
			destinatario = PessoaJuridica.findByIdentificacao(idDes.getValue().toString());
			parameters.remove("identificacaoEstrangeiraDes");
		}
		if (destinatario != null && destinatario.getCaf() != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.destinatario.pkCaf = :fkDestinatario ";
			FilterCriteria filterCriteria = new FilterCriteria();
			filterCriteria.setField("fkDestinatario");
			filterCriteria.setValue(destinatario.getCaf().getPkCaf());
			filter.getParameters().put("fkDestinatario", filterCriteria);
		} else if (idDes != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.destinatario is null ";
		}

		/**
		 * Caso localize pelo numero da nota
		 */
		if (parameters.containsKey("numeroNotaFiscal")
				&& !parameters.get("numeroNotaFiscal").equals("")) {
			FilterCriteria numeroNotaFiscal = parameters.get("numeroNotaFiscal");
			String notaFiscal = numeroNotaFiscal.getValue().toString();
			if (notaFiscal.length() < 20) {
				int dif = 20 - notaFiscal.length();
				for (int i = 0; i < dif; i++) {
					notaFiscal = "0" + notaFiscal;
				}
			}
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.numeroNotaFiscal like concat(concat('%',:numeroNotaFiscal),'%') ";
		}

		/**
		 * Caso localize pela data da nota
		 */
		if (parameters.containsKey("dataNotaFiscal") && parameters.get("dataNotaFiscal") != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.dataNotaFiscal = :dataNotaFiscal ";
		}

		/**
		 * Caso localize pelo status da Impressão
		 */
		if (parameters.containsKey("statusImpressao")
				&& !parameters.get("statusImpressao").equals("")) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.statusImpressao = :statusImpressao ";
		}

		/**
		 * Caso localize pela data da impressão
		 */
		if (parameters.containsKey("dataImpressao") && !parameters.get("dataImpressao").equals("")) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry
					+ " tm.dataImpressao >= :dataImpressao And tm.dataImpressao <= :dataImpressao";
		}

		/**
		 * Caso localize pela data do pagamento
		 */
		if (parameters.containsKey("dataPagamento") && !parameters.get("dataPagamento").equals("")) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.dataPagamento = :dataPagamento ";
		}

		/**
		 * Caso localize pelo status do pagamento
		 */
		if (parameters.containsKey("statusPagamento")
				&& !parameters.get("statusPagamento").equals("")) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.statusPagamento = :statusPagamento ";
		}

		return new PageIterator<TMF>(TMF.class, filter, qry, "tm");
	}

	/** RECUPERA TODOS AS TMF'S DA PESSOA LOGADA * */
	public static PageIterator<TMF> findAllPlus(Filter filter) {
		String qry = "Select tm From TMF tm ";
		boolean where = false;
		Map<String, FilterCriteria> parameters = filter.getParameters();
		FilterCriteria fkPessoa = parameters.get("fkPessoa");
		FilterCriteria numeroNotaFiscal = parameters.get("numeroNotaFiscal");
		FilterCriteria idRem = null;
		FilterCriteria idDes = null;
		Pessoa remetente = null;
		Pessoa destinatario = null;

		if (fkPessoa != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}

			/** RECUPERA AS TMF's QUE POSSUEM ESTA PESSOA COMO DESTINATARIO * */
			qry = qry + " ((tm.destinatario.pkCaf = :fkPessoa ";

			/**
			 * RECUPERA AS TMF's QUE POSSUEM ESTA PESSOA COMO REMETENTE
			 * EMISSORA*
			 */
			qry = qry + " Or tm.emissor.pkCaf = :fkPessoa) ";

			/*******************************************************************
			 * RECUPERA AS TMF's QUE POSSUEM ESTA PESSOA COMO REMETENTE E STATUS
			 * AUTORIZADO PELO REMETENTE OU IMPRESSO PELO REMENTENTE
			 ******************************************************************/
			qry = qry + " Or (tm.remetente.pkCaf = :fkPessoa ";
			qry = qry + " And (tm.statusImpressao = br.com.nexen.florestal.model.TMF.StatusImpressao.AUTORIZADO_REMETENTE" +
					" Or tm.statusImpressao = br.com.nexen.florestal.model.TMF.StatusImpressao.IMPRESSO_REMETENTE)))";
		}

		/**
		 * APÓS RECUPERAR AS TMF'S DA PESSOA LOGADA É REALIZADA UMA FILTRAGEM
		 * PELOS PARAMETROS INFORMADOS *
		 */

		/**
		 * caso localize pelo remetente
		 */
		if (parameters.containsKey("cpfRem") && !parameters.get("cpfRem").equals("")) {
			idRem = parameters.get("cpfRem");
			remetente = PessoaFisica.findByIdentificacao(idRem.getValue().toString());
			parameters.remove("cpfRem");
		} else if (parameters.containsKey("passaporteRem")
				&& !parameters.get("passaporteRem").equals("")) {
			idRem = parameters.get("passaporteRem");
			remetente = PessoaFisica.findByIdentificacao(idRem.getValue().toString());
			parameters.remove("passaporteRem");
		} else if (parameters.containsKey("cnpjRem") && !parameters.get("cnpjRem").equals("")) {
			idRem = parameters.get("cnpjRem");
			remetente = PessoaJuridica.findByIdentificacao(idRem.getValue().toString());
			parameters.remove("cnpjRem");
		} else if (parameters.containsKey("identificacaoEstrangeiraRem")
				&& !parameters.get("identificacaoEstrangeiraRem").equals("")) {
			idRem = parameters.get("identificacaoEstrangeiraRem");
			remetente = PessoaJuridica.findByIdentificacao(idRem.getValue().toString());
			parameters.remove("identificacaoEstrangeiraRem");
		}
		if (remetente != null && remetente.getCaf() != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.remetente.pkCaf = :fkRemetente ";
			FilterCriteria filterCriteria = new FilterCriteria();
			filterCriteria.setField("fkRemetente");
			filterCriteria.setValue(remetente.getCaf().getPkCaf());
			filter.getParameters().put("fkRemetente", filterCriteria);
		} else if (idRem != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.remetente is null ";
		}

		/**
		 * caso localize pelo destinatario
		 */
		if (parameters.containsKey("cpfDes") && !parameters.get("cpfDes").equals("")) {
			idDes = parameters.get("cpfDes");
			destinatario = PessoaFisica.findByIdentificacao(idDes.getValue().toString());
			parameters.remove("cpfDes");
		} else if (parameters.containsKey("passaporteDes")
				&& !parameters.get("passaporteDes").equals("")) {
			idDes = parameters.get("passaporteDes");
			destinatario = PessoaFisica.findByIdentificacao(idDes.getValue().toString());
			parameters.remove("passaporteDes");
		} else if (parameters.containsKey("cnpjDes") && !parameters.get("cnpjDes").equals("")) {
			idDes = parameters.get("cnpjDes");
			destinatario = PessoaJuridica.findByIdentificacao(idDes.getValue().toString());
			parameters.remove("cnpjDes");
		} else if (parameters.containsKey("identificacaoEstrangeiraDes")
				&& !parameters.get("identificacaoEstrangeiraDes").equals("")) {
			idDes = parameters.get("identificacaoEstrangeiraDes");
			destinatario = PessoaJuridica.findByIdentificacao(idDes.getValue().toString());
			parameters.remove("identificacaoEstrangeiraDes");
		}
		if (destinatario != null && destinatario.getCaf() != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.destinatario.pkCaf = :fkDestinatario ";
			FilterCriteria filterCriteria = new FilterCriteria();
			filterCriteria.setField("fkDestinatario");
			filterCriteria.setValue(destinatario.getCaf().getPkCaf());
			filter.getParameters().put("fkDestinatario", filterCriteria);
		} else if (idDes != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.destinatario is null ";
		}

		/**
		 * Caso localize pelo numero da nota
		 */
		if (parameters.containsKey("numeroNotaFiscal")
				&& !parameters.get("numeroNotaFiscal").equals("")) {
			String notaFiscal = numeroNotaFiscal.getValue().toString();
			if (notaFiscal.length() < 20) {
				int dif = 20 - notaFiscal.length();
				for (int i = 0; i < dif; i++) {
					notaFiscal = "0" + notaFiscal;
				}
			}
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.numeroNotaFiscal like concat(concat('%',:numeroNotaFiscal),'%') ";
		}

		/**
		 * Caso localize pela data da nota
		 */
		if (parameters.containsKey("dataNotaFiscal")
				&& !parameters.get("dataNotaFiscal").equals("")) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.dataNotaFiscal = :dataNotaFiscal ";
		}

		/**
		 * Caso localize pelo status da Impressão
		 */
		if (parameters.containsKey("statusImpressao")
				&& !parameters.get("statusImpressao").equals("")) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.statusImpressao = :statusImpressao ";
		}

		/**
		 * Caso localize pela data da impressão
		 */
		if (parameters.containsKey("dataImpressao") && !parameters.get("dataImpressao").equals("")) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry
					+ " tm.dataImpressao >= :dataImpressao And tm.dataImpressao <= :dataImpressao";
		}

		/**
		 * Caso localize pela data do pagamento
		 */
		if (parameters.containsKey("dataPagamento") && !parameters.get("dataPagamento").equals("")) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.dataPagamento = :dataPagamento ";
		}

		/**
		 * Caso localize pelo status do pagamento
		 */
		if (parameters.containsKey("statusPagamento")
				&& !parameters.get("statusPagamento").equals("")) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tm.statusPagamento = :statusPagamento ";
		}

		return new PageIterator<TMF>(TMF.class, filter, qry, "tm");
	}

	/**
	 * Esse método retorna um PageIterator representando as TMFs com status de
	 * pos paga em um determinado periodo emitidas para um determinado
	 * destinatario.
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<TMF> findPosPagasByPeriodo(Filter filter) {
		String qry = "Select t From TMF t Where t.destinatario.pkCaf = :fkDestinatario"
				+ " And t.dataNotaFiscal >= :dataInicio" + " And t.dataNotaFiscal <= :dataFim"
				+ " And t.tipoPagamento = :tipoPagamento";
		return new PageIterator<TMF>(TMF.class, filter, qry, "t");
	}

	/**
	 * Esse método retorna um PageIterator representando as TMFs com status de
	 * pos paga em um determinado periodo emitidas para um determinado
	 * destinatario.
	 * 
	 * @param filter
	 * @return
	 */
	public static Iterator<TMF> findPosPagasByPeriodo(Date dataInicio, Date dataFim,
			Integer fkDestinatario) {

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkDestinatario", fkDestinatario);
		criteria.put("dataInicio", dataInicio);
		criteria.put("dataFim", dataFim);
		criteria.put("tipoPagamento", POS_PAGA);

		return QueryUtil.<TMF> getResultListFromNamedQuery(
				"findAllTMFByTipoPagamentoAndPeriodoAndDestinatario", criteria).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TMF
	 */
	public static TMF findByPrimaryKey(Integer pk) {
		return QueryUtil.find(TMF.class, pk);
	}

	/**
	 * Esse metodo retorna todas as TMF de uma determinada apuracao.
	 * 
	 * @param fkApuracao
	 * @return
	 */
	public static Iterator<TMF> findByApuracao(Integer fkApuracao) {
		// Criteria criteria = new Criteria();
		// criteria.addEqualTo("fkApuracao", fkApuracao);

		// return QueryUtil.<TMF> findAll(TMF.class, criteria);

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkApuracao", fkApuracao);

		return QueryUtil.<TMF> getResultListFromNamedQuery("findTMFByApuracao", map).listIterator();

	}

	public static TMF findByRemetenteNumeroNotaFiscalStatusImpressao(Integer fkRemetente,
			Integer numeroNotaFiscal, Integer statusImpressao) {

		String notaFiscal = numeroNotaFiscal.toString();

		if (notaFiscal.length() < 20) {
			int dif = 20 - notaFiscal.length();
			for (int i = 0; i < dif; i++) {
				notaFiscal = "0" + notaFiscal;
			}
		}
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkRemetente", fkRemetente);
		map.put("numeroNotaFiscal", notaFiscal);
		map.put("statusImpressao", statusImpressao);

		return QueryUtil.<TMF> getSingleResultFromNamedQuery(
				"findTMFByRemetenteNumeroNotaFiscalStatusImpressao", map);
	}

	public static TMF findByRemetenteNumeroNotaFiscalStatusImpressao(Integer fkRemetente,
			String numeroNotaFiscal, StatusImpressao statusImpressao) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkRemetente", fkRemetente);
		map.put("numeroNotaFiscal", numeroNotaFiscal);
		map.put("statusImpressao", statusImpressao);

		return QueryUtil.<TMF> getSingleResultFromNamedQuery(
				"findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressao", map);
	}

	/**
	 * Retorna as TMF pela fkRemetente, numeroNotaFiscal e que tenham
	 * statusImpressao e pkTMF diferentes ds informadas
	 * 
	 * @param fkRemetente
	 * @param notaFiscal
	 * @param statusImpressao
	 * @param pkTMF
	 * @return
	 */
	public static Iterator<TMF> findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressaoAndPkTMF(
			Integer fkRemetente, String notaFiscal, Integer statusImpressao, Integer pkTMF) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkRemetente", fkRemetente);
		map.put("numeroNotaFiscal", notaFiscal);
		map.put("statusImpressao", statusImpressao);
		map.put("pkTMF", pkTMF);
		return QueryUtil.<TMF> getResultListFromNamedQuery(
				"findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressaoAndPkTMF", map)
				.listIterator();

	}

	public static Iterator<TMF> findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressaoAndPkTMF(
			Integer fkRemetente, String notaFiscal, StatusImpressao statusImpressao, Integer pkTMF) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkRemetente", fkRemetente);
		map.put("numeroNotaFiscal", notaFiscal);
		map.put("statusImpressao", statusImpressao);
		map.put("pkTMF", pkTMF);
		return QueryUtil.<TMF> getResultListFromNamedQuery(
				"findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressaoAndPkTMF", map)
				.listIterator();

	}

	/**
	 * Retorna as TMF pela fkRemetente, numeroNotaFiscal e que tenham
	 * statusImpressao
	 * 
	 * @param fkRemetente
	 * @param notaFiscal
	 * @param statusImpressao
	 *            (como integer)
	 * @return
	 */
	public static Iterator<TMF> findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressao(
			Integer fkRemetente, String notaFiscal, Integer statusImpressao) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkRemetente", fkRemetente);
		map.put("numeroNotaFiscal", notaFiscal);
		map.put("statusImpressao", statusImpressao);
		return QueryUtil.<TMF> getResultListFromNamedQuery(
				"findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressao", map).listIterator();
	}

	/**
	 * Retorna as TMF pela fkRemetente, numeroNotaFiscal e que tenham
	 * statusImpressao
	 * 
	 * @param fkRemetente
	 * @param notaFiscal
	 * @param statusImpressao
	 *            (como StatusImpressao)
	 * @return
	 */
	public static Iterator<TMF> findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressao(
			Integer fkRemetente, String notaFiscal, StatusImpressao statusImpressao) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("fkRemetente", fkRemetente);
		map.put("numeroNotaFiscal", notaFiscal);
		map.put("statusImpressao", statusImpressao);
		return QueryUtil.<TMF> getResultListFromNamedQuery(
				"findTMFByFkRemetenteAndNumeroNotaFiscalAndStatusImpressao", map).listIterator();
	}

}

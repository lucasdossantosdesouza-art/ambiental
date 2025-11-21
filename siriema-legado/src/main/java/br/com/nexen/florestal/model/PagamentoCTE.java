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
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.florestal.util.CalendarioUtil;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.util.DateUtil;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.XContext;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade PagamentoCTE.
 * </p>
 * <p>
 * Description: Essa entidade representa o PagamentoCTE (Pagamento do Cadastro
 * Técnico Estadual) da pessoa física ou jurídica. Classe responsável por
 * registrar o pagamento das DAEMS referentes aos trimestres para cada ano
 * vigente.
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Arilson Brito
 * @version 1.0
 * @see Cte
 * 
 */

@Entity
@Table(name = "f_PagamentoCTE")
@NamedQueries( {
		@NamedQuery(name = "findAllPagamentoCTEByCTE", query = "Select pc From PagamentoCTE pc Where pc.cte.pkCte = :fkCte"),
		@NamedQuery(name = "findAllPagamentoCTEByCTEAndAnoAndTrimestre", query = "Select pc From PagamentoCTE pc Where pc.cte.pkCte = :fkCte" + " And pc.ano = :ano" + " And pc.trimestre = :trimestre"),
		@NamedQuery(name = "findAllPagamentosCTEByStatusAndDataVencimento", query = " Select pc From PagamentoCTE pc " + " Where pc.status = :status" + " And pc.dataVencimento < :dataVencimento")
// @NamedQuery(name = "findAllPagamentoCteByStatusAndCte", query =
// "Select pc From PagamentoCTE pc Where pc.status = :status"
// + " And pc.cte.pkCte = :fkCte")

})
public class PagamentoCTE implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5802789662797844883L;

	/**
	 * Chave primária da entidade (artificial ? seqüência).
	 */
	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkPagamentoCTE;

	/**
	 * Representa o trimestre de referencia do pagamento.
	 */
	private Integer trimestre;

	public static final int PRIMEIRO = 1;

	public static final int SEGUNDO = 2;

	public static final int TERCEIRO = 3;

	public static final int QUARTO = 4;

	/**
	 * Representa o ano de referencia do pagamento
	 */
	private Integer ano;

	/**
	 * Representa o status do pagamento do CTE no periodo (PAGO / PENDENTE /
	 * ATRASADO)
	 */
	private Integer status;

	/**
	 * Representa o status do pagamento do CTE, quando o boleto não foi pago,
	 * mas ainda não passou da data de vencimento
	 */
	public static final int PENDENTE = 0;

	/**
	 * Representa o status do pagamento do CTE, quando o boleto está pago
	 */
	public static final int PAGO = 1;

	/**
	 * Representa o status do pagamento do CTE, quando o boleto não foi pago, e
	 * já passou da data de vencimento
	 */
	public static final int ATRASADO = 2;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Cte.class)
	@JoinColumn(name = "fkCte")
	private Cte cte;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = DAEMSCTE.class)
	@JoinColumn(name = "fkDAEMSCTE")
	private DAEMSCTE daemsCte;

	/**
	 * Representa a data de pagamento do CTE. É preenchido apenas após a
	 * confirmação do pagamento.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPagamento;

	/**
	 * Representa o valor do pagamento da DAEMS
	 */
	private String valorPago;

	/**
	 * Representa a data de vencimento do PagamentoCTE
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataVencimento;

	public PagamentoCTE() {

	}

	public PagamentoCTE(Cte cte, Integer ano, Integer trimestre) throws FacadeInfoException {
		this.cte = cte;
		this.ano = ano;
		this.trimestre = trimestre;
		this.status = PagamentoCTE.PENDENTE;
		this.dataVencimento = getDataPagamentoEmDia();
	}

	/**
	 * Retorna o valor do pkPagamentoCTE.
	 * 
	 * @return Integer
	 */
	public Integer getPkPagamentoCTE() {
		return pkPagamentoCTE;
	}

	/**
	 * Define o valor do atributo pkPagamentoCTE.
	 * 
	 * @param pkPagamentoCTE
	 *            Integer
	 */
	public void setPkPagamentoCTE(Integer pkPagamentoCTE) {
		this.pkPagamentoCTE = pkPagamentoCTE;
	}

	/**
	 * Retorna o valor do ano.
	 * 
	 * @return Integer
	 */
	public Integer getAno() {
		return ano;
	}

	/**
	 * Define o valor do atributo ano.
	 * 
	 * @param ano
	 *            Integer
	 */
	public void setAno(Integer ano) {
		this.ano = ano;
	}

	/**
	 * Retorna o valor do status.
	 * 
	 * @return Integer
	 */
	public Integer getStatus() {
		return status;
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
	 * Retorna o valor do trimestre.
	 * 
	 * @return Integer
	 */
	public Integer getTrimestre() {
		return trimestre;
	}

	/**
	 * Define o valor do atributo trimestre.
	 * 
	 * @param trimestre
	 *            Integer
	 */
	public void setTrimestre(Integer trimestre) {
		this.trimestre = trimestre;
	}

	/**
	 * Retorna o valor do objeto cte.
	 * 
	 * @return Cte
	 */
	public Cte getCte() {
		return cte;
	}

	/**
	 * Define o valor do atributo/objeto cte.
	 * 
	 * @param cte
	 *            Cte
	 */
	public void setCte(Cte cte) {
		this.cte = cte;
	}

	/**
	 * Retorna o valor do dataPagamento.
	 * 
	 * @return String
	 */
	public Date getDataPagamento() {
		return dataPagamento;
	}

	/**
	 * Define o valor do atributo dataPagamento.
	 * 
	 * @param dataPagamento
	 *            String
	 */
	public void setDataPagamento(Date dataPagamento) {
		this.dataPagamento = dataPagamento;
	}

	/**
	 * Retorna o valor do valorPago.
	 * 
	 * @return String
	 */
	public String getValorPago() {
		return valorPago;
	}

	/**
	 * Define o valor do atributo valorPago.
	 * 
	 * @param valorPago
	 *            String
	 */
	public void setValorPago(String valorPago) {
		this.valorPago = valorPago;
	}

	public DAEMSCTE getDaemsCte() {
		return this.daemsCte;
	}

	public Date getDataVencimento() {
		return dataVencimento;
	}

	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}

	public void setDaemsCte(DAEMSCTE daemsCte) {
		this.daemsCte = daemsCte;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkPagamentoDAEMS = [" + this.pkPagamentoCTE + "], trimestre = [ " + this.trimestre + " ], ano = [" + this.ano + "], status = [" + this.getNomeStatus() + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */

	public static Iterator<PagamentoCTE> findAll() {
		String order[] = { "fkCTE" };
		return QueryUtil.findAll(PagamentoCTE.class, order).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PagamentoCTE
	 */

	public static PagamentoCTE findByPrimaryKey(Integer pk) {
		return QueryUtil.find(PagamentoCTE.class, pk);
	}

	/**
	 * Retorna todos os objetos dessa classe.
	 * 
	 * @param Filter
	 * @return PageIterator
	 */
	public static PageIterator<PagamentoCTE> findAll(Filter filter) {
		return new PageIterator<PagamentoCTE>(PagamentoCTE.class, filter);
	}

	/**
	 * Retorna todos os objetos dessa classe que contenha a fkCTE.
	 * 
	 * @param fkCTE
	 *            Integer.
	 * @return Iterator
	 */

	public static Iterator<PagamentoCTE> findByCTE(Integer fkCTE) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkCTE", fkCTE);
		return QueryUtil.<PagamentoCTE> getResultListFromNamedQuery("findAllPagamentoCTEByCTE", criteria).listIterator();
	}

	/**
	 * Retorna todos os objetos dessa classe que contenha a fkCT, ano e
	 * trimestre
	 * 
	 * @param fkCTE
	 *            Integer.
	 * @return Iterator
	 */

	public static PagamentoCTE findByCTEAnoTrimestre(Integer fkCTE, Integer ano, Integer trimestre) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkCTE", fkCTE);
		criteria.put("ano", ano);
		criteria.put("trimestre", trimestre);
		return QueryUtil.<PagamentoCTE> getSingleResultFromNamedQuery("findAllPagamentoCTEByCTEAndAnoAndTrimestre", criteria);
	}

	public static PagamentoCTE findByCTEAnoTrimestre(Integer fkCTE, Integer ano, Integer trimestre, EntityManager em) {
		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("fkCTE", fkCTE);
		criteria.put("ano", ano);
		criteria.put("trimestre", trimestre);
		return QueryUtil.<PagamentoCTE> getSingleResultFromNamedQuery("findAllPagamentoCTEByCTEAndAnoAndTrimestre", criteria, em);
	}

	public String getColorStatus() {
		String status = "";
		switch (this.status) {
		case PagamentoCTE.PENDENTE:
			status = "#ff6600";
			break;
		case PagamentoCTE.PAGO:
			status = "#009900";
			break;
		case PagamentoCTE.ATRASADO:
			status = "#990000";
			break;
		}
		return status;
	}

	public String getValorIMASULBoleto() throws FacadeInfoException, FacadeWarnException {
		try {
			String valorPrincipal = getValorIMASUL();

			if (valorPrincipal.equals("0,00")) {
				if (this.hasMultaPorCadastramento()) {
					valorPrincipal = NumberUtil.convertToString(this.calculaValorMultaNaoCadastramento());
				}
			}
			return valorPrincipal;
		} catch (FacadeWarnException e) {
			throw new FacadeWarnException("O porte para o ano " + this.ano + " não foi declarado!");
		}
	}

	/**
	 * Calcula o valor ser pago por aquela pessoa no periodo correspondente
	 * 
	 * @return String
	 */
	public String getValorIMASUL() throws FacadeWarnException {
		Double valorUFERMS = NumberUtil.convertToDouble(XContext.VariableModule.getVariableByName("VALOR.UFERMS"));
		Double valorMaximoIMASUL = new Double(0.0);

		if (this.cte.getPessoa().getTipo().equals(Pessoa.JURIDICA)) {
			PessoaJuridica pessoaJuridica = PessoaJuridica.findByPrimaryKey(this.cte.getPessoa().getPkPessoa());
			Porte porte = pessoaJuridica.getPorte(this.ano);

			if (porte != null) {
				Iterator<CteAtividadePotencialmentePoluidora> iCteAtividadesPP = this.cte.getAtividadesPotencialmentePoluidorasVigentes(DateUtil.formatDate(DateUtil.getCurrentDateTime(),
						"dd/MM/yyyy HH:mm", "yyyy-MM-dd"));

				while (iCteAtividadesPP.hasNext()) {
					CteAtividadePotencialmentePoluidora cteAtividadePotencialmentePoluidora = iCteAtividadesPP.next();

					TaxaAtividadePoluidora taxaAtividadePoluidora = TaxaAtividadePoluidora.findByPotencialPorte(cteAtividadePotencialmentePoluidora.getAtividadePotencialmentePoluidora()
							.getPotencialPoluidor().getPkPotencialPoluidor(), porte.getPkPorte());
					if (taxaAtividadePoluidora != null) {
						if (NumberUtil.convertToDouble(taxaAtividadePoluidora.getValorIMASUL().toString()) > valorMaximoIMASUL) {
							valorMaximoIMASUL = NumberUtil.convertToDouble(taxaAtividadePoluidora.getValorIMASUL().toString());
						}
					}
				}
			} else {
				throw new FacadeWarnException("O porte para o ano " + this.ano + " não foi declarado!");
			}
		}
		return NumberUtil.convertToString(valorMaximoIMASUL * valorUFERMS);
	}

	/**
	 * Calcula o percentual do juros que deverá aparecer no boleto
	 * 
	 * @return Double
	 */
	public Double getPercentualJurosBoleto() throws FacadeInfoException {
		try {
			String valorBase = getValorIMASUL();
			Double taxaJuros = new Double(0.00);
			if (!valorBase.equals("0,00")) {
				taxaJuros = getPercentualJuros();
			}
			return taxaJuros;
		} catch (FacadeWarnException e) {
			throw new FacadeInfoException("O porte para o ano " + this.ano + " não foi declarado!");
		}
	}

	/**
	 * I - juros de mora, na via administrativa ou judicial, contados do mês
	 * seguinte ao do vencimento, à razão de um por cento ao mês;
	 * 
	 * @return String
	 */
	public Double getPercentualJuros() throws FacadeInfoException {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Calendar calendar = Calendar.getInstance();

			Double taxaJuros = new Double(0.00);
			Date dataAtual = new Date();
			Date dataVencimento = sdf.parse(this.getDataVencimentoBoleto());
			Date dataPagamentoEmDia = this.getDataPagamentoEmDia();

			if (dataAtual.after(dataPagamentoEmDia)) {
				taxaJuros = new Double(0.01);
				calendar.setTime(dataVencimento);
				calendar.set(Calendar.DAY_OF_MONTH, 1);
				dataVencimento = calendar.getTime();

				calendar.setTime(dataAtual);
				calendar.set(Calendar.DAY_OF_MONTH, 1);
				dataAtual = calendar.getTime();

				long diferenca = dataAtual.getTime() - dataVencimento.getTime();
				int dias = new Long(diferenca / (24 * 60 * 60 * 1000)).intValue();
				int meses = new Long(dias / 30).intValue();
				taxaJuros = meses * taxaJuros;
			}
			return taxaJuros;
		} catch (ParseException e) {
			throw new FacadeInfoException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		}
	}

	/**
	 * Calcula o percentual da multa que deverá aparecer no boleto
	 * 
	 * @return Double
	 */
	public Double getPercentualMultaBoleto() throws FacadeInfoException {
		try {
			String valorBase = getValorIMASUL();
			Double taxaMulta = new Double(0.00);
			if (!valorBase.equals("0,00")) {
				taxaMulta = getPercentualMulta();
			}
			return taxaMulta;
		} catch (FacadeWarnException e) {
			throw new FacadeInfoException("O porte para o ano " + this.ano + " não foi declarado!");
		}

	}

	/**
	 * II - multa de mora de vinte por cento, reduzida a dez por cento se o
	 * pagamento for efetuado até o último dia útil do mês subseqüente ao do
	 * vencimento;
	 * 
	 * @return String
	 */
	public Double getPercentualMulta() throws FacadeInfoException {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Double taxaMulta = new Double(0.00);

			Date dataAtual = new Date();
			Date dataVencimento = sdf.parse(this.getDataVencimentoBoleto());
			Date dataPagamentoEmDia = this.getDataPagamentoEmDia();

			if (dataAtual.after(dataPagamentoEmDia)) {
				taxaMulta = new Double(0.2);
				Date dataLimiteDesconto = dataVencimento;
				Calendar calendar = Calendar.getInstance();
				calendar.setTime(dataLimiteDesconto);
				calendar.add(Calendar.MONTH, 1);
				dataLimiteDesconto = calendar.getTime();

				dataLimiteDesconto = CalendarioUtil.getUltimoDiaUtil(dataLimiteDesconto);
				calendar.setTime(dataLimiteDesconto);

				if (dataLimiteDesconto.after(dataAtual)) {
					taxaMulta = new Double(0.1);
				}
			}

			return taxaMulta;
		} catch (ParseException e) {
			throw new FacadeInfoException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		}
	}

	/**
	 * I - juros de mora, na via administrativa ou judicial, contados do mês
	 * seguinte ao do vencimento, à razão de um por cento ao mês;
	 * 
	 * @return String
	 */
	public String getValorJuros(String valorBase) throws FacadeInfoException {
		try {
			Double valorJuros = new Double(0.00);
			Double taxaJuros = this.getPercentualJurosBoleto();

			valorJuros = NumberUtil.convertToDouble(valorBase) * taxaJuros;

			return NumberUtil.convertToString(valorJuros);
		} catch (FacadeInfoException e) {
			throw new FacadeInfoException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		}
	}

	/**
	 * II - multa de mora de vinte por cento, reduzida a dez por cento se o
	 * pagamento for efetuado até o último dia útil do mês subseqüente ao do
	 * vencimento;
	 * 
	 * @return String
	 */
	public String getValorMulta() throws FacadeInfoException {
		try {
			String valorBase = getValorIMASUL();
			Double valorMulta = new Double(0.00);

			if (!valorBase.equals("0,00")) {
				valorMulta = NumberUtil.convertToDouble(this.getValorMultaMora(valorBase)) + NumberUtil.convertToDouble(this.getValorMultaNaoCadastramento());
			}
			return NumberUtil.convertToString(valorMulta);
		} catch (FacadeInfoException e) {
			throw new FacadeInfoException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		} catch (FacadeWarnException e) {
			throw new FacadeInfoException("O porte para o ano " + this.ano + " não foi declarado!");
		}
	}

	/**
	 * II - multa de mora de vinte por cento, reduzida a dez por cento se o
	 * pagamento for efetuado até o último dia útil do mês subseqüente ao do
	 * vencimento;
	 * 
	 * @return valorMulta
	 * @throws FacadeInfoException
	 */
	public String getValorMultaMora(String valorBase) throws FacadeInfoException {
		try {
			Double valorMulta = new Double(0.00);
			Double taxaMulta = this.getPercentualMultaBoleto();

			/**
			 * Calcula multa de mora
			 */
			valorMulta = NumberUtil.convertToDouble(valorBase) * taxaMulta;
			return NumberUtil.convertToString(valorMulta);
		} catch (FacadeInfoException e) {
			throw new FacadeInfoException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		}
	}

	/**
	 * Verifica se a pessoa deveria pagar multa por não cadastramento, caso sim,
	 * calcula o valor a ser pago
	 * 
	 * @return valorMulta
	 * @throws FacadeInfoException
	 */
	public String getValorMultaNaoCadastramento() throws FacadeInfoException {
		Double valorMulta = new Double(0.00);
		/**
		 * Calcula multa por nao cadastramento, caso incida (cobrada no primeiro
		 * boleto)
		 */
		if (this.hasMultaPorCadastramento()) {
			valorMulta = this.calculaValorMultaNaoCadastramento();
		}
		return NumberUtil.convertToString(valorMulta);
	}

	/**
	 * Verifica se é o primeiro boleto que a pessoa deve ao ÓRGÃO AMBIENTAL. O primeiro
	 * boleto devido é referente ao trimestre/ano corrente ao cadastramento. Ex:
	 * Data de cadastramento – 20/10/2008; Primeiro boleto devido: 4º trimestre
	 * de 2008;
	 * 
	 * @return Boolean
	 */
	public Boolean hasMultaPorCadastramento() throws FacadeInfoException {
		try {
			return this.verificaPrimeiroBoletoDevido() && this.verificaNaoCadastramento();
		} catch (FacadeInfoException e) {
			throw new FacadeInfoException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		}
	}

	/**
	 * Verifica se é o primeiro boleto que a pessoa deve ao ÓRGÃO AMBIENTAL. O primeiro
	 * boleto devido é referente ao trimestre/ano corrente ao cadastramento. Ex:
	 * Data de cadastramento – 20/10/2008; Primeiro boleto devido: 4º trimestre
	 * de 2008;
	 * 
	 * @return Boolean
	 */
	public Boolean verificaPrimeiroBoletoDevido() throws FacadeInfoException {
		Date dataSolicitacao = this.cte.getDataRegistro();
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(dataSolicitacao);
		int trimestre = CalendarioUtil.getTrimestreMes(calendar.get(Calendar.MONTH));
		int ano = calendar.get(Calendar.YEAR);
		if (this.ano.equals(ano) && this.trimestre.equals(trimestre)) {
			return true;
		}
		return false;
	}

	/**
	 * Verifica se a pessoa deve pagar a multa por não cadastramento, seguindo
	 * as regras: 1) Caso todas as atividades tenham iniciado antes da data de
	 * publicação do decreto e se pessoa tiver se cadastrado após o tempo limite
	 * estipulado (até o último dia útil do trimestre da publicação do decreto
	 * do CTE); 2) Caso alguma das atividades tenha iniciado após a data de
	 * publicação do decreto e se a atividade praticada tiver mais de trinta
	 * dias de iniciada (até o dia do cadastro);
	 * 
	 * @return
	 */
	public Boolean verificaNaoCadastramento() throws FacadeInfoException {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Date dataPublicacao = sdf.parse(XContext.VariableModule.getVariableByName("DATA.PUBLICACAO.DECRETO.CTE"));
			Date dataSolicitacao = this.cte.getDataRegistro();
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(dataPublicacao);

			Iterator<CteAtividadePotencialmentePoluidora> iAtividadesPP = this.cte.getAtividadesIniciadasAposData(dataPublicacao);
			/**
			 * Regra 1
			 */
			if (iAtividadesPP == null || !iAtividadesPP.hasNext()) {
				Date dataLimite = Cte.getDataLimiteCadastramento(sdf.format(dataPublicacao));
				if (dataSolicitacao.after(dataLimite)) {
					return true;
				}
			}
			/**
			 * Regra 2
			 */
			else {
				long milissegundosSolicitacao = dataSolicitacao.getTime();
				while (iAtividadesPP.hasNext()) {
					CteAtividadePotencialmentePoluidora cteAtividadePP = iAtividadesPP.next();
					Date dataInicio = cteAtividadePP.getDataInicioAtividadeDeclaradaIBAMA();
					long milissegundosAtividades = dataInicio.getTime();
					long diferenca = milissegundosSolicitacao - milissegundosAtividades;
					int diasDiferenca = new Long(diferenca / (24 * 60 * 60 * 1000)).intValue();
					if (diasDiferenca > 30) {
						return true;
					}
				}
			}

			return false;
		} catch (ParseException e) {
			throw new FacadeInfoException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		}
	}

	/**
	 * Verifica se a pessoa deve pagar a multa por não cadastramento, seguindo
	 * as regras: 1) Caso todas as atividades tenham iniciado antes da data de
	 * publicação do decreto e se pessoa tiver se cadastrado após o tempo limite
	 * estipulado (até o último dia útil do trimestre da publicação do decreto
	 * do CTE); 2) Caso alguma das atividades tenha iniciado após a data de
	 * publicação do decreto e se a atividade praticada tiver mais de trinta
	 * dias de iniciada (até o dia do cadastro);
	 * 
	 * @return
	 */
	public Boolean verificaNaoCadastramento(EntityManager em) throws FacadeInfoException {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Date dataPublicacao = sdf.parse(XContext.VariableModule.getVariableByName("DATA.PUBLICACAO.DECRETO.CTE"));
			Date dataSolicitacao = this.cte.getDataRegistro();
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(dataPublicacao);

			Iterator<CteAtividadePotencialmentePoluidora> iAtividadesPP = this.cte.getAtividadesIniciadasAposData(sdf.format(dataPublicacao), em);
			/**
			 * Regra 1
			 */
			if (iAtividadesPP == null) {
				Date dataLimite = Cte.getDataLimiteCadastramento(sdf.format(dataPublicacao));
				if (dataSolicitacao.after(dataLimite)) {
					return true;
				}
			}
			/**
			 * Regra 2
			 */
			else {
				long milissegundosSolicitacao = dataSolicitacao.getTime();
				while (iAtividadesPP.hasNext()) {
					CteAtividadePotencialmentePoluidora cteAtividadePP = iAtividadesPP.next();
					Date dataInicio = cteAtividadePP.getDataInicioAtividadeDeclaradaIBAMA();
					long milissegundosAtividades = dataInicio.getTime();
					long diferenca = milissegundosSolicitacao - milissegundosAtividades;
					int diasDiferenca = new Long(diferenca / (24 * 60 * 60 * 1000)).intValue();
					if (diasDiferenca > 30) {
						return true;
					}
				}
			}

			return false;
		} catch (ParseException e) {
			throw new FacadeInfoException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		}
	}

	/**
	 * Calcula o valor da multa por nao cadastramento a ser paga, dependendo do
	 * tipo de pessoa, de acordo com as regras abaixo: 4,10 (quatro vírgula um)
	 * UFERMS, se pessoa física; 12,33 (doze vírgula trinta e três) UFERMS, se
	 * microempresa; 73,95 (setenta e três vírgula noventa e cinco) UFERMS, se
	 * empresa de pequeno porte; 147,90 (cento e quarenta e sete vírgula nove)
	 * UFERMS, se empresa de médio porte; 739,52 (setecentos e trinta e nove
	 * vírgula cinqüenta e dois) UFERMS, se empresa de grande porte.
	 * 
	 * @return valor
	 * @throws FacadeInfoException
	 */
	public Double calculaValorMultaNaoCadastramento() throws FacadeInfoException {
		Pessoa pessoa = this.cte.getPessoa();
		Double valor = new Double(0.0);
		Double valorUFERMS = NumberUtil.convertToDouble(XContext.VariableModule.getVariableByName("VALOR.UFERMS"));
		if (pessoa.getTipo().equals(Pessoa.FISICA)) {
			valor = 4.1;
		} else {
			PessoaJuridicaPorte pessoaPorte = PessoaJuridicaPorte.findByPessoaJuridicaAno((PessoaJuridica) pessoa, this.ano);
			if (pessoaPorte.getPorte().getCodigo().equals("PU")) {
				valor = 12.33;
			} else if (pessoaPorte.getPorte().getCodigo().equals("PP")) {
				valor = 73.95;
			} else if (pessoaPorte.getPorte().getCodigo().equals("PM")) {
				valor = 147.9;
			} else if (pessoaPorte.getPorte().getCodigo().equals("PG")) {
				valor = 739.52;
			}
		}
		return valor * valorUFERMS;
	}

	/**
	 * Calcula a data de vencimento do boleto daquele trimestre
	 * 
	 * @return String
	 */
	public String getDataVencimentoBoleto() {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		Date dataReferencia = new Date();
		Date dataVencimento = new Date();

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(dataReferencia);

		calendar.set(Calendar.YEAR, this.ano);
		calendar.set(Calendar.MONTH, CalendarioUtil.getUltimoMesTrimestre(this.trimestre));
		dataReferencia = calendar.getTime();

		dataVencimento = CalendarioUtil.getUltimoDiaUtil(dataReferencia);

		return sdf.format(dataVencimento);
	}

	/**
	 * Calcula a data de pagamento do boleto daquele trimestre
	 * 
	 * @return String
	 */
	public Date getDataPagamentoEmDia() throws FacadeInfoException {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

			Date dataVencimento = sdf.parse(this.getDataVencimentoBoleto());
			Date dataPagamento = dataVencimento;

			Calendar calendar = Calendar.getInstance();
			calendar.setTime(dataPagamento);
			calendar.add(Calendar.MONTH, 1);
			dataPagamento = calendar.getTime();

			dataPagamento = CalendarioUtil.getDiaUtil(dataPagamento, 5);

			return dataPagamento;
		} catch (ParseException e) {
			throw new FacadeInfoException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		}
	}

	/**
	 * Calcula a data de vencimento da taxa do CTE quando ela é paga em atraso
	 * 
	 * @return Date
	 */
	public Date getDataPagamentoEmAtraso() {
		Calendar calendar = Calendar.getInstance();
		Date dataReferencia = new Date();

		calendar.setTime(dataReferencia);
		calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));

		return calendar.getTime();
	}

	/**
	 * Pega o nome do trimestre
	 * 
	 * @return nomeTrimestre
	 */
	public String getNomeTrimestre() {
		String nomeTrimestre = "";
		switch (this.trimestre) {
		case PagamentoCTE.PRIMEIRO: {
			nomeTrimestre = "1º";
			break;
		}
		case PagamentoCTE.SEGUNDO: {
			nomeTrimestre = "2º";
			break;
		}
		case PagamentoCTE.TERCEIRO: {
			nomeTrimestre = "3º";
			break;
		}
		case PagamentoCTE.QUARTO: {
			nomeTrimestre = "4º";
			break;
		}
		}

		return nomeTrimestre;
	}

	/**
	 * Pega o nome do status
	 * 
	 * @return nomeTrimestre
	 */
	public String getNomeStatus() {
		String nomeStatus = "";
		switch (this.status) {
		case PagamentoCTE.PENDENTE: {
			nomeStatus = "PENDENTE";
			break;
		}
		case PagamentoCTE.ATRASADO: {
			nomeStatus = "ATRASADO";
			break;
		}
		case PagamentoCTE.PAGO: {
			nomeStatus = "PAGO";
			break;
		}
		case PagamentoCTE.QUARTO: {
			nomeStatus = "Quarto";
			break;
		}
		}

		return nomeStatus;
	}

	public String getValorDevido() throws FacadeInfoException, FacadeWarnException {
		try {
			String valorDevido = "0.00";
			if (status.equals(PagamentoCTE.PAGO)) {
				valorDevido = NumberUtil.convertToString(this.daemsCte.getValorCobrado());
			} else {
				String valorBase = this.getValorIMASUL();
				valorDevido = NumberUtil.convertToString(NumberUtil.convertToDouble(this.getValorIMASULBoleto()) + NumberUtil.convertToDouble(this.getValorJuros(valorBase))
						+ NumberUtil.convertToDouble(this.getValorMulta()));
			}
			return valorDevido;
		} catch (FacadeInfoException e) {
			throw new FacadeInfoException("Ocorreu um erro no cálculo da data. " + "Favor contactar o administrador do sistema.");
		} catch (FacadeWarnException e) {
			throw new FacadeWarnException("O porte para o ano " + this.ano + " não foi declarado!");
		}

	}

	/**
	 * Este método retorna os pagamentos do CTE que tiveram a sua data de
	 * vencimento ultrapassada de acordo com a data atual
	 * 
	 * @return Iterator
	 */
	public static Iterator<PagamentoCTE> getPagamentosCTEVencidos() {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String dataAtual = sdf.format(new Date());

		Map<String, Object> criteria = new HashMap<String, Object>();
		criteria.put("status", PagamentoCTE.PENDENTE);
		criteria.put("dataVencimento", dataAtual);
		return QueryUtil.<PagamentoCTE> getResultListFromNamedQuery("findAllPagamentosCTEByStatusAndDataVencimento", criteria).listIterator();
	}

	/**
	 * Verifica se o boleto pode ser impresso,
	 * 
	 * @return boolean
	 * @throws FacadeInfoException
	 */
	public Boolean podeImprimirBoleto(Boolean conectouIbama) throws FacadeInfoException {
		if (conectouIbama) {
			return true;
		}
		if (status.equals(PagamentoCTE.ATRASADO)) {
			if (this.cte.getDataUltimaAtualizacao() != null && this.cte.getDataUltimaAtualizacao().after(dataVencimento)) {
				return true;
			}
		}
		return false;
	}

}

/**
 * 
 */
package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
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
import br.com.nexen.xfweb.util.XContext;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * @author Daniel Pires Martins
 * @since 03/12/2010
 */
@Entity
@Table(name = "f_boleto")
@NamedQueries({
	@NamedQuery(name = "findByDataVencimento", query = "Select b From Boleto b Where b.dataVencimento <= :data "
				+ " And b.situacaoBoleto in :situacoes "),
	@NamedQuery(name = "findByBoletoVencido", query = "Select b From Boleto b "
				+ " Where b.dataVencimento < :dataVencimento and b.situacaoBoleto in (:situacaoBoleto1,:situacaoBoleto2) "),
	@NamedQuery(name = "findByBoletoParcelado", query = "Select b From Boleto b "
			+ " Where b.boletoAnterior.pkBoleto = :fkBoleto order by b.dataVencimento"),
	@NamedQuery(name = "findBoletoByNumeroProcesso", query = "Select b From Boleto b "
				+ " Where b.processo.numero = :numeroProcesso order by b.dataEmissao desc")
	})
	

public class Boleto implements Serializable {

	private static final long serialVersionUID = -648410635952263974L;

	/**
	 * Chave primária
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkBoleto;

	/**
	 * Usuário de cadastro
	 */
	@ManyToOne(targetEntity = PessoaFisica.class)
	@JoinColumn(name = "fkTecnico")
	private PessoaFisica tecnico;

	/**
	 * Contribuinte, pode ser pessoa física ou jurídica
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	/**
	 * Centro de informação, para que fique armazenado onde foi emitido o boleto
	 */
	@ManyToOne(targetEntity = CentroInformacao.class)
	@JoinColumn(name = "fkCentroInformacao")
	private CentroInformacao centroInformacao;

	/**
	 * Tipo de arrecadação do boleto
	 */
	@ManyToOne(targetEntity = TipoArrecadacaoBoleto.class)
	@JoinColumn(name = "fkTipoArrecadacaoBoleto")
	private TipoArrecadacaoBoleto tipoArrecadacaoBoleto;
	
	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkProcesso")
	private Processo processo;

	/**
	 * Situação do boleto Pode ser: emitido, pago, vencido, cancelado, restituído,
	 * duplicado, impresso
	 */
	@Enumerated(EnumType.ORDINAL)
	private SituacaoBoleto situacaoBoleto;

	/**
	 * Enum da Situação do Boleto
	 */
	public enum SituacaoBoleto {
		EMITIDO("Emitido"), PAGO("Pago"), VENCIDO("Vencido"), CANCELADO("Cancelado"), RESTITUIDO(
				"Restituído"), DUPLICADO("Duplicado"), IMPRESSO("Impresso");
		private final String nome;

		private SituacaoBoleto(String nome) {
			this.nome = nome;
		}

		public String getNome() {
			return this.nome;
		}
	};

	/**
	 * Número do processo
	 */
	private String numeroProcesso;
	
	/**
	 * Descrição do Empreendimento
	 */
	@Column(length=80)
	private String empreendimento;

	/**
	 * Data da emissão
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEmissao;

	/**
	 * Data do vencimento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataVencimento;

	/**
	 * Valor em UFERMS digitado pelo usuário
	 */
	private Double valorUferms;

	/**
	 * Valor em Real calculado pelo sistema
	 */
	private Double valorReal;

	/**
	 * Valor pago, calculado pelo sistema. Somando todos os boletos (se estiverem
	 * duplicados)
	 */
	private Double valorPago;

	/**
	 * Observação do boleto
	 */
	private String observacao;

	/**
	 * Referência ao boleto anterior, usado para identificar todos os boletos parcelados
	 */
	@ManyToOne(targetEntity = Boleto.class)
	@JoinColumn(name = "fkBoleto")
	private Boleto boletoAnterior;

	/**
	 * @return the pkBoleto
	 */
	public Integer getPkBoleto() {
		return pkBoleto;
	}

	/**
	 * @param pkBoleto
	 *            the pkBoleto to set
	 */
	public void setPkBoleto(Integer pkBoleto) {
		this.pkBoleto = pkBoleto;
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
	 * @return the pessoa
	 */
	public Pessoa getPessoa() {
		return pessoa;
	}

	/**
	 * @param pessoa
	 *            the pessoa to set
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	/**
	 * @return the centroInformacao
	 */
	public CentroInformacao getCentroInformacao() {
		return centroInformacao;
	}

	/**
	 * @param centroInformacao
	 *            the centroInformacao to set
	 */
	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}

	/**
	 * @return the tipoArrecadacaoBoleto
	 */
	public TipoArrecadacaoBoleto getTipoArrecadacaoBoleto() {
		return tipoArrecadacaoBoleto;
	}

	/**
	 * @param tipoArrecadacaoBoleto
	 *            the tipoArrecadacaoBoleto to set
	 */
	public void setTipoArrecadacaoBoleto(TipoArrecadacaoBoleto tipoArrecadacaoBoleto) {
		this.tipoArrecadacaoBoleto = tipoArrecadacaoBoleto;
	}

	/**
	 * @return the situacaoBoleto
	 */
	public SituacaoBoleto getSituacaoBoleto() {
		return situacaoBoleto;
	}

	/**
	 * @param situacaoBoleto
	 *            the situacaoBoleto to set
	 */
	public void setSituacaoBoleto(SituacaoBoleto situacaoBoleto) {
		this.situacaoBoleto = situacaoBoleto;
	}

	/**
	 * @return the numeroProcesso
	 */
	public String getNumeroProcesso() {
		return numeroProcesso;
	}

	/**
	 * @param numeroProcesso
	 *            the numeroProcesso to set
	 */
	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}

	/**
	 * @param empreendimento the empreendimento to set
	 */
	public void setEmpreendimento(String empreendimento) {
		this.empreendimento = empreendimento;
	}

	/**
	 * @return the empreendimento
	 */
	public String getEmpreendimento() {
		return empreendimento;
	}

	/**
	 * @return the dataEmissao
	 */
	public Date getDataEmissao() {
		return dataEmissao;
	}

	/**
	 * @param dataEmissao
	 *            the dataEmissao to set
	 */
	public void setDataEmissao(Date dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	/**
	 * @return the dataVencimento
	 */
	public Date getDataVencimento() {
		return dataVencimento;
	}

	/**
	 * @param dataVencimento
	 *            the dataVencimento to set
	 */
	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}

	/**
	 * @return the valorUferms
	 */
	public Double getValorUferms() {
		return valorUferms;
	}

	/**
	 * @param valorUferms
	 *            the valorUferms to set
	 */
	public void setValorUferms(Double valorUferms) {
		this.valorUferms = valorUferms;
	}

	/**
	 * @return the valorReal
	 */
	public Double getValorReal() {
		return valorReal;
	}

	/**
	 * @param valorReal
	 *            the valorReal to set
	 */
	public void setValorReal(Double valorReal) {
		this.valorReal = valorReal;
	}

	/**
	 * @return the valorPago
	 */
	public Double getValorPago() {
		return valorPago;
	}

	/**
	 * @param valorPago
	 *            the valorPago to set
	 */
	public void setValorPago(Double valorPago) {
		this.valorPago = valorPago;
	}

	/**
	 * @return the observacao
	 */
	public String getObservacao() {
		return observacao;
	}

	/**
	 * @param observacao
	 *            the observacao to set
	 */
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	/**
	 * @return the boletoAnterior
	 */
	public Boleto getBoletoAnterior() {
		return boletoAnterior;
	}

	/**
	 * @param boletoAnterior
	 *            the boletoAnterior to set
	 */
	public void setBoletoAnterior(Boleto boletoAnterior) {
		this.boletoAnterior = boletoAnterior;
	}

	public Processo getProcesso() {
		return processo;
	}

	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	/**
	 * Método para recuperar todos os registros
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<Boleto> findAll(Filter filter) {
		return new PageIterator<Boleto>(Boleto.class, filter);
	}

	/**
	 * Método para recuperar todos os registros de Boleto
	 */
	public static PageIterator<Boleto> findAllPlus(Filter filter) {
		Map<String, FilterCriteria> parameters = filter.getParameters();
		FilterCriteria tipoRequerente = parameters.get("tipoRequerente");
		parameters.remove("tipoRequerente");
		FilterCriteria cpf = parameters.get("cpf"); 
		FilterCriteria cnpj = parameters.get("cnpj");
		FilterCriteria dtInicio = parameters.get("dtInicio");
		FilterCriteria dtFim = parameters.get("dtFim");
		FilterCriteria dtInicioPagamento = parameters.get("dtInicioPagamento");
		FilterCriteria dtFimPagamento = parameters.get("dtFimPagamento");
		FilterCriteria codigoBoleto = parameters.get("codigoBoleto");
		
		String qry = "Select b From Boleto b ";
		boolean where = false;
		if (tipoRequerente != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			
			if ( tipoRequerente.getValue().equals("0") ) {
				qry = qry +" b.pessoa.pkPessoa = (Select pf.pkPessoa From PessoaFisica pf Where pf.cpf = :cpf) ";
				String stringCpf = cpf.getValue().toString();
				cpf.setValue(stringCpf.substring(0,14));
			} else if (tipoRequerente.getValue().equals("2")) {
				qry = qry +" b.pessoa.pkPessoa = (Select pj.pkPessoa From PessoaJuridica pj where pj.cnpj = :cnpj) ";
				String stringCnpj = cnpj.getValue().toString();
				cnpj.setValue(stringCnpj.substring(0,18));
			}
		}
		
		if (dtInicio != null && dtFim != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry +" b.dataEmissao between :dtInicio and :dtFim ";
		}
		
		if (dtInicioPagamento != null && dtFimPagamento != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry +" Exists (Select m From MovimentoBoleto m Where m.dataMovimento between :dtInicioPagamento and :dtFimPagamento) ";
		}
		
		if (codigoBoleto != null) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry +" b.pkBoleto = :codigoBoleto ";
		}
		
		return new PageIterator<Boleto>(Boleto.class, filter, qry, "b");
	}
	
	/**
	 * Método para recuperar o objeto pela chave primária
	 * 
	 * @param pkBoleto
	 * @return
	 */
	public static Boleto findByPrimaryKey(Integer pkBoleto) {
		return QueryUtil.<Boleto> find(Boleto.class, pkBoleto);
	}

	public static Boleto findByPrimaryKey(Integer pkBoleto, EntityManager em) {
		return QueryUtil.<Boleto> find(Boleto.class, pkBoleto, em);
	}

	/**
	 * Método para recuperar o objeto pelo filtro
	 * 
	 * @param filter
	 * @return
	 */
	public static Boleto findByPrimaryKey(Filter filter) {
		return QueryUtil.<Boleto> find(Boleto.class,
				Integer.valueOf(filter.getParameters().get("pkBoleto").toString()));
	}

	/**
	 * Método para recuperar uma lista de objetos do tipo Boleto vencidos
	 * 
	 * @param dataVencimento
	 *            , situacaoBoleto1, situacaoBoleto2
	 * @return retorna uma lista de objetos do tipo Boleto
	 */
	public static List<Boleto> findByBoletoVencido(Date dataVencimento,
			SituacaoBoleto situacaoBoleto1, SituacaoBoleto situacaoBoleto2) {
		HashMap<String, Object> param = new HashMap<String, Object>();

		param.put("dataVencimento", dataVencimento);
		param.put("situacaoBoleto1", situacaoBoleto1);
		param.put("situacaoBoleto2", situacaoBoleto2);

		return QueryUtil.<Boleto> getResultListFromNamedQuery("findByBoletoVencido",
				param);
	}
	
	public static List<Boleto> findByDataVencimento(Date data) {
		HashMap<String, Object> param = new HashMap<String, Object>();

		param.put("data", data);
		param.put("situacoes", EnumSet.of(SituacaoBoleto.IMPRESSO, SituacaoBoleto.EMITIDO));

		return QueryUtil.<Boleto> getResultListFromNamedQuery("findByDataVencimento", param);
	}

	/**
	 * Método para recuperar o valor da UFERMS salva na variável do sistema
	 * 
	 * @return Uferms atual
	 */
	public Double getValorUfermsAtual() {
		DecimalFormat decimalFormat = new DecimalFormat("#######,##");

		String stringVariavelValorUferms = XContext.VariableModule
				.getVariableByName("VALOR.UFERMS");
		try {
			return decimalFormat.parse(stringVariavelValorUferms).doubleValue();
		} catch (ParseException e) {
			return 0d;
		}
	}

	/**
	 * Método para recuperar uma lista de objetos do tipo Boleto para os Boletos Parcelados 
	 * Ira recuperar o 'conjunto' de Boletos que Foram Parcelados a partir de uma Unica Emissão de Boleto
	 * @param  pkBoleto
	 * @return retorna uma lista de objetos do tipo Boleto
	 */
	public static List<Boleto> findByBoletoParcelado(Integer boletoRelacionado) {
		HashMap<String, Object> param = new HashMap<String, Object>();

		param.put("fkBoleto", boletoRelacionado);

		return QueryUtil.<Boleto> getResultListFromNamedQuery("findByBoletoParcelado",
				param);
	}

	public static List<Boleto> findByBoletoParcelado(Integer boletoRelacionado, EntityManager em) {
		HashMap<String, Object> param = new HashMap<String, Object>();

		param.put("fkBoleto", boletoRelacionado);

		return QueryUtil.<Boleto> getResultListFromNamedQuery("findByBoletoParcelado",
				param, em);
	}
	
	public static List<Boleto> findByProcesso(String numeroProcesso) {
		HashMap<String, Object> param = new HashMap<String, Object>();

		param.put("numeroProcesso", numeroProcesso);

		return QueryUtil.<Boleto> getResultListFromNamedQuery("findBoletoByNumeroProcesso",
				param);
	}
}

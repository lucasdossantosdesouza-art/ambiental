/**
 * 
 */
package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * @author Helton M. Leite
 * @since 26/11/2012
 */
@Entity
@Table(name = "f_boleto")
@NamedQueries({
	@NamedQuery(name = "findByBoletoVencido", query = "Select b From Boleto b "
		+ " Where b.dataVencimento < :dataVencimento and b.situacaoBoleto in (:situacaoBoleto1,:situacaoBoleto2) "),
	@NamedQuery(name = "findByBoletoParcelado", query = "Select b From Boleto b "
		+ " Where b.boletoAnterior.id = :fkBoleto order by b.dataVencimento"),
	@NamedQuery(name = "Boleto.findBoletosBySPI", query = "Select b From Boleto b "
			+ " Where b.numeroProcesso = :spi Order By b.dataVencimento"),
	@NamedQuery(name = "Boleto.findBoletoByNumero", query = "Select b From Boleto b "
			+ " Where b.id = :numero"),

	@NamedQuery(name = "Boleto.findBoletoByNumeroProcesso", query = "Select b From Boleto b "
			+ " Where b.processo.numero = :numeroProcesso order by b.dataEmissao desc")
	})
@AttributeOverride(name = "id", column = @Column(name = "pkBoleto"))
public class Boleto extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public Boleto() {
		super();
	}
	
	public Boleto(SituacaoBoleto situacaoBoleto) {
		super();
		this.situacaoBoleto = situacaoBoleto;
	}
	
	public Boleto(Integer id) {
		super();
		this.id = id;
	}

	public Boleto(PessoaFisica tecnico, Pessoa pessoa,
			CentroInformacao centroInformacao,
			List<MovimentoBoleto> movimentoBoletos,
			TipoArrecadacaoBoleto tipoArrecadacaoBoleto, Processo processo,
			SituacaoBoleto situacaoBoleto, String numeroProcesso,
			String empreendimento, Date dataEmissao, Date dataVencimento,
			Double valorUferms, Double valorReal, Double valorPago,
			String observacao, Boleto boletoAnterior) {
		super();
		this.tecnico = tecnico;
		this.pessoa = pessoa;
		this.centroInformacao = centroInformacao;
		this.movimentoBoletos = movimentoBoletos;
		this.tipoArrecadacaoBoleto = tipoArrecadacaoBoleto;
		this.processo = processo;
		this.situacaoBoleto = situacaoBoleto;
		this.numeroProcesso = numeroProcesso;
		this.empreendimento = empreendimento;
		this.dataEmissao = dataEmissao;
		this.dataVencimento = dataVencimento;
		this.valorUferms = valorUferms;
		this.valorReal = valorReal;
		this.valorPago = valorPago;
		this.observacao = observacao;
		this.boletoAnterior = boletoAnterior;
	}

	public Boleto(Integer id, Pessoa pessoa, CentroInformacao centroInformacao,
				  TipoArrecadacaoBoleto tipoArrecadacaoBoleto,
				  SituacaoBoleto situacaoBoleto, Date dataEmissao,
				  Date dataVencimento, Double valorUferms, Double valorReal,
				  Double valorPago, String observacao) {
		this.id = id;
		this.pessoa = pessoa;
		this.centroInformacao = centroInformacao;
		this.tipoArrecadacaoBoleto = tipoArrecadacaoBoleto;
		this.situacaoBoleto = situacaoBoleto;
		this.dataEmissao = dataEmissao;
		this.dataVencimento = dataVencimento;
		this.valorUferms = valorUferms;
		this.valorReal = valorReal;
		this.valorPago = valorPago;
		this.observacao = observacao;
	}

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

	
	@OneToMany(mappedBy = "Boleto", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<MovimentoBoleto> movimentoBoletos = new ArrayList<MovimentoBoleto>();
	
	/**
	 * Tipo de arrecadação do boleto
	 */
	@ManyToOne(targetEntity = TipoArrecadacaoBoleto.class)
	@JoinColumn(name = "fkTipoArrecadacaoBoleto")
	private TipoArrecadacaoBoleto tipoArrecadacaoBoleto;
	
	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkProcesso")
	private Processo processo;
	
//	@Column(name = "situacao_id")
//	@Enumerated(EnumType.ORDINAL)
//	public SituacaoAutorizacaoPesca situacao;


	/**
	 * Situação do boleto Pode ser: emitido, pago, vencido, cancelado, restituído,
	 * duplicado, impresso
	 */
	@Enumerated(EnumType.ORDINAL)
	private SituacaoBoleto situacaoBoleto;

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


	public Processo getProcesso() {
		return processo;
	}

	public void setProcesso(Processo processo) {
		this.processo = processo;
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
	
	public String getDataEmissaoFormatada(){
		return DateUtil.format(dataEmissao);
	}
	
	public String getDataVencimentoFormatada(){
		return DateUtil.format(dataVencimento);
	}

	public List<MovimentoBoleto> getMovimentoBoletos() {
		return movimentoBoletos;
	}

	public void setMovimentoBoletos(List<MovimentoBoleto> movimentoBoletos) {
		this.movimentoBoletos = movimentoBoletos;
	}
	
}

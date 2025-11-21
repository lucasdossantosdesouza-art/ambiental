/**
 * 
 */
package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;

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

import br.com.nexen.xfweb.util.QueryUtil;

/**
 * @author Helton Mendonça Leite
 * @since 22/02/2011
 */
@Entity
@Table(name = "f_movimentoArquivoRetorno")
@NamedQueries( {
		@NamedQuery(name = "findAllMovimentoArquivoRetorno", query = "Select ma From MovimentoArquivoRetorno ma"
			+" Where ma.arquivoRetorno.pkArquivoRetorno = :fkArquivoRetorno "),
		@NamedQuery(name = "findByPkMovimentoArquivoRetornoPkArquivoRetorno", query = "Select ma From MovimentoArquivoRetorno ma "
				+ " Where ma.arquivoRetorno.pkArquivoRetorno = :fkArquivoRetorno and ma.codigoBoleto = :codigoBoleto"),
		@NamedQuery(name = "findByCodigoBoletoForUpdate", query = "Select ma From MovimentoArquivoRetorno ma "
				+" Where ma.dataCredito is null And ma.codigoBoleto = :codigoBoleto ")
})
public class MovimentoArquivoRetorno implements Serializable {

	private static final long serialVersionUID = -4811420863299595967L;
	
	/**
	 * Chave primária
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkMovimentoArquivoRetorno;
	
	/**
	 * Arquivo Retorno
	 */
	@ManyToOne(targetEntity = ArquivoRetorno.class)
	@JoinColumn(name = "fkArquivoRetorno")
	private ArquivoRetorno arquivoRetorno;
	
	
	/**
	 * Código do Boleto
	 */
	@Column(length = 80)
	private String codigoBoleto;
	

	/**
	 * Texto da linha do arquivo retorno referente ao registro
	 */
	private String textoMovimentoArquivoRetorno;

	
	/**
	 * Número sequencial do movimento, incremental mantido pela instituição bancária
	 */
	private Integer numeroSequencialMovimento;

	/**
	 * Status do movimento: Débito ou Crédito
	 */
	@Enumerated(EnumType.ORDINAL)
	private FormaPagamento formaPagamento;

	public enum FormaPagamento {
		Dinheiro("DINHEIRO"), Cheque("CHEQUE"), NaoInformado("Não INFORMADO");
		
		private final String nome;
		
		private FormaPagamento(String nome) {
			this.nome = nome;
		}
		
		public String getNome() {
			return this.nome;
		}
	};
	
	/**
	 * Valor do movimento
	 */
	private Double valorMovimento;

	/**
	 * Data de cadastro do movimento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCadastro;
	
	/**
	 * Data do movimento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataMovimento;
	

	/**
	 * Data do Vencimento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataVencimento;
	
	/**
	 * Data do Vencimento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCredito;
	
	/**
	 * @return the pkMovimentoArquivoRetorno
	 */
	public Integer getPkMovimentoArquivoRetorno() {
		return pkMovimentoArquivoRetorno;
	}

	/**
	 * @param pkMovimentoArquivoRetorno the pkMovimentoArquivoRetorno to set
	 */
	public void setPkMovimentoArquivoRetorno(Integer pkMovimentoArquivoRetorno) {
		this.pkMovimentoArquivoRetorno = pkMovimentoArquivoRetorno;
	}

	/**
	 * @return the arquivoRetorno
	 */
	public ArquivoRetorno getArquivoRetorno() {
		return arquivoRetorno;
	}

	/**
	 * @param arquivoRetorno the arquivoRetorno to set
	 */
	public void setArquivoRetorno(ArquivoRetorno arquivoRetorno) {
		this.arquivoRetorno = arquivoRetorno;
	}

	/**
	 * @return the numeroSequencialMovimento
	 */
	public Integer getNumeroSequencialMovimento() {
		return numeroSequencialMovimento;
	}

	/**
	 * @param numeroSequencialMovimento the numeroSequencialMovimento to set
	 */
	public void setNumeroSequencialMovimento(Integer numeroSequencialMovimento) {
		this.numeroSequencialMovimento = numeroSequencialMovimento;
	}

	/**
	 * @return the formaPagamento
	 */
	public FormaPagamento getFormaPagamento() {
		return formaPagamento;
	}

	/**
	 * @param formaPagamento the formaPagamento to set
	 */
	public void setFormaPagamento(FormaPagamento formaPagamento) {
		this.formaPagamento = formaPagamento;
	}

	/**
	 * @return the valorMovimento
	 */
	public Double getValorMovimento() {
		return valorMovimento;
	}

	/**
	 * @param valorMovimento the valorMovimento to set
	 */
	public void setValorMovimento(Double valorMovimento) {
		this.valorMovimento = valorMovimento;
	}

	/**
	 * @return the dataCadastro
	 */
	public Date getDataCadastro() {
		return dataCadastro;
	}

	/**
	 * @param dataCadastro the dataCadastro to set
	 */
	public void setDataCadastro(Date dataCadastro) {
		this.dataCadastro = dataCadastro;
	}

	/**
	 * @return the dataMovimento
	 */
	public Date getDataMovimento() {
		return dataMovimento;
	}

	/**
	 * @param dataMovimento the dataMovimento to set
	 */
	public void setDataMovimento(Date dataMovimento) {
		this.dataMovimento = dataMovimento;
	}

	/**
	 * @return the dataVencimento
	 */
	public Date getDataVencimento() {
		return dataVencimento;
	}

	/**
	 * @param dataVencimento the dataVencimento to set
	 */
	public void setDataVencimento(Date dataVencimento) {
		this.dataVencimento = dataVencimento;
	}

	/**
	 * @return the dataCredito
	 */
	public Date getDataCredito() {
		return dataCredito;
	}

	/**
	 * @param dataCredito the dataCredito to set
	 */
	public void setDataCredito(Date dataCredito) {
		this.dataCredito = dataCredito;
	}

	/**
	 * @return the codigoBoleto
	 */
	public String getCodigoBoleto() {
		return codigoBoleto;
	}

	/**
	 * @param codigoBoleto the codigoBoleto to set
	 */
	public void setCodigoBoleto(String codigoBoleto) {
		this.codigoBoleto = codigoBoleto;
	}

	/**
	 * @return the textoMovimentoArquivoRetorno
	 */
	public String getTextoMovimentoArquivoRetorno() {
		return textoMovimentoArquivoRetorno;
	}

	/**
	 * @param textoMovimentoArquivoRetorno the textoMovimentoArquivoRetorno to set
	 */
	public void setTextoMovimentoArquivoRetorno(String textoMovimentoArquivoRetorno) {
		this.textoMovimentoArquivoRetorno = textoMovimentoArquivoRetorno;
	}

	/**
	 * Método para recuperar um objeto da classe movimentoArquivoRetorno por pkArquivoRetorno
	 * @param pkArquivoRetorno
	 * @return retorna um objeto da classe MovimentoArquivoRetorno
	 */
	public static MovimentoArquivoRetorno findByArquivoRetornoMovimentoArquivoRetorno(Integer pkArquivoRetorno) {
		HashMap<String, Object> param = new HashMap<String, Object>();
		param.put("fkArquivoRetorno", pkArquivoRetorno);
		return QueryUtil.<MovimentoArquivoRetorno> getSingleResultFromNamedQuery("findByArquivoRetornoMovimentoBoleto", param);
	}
	
	/**
	 * Método para recuperar um objeto da classe movimentoArquivoRetorno por pkArquivoRetorno e codigoBoleto
	 * @param pkArquivoRetorno
	 * @param codigoBoleto
	 * @return retorna um objeto da classe MovimentoArquivoRetorno
	 */
	public static MovimentoArquivoRetorno findByPkMovimentoArquivoRetornoPkArquivoRetorno(Integer pkArquivoRetorno, String codigoBoleto) {
		HashMap<String, Object> param = new HashMap<String, Object>();
		param.put("fkArquivoRetorno", pkArquivoRetorno);
		param.put("codigoBoleto", codigoBoleto);
		return QueryUtil.<MovimentoArquivoRetorno> getSingleResultFromNamedQuery("findByPkMovimentoArquivoRetornoPkArquivoRetorno", param);
	}
	
	public static MovimentoArquivoRetorno findByCodigoBoletoForUpdate(String codigoBoleto) {
		HashMap<String, Object> param = new HashMap<String, Object>();
		param.put("codigoBoleto", codigoBoleto);
		return QueryUtil.<MovimentoArquivoRetorno> getSingleResultFromNamedQuery("findByCodigoBoletoForUpdate", param);
	}

	/**
	 * 
	 */
	@Override
	public String toString() {
		return "MovimentoArquivoRetorno [pkMovimentoArquivoRetorno="
				+ pkMovimentoArquivoRetorno + ", arquivoRetorno="
				+ arquivoRetorno + ", codigoBoleto=" + codigoBoleto
				+ ", textoMovimentoArquivoRetorno="
				+ textoMovimentoArquivoRetorno + ", numeroSequencialMovimento="
				+ numeroSequencialMovimento + ", formaPagamento="
				+ formaPagamento + ", valorMovimento=" + valorMovimento
				+ ", dataCadastro=" + dataCadastro + ", dataMovimento="
				+ dataMovimento + ", dataVencimento=" + dataVencimento
				+ ", dataCredito=" + dataCredito + "]";
	}
	
}

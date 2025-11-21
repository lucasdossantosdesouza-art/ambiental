package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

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
import javax.persistence.OrderBy;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.DeterminacaoParametroMonitoramento;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Parâmetros de Monitoramento, definidos como os diversos aspectos ou características que podem ser analisados para os Pontos de Monitoramento.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "ParametroMonitoramento.findAllByFilter", query = "SELECT a from ParametroMonitoramento a Where a.nome like :nome"),
	@NamedQuery(name = "ParametroMonitoramento.findAll", query = "SELECT a from ParametroMonitoramento a"),
	@NamedQuery(name = "ParametroMonitoramento.findByNomeDeterminacao", query = "SELECT a from ParametroMonitoramento a WHERE a.determinacaoValor = :determinacao AND a.nome = :nome"),
	@NamedQuery(name = "ParametroMonitoramento.findAutoComplete", query = "SELECT a from ParametroMonitoramento a WHERE a.nome LIKE :nome OR a.abreviatura LIKE :nome OR a.expressoComo LIKE :nome")
})
@Table(name = "f_ParametroMonitoramento")
public class ParametroMonitoramento extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Nome do Parâmetro de Monitoramento.
	 */
	private String nome;

	/**
	 * Abreviatura do Parâmetro de Monitoramento.
	 */
	private String abreviatura;
		
	/**
	 * Como é expresso o Parâmetro de Monitoramento.
	 */
	private String expressoComo;

	/**
	 * Quantidade Mínima necessária para Análise do Parâmetro de Monitoramento.
	 */
	private Double quatidadeMinima;

	/**
	 * Tempo máximo recomendado de armazenamento da Amostra na qual o Parâmetro de Monitoramento será analisado.
	 */
	private String tempoMaximo;

	/**
	 * Descrição da referência bibliográfica dos dados informados para o Parâmetro de Monitoramento.
	 */
	private String referencia;

	/**
	 * Metodologia utilizada na Análise do Parâmetro de Monitoramento.
	 */
	private String metodologia;
		
	/**
	 * Identifica como o valor do Parâmetro de Monitoramento é determinado.
	 */
	@Column(name = "determinacaoValor_id")
	@Enumerated(EnumType.ORDINAL)
	private DeterminacaoParametroMonitoramento determinacaoValor;

	/**
	 * Órgão de referência das informações do Parâmetro de Monitoramento.
	 */
	@JoinColumn(name = "orgaoReferencia_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgaoReferencia;

	/**
	 * Unidade de Medida referente à Quantidade Mínima necessária para Análise do Parâmetro de Monitoramento.
	 */
	@JoinColumn(name = "unidadeQuatidadeMinima_id")
	@ManyToOne(targetEntity = Unidade.class)
	private Unidade unidadeQuatidadeMinima;

	/**
	 *
	 */
	private String limiteQuantificacao;
	/**
	 *
	 */
	private String limiteDeteccao;
	
	
	/**
	 *
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 *
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 *
	 */
	public String getAbreviatura() {
		return this.abreviatura;
	}

	/**
	 * 
	 */
	public void setAbreviatura(String abreviatura) {
		this.abreviatura = abreviatura;
	}
		
	/**
	 * 
	 */
	public String getExpressoComo() {
		return this.expressoComo;
	}

	/**
	 *
	 */
	public void setExpressoComo(String expressoComo) {
		this.expressoComo = expressoComo;
	}

	/**
	 *
	 */
	public Double getQuatidadeMinima() {
		return this.quatidadeMinima;
	}

	/**
	 *
	 */
	public void setQuatidadeMinima(Double quatidadeMinima) {
		this.quatidadeMinima = quatidadeMinima;
	}

	/**
	 *
	 */
	public String getTempoMaximo() {
		return this.tempoMaximo;
	}

	/**
	 *
	 */
	public void setTempoMaximo(String tempoMaximo) {
		this.tempoMaximo = tempoMaximo;
	}

	/**
	 *
	 */
	public String getMetodologia() {
		return this.metodologia;
	}

	/**
	 * 
	 */
	public void setMetodologia(String metodologia) {
		this.metodologia = metodologia;
	}
	/**
	 *
	 */
	public DeterminacaoParametroMonitoramento getDeterminacaoValor() {
		return this.determinacaoValor;
	}

	/**
	 *
	 */
	public void setDeterminacaoValor(DeterminacaoParametroMonitoramento determinacaoValor) {
		this.determinacaoValor = determinacaoValor;
	}

	/**
	 *
	 */
	public Orgao getOrgaoReferencia() {
		return this.orgaoReferencia;
	}

	/**
	 *
	 */
	public void setOrgaoReferencia(Orgao orgaoReferencia) {
		this.orgaoReferencia = orgaoReferencia;
	}

	/**
	 *
	 */
	public Unidade getUnidadeQuatidadeMinima() {
		return this.unidadeQuatidadeMinima;
	}

	/**
	 *
	 */
	public void setUnidadeQuatidadeMinima(Unidade unidadeQuatidadeMinima) {
		this.unidadeQuatidadeMinima = unidadeQuatidadeMinima;
	}
	
	/**
	 *
	 */
	public String getLimiteQuantificacao() {
		return limiteQuantificacao;
	}
	/**
	 *
	 */
	public void setLimiteQuantificacao(String limiteQuantificacao) {
		this.limiteQuantificacao = limiteQuantificacao;
	}
	/**
	 *
	 */
	public String getLimiteDeteccao() {
		return limiteDeteccao;
	}
	/**
	 *
	 */
	public void setLimiteDeteccao(String limiteDeteccao) {
		this.limiteDeteccao = limiteDeteccao;
	}


	/**
	 * Parâmetro de Monitoramento a qual a Variável de Análise faz referência.
	 */
	@OneToMany(mappedBy = "parametroMonitoramento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	@OrderBy("ordem DESC")
	private List<VariavelAnaliseParametroMonitoramento> variavelAnaliseParametroMonitoramentos = new ArrayList<VariavelAnaliseParametroMonitoramento>();

	/**
	 *
	 */
	public List<VariavelAnaliseParametroMonitoramento> getVariavelAnaliseParametroMonitoramentos() {
		return variavelAnaliseParametroMonitoramentos;
	}

	/**
	 * Parâmetro de Monitoramento para qual o Valor de Referência foi estabelecido.
	 */
	@OneToMany(mappedBy = "parametroMonitoramento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ValorReferenciaParametroMonitoramento> valorReferenciaParametroMonitoramentos = new ArrayList<ValorReferenciaParametroMonitoramento>();

	/**
	 *
	 */
	public List<ValorReferenciaParametroMonitoramento> getValorReferenciaParametroMonitoramentos() {
		return valorReferenciaParametroMonitoramentos;
	}

	/**
	 * Entidade que representa os Tipos de Preservação a que uma Amostra pode ser submetida para sua conservação.
	 */
	@OneToMany(mappedBy = "parametroMonitoramento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ParametroMonitoramentoTipoPreservacao> tipoPreservacaoAmostras = new ArrayList<ParametroMonitoramentoTipoPreservacao>();

	/**
	 *
	 */
	public List<ParametroMonitoramentoTipoPreservacao> getTipoPreservacaoAmostras() {
		return tipoPreservacaoAmostras;
	}

	/**
	 * Entidade que representa os Recipientes para armazenamento das Amostras.
	 */
	@OneToMany(mappedBy = "parametroMonitoramento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ParametroMonitoramentoRecipiente> recipienteAmostras = new ArrayList<ParametroMonitoramentoRecipiente>();

	/**
	 *
	 */
	public List<ParametroMonitoramentoRecipiente> getRecipienteAmostras() {
		return recipienteAmostras;
	}

	/**
	 * @param variavelAnaliseParametroMonitoramentos the variavelAnaliseParametroMonitoramentos to set
	 */
	public void setVariavelAnaliseParametroMonitoramentos(
			List<VariavelAnaliseParametroMonitoramento> variavelAnaliseParametroMonitoramentos) {
		this.variavelAnaliseParametroMonitoramentos = variavelAnaliseParametroMonitoramentos;
	}

	/**
	 * @param valorReferenciaParametroMonitoramentos the valorReferenciaParametroMonitoramentos to set
	 */
	public void setValorReferenciaParametroMonitoramentos(
			List<ValorReferenciaParametroMonitoramento> valorReferenciaParametroMonitoramentos) {
		this.valorReferenciaParametroMonitoramentos = valorReferenciaParametroMonitoramentos;
	}

	/**
	 * @param tipoPreservacaoAmostras the tipoPreservacaoAmostras to set
	 */
	public void setTipoPreservacaoAmostras(
			List<ParametroMonitoramentoTipoPreservacao> tipoPreservacaoAmostras) {
		this.tipoPreservacaoAmostras = tipoPreservacaoAmostras;
	}

	/**
	 * @param recipienteAmostras the recipienteAmostras to set
	 */
	public void setRecipienteAmostras(
			List<ParametroMonitoramentoRecipiente> recipienteAmostras) {
		this.recipienteAmostras = recipienteAmostras;
	}

	/**
	 * @return the referencia
	 */
	public String getReferencia() {
		return referencia;
	}

	/**
	 * @param referencia the referencia to set
	 */
	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}
	
	public String getNomeExpressoComo() {
		if (expressoComo != null && !expressoComo.equals("")) {
			return String.format("%s (%s)", nome, expressoComo);
		}
		return nome;
	}
}
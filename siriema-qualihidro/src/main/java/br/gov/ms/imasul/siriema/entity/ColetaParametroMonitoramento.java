package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.ResultadoParametroMonitoramento;
import br.gov.ms.imasul.siriema.domain.SituacaoParametroMonitoramento;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import com.sun.org.apache.xpath.internal.operations.Bool;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade que representa os Parâmetros de Monitoramento selecionados para Coleta.
 */
@Entity
@Table(name = "f_ColetaParametroMonitoramento")
@NamedQueries({
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByColeta", query = "Select a1 From ColetaParametroMonitoramento a1 Where a1.coleta = :coleta order by a1.coleta.ordem, a1.matriz.nome, a1.parametroMonitoramento.nome"),
	
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByColetaHasAmostra", query = "Select a1 From ColetaParametroMonitoramento a1 Where a1.coleta = :coleta And a1.amostra IS NOT NULL"),
	
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByColetaPlanoMonitoramento", 
		query = "Select a1 From ColetaParametroMonitoramento a1 " +
				"Where a1.coleta = :coleta and a1.coleta.planoMonitoramento = :planoMonitoramento " +
				"and a1.amostra IS NOT NULL " ),
				
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByColetaParametroLaboratorio", 
		query = "Select a1 From ColetaParametroMonitoramento a1 Where a1.coleta = :coleta " +
				"and a1.parametroMonitoramento.determinacaoValor = :determinacaoValor and a1.amostra IS NULL"),
				
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByColetaParametroCampo", 
		query = "Select a1 From ColetaParametroMonitoramento a1 Where a1.coleta = :coleta " +
			"and a1.parametroMonitoramento.determinacaoValor = :determinacaoValor Order by a1.parametroMonitoramento.nome"),
				
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByColetaParametroEdit",
		query = "Select a1 From ColetaParametroMonitoramento a1 Where a1.coleta = :coleta Order by a1.parametroMonitoramento.nome"),
		
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByPlanoMonitoramentoLaboratorio",
		query = "Select a1 From ColetaParametroMonitoramento a1 Where a1.coleta.planoMonitoramento = :planoMonitoramento " +
				"and a1.parametroMonitoramento.determinacaoValor = :determinacaoValor and a1.amostra IS NULL"),
			
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByAmostra", query = "Select a1 From ColetaParametroMonitoramento a1 Where a1.amostra = :amostra Order by a1.parametroMonitoramento.nome"),
	
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByPlanoMonitoramento", 
		query = "Select a1 From ColetaParametroMonitoramento a1 " +
			"Where a1.coleta.planoMonitoramento = :planoMonitoramento order by a1.coleta.ordem"),
			
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByColetaAndTipoParametroMonitoramento", 
		query = "Select a1 From ColetaParametroMonitoramento a1 Where a1.coleta = :coleta " +
			"and a1.parametroMonitoramento.determinacaoValor = :determinacaoValor"),
	
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByColetaAndMatrizAndDeterminacaoParametro", 
		query = "Select cpm From ColetaParametroMonitoramento cpm  "+
				"Where cpm.parametroMonitoramento.determinacaoValor in :determinacaoValor And cpm.amostra is null And cpm.coleta = :coleta and cpm.matriz = :matriz"),
				
	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByParametroMonitoramentoAndPlanoMonitoramento", 
	query = "select cpm from ColetaParametroMonitoramento cpm where exists( select a from Amostra a, PlanoMonitoramento p, Coleta c "
		  + "where cpm.coleta = c and c.planoMonitoramento = p and cpm.parametroMonitoramento = :parametroMonitoramento "
		  + "and p = :planoMonitoramento )"),

	@NamedQuery(name = "ColetaParametroMonitoramento.findAllByColetaComParametroContestadoAndSituacaoContestacao",
		query = "Select cpm From ColetaParametroMonitoramento cpm WHERE cpm.coleta = :coleta " +
				"	AND EXISTS (Select cpmc.id From ColetaParametroMonitoramentoContestacao cpmc WHERE cpmc.coletaParametroMonitoramento = cpm AND cpmc.situacaoContestacaoColeta = :situacaoContestacaoColeta)"),

    @NamedQuery(name = "ColetaParametroMonitoramento.findAllColetaParametroMonitoramentosBySituacao", query = "SELECT cpm FROM ColetaParametroMonitoramento cpm WHERE cpm.coleta = :coleta AND cpm.situacao = :situacaoParametroMonitoramento")
})
public class ColetaParametroMonitoramento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Valor do Parâmetro de Monitoramento coletado.
	 */
	private String valor;
		
	/**
	 * Justificativa para caso o Parâmetro de Monitoramento não tenha sido coletado.
	 */
	private String justificativa;
		
	/**
	 * Amostra no qual o Parâmetro de Monitoramento será analisado.
	 */
	@JoinColumn(name = "amostra_id")
	@ManyToOne(targetEntity = Amostra.class)
	private Amostra amostra;
				
	/**
	 * Entidade que representa a Coleta, definida como o Monitoramento de um Ponto de Monitoramento.
	 */
	@JoinColumn(name = "coleta_id")
	@ManyToOne(targetEntity = Coleta.class)
	private Coleta coleta;
				
	/**
	 * Identifica a Matriz em que o Parâmetro de Monitoramento se encontra na Coleta.
	 */
	@JoinColumn(name = "matriz_id")
	@ManyToOne(targetEntity = Matriz.class)
	private Matriz matriz;
				
	/**
	 * Entidade que representa os Parâmetros de Monitoramento, definidos como os diversos aspectos ou características que podem ser analisados para os Pontos de Monitoramento.
	 */
	@JoinColumn(name = "parametroMonitoramento_id")
	@ManyToOne(targetEntity = ParametroMonitoramento.class)
	@OrderBy("nome")
	private ParametroMonitoramento parametroMonitoramento;
				
	/**
	 * Identifica o Resultado do Parâmetro de Monitoramento.
	 */
	@Column(name = "resultado_id")
	@Enumerated(EnumType.ORDINAL)
	private ResultadoParametroMonitoramento resultado;
				
	/**
	 * Identifica se o valor encontrado para o Parâmetro de Monitoramento está validado ou aprovado.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoParametroMonitoramento situacao;
	
	/**
	 * Valor ou intervalo de referência utilizado no cálculo do resultado do Parâmetro de Monitoramento.
	 */
	private String valorReferencia;
	
	/**
	 * Identifica se esta coleta parametro de monitoramento sera jutifica ou não. 
	 */
	@Transient
	private Boolean visibleJustificativa = false;
	
	@Transient
	private Boolean validarResultado = false;

	@Transient
	private Boolean parametroMonitoramentoSelecionado;


    @JoinColumn(name = "coletaParametroMonitoramento_id")
    @OneToMany(mappedBy = "coletaParametroMonitoramento", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
    private List<ColetaParametroMonitoramentoContestacao> coletaParametroMonitoramentoContestacoes = new ArrayList<ColetaParametroMonitoramentoContestacao>();

    public List<ColetaParametroMonitoramentoContestacao> getColetaParametroMonitoramentoContestacoes() {
        return coletaParametroMonitoramentoContestacoes;
    }

    public void setColetaParametroMonitoramentoContestacoes(List<ColetaParametroMonitoramentoContestacao> coletaParametroMonitoramentoContestacoes) {
        this.coletaParametroMonitoramentoContestacoes = coletaParametroMonitoramentoContestacoes;
    }

	public ColetaParametroMonitoramento() {
	}
	
	public ColetaParametroMonitoramento(Coleta coleta, ParametroMonitoramento parametroMonitoramento) {
		this();
		this.coleta = coleta;
		this.parametroMonitoramento = parametroMonitoramento;
	}
	
	/**
	 * 
	 */
	public String getValor() {
		return this.valor;
	}

	/**
	 * 
	 */
	public void setValor(String valor) {
		this.valor = valor;
	}
		
	/**
	 * 
	 */
	public String getJustificativa() {
		return this.justificativa;
	}

	/**
	 * 
	 */
	public void setJustificativa(String justificativa) {
		this.justificativa = justificativa;
	}
		
	/**
	 * 
	 */
	public Amostra getAmostra() {
		return this.amostra;
	}

	/**
	 * 
	 */
	public void setAmostra(Amostra amostra) {
		this.amostra = amostra;
	}
					
	/**
	 * 
	 */
	public Coleta getColeta() {
		return this.coleta;
	}

	/**
	 * 
	 */
	public void setColeta(Coleta coleta) {
		this.coleta = coleta;
	}
					
	/**
	 * 
	 */
	public Matriz getMatriz() {
		return this.matriz;
	}

	/**
	 * 
	 */
	public void setMatriz(Matriz matriz) {
		this.matriz = matriz;
	}
					
	/**
	 * 
	 */
	public ParametroMonitoramento getParametroMonitoramento() {
		return this.parametroMonitoramento;
	}

	/**
	 * 
	 */
	public void setParametroMonitoramento(ParametroMonitoramento parametroMonitoramento) {
		this.parametroMonitoramento = parametroMonitoramento;
	}
					
	/**
	 * 
	 */
	public ResultadoParametroMonitoramento getResultado() {
		return this.resultado;
	}

	/**
	 * 
	 */
	public void setResultado(ResultadoParametroMonitoramento resultado) {
		this.resultado = resultado;
	}
					
	/**
	 * 
	 */
	public SituacaoParametroMonitoramento getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoParametroMonitoramento situacao) {
		this.situacao = situacao;
	}

	/**
	 * @return the visibleJustificativa
	 */
	public Boolean getVisibleJustificativa() {
		return visibleJustificativa;
	}

	/**
	 * @param visibleJustificativa the visibleJustificativa to set
	 */
	public void setVisibleJustificativa(Boolean visibleJustificativa) {
		this.visibleJustificativa = visibleJustificativa;
	}

	/**
	 * @return the validarResultado
	 */
	public Boolean getValidarResultado() {
		return validarResultado;
	}

	/**
	 * @param validarResultado the validarResultado to set
	 */
	public void setValidarResultado(Boolean validarResultado) {
		this.validarResultado = validarResultado;
	}
	
	/**
	 * Entidade que representa as Variáveis de Parâmetros de Monitoramento medidos em campo em uma Coleta.
	 */
	@OneToMany(mappedBy = "coletaParametroMonitoramento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	@OrderBy("ordemVariavel DESC")
	private List<VariavelColetaParametro> variavelColetaParametros = new ArrayList<VariavelColetaParametro>();
	
	/**
	 * 
	 */
	public List<VariavelColetaParametro> getVariavelColetaParametros() {
		return variavelColetaParametros;
	}

	/**
	 * @param variavelColetaParametros the variavelColetaParametros to set
	 */
	public void setVariavelColetaParametros(
			List<VariavelColetaParametro> variavelColetaParametros) {
		this.variavelColetaParametros = variavelColetaParametros;
	}

	/**
	 * @return the valorReferencia
	 */
	public String getValorReferencia() {
		return valorReferencia;
	}

	/**
	 * @param valorReferencia the valorReferencia to set
	 */
	public void setValorReferencia(String valorReferencia) {
		this.valorReferencia = valorReferencia;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.entity.BaseEntity#equalsIgnoreId(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Override
	public boolean equalsIgnoreId(IBaseEntity obj) {
		ColetaParametroMonitoramento that = (ColetaParametroMonitoramento) obj;
		return this.getColeta().equals(that.getColeta()) 
				&& this.getParametroMonitoramento().equals(that.getParametroMonitoramento()) 
				&& this.getMatriz().equals(that.getMatriz());
	}

	public Boolean getParametroMonitoramentoSelecionado(){
		return parametroMonitoramentoSelecionado;
	}

	public void setParametroMonitoramentoSelecionado(Boolean parametroMonitoramentoSelecionado) {
		this.parametroMonitoramentoSelecionado = parametroMonitoramentoSelecionado;
	}
}
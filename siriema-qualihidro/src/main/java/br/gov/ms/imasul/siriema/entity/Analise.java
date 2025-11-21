
package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa uma Análise laboratorial de um Parâmetro de Monitoramento.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "Analise.findAll", query = "SELECT a from Analise a ORDER BY a.coletaParametroMonitoramento.amostra.numero DESC, a.coletaParametroMonitoramento.parametroMonitoramento.nome ASC"),
	@NamedQuery(name = "Analise.findAllByColetaParametroMonitoramento", query = "Select a From Analise a Where a.coletaParametroMonitoramento = :coletaParametroMonitoramento"),
	@NamedQuery(name = "Analise.findAllByAmostra", query = "SELECT a FROM Analise a, ColetaParametroMonitoramento c WHERE c.amostra = :amostra AND a.coletaParametroMonitoramento = c"),
	@NamedQuery(name = "Analise.findAllByAmostraParametroSituacao", 
		query = "SELECT a FROM Analise a, ColetaParametroMonitoramento c WHERE c.amostra = :amostra AND " +
				" a.coletaParametroMonitoramento = c and a.situacao = :situacao and c.parametroMonitoramento = :parametroMonitoramento"),
	@NamedQuery(name = "Analise.findByColetaParametroMonitoramentoSituacao", query = "Select a From Analise a Where a.coletaParametroMonitoramento = :coletaParametroMonitoramento and a.situacao = :situacao"),
	@NamedQuery(name = "Analise.findByColetaParametroMonitoramento", query = "Select a From Analise a Where a.coletaParametroMonitoramento = :coletaParametroMonitoramento"),
	@NamedQuery(name = "Analise.findAllByParametroMonitoramentoAndPlanoMonitoramento", query = "SELECT a FROM Analise a, ColetaParametroMonitoramento cp, Coleta c "
																						+ "where cp = a.coletaParametroMonitoramento "
																						+ "and c = cp.coleta "
																						+ "and cp.parametroMonitoramento = :parametroMonitoramento "
																						+ "and c.planoMonitoramento = :planoMonitoramento")
})
@Table(name = "f_Analise")
public class Analise extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPrevista;
	
	/**
	 * Data e Hora de Início da Análise.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraInicio;
		
	/**
	 * Data e Hora de Término da Análise.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraTermino;
		
	/**
	 * Arquivo de cálculo da resultado do Parâmetro de Monitoramento analisado.
	 */
	private String arquivoCalculo;
		
	/**
	 * Observações encontradas na realização da Análise.
	 */
	private String observacoes;
		
	/**
	 * Identifica se foram encontrados resíduos na Análise.
	 */
	private Boolean residuos;
		
	/**
	 * Descritivo dos resíduos encontrados na realização da Análise.
	 */
	private String descritivoResiduos;
		
	/**
	 * Resultado do Parâmetro de Monitoramento analisado.
	 */
	private String valor;
		
	/**
	 * Justificativa da Análise. Essa justificativa deve ser informada caso a Análise não tenha sido realizada, tenha sido repetida ou desprezada.
	 */
	private String justificativa;
		
	/**
	 * Parâmetro de Monitoramento analisado.
	 */
	@JoinColumn(name = "coletaParametroMonitoramento_id")
	@ManyToOne(targetEntity = ColetaParametroMonitoramento.class)
	private ColetaParametroMonitoramento coletaParametroMonitoramento;
				
	/**
	 * Identifica a situação em que a Análise se encontra.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoAnalise situacao;
				
	/**
	 * Técnico responsável pela Análise.
	 */
	@JoinColumn(name = "tecnicoResponsavel_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnicoResponsavel;
				
	/**
	 * 
	 */
	public Date getDataHoraInicio() {
		return this.dataHoraInicio;
	}

	/**
	 * 
	 */
	public void setDataHoraInicio(Date dataHoraInicio) {
		this.dataHoraInicio = dataHoraInicio;
	}
		
	/**
	 * 
	 */
	public Date getDataHoraTermino() {
		return this.dataHoraTermino;
	}

	/**
	 * 
	 */
	public void setDataHoraTermino(Date dataHoraTermino) {
		this.dataHoraTermino = dataHoraTermino;
	}
		
	/**
	 * 
	 */
	public String getArquivoCalculo() {
		return this.arquivoCalculo;
	}

	/**
	 * 
	 */
	public void setArquivoCalculo(String arquivoCalculo) {
		this.arquivoCalculo = arquivoCalculo;
	}
		
	/**
	 * 
	 */
	public String getObservacoes() {
		return this.observacoes;
	}

	/**
	 * 
	 */
	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}
		
	/**
	 * 
	 */
	public Boolean getResiduos() {
		return this.residuos;
	}

	/**
	 * 
	 */
	public void setResiduos(Boolean residuos) {
		this.residuos = residuos;
	}
		
	/**
	 * 
	 */
	public String getDescritivoResiduos() {
		return this.descritivoResiduos;
	}

	/**
	 * 
	 */
	public void setDescritivoResiduos(String descritivoResiduos) {
		this.descritivoResiduos = descritivoResiduos;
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
	public ColetaParametroMonitoramento getColetaParametroMonitoramento() {
		return this.coletaParametroMonitoramento;
	}

	/**
	 * 
	 */
	public void setColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) {
		this.coletaParametroMonitoramento = coletaParametroMonitoramento;
	}
					
	/**
	 * 
	 */
	public SituacaoAnalise getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoAnalise situacao) {
		this.situacao = situacao;
	}
					
	/**
	 * 
	 */
	public PessoaFisica getTecnicoResponsavel() {
		return this.tecnicoResponsavel;
	}

	/**
	 * 
	 */
	public void setTecnicoResponsavel(PessoaFisica tecnicoResponsavel) {
		this.tecnicoResponsavel = tecnicoResponsavel;
	}
					
	/**
	 * Entidade que representa as Variáveis de Análise utilizadas na Análise do Parâmetro de Monitoramento.
	 */
	@OneToMany(mappedBy = "analise", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
//	@OrderBy("ordemVariavel DESC")
	private List<VariavelAnalise> variavelAnalises = new ArrayList<VariavelAnalise>();
	
	/**
	 * 
	 */
	public List<VariavelAnalise> getVariavelAnalises() {
		return orderByOrdemVariavel();
	}

	private List<VariavelAnalise> orderByOrdemVariavel() {
		VariavelAnalise[] variavelAnalies = new VariavelAnalise[variavelAnalises.size()];
		int index = 0;
		for(VariavelAnalise variavelAnalie : variavelAnalises){
			variavelAnalies[index] = variavelAnalie;
			index++;
		}
		VariavelAnalise aux = null;
		for(int i = 0; i < variavelAnalies.length - 1;i++){
			for(int j = i; j < variavelAnalies.length;j++){
				if(variavelAnalies[i].getOrdemVariavel() == null || variavelAnalies[j].getOrdemVariavel() == null) continue;
				if(variavelAnalies[i].getOrdemVariavel() < variavelAnalies[j].getOrdemVariavel()){
					aux = variavelAnalies[j];
					variavelAnalies[j] = variavelAnalies[i];
					variavelAnalies[i] = aux;
				}
			}
		}
		variavelAnalises = new ArrayList<>();
		for(VariavelAnalise variavelAnalie : variavelAnalies){
			variavelAnalises.add(variavelAnalie);
		}
		return variavelAnalises;
	}
	public void setVariavelAnalises(List<VariavelAnalise> variaveis) {
		this.variavelAnalises = variaveis;
	}

	public Date getDataPrevista() {
		return dataPrevista;
	}

	public void setDataPrevista(Date dataPrevista) {
		this.dataPrevista = dataPrevista;
	}
}
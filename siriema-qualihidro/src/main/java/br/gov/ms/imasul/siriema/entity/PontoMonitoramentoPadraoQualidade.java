
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Padrões de Qualidade que devem ser seguidos pelo Ponto de Monitoramento.
 */
@Entity
@Table(name = "f_PontoMonitoramentoPadraoQualidade")
@NamedQueries({
	@NamedQuery(name = "PontoMonitoramentoPadraoQualidade.findAllByPontoMonitoramento", query = "Select a1 From PontoMonitoramentoPadraoQualidade a1 Where a1.pontoMonitoramento = :pontoMonitoramento"),
	@NamedQuery(name = "PontoMonitoramentoPadraoQualidade.findAllByPontoMonitoramentoMatriz", query = "Select a1 From PontoMonitoramentoPadraoQualidade a1 Where a1.pontoMonitoramento = :pontoMonitoramento and a1.matriz = :matriz")
})
public class PontoMonitoramentoPadraoQualidade extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Identifica em qual Matriz o Ponto de Monitoramento deve seguir determinado Padrão de Qualidade.
	 */
	@JoinColumn(name = "matriz_id")
	@ManyToOne(targetEntity = Matriz.class)
	private Matriz matriz;
				
	/**
	 * Entidade que representa os Padrões de Qualidade, definidos como os valores de referência que devem ser atingidos para alcançar determinado nível de qualidade.
	 */
	@JoinColumn(name = "padraoQualidade_id")
	@ManyToOne(targetEntity = PadraoQualidade.class)
	private PadraoQualidade padraoQualidade;
				
	/**
	 * Entidade que representa os Pontos de Monitoramento, definidos como um local ou uma estação de monitoramento.
	 */
	@JoinColumn(name = "pontoMonitoramento_id")
	@ManyToOne(targetEntity = PontoMonitoramento.class)
	private PontoMonitoramento pontoMonitoramento;
				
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
	public PadraoQualidade getPadraoQualidade() {
		return this.padraoQualidade;
	}

	/**
	 * 
	 */
	public void setPadraoQualidade(PadraoQualidade padraoQualidade) {
		this.padraoQualidade = padraoQualidade;
	}
					
	/**
	 * 
	 */
	public PontoMonitoramento getPontoMonitoramento() {
		return this.pontoMonitoramento;
	}

	/**
	 * 
	 */
	public void setPontoMonitoramento(PontoMonitoramento pontoMonitoramento) {
		this.pontoMonitoramento = pontoMonitoramento;
	}
					
}
		
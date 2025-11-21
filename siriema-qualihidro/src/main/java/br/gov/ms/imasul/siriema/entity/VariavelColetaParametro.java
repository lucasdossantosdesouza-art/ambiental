
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Variáveis de Parâmetros de Monitoramento medidos em campo em uma Coleta.
 */
@Entity
@Table(name = "f_VariavelColetaParametro")
@NamedQueries({
	@NamedQuery(name = "VariavelColetaParametro.findAllByColetaParametroMonitoramento", query = "Select a1 From VariavelColetaParametro a1 Where a1.coletaParametroMonitoramento = :coletaParametroMonitoramento Order by a1.ordemVariavel DESC")
})
public class VariavelColetaParametro extends BaseEntity implements Comparable<VariavelColetaParametro> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome da Variável.
	 */
	private String nomeVariavel;
		
	/**
	 * Valor da Variável.
	 */
	private String valorVariavel;
	
	/**
	 * Identifica a ordem que deve ser exibida a Variável de Análise.
	 */
	private Integer ordemVariavel;
		
	/**
	 * Parâmetro de Monitoramento medido em campo da qual a Variável de faz referência.
	 */
	@JoinColumn(name = "coletaParametroMonitoramento_id")
	@ManyToOne(targetEntity = ColetaParametroMonitoramento.class)
	public ColetaParametroMonitoramento coletaParametroMonitoramento;
				
	/**
	 * 
	 */
	public String getNomeVariavel() {
		return this.nomeVariavel;
	}

	/**
	 * 
	 */
	public void setNomeVariavel(String nomeVariavel) {
		this.nomeVariavel = nomeVariavel;
	}
		
	/**
	 * 
	 */
	public String getValorVariavel() {
		return this.valorVariavel;
	}

	/**
	 * 
	 */
	public void setValorVariavel(String valorVariavel) {
		this.valorVariavel = valorVariavel;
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
	 * @return the ordemVariavel
	 */
	public Integer getOrdemVariavel() {
		return ordemVariavel;
	}

	/**
	 * @param ordemVariavel the ordemVariavel to set
	 */
	public void setOrdemVariavel(Integer ordemVariavel) {
		this.ordemVariavel = ordemVariavel;
	}
	
	@Override
	public int compareTo(VariavelColetaParametro variavel) {
        if (this.ordemVariavel < variavel.ordemVariavel) {
            return -1;
        }
        if (this.ordemVariavel > variavel.ordemVariavel) {
            return 1;
        }
        return 0;
    }
}
		
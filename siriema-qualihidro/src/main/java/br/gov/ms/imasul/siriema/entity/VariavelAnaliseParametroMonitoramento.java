package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Variáveis de Análise específicas do Parâmetro de Monitoramento.
 */
@Entity
@Table(name = "f_VariavelAnaliseParametroMonitoramento")
@NamedQueries({
	@NamedQuery(name = "VariavelAnaliseParametroMonitoramento.findAllByParametroMonitoramento", query = "Select a1 From VariavelAnaliseParametroMonitoramento a1 Where a1.parametroMonitoramento = :parametroMonitoramento Order by a1.ordem DESC"),
	@NamedQuery(name = "VariavelAnaliseParametroMonitoramento.findAllByParametroMonitoramentoOrderByNome", query = "Select a1 From VariavelAnaliseParametroMonitoramento a1 Where a1.parametroMonitoramento = :parametroMonitoramento Order by a1.nome ASC ")
})
public class VariavelAnaliseParametroMonitoramento extends BaseEntity implements Comparable<VariavelAnaliseParametroMonitoramento> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome da Variável de Análise.
	 */
	private String nome;
		
	/**
	 * Identifica a ordem que deve ser exibida a Variável de Análise.
	 */
	private Integer ordem;
	
	/**
	 * Parâmetro de Monitoramento a qual a Variável de Análise faz referência.
	 */
	@JoinColumn(name = "parametroMonitoramento_id")
	@ManyToOne(targetEntity = ParametroMonitoramento.class)
	private ParametroMonitoramento parametroMonitoramento;
	
	/**
	 * Nome Formatado da Variável de Análise.
	 */
	private String nomeFormatado;
	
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
	 * @return the ordem
	 */
	public Integer getOrdem() {
		return ordem;
	}

	/**
	 * @param ordem the ordem to set
	 */
	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}
	
	/**
	 * 
	 */
	public String getNomeFormatado() {
		return this.nomeFormatado;
	}

	/**
	 * 
	 */
	public void setNomeFormatado(String nomeFormatado) {
		this.nomeFormatado = nomeFormatado;
	}
	
	@Override
	public int compareTo(VariavelAnaliseParametroMonitoramento variavel) {
		if (this.ordem != null) {
	        if (this.ordem < variavel.ordem) {
	            return -1;
	        }
	        if (this.ordem > variavel.ordem) {
	            return 1;
	        }
		}
        return 0;
    }
	
	public int compareToAsc(VariavelAnaliseParametroMonitoramento variavel) {
		if (this.ordem != null) {
			if (this.ordem > variavel.ordem) {
				return -1;
			}
			if (this.ordem < variavel.ordem) {
				return 1;
			}
		}
		return 0;
	}
	
	@PrePersist
	public void setNomeText() {
		this.nome = nomeFormatado.replaceAll("\\<[^>]*>","");
	}
}
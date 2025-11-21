
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import br.gov.ms.sgi.crud.entity.IBaseEntity;

/**
 * Entidade que representa as Variáveis de Análise utilizadas na Análise do Parâmetro de Monitoramento.
 */
@Entity
@Table(name = "f_VariavelAnalise")
@NamedQueries({
	@NamedQuery(name = "VariavelAnalise.findAllByAnalise", query = "Select a1 From VariavelAnalise a1 Where a1.analise = :analise order by a1.ordemVariavel ASC")
})
public class VariavelAnalise extends BaseEntity implements Comparable<VariavelAnalise> {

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
	 * Análise da qual a Variável pertence.
	 */
	@JoinColumn(name = "analise_id")
	@ManyToOne(targetEntity = Analise.class)
	private Analise analise;
	
	@Transient
	private String nomeVariavelFormatado;

	public VariavelAnalise(
			VariavelAnaliseParametroMonitoramento variavelAnaliseParametroMonitoramento) {
		this.nomeVariavel = variavelAnaliseParametroMonitoramento.getNome();
		this.ordemVariavel = variavelAnaliseParametroMonitoramento.getOrdem();
	}
	public VariavelAnalise() {
		// TODO Auto-generated constructor stub
	}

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
	public Analise getAnalise() {
		return this.analise;
	}

	/**
	 *
	 */
	public void setAnalise(Analise analise) {
		this.analise = analise;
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
	public int compareTo(VariavelAnalise variavel) {
		if (this.ordemVariavel != null) {
			if (this.ordemVariavel < variavel.ordemVariavel) {
				return -1;
			}
			if (this.ordemVariavel > variavel.ordemVariavel) {
				return 1;
			}
		}
		return 0;
    }
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.entity.BaseEntity#equalsIgnoreId(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Override
	public boolean equalsIgnoreId(IBaseEntity obj) {
		VariavelAnalise that = (VariavelAnalise) obj;
		return this.getNomeVariavel().equals(that.getNomeVariavel())
				&& this.getAnalise().equals(that.getAnalise());
	}

	
}

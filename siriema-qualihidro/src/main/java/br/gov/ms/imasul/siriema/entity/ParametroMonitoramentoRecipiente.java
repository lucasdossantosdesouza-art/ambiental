package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Recipientes que a Amostra, que o Parâmetro de Monitoramento vai ser analisado, pode ser armazenada.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "ParametroMonitoramentoRecipiente.findAllByRecipiente", query = "SELECT a from ParametroMonitoramentoRecipiente a Where a.recipienteAmostra = :recipienteAmostra"),
	@NamedQuery(name = "ParametroMonitoramentoRecipiente.findAllByParametroMonitoramento", query = "Select a1 From ParametroMonitoramentoRecipiente a1 Where a1.parametroMonitoramento = :parametroMonitoramento")
})
@Table(name = "f_ParametroMonitoramentoRecipiente")
public class ParametroMonitoramentoRecipiente extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Entidade que representa os Parâmetros de Monitoramento, definidos como os diversos aspectos ou características que podem ser analisados para os Pontos de Monitoramento.
	 */
	@JoinColumn(name = "parametroMonitoramento_id")
	@ManyToOne(targetEntity = ParametroMonitoramento.class)
	private ParametroMonitoramento parametroMonitoramento;

	/**
	 * Entidade que representa os Recipientes para armazenamento das Amostras.
	 */
	@JoinColumn(name = "recipienteAmostra_id")
	@ManyToOne(targetEntity = RecipienteAmostra.class)
	private RecipienteAmostra recipienteAmostra;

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
	public RecipienteAmostra getRecipienteAmostra() {
		return this.recipienteAmostra;
	}

	/**
	 *
	 */
	public void setRecipienteAmostra(RecipienteAmostra recipienteAmostra) {
		this.recipienteAmostra = recipienteAmostra;
	}

}
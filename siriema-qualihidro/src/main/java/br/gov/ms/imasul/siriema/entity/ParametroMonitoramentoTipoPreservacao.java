package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Tipos de Preservação que uma Amostra deve ser mantida para que este Parâmetro de Monitoramento possa ser analisado.
 */
@Entity
@Table(name = "f_ParametroMonitoramentoTipoPreservacao")
@NamedQueries({
	@NamedQuery(name = "ParametroMonitoramentoTipoPreservacao.findAllByParametroMonitoramento", query = "Select a1 From ParametroMonitoramentoTipoPreservacao a1 Where a1.parametroMonitoramento = :parametroMonitoramento")
})
public class ParametroMonitoramentoTipoPreservacao extends BaseEntity {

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
	 * Entidade que representa os Tipos de Preservação a que uma Amostra pode ser submetida para sua conservação.
	 */
	@JoinColumn(name = "tipoPreservacaoAmostra_id")
	@ManyToOne(targetEntity = TipoPreservacaoAmostra.class)
	private TipoPreservacaoAmostra tipoPreservacaoAmostra;
				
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
	public TipoPreservacaoAmostra getTipoPreservacaoAmostra() {
		return this.tipoPreservacaoAmostra;
	}

	/**
	 * 
	 */
	public void setTipoPreservacaoAmostra(TipoPreservacaoAmostra tipoPreservacaoAmostra) {
		this.tipoPreservacaoAmostra = tipoPreservacaoAmostra;
	}
					
}
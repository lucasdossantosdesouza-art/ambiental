package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "f_processoempreendimentodetalhamento")
@AttributeOverride(name = "id", column = @Column(name = "pkProcessoEmpreendimentoDetalhamento"))
@NamedQueries({
	@NamedQuery(name = "ProcessoEmpreendimentoDetalhamento.findAllByTipoProcessoTipoEmpreendimento", query = "Select a1 From ProcessoEmpreendimentoDetalhamento a1 Where a1.tipoProcessoTipoEmpreendimento = :tipoProcessoTipoEmpreendimento")
})
public class ProcessoEmpreendimentoDetalhamento extends BaseEntity{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoProcessoTipoEmpreendimento.class)
	@JoinColumn(name = "fkTipoProcessoTipoEmpreendimento")
	private TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = BlocoDetalhamento.class)
	@JoinColumn(name = "fkBlocoDetalhamento")
	private BlocoDetalhamento blocoDetalhamento;
	
	public ProcessoEmpreendimentoDetalhamento() {
	}
	
	public ProcessoEmpreendimentoDetalhamento(TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento, BlocoDetalhamento blocoDetalhamento) {
		this.tipoProcessoTipoEmpreendimento = tipoProcessoTipoEmpreendimento;
		this.blocoDetalhamento = blocoDetalhamento;
	}

	public Integer getPkProcessoEmpreendimentoDetalhamento() {
		return id;
	}

	public void setPkProcessoEmpreendimentoDetalhamento(
			Integer pkProcessoEmpreendimentoDetalhamento) {
		this.id = pkProcessoEmpreendimentoDetalhamento;
	}

	public TipoProcessoTipoEmpreendimento getTipoProcessoTipoEmpreendimento() {
		return tipoProcessoTipoEmpreendimento;
	}

	public void setTipoProcessoTipoEmpreendimento(
			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento) {
		this.tipoProcessoTipoEmpreendimento = tipoProcessoTipoEmpreendimento;
	}

	public BlocoDetalhamento getBlocoDetalhamento() {
		return blocoDetalhamento;
	}

	public void setBlocoDetalhamento(BlocoDetalhamento blocoDetalhamento) {
		this.blocoDetalhamento = blocoDetalhamento;
	}
}

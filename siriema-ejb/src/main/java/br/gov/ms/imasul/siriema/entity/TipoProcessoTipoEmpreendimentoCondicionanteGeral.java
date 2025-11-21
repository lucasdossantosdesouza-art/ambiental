package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import br.gov.ms.sgi.crud.entity.IBaseEntity;

@Entity
@Table( name = "f_tipoprocessotipoempreendimentocondicionantegeral" )
@AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoTipoEmpreendimentoCondicionanteGeral"))
public class TipoProcessoTipoEmpreendimentoCondicionanteGeral extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = CondicionanteGeral.class )
	@JoinColumn( name = "fkcondicionanteGeral" )
	private CondicionanteGeral condicionanteGeral;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = TipoProcesso.class )
	@JoinColumn( name = "fktipoProcesso" )
	private TipoProcesso tipoProcesso;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = TipoEmpreendimento.class )
	@JoinColumn( name = "fktipoEmpreendimento" )
	private TipoEmpreendimento tipoEmpreendimento;
	
	/**
	 * Entidade que representa os Tipos de Empreendimento associados a um Tipo de Processo.
	 */
	@JoinColumn(name = "tipoProcessoTipoEmpreendimento_id")
	@ManyToOne(targetEntity = TipoProcessoTipoEmpreendimento.class)
	private TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento;

	public Integer getPkTipoProcessoTipoEmpreendimentoCondicionanteGeral() {
		return id;
	}

	public void setPkTipoProcessoTipoEmpreendimentoCondicionanteGeral(
			Integer pkTipoProcessoTipoEmpreendimentoCondicionanteGeral) {
		this.id = pkTipoProcessoTipoEmpreendimentoCondicionanteGeral;
	}

	public CondicionanteGeral getCondicionanteGeral() {
		return condicionanteGeral;
	}

	public void setCondicionanteGeral(CondicionanteGeral condicionanteGeral) {
		this.condicionanteGeral = condicionanteGeral;
	}

	public TipoProcesso getTipoProcesso() {
		return tipoProcesso;
	}

	public void setTipoProcesso(TipoProcesso tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}

	public TipoEmpreendimento getTipoEmpreendimento() {
		return tipoEmpreendimento;
	}

	public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
		this.tipoEmpreendimento = tipoEmpreendimento;
	}

	public TipoProcessoTipoEmpreendimento getTipoProcessoTipoEmpreendimento() {
		return tipoProcessoTipoEmpreendimento;
	}

	public void setTipoProcessoTipoEmpreendimento(
			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento) {
		this.tipoProcessoTipoEmpreendimento = tipoProcessoTipoEmpreendimento;
	}
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.entity.BaseEntity#equalsIgnoreId(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Override
	public boolean equalsIgnoreId(IBaseEntity obj) {
		TipoProcessoTipoEmpreendimentoCondicionanteGeral that = (TipoProcessoTipoEmpreendimentoCondicionanteGeral) obj;
		if (this.getCondicionanteGeral().equals(that.getCondicionanteGeral())
				&& this.getTipoProcessoTipoEmpreendimento().equals(that.getTipoProcessoTipoEmpreendimento())
				&& this.getTipoProcesso().equals(that.getTipoProcesso())) {
			return true;
		} else {
			return false;
		}
	}

	@PrePersist
	public void atualizaRelacoes(){
		this.tipoEmpreendimento = tipoProcessoTipoEmpreendimento.getTipoEmpreendimento();
		this.tipoProcesso = tipoProcessoTipoEmpreendimento.getTipoProcesso();
	}
}

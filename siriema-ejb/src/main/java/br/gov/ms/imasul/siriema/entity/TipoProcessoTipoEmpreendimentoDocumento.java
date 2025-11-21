package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "f_TipoProcessoTipoEmpreendimentoDocumento")
@AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoTipoEmpreendimentoDocumento"))
public class TipoProcessoTipoEmpreendimentoDocumento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Documento.class )
	@JoinColumn( name = "fkDocumento" )
	private Documento documento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = TipoProcesso.class )
	@JoinColumn( name = "fkTipoProcesso" )
	private TipoProcesso tipoProcesso;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = TipoEmpreendimento.class )
	@JoinColumn( name = "fkTipoEmpreendimento" )
	private TipoEmpreendimento tipoEmpreendimento;


	/**
	 * Documento Obrigatório ou Opcional..
	 * (0 = Opcional, 1 = Obrigatório)
	 */
	private boolean docObrigatorio;
	
	/**
	 * Entidade que representa os Tipos de Empreendimento associados a um Tipo de Processo.
	 */
	@JoinColumn(name = "tipoProcessoTipoEmpreendimento_id")
	@ManyToOne(targetEntity = TipoProcessoTipoEmpreendimento.class)
	private TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento;


	public Integer getPkTipoProcessoTipoEmpreendimentoDocumento() {
		return id;
	}


	public void setPkTipoProcessoTipoEmpreendimentoDocumento(
			Integer pkTipoProcessoTipoEmpreendimentoDocumento) {
		this.id = pkTipoProcessoTipoEmpreendimentoDocumento;
	}


	public Documento getDocumento() {
		return documento;
	}


	public void setDocumento(Documento documento) {
		this.documento = documento;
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


	public boolean isDocObrigatorio() {
		return docObrigatorio;
	}


	public void setDocObrigatorio(boolean docObrigatorio) {
		this.docObrigatorio = docObrigatorio;
	}


	public TipoProcessoTipoEmpreendimento getTipoProcessoTipoEmpreendimento() {
		return tipoProcessoTipoEmpreendimento;
	}


	public void setTipoProcessoTipoEmpreendimento(
			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento) {
		this.tipoProcessoTipoEmpreendimento = tipoProcessoTipoEmpreendimento;
	}
	
	@PrePersist
	public void atualizaRelacoes(){
		this.tipoEmpreendimento = tipoProcessoTipoEmpreendimento.getTipoEmpreendimento();
		this.tipoProcesso = tipoProcessoTipoEmpreendimento.getTipoProcesso();
	}
}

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

 /**
 *
 */
@Entity
@Table(name = "f_tipoprocessoreferencialegal")
@AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoReferenciaLegal"))
@NamedQueries( {
	@NamedQuery(name = "TipoProcessoReferenciaLegal.findAllByTipoProcesso", query = "Select tprl From TipoProcessoReferenciaLegal tprl Where tprl.tipoProcesso = :tipoProcesso")})
public class TipoProcessoReferenciaLegal extends BaseEntity{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = ReferenciaLegal.class)
	@JoinColumn(name = "fkReferenciaLegal")
	private ReferenciaLegal referenciaLegal;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoProcesso.class)
	@JoinColumn(name = "fkTipoProcesso")
	private TipoProcesso tipoProcesso;

	public Integer getPkTipoProcessoReferenciaLegal() {
		return id;
	}

	public void setPkTipoProcessoReferenciaLegal(
			Integer pkTipoProcessoReferenciaLegal) {
		this.id = pkTipoProcessoReferenciaLegal;
	}

	public ReferenciaLegal getReferenciaLegal() {
		return referenciaLegal;
	}

	public void setReferenciaLegal(ReferenciaLegal referenciaLegal) {
		this.referenciaLegal = referenciaLegal;
	}

	public TipoProcesso getTipoProcesso() {
		return tipoProcesso;
	}

	public void setTipoProcesso(TipoProcesso tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}
}

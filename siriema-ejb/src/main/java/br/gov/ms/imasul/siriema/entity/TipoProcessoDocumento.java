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
@Table( name = "f_tipoprocessodocumento" )
@AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoDocumento"))
@NamedQueries( {
	@NamedQuery(name = "TipoProcessoDocumento.findAllByTipoProcesso", query = "Select tpd From TipoProcessoDocumento tpd Where tpd.tipoProcesso = :tipoProcesso" +
						" ORDER BY tpd.documento.nome")})
public class TipoProcessoDocumento extends BaseEntity {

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
	 * @return the pkTipoProcessoDocumento
	 */
	public Integer getPkTipoProcessoDocumento() {
		return id;
	}

	/**
	 * @param pkTipoProcessoDocumento the pkTipoProcessoDocumento to set
	 */
	public void setPkTipoProcessoDocumento(Integer pkTipoProcessoDocumento) {
		this.id = pkTipoProcessoDocumento;
	}

	/**
	 * @return the documento
	 */
	public Documento getDocumento() {
		return documento;
	}

	/**
	 * @param documento the documento to set
	 */
	public void setDocumento(Documento documento) {
		this.documento = documento;
	}

	/**
	 * @return the tipoProcesso
	 */
	public TipoProcesso getTipoProcesso() {
		return tipoProcesso;
	}

	/**
	 * @param tipoProcesso the tipoProcesso to set
	 */
	public void setTipoProcesso(TipoProcesso tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}

}

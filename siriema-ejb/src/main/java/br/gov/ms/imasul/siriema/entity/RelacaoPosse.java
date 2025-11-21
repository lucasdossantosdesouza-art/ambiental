/**
 * 
 */
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoRelacaoPosse;
import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "f_RelacaoPosse")
@AttributeOverride(name = "id", column = @Column(name = "pkRelacaoPosse"))
public class RelacaoPosse extends BaseEntity  {

	private static final long serialVersionUID = 1L;

	/**
	 * Nome da Relação de Posse.
	 */
	private String nome;
	
	/**
	 * Identifica  o Tipo de Relação de Posse.
	 */
	@Column(name = "tipo_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoRelacaoPosse tipo;
	
	/**
	 *  Modelo de Documento para o Tipo de Documento
	 */
	@JoinColumn(name = "modeloDocumento_id")
	@OneToOne(targetEntity = Documento.class)
	private Documento modeloDocumento;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getPkRelacaoPosse() {
		return id;
	}

	public void setPkRelacaoPosse(Integer pkRelacaoPosse) {
		this.id = pkRelacaoPosse;
	}
	
	public TipoRelacaoPosse getTipo() {
		return this.tipo;
	}

	public void setTipo(TipoRelacaoPosse tipo) {
		this.tipo = tipo;
	}

	public Documento getModeloDocumento() {
		return modeloDocumento;
	}

	public void setModeloDocumento(Documento modeloDocumento) {
		this.modeloDocumento = modeloDocumento;
	}
	
}

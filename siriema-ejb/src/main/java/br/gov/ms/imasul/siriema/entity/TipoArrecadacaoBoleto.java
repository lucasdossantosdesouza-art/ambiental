/**
 * 
 */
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
 * @author Daniel Pires Martins
 * @since 03/12/2010
 */
@Entity
@Table(name = "f_tipoarrecadacaoboleto")
@NamedQueries({ @NamedQuery(name = "findTipoArrecadacaoBoletoAllSemRaiz", query = "Select t from TipoArrecadacaoBoleto t Where t.id > 1 Order By t.nome"),
				@NamedQuery(name = "TipoArrecadacaoBoleto.findByCodigo", query = "Select t from TipoArrecadacaoBoleto t Where t.codigo = :codigo")
})
@AttributeOverride(name = "id", column = @Column(name = "pkTipoArrecadacaoBoleto"))
public class TipoArrecadacaoBoleto extends BaseEntity {

	private static final long serialVersionUID = 1L;

	/**
	 * Nome do tipo de arrecadação de boleto
	 */
	private String nome;

	/**
	 * Código informado pelo administrador
	 */
	private String codigo;

	/**
	 * Auto relacionamento pq esta entidade eh uma árvore.
	 */
	@ManyToOne(targetEntity = TipoArrecadacaoBoleto.class)
	@JoinColumn(name = "fkTipoArrecadacaoBoleto")
	private TipoArrecadacaoBoleto tipoArrecadacaoBoleto;

	/**
	 * @return the pkTipoArrecadacaoBoleto
	 */
	public Integer getPkTipoArrecadacaoBoleto() {
		return this.id;
	}

	/**
	 * @param pkTipoArrecadacaoBoleto
	 *            the pkTipoArrecadacaoBoleto to set
	 */
	public void setPkTipoArrecadacaoBoleto(Integer param) {
		this.id = param;
	}

	/**
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * @param nome
	 *            the nome to set
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * @return the codigo
	 */
	public String getCodigo() {
		return codigo;
	}

	/**
	 * @param codigo
	 *            the codigo to set
	 */
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	/**
	 * @return the tipoArrecadacaoBoleto
	 */
	public TipoArrecadacaoBoleto getTipoArrecadacaoBoleto() {
		return tipoArrecadacaoBoleto;
	}

	/**
	 * @param tipoArrecadacaoBoleto
	 *            the tipoArrecadacaoBoleto to set
	 */
	public void setTipoArrecadacaoBoleto(TipoArrecadacaoBoleto tipoArrecadacaoBoleto) {
		this.tipoArrecadacaoBoleto = tipoArrecadacaoBoleto;
	}
}

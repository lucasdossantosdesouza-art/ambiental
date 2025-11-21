
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Bacias de uma Ação de Educação Ambiental.
 */
@Entity
@Table(name = "f_AcaoEducacaoBacia")
@NamedQueries({
	@NamedQuery(name = "AcaoEducacaoBacia.findAllByAcaoEducacao", query = "Select a1 From AcaoEducacaoBacia a1 Where a1.acaoEducacao = :acaoEducacao")
})
public class AcaoEducacaoBacia extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Entidade que representa uma Ação de Educação Ambiental
	 */
	@JoinColumn(name = "acaoEducacao_id")
	@ManyToOne(targetEntity = AcaoEducacao.class)
	private AcaoEducacao acaoEducacao;

	/**
	 * Entidade para representação das Bacias e Sub-Bacias Hidrográficas.
	 */
	@JoinColumn(name = "bacia_id")
	@ManyToOne(targetEntity = Bacia.class)
	private Bacia bacia;

	/**
	 *
	 */
	public AcaoEducacao getAcaoEducacao() {
		return this.acaoEducacao;
	}

	/**
	 *
	 */
	public void setAcaoEducacao(AcaoEducacao acaoEducacao) {
		this.acaoEducacao = acaoEducacao;
	}

	/**
	 *
	 */
	public Bacia getBacia() {
		return this.bacia;
	}

	/**
	 *
	 */
	public void setBacia(Bacia bacia) {
		this.bacia = bacia;
	}

}

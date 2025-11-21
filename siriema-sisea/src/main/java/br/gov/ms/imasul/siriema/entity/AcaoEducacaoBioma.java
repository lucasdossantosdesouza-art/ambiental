
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa o Bioma da Ação de Educação Ambiental.
 */
@Entity
@Table(name = "f_AcaoEducacaoBioma")
@NamedQueries({
	@NamedQuery(name = "AcaoEducacaoBioma.findAllByAcaoEducacao", query = "Select a1 From AcaoEducacaoBioma a1 Where a1.acaoEducacao = :acaoEducacao")
})
public class AcaoEducacaoBioma extends BaseEntity {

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
	 * Enum que identifica a qual Bioma uma Ação de Educação Ambiental pode pertencer.
	 */
	@JoinColumn(name = "bioma_id")
	@ManyToOne(targetEntity = Bioma.class)
	private Bioma bioma;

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
	public Bioma getBioma() {
		return this.bioma;
	}

	/**
	 *
	 */
	public void setBioma(Bioma bioma) {
		this.bioma = bioma;
	}

}

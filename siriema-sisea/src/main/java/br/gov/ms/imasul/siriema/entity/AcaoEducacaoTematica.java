
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a Temática de uma Ação de Educação Ambiental.
 */
@Entity
@Table(name = "f_AcaoEducacaoTematica")
@NamedQueries({
	@NamedQuery(name = "AcaoEducacaoTematica.findAllByAcaoEducacao", query = "Select a1 From AcaoEducacaoTematica a1 Where a1.acaoEducacao = :acaoEducacao")
})
public class AcaoEducacaoTematica extends BaseEntity {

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
	 * Entidade que representa as Temáticas de uma ação de Educação Ambiental
	 */
	@JoinColumn(name = "tematicaAcao_id")
	@ManyToOne(targetEntity = TematicaAcao.class)
	private TematicaAcao tematicaAcao;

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
	public TematicaAcao getTematicaAcao() {
		return this.tematicaAcao;
	}

	/**
	 *
	 */
	public void setTematicaAcao(TematicaAcao tematicaAcao) {
		this.tematicaAcao = tematicaAcao;
	}

}


package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a Motivação de uma Ação de Educação Ambiental.
 */
@Entity
@Table(name = "f_AcaoEducacaoMotivacao")
@NamedQueries({
	@NamedQuery(name = "AcaoEducacaoMotivacao.findAllByAcaoEducacao", query = "Select a1 From AcaoEducacaoMotivacao a1 Where a1.acaoEducacao = :acaoEducacao")
})
public class AcaoEducacaoMotivacao extends BaseEntity {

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
	 * Entidade que representa a Motivação de uma ação de Educação Ambiental
	 */
	@JoinColumn(name = "motivacaoAcao_id")
	@ManyToOne(targetEntity = MotivacaoAcao.class)
	private MotivacaoAcao motivacaoAcao;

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
	public MotivacaoAcao getMotivacaoAcao() {
		return this.motivacaoAcao;
	}

	/**
	 *
	 */
	public void setMotivacaoAcao(MotivacaoAcao motivacaoAcao) {
		this.motivacaoAcao = motivacaoAcao;
	}

}

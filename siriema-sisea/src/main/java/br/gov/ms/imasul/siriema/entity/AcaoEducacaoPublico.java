
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa o Público Alvo de uma Ação de Educação Ambiental.
 */
@Entity
@Table(name = "f_AcaoEducacaoPublico")
@NamedQueries({
	@NamedQuery(name = "AcaoEducacaoPublico.findAllByAcaoEducacao", query = "Select a1 From AcaoEducacaoPublico a1 Where a1.acaoEducacao = :acaoEducacao")
})
public class AcaoEducacaoPublico extends BaseEntity {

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
	 * Entidade que representa o Público Alvo de uma ação de Educação Ambiental
	 */
	@JoinColumn(name = "publicoAcao_id")
	@ManyToOne(targetEntity = PublicoAcao.class)
	private PublicoAcao publicoAcao;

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
	public PublicoAcao getPublicoAcao() {
		return this.publicoAcao;
	}

	/**
	 *
	 */
	public void setPublicoAcao(PublicoAcao publicoAcao) {
		this.publicoAcao = publicoAcao;
	}

}

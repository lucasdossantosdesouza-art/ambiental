
package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Imagens incluídas na Galeria do Ponto de Monitoramento.
 */
@Entity
@Table(name = "f_AcaoEducacaoArquivo")
@NamedQueries({
	@NamedQuery(name = "AcaoEducacaoArquivo.findAllByAcaoEducacao", query = "Select a1 From AcaoEducacaoArquivo a1 Where a1.acaoEducacao = :acaoEducacao")
})
public class AcaoEducacaoArquivo extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Arquivo relacionado a Ação de Educação Ambiental.
	 */
	private String arquivo;

	/**
	 * Data do Arquivo.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataArquivo;

	/**
	 * Identifica o(s) Arquivo(s) de uma Ação de Educação Ambiental.
	 */
	@JoinColumn(name = "acaoEducacao_id")
	@ManyToOne(targetEntity = AcaoEducacao.class)
	private AcaoEducacao acaoEducacao;

	/**
	 *
	 */
	public String getArquivo() {
		return this.arquivo;
	}

	/**
	 *
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	/**
	 *
	 */
	public Date getDataArquivo() {
		return this.dataArquivo;
	}

	/**
	 *
	 */
	public void setDataArquivo(Date dataArquivo) {
		this.dataArquivo = dataArquivo;
	}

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

}

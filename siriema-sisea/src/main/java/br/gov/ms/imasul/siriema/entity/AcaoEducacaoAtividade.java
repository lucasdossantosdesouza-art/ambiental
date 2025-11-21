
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
 * Entidade que representa uma Atividade de uma Ação de Educação Ambiental
 */
@Entity
@Table(name = "f_AcaoEducacaoAtividade")
@NamedQueries({
	@NamedQuery(name = "AcaoEducacaoAtividade.findAllByAcaoEducacao", query = "Select a1 From AcaoEducacaoAtividade a1 Where a1.acaoEducacao = :acaoEducacao")
})
public class AcaoEducacaoAtividade extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Nome da Atividade
	 */
	private String nome;

	/**
	 * Data inicial de uma Atividade de uma Ação de Educação Ambiental.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicial;
		
	/**
	 * Data Final de uma Atividade de uma Ação de Educação Ambiental.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataFinal;

	/**
	 * Campo onde se descreve os Detalhes de uma Atividade.
	 */
	private String detalhe;

	/**
	 * Identifica a(s) Atividade(s) que uma Ação de Educação Ambiental pode ter.
	 */
	@JoinColumn(name = "acaoEducacao_id")
	@ManyToOne(targetEntity = AcaoEducacao.class)
	private AcaoEducacao acaoEducacao;

	/**
	 * Identifica a Pessoa responsável por uma Atividade de Ação de Educação Ambiental.
	 */
	@JoinColumn(name = "responsavel_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa responsavel;

	/**
	 *
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 *
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 *
	 */
	public String getDetalhe() {
		return this.detalhe;
	}

	/**
	 *
	 */
	public void setDetalhe(String detalhe) {
		this.detalhe = detalhe;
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

	/**
	 *
	 */
	public Pessoa getResponsavel() {
		return this.responsavel;
	}

	/**
	 *
	 */
	public void setResponsavel(Pessoa responsavel) {
		this.responsavel = responsavel;
	}

	public Date getDataInicial() {
		return dataInicial;
	}

	public void setDataInicial(Date dataInicial) {
		this.dataInicial = dataInicial;
	}

	public Date getDataFinal() {
		return dataFinal;
	}

	public void setDataFinal(Date dataFinal) {
		this.dataFinal = dataFinal;
	}

}

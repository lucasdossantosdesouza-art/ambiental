package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Boletos gerados para o Auto de Infração.
 */
@Entity
@Table(name = "f_AutoInfracaoBoleto")
@NamedQueries({
	@NamedQuery(name = "AutoInfracaoBoleto.findAllByAutoInfracao", query = "Select a1 From AutoInfracaoBoleto a1 Where a1.autoInfracao = :autoInfracao "),
	@NamedQuery(name = "AutoInfracaoBoleto.findAllBySituacaoBoleto", query = "Select a1 from AutoInfracaoBoleto a1 "
																				+ "where a1.autoInfracao = :autoInfracao And a1.boleto.situacaoBoleto IN :situacoes "),
	@NamedQuery(name = "AutoInfracaoBoleto.findAllByNotSituacaoBoleto", query = "Select a1 from AutoInfracaoBoleto a1 "
																				+ "where a1.autoInfracao = :autoInfracao And a1.boleto.situacaoBoleto NOT IN :situacoes "),
	@NamedQuery(name = "AutoinfracaoBoleto.findByBoleto", query = "Select a1 From AutoInfracaoBoleto a1 Where a1.boleto = :boleto")
})
public class AutoInfracaoBoleto extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public AutoInfracaoBoleto(AutoInfracao autoInfracao, Boleto boleto) {
		super();
		this.autoInfracao = autoInfracao;
		this.boleto = boleto;
	}

	public AutoInfracaoBoleto(Boleto boleto) {
		super();
		this.boleto = boleto;
	}
	
	public AutoInfracaoBoleto() {
		super();
	}

	/**
	 * Entidade que representa os Autos de Infração emitidos.
	 */
	@JoinColumn(name = "autoInfracao_id")
	@ManyToOne(targetEntity = AutoInfracao.class)
	private AutoInfracao autoInfracao;
				
	/**
	 * 
	 */
	@JoinColumn(name = "boleto_id")
	@OneToOne(targetEntity = Boleto.class)
	private Boleto boleto;
	
	/**
	 * 
	 */
	public AutoInfracao getAutoInfracao() {
		return this.autoInfracao;
	}

	/**
	 * 
	 */
	public void setAutoInfracao(AutoInfracao autoInfracao) {
		this.autoInfracao = autoInfracao;
	}
					
	/**
	 * 
	 */
	public Boleto getBoleto() {
		return this.boleto;
	}

	/**
	 * 
	 */
	public void setBoleto(Boleto boleto) {
		this.boleto = boleto;
	}
					
}
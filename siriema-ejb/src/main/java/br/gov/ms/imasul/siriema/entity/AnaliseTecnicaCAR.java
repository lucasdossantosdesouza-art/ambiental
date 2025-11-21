package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.EtapaAnaliseTecnicaCAR;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Analises técnicas do CAR
 */
@Entity
@Table(name = "f_AnaliseTecnicaCAR")
@NamedQueries({
	@NamedQuery(name = "AnaliseTecnicaCAR.findAllByCAR", query = "Select a1 From AnaliseTecnicaCAR a1 Where a1.cAR = :cAR"),
	@NamedQuery(name = "AnaliseTecnicaCAR.findAllByCARAndEtapas", query = "Select a1 From AnaliseTecnicaCAR a1 Where a1.cAR = :cAR And a1.etapa in :etapas")
})
public class AnaliseTecnicaCAR extends BaseEntity {

	private String hashblockchain;

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Define se uma etapa já foi ou não conclída.
	 */
	private Boolean concluida;
		
	/**
	 * Analise técnica do car
	 */
	@JoinColumn(name = "cAR_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR cAR;
				
	/**
	 * Etapa em que está sendo realizada a analise
	 */
	@Column(name = "etapa_id")
	@Enumerated(EnumType.ORDINAL)
	private EtapaAnaliseTecnicaCAR etapa;
	
	@SQLDate(message = "Data da conclusão da etapa - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataConclusao;
	
	public AnaliseTecnicaCAR() {
		this.concluida = false;
	}

	public Date getDataConclusao() {
		return dataConclusao;
	}

	public void setDataConclusao(Date dataConclusao) {
		this.dataConclusao = dataConclusao;
	}

	/**
	 * Tecnico que está concluindo a etapa.
	 */
	@JoinColumn(name = "tecnicoConclusao_id")
	@ManyToOne(targetEntity = Pessoa.class)
	public Pessoa tecnicoConclusao;


	public Pessoa getTecnicoConclusao() {
		return tecnicoConclusao;
	}

	public void setTecnicoConclusao(Pessoa tecnicoConclusao) {
		this.tecnicoConclusao = tecnicoConclusao;
	}

	/**
	 * 
	 */
	public Boolean getConcluida() {
		return this.concluida;
	}

	/**
	 * 
	 */
	public void setConcluida(Boolean concluida) {
		this.concluida = concluida;
	}
		
	/**
	 * 
	 */
	public CAR getCAR() {
		return this.cAR;
	}

	/**
	 * 
	 */
	public void setCAR(CAR cAR) {
		this.cAR = cAR;
	}
					
	/**
	 * 
	 */
	public EtapaAnaliseTecnicaCAR getEtapa() {
		return this.etapa;
	}

	/**
	 * 
	 */
	public void setEtapa(EtapaAnaliseTecnicaCAR etapa) {
		this.etapa = etapa;
	}
					
	/**
	 * Entidade que representa cada pendencia de uma analiseTécnica
	 */
	@OneToMany(mappedBy = "analiseTecnicaCAR", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PendenciaAnaliseTecnica> pendenciaAnaliseTecnicas = new ArrayList<PendenciaAnaliseTecnica>();
	
	/**
	 * 
	 */
	public List<PendenciaAnaliseTecnica> getPendenciaAnaliseTecnicas() {
		return pendenciaAnaliseTecnicas;
	}

	public String getHashblockchain() {
		return hashblockchain;
	}

	public void setHashblockchain(String hashblockchain) {
		this.hashblockchain = hashblockchain;
	}
}
		
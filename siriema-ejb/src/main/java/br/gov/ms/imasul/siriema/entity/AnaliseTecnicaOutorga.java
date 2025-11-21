package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.EtapaAnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.domain.SituacaoAnaliseTecnicaOutorga;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Analise tecnica de uma etapa do Processo de Outorga
 */
@Entity
@Table(name = "f_AnaliseTecnicaOutorga")
@NamedQueries({
	@NamedQuery(name = "AnaliseTecnicaOutorga.findAllByOutorga", query = "Select a1 From AnaliseTecnicaOutorga a1 Where a1.outorga = :outorga"),
	@NamedQuery(name = "AnaliseTecnicaOutorga.findAllByOutorgaAndEtapas", query = "Select a1 From AnaliseTecnicaOutorga a1 Where a1.outorga = :outorga And a1.etapa In :etapas"),
	@NamedQuery(name = "AnaliseTecnicaOutorga.findJustificativaDeferimentoByNumero", query = "Select analiseTecnica From AnaliseTecnicaOutorga analiseTecnica " +
			"Where analiseTecnica.outorga = :outorga " +
			"And analiseTecnica.etapa = br.gov.ms.imasul.siriema.domain.EtapaAnaliseTecnicaOutorga.DISPONIBILIDADE_HIDRICA ")
})
public class AnaliseTecnicaOutorga extends BaseEntity {
	
	private static final long serialVersionUID = 1L;
	
	public AnaliseTecnicaOutorga(Outorga outorga, Pessoa tecnicoResponsavel) {
		this.outorga = outorga;
		this.tecnicoResponsavel = tecnicoResponsavel;
	}
	
	public AnaliseTecnicaOutorga() {
	}
	
	public AnaliseTecnicaOutorga(Boolean concluida, EtapaAnaliseTecnicaOutorga etapa, Outorga outorga, Pessoa tecnicoResponsavel) {
		this(outorga, tecnicoResponsavel);
		this.concluida = concluida;
		this.etapa = etapa;
	}


	private String hashBlockchain;

	/**
	 * 
	 */
	private Boolean concluida;
		
	/**
	 * 
	 */
	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataConclusao;
		
	/**
	 * Etapa da analise técnica de outorga
	 */
	@Column(name = "etapa_id")
	@Enumerated(EnumType.ORDINAL)
	private EtapaAnaliseTecnicaOutorga etapa;
				
	/**
	 * Analise Tecnica de outorga
	 */
	@JoinColumn(name = "outorga_id")
	@ManyToOne(targetEntity = Outorga.class)
	private Outorga outorga;
				
	/**
	 * 
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoAnaliseTecnicaOutorga situacao;
				
	/**
	 * 
	 */
	@JoinColumn(name = "tecnicoResponsavel_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa tecnicoResponsavel;

	@Column(name = "justificativaDeferimento")
	private String justificativaDeferimento;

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
	public Date getDataConclusao() {
		return this.dataConclusao;
	}

	/**
	 * 
	 */
	public void setDataConclusao(Date dataConclusao) {
		this.dataConclusao = dataConclusao;
	}
		
	/**
	 * 
	 */
	public EtapaAnaliseTecnicaOutorga getEtapa() {
		return this.etapa;
	}

	/**
	 * 
	 */
	public void setEtapa(EtapaAnaliseTecnicaOutorga etapa) {
		this.etapa = etapa;
	}
					
	/**
	 * 
	 */
	public Outorga getOutorga() {
		return this.outorga;
	}

	/**
	 * 
	 */
	public void setOutorga(Outorga outorga) {
		this.outorga = outorga;
	}
					
	/**
	 * 
	 */
	public SituacaoAnaliseTecnicaOutorga getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoAnaliseTecnicaOutorga situacao) {
		this.situacao = situacao;
	}
					
	/**
	 * 
	 */
	public Pessoa getTecnicoResponsavel() {
		return this.tecnicoResponsavel;
	}

	/**
	 * 
	 */
	public void setTecnicoResponsavel(Pessoa tecnicoResponsavel) {
		this.tecnicoResponsavel = tecnicoResponsavel;
	}

	public String getJustificativaDeferimento() {
		return justificativaDeferimento;
	}

	public void setJustificativaDeferimento(String justificativaDeferimento) {
		this.justificativaDeferimento = justificativaDeferimento;
	}

	public String getHashBlockchain() {
		return hashBlockchain;
	}

	public void setHashBlockchain(String hashBlockchain) {
		this.hashBlockchain = hashBlockchain;
	}
}
		
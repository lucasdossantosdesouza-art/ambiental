package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que associa a declaração de uso de recursos hídricos com o quanto que
 * foi retirado do seu aquífero designado na análise de disponibilidade hídrica 
 * no último processo outorga aprovado.
 */
@Entity
@Table(name = "f_DebitoAquifero")
public class DebitoAquifero extends BaseEntity {

	private static final long serialVersionUID = 1L;
	
	private Double volumeAnualRetirado;
	
	@JoinColumn(name = "aquifero_id")
	@ManyToOne(targetEntity = CorpoDagua.class)
	private CorpoDagua aquifero;
	
	
	@JoinColumn(name = "processooutorga_id")
	@ManyToOne(targetEntity = Outorga.class)
	private Outorga processoOutorga;
	
	
	@JoinColumn(name = "declaracaoUso_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso declaracaoUso;


	public CorpoDagua getAquifero() {
		return aquifero;
	}


	public void setAquifero(CorpoDagua aquifero) {
		this.aquifero = aquifero;
	}

	public Outorga getProcessoOutorga() {
		return processoOutorga;
	}


	public void setProcessoOutorga(Outorga processoOutorga) {
		this.processoOutorga = processoOutorga;
	}


	public DeclaracaoUso getDeclaracaoUso() {
		return declaracaoUso;
	}


	public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}


	public Double getVolumeAnualRetirado() {
		return volumeAnualRetirado;
	}

	public void setVolumeAnualRetirado(Double volumeAnualRetirado) {
		this.volumeAnualRetirado = volumeAnualRetirado;
	}
	
}
		
package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa cada pendencia de uma analiseTécnica
 */
@Entity
@Table(name = "f_PendenciaAnaliseTecnica")
@NamedQueries({
	@NamedQuery(name = "PendenciaAnaliseTecnica.findAllByAnaliseTecnicaCAR", query = "Select a1 From PendenciaAnaliseTecnica a1 Where a1.analiseTecnicaCAR = :analiseTecnicaCAR")
})
public class PendenciaAnaliseTecnica extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa as Analises técnicas do CAR
	 */
	@JoinColumn(name = "analiseTecnicaCAR_id")
	@ManyToOne(targetEntity = AnaliseTecnicaCAR.class)
	private AnaliseTecnicaCAR analiseTecnicaCAR;
				
	/**
	 * Entidade que representa os Pendencias de um processo administrativo
	 */
	@JoinColumn(name = "processoAdministrativoPendencia_id")
	@ManyToOne(targetEntity = ProcessoAdministrativoPendencia.class)
	private ProcessoAdministrativoPendencia processoAdministrativoPendencia;
				
	/**
	 * 
	 */
	public PendenciaAnaliseTecnica() {
	}
	
	/**
	 * 
	 */
	public PendenciaAnaliseTecnica(AnaliseTecnicaCAR analiseTecnicaCAR, ProcessoAdministrativoPendencia processoAdministrativoPendencia) {
		this.analiseTecnicaCAR = analiseTecnicaCAR;
		this.processoAdministrativoPendencia = processoAdministrativoPendencia;
	}
	
	/**
	 * 
	 */
	public AnaliseTecnicaCAR getAnaliseTecnicaCAR() {
		return this.analiseTecnicaCAR;
	}

	/**
	 * 
	 */
	public void setAnaliseTecnicaCAR(AnaliseTecnicaCAR analiseTecnicaCAR) {
		this.analiseTecnicaCAR = analiseTecnicaCAR;
	}
					
	/**
	 * 
	 */
	public ProcessoAdministrativoPendencia getProcessoAdministrativoPendencia() {
		return this.processoAdministrativoPendencia;
	}

	/**
	 * 
	 */
	public void setProcessoAdministrativoPendencia(ProcessoAdministrativoPendencia processoAdministrativoPendencia) {
		this.processoAdministrativoPendencia = processoAdministrativoPendencia;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private AnaliseTecnicaCAR owner;
		private List<ProcessoAdministrativoPendencia> members;
		
		public CollectionBuilder owner(AnaliseTecnicaCAR owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<ProcessoAdministrativoPendencia> members) {
			this.members = members;
			return this;
		}
		
		public List<PendenciaAnaliseTecnica> build() {
			List<PendenciaAnaliseTecnica> list = new ArrayList<PendenciaAnaliseTecnica>();
			for (ProcessoAdministrativoPendencia member : this.members) {
				list.add(new PendenciaAnaliseTecnica(owner, member));
			}
			return list;
		}

	}
	
}
		
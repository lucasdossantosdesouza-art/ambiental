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
 * 
 */
@Entity
@Table(name = "f_CondicionanteEspecificaAnaliseTecnicaOutorga")
@NamedQueries({
	@NamedQuery(name = "CondicionanteEspecificaAnaliseTecnicaOutorga.findAllByAnaliseTecnicaOutorga", query = "Select a1 From CondicionanteEspecificaAnaliseTecnicaOutorga a1 Where a1.analiseTecnicaOutorga = :analiseTecnicaOutorga")
})
public class CondicionanteEspecificaAnaliseTecnicaOutorga extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa as Analise tecnica de uma etapa do Processo de Outorga
	 */
	@JoinColumn(name = "analiseTecnicaOutorga_id")
	@ManyToOne(targetEntity = AnaliseTecnicaOutorga.class)
	private AnaliseTecnicaOutorga analiseTecnicaOutorga;
				
	/**
	 * Entidade que representa as condicionantes especificas do processo
	 */
	@JoinColumn(name = "processoAdministrativoCondicionanteEspecifica_id")
	@ManyToOne(targetEntity = ProcessoAdministrativoCondicionanteEspecifica.class)
	private ProcessoAdministrativoCondicionanteEspecifica processoAdministrativoCondicionanteEspecifica;
				
	/**
	 * @param condicionante 
	 * @param analiseTecnicaOutorga 
	 * 
	 */
	public CondicionanteEspecificaAnaliseTecnicaOutorga(AnaliseTecnicaOutorga analiseTecnicaOutorga, ProcessoAdministrativoCondicionanteEspecifica condicionante) {
		this.processoAdministrativoCondicionanteEspecifica = condicionante;
		this.analiseTecnicaOutorga = analiseTecnicaOutorga;
	}
	
	public CondicionanteEspecificaAnaliseTecnicaOutorga() {
	}
	
	/**
	 * 
	 */
	public AnaliseTecnicaOutorga getAnaliseTecnicaOutorga() {
		return this.analiseTecnicaOutorga;
	}

	/**
	 * 
	 */
	public void setAnaliseTecnicaOutorga(AnaliseTecnicaOutorga analiseTecnicaOutorga) {
		this.analiseTecnicaOutorga = analiseTecnicaOutorga;
	}
					
	/**
	 * 
	 */
	public ProcessoAdministrativoCondicionanteEspecifica getProcessoAdministrativoCondicionanteEspecifica() {
		return this.processoAdministrativoCondicionanteEspecifica;
	}

	/**
	 * 
	 */
	public void setProcessoAdministrativoCondicionanteEspecifica(ProcessoAdministrativoCondicionanteEspecifica processoAdministrativoCondicionanteEspecifica) {
		this.processoAdministrativoCondicionanteEspecifica = processoAdministrativoCondicionanteEspecifica;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private AnaliseTecnicaOutorga owner;
		private List<ProcessoAdministrativoCondicionanteEspecifica> members;
		
		public CollectionBuilder owner(AnaliseTecnicaOutorga owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<ProcessoAdministrativoCondicionanteEspecifica> members) {
			this.members = members;
			return this;
		}
		
		public List<CondicionanteEspecificaAnaliseTecnicaOutorga> build() {
			List<CondicionanteEspecificaAnaliseTecnicaOutorga> list = new ArrayList<CondicionanteEspecificaAnaliseTecnicaOutorga>();
			for (ProcessoAdministrativoCondicionanteEspecifica member : this.members) {
				list.add(new CondicionanteEspecificaAnaliseTecnicaOutorga(owner, member));
			}
			return list;
		}

	}
	
}
		
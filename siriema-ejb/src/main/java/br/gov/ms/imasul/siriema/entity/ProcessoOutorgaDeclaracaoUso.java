package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Declaração de Uso de um Processo outorga
 */
@Entity
@Table(name = "f_ProcessoOutorgaDeclaracaoUso")
@NamedQueries({
	@NamedQuery(name ="ProcessoOutorgaDeclaracaoUso.findByDeclaracaoUsoComProcessoOutorgaCancelado", query = "Select a1.declaracaoUso From ProcessoOutorgaDeclaracaoUso a1 "
					+ " Where a1.declaracaoUso = :declaracaoUso "
					+ " And a1.processoOutorga.situacaoOutorga = br.gov.ms.imasul.siriema.domain.SituacaoOutorga.CANCELADO "
					+ " And Not Exists( "
						+ "					Select a2.declaracaoUso "
						+ "					From ProcessoOutorgaDeclaracaoUso a2 "
						+ "					Where a2.declaracaoUso = :declaracaoUso "
						+ "					And a2.processoOutorga.situacaoOutorga In "
						+ "											(br.gov.ms.imasul.siriema.domain.SituacaoOutorga.INCOMPLETO,"
						+ "											 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.CRIADO,"
						+ "											 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.DEFERIDO,"
						+ "											 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.PENDENTE,"
						+ "											 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.RECUSADO,"
						+ "											 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.EXCLUIDO,"
						+ " 										 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.EM_RETIFICACAO,"
						+ "											 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.RETIFICADO,"
						+ "											 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.INDEFERIDO) "
						+ "				) "),
	@NamedQuery(name = "ProcessoOutorgaDeclaracaoUso.findAllByProcessoOutorga", query = "Select a1 From ProcessoOutorgaDeclaracaoUso a1 Where a1.processoOutorga = :processoOutorga"),
	@NamedQuery(name = "ProcessoOutorgaDeclaracaoUso.findAllByDeclaracaoUsoWithAllSituacoes", query = "Select a1.declaracaoUso From ProcessoOutorgaDeclaracaoUso a1 Where a1.declaracaoUso = :declaracaoUso"),
	@NamedQuery(name = "ProcessoOutorgaDeclaracaoUso.findDeclaracaoUsoByNumeroAndProcessoOutorga", query = "Select podu.declaracaoUso From ProcessoOutorgaDeclaracaoUso podu Where podu.declaracaoUso.numero = :numero And podu.processoOutorga = :processoOutorga"),
	@NamedQuery(name = "ProcessoOutorgaDeclaracaoUso.findAllByDeclaracaoUso", query = "Select a1 From ProcessoOutorgaDeclaracaoUso a1 Where a1.declaracaoUso = :declaracaoUso "),
	@NamedQuery(name = "ProcessoOutorgaDeclaracaoUso.findByDURHAndBySituacaoProcessoOutorga",
		query = "Select a1 From ProcessoOutorgaDeclaracaoUso a1 Where" +
				" (a1.declaracaoUso = :declaracaoUso And a1.processoOutorga.situacaoOutorga in :situacoes) " +
				"Or (a1.declaracaoUso.numero in :numeros And a1.memoriaCalculoDisponibilidadeHidrica Is Not NULL)"),

	@NamedQuery(name = "ProcessoOutorgaDeclaracaoUso.findAllProcessosOutorgaComDurhsAnexadas",
			query = "SELECT o from ProcessoOutorgaDeclaracaoUso podu" +
					" JOIN podu.processoOutorga o" +
					" JOIN podu.declaracaoUso du" +
					" WHERE o.situacaoOutorga not in (br.gov.ms.imasul.siriema.domain.SituacaoOutorga.CANCELADO," +
					" br.gov.ms.imasul.siriema.domain.SituacaoOutorga.EXCLUIDO," +
					" br.gov.ms.imasul.siriema.domain.SituacaoOutorga.RETIFICADO) AND " +
					" podu.processoOutorga != :outorga and podu.declaracaoUso IN :declaracaoUsos")

})
public class ProcessoOutorgaDeclaracaoUso extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@JoinColumn(name = "declaracaoUso_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	public DeclaracaoUso declaracaoUso;
	
	/**
	 * 
	 */
	@JoinColumn(name = "processoOutorga_id")
	@ManyToOne(targetEntity = Outorga.class)
	public Outorga processoOutorga;
	
	/**
	 * 
	 */
	@JoinColumn(name = "memoriaCalculoDisponibilidadeHidrica_id")
	@ManyToOne(targetEntity = MemoriaCalculoDisponibilidadeHidrica.class, cascade={CascadeType.PERSIST, CascadeType.MERGE})
	private MemoriaCalculoDisponibilidadeHidrica memoriaCalculoDisponibilidadeHidrica;

	
	/**
	 * 
	 */
	public Outorga getProcessoOutorga() {
		return processoOutorga;
	}
	
	/**
	 * 
	 */
	public void setProcessoOutorga(Outorga processoOutorga) {
		this.processoOutorga = processoOutorga;
	}

	/**
	 * 
	 */
	public ProcessoOutorgaDeclaracaoUso() {
	}
	
	public ProcessoOutorgaDeclaracaoUso(MemoriaCalculoDisponibilidadeHidrica mcdh) {
		this.memoriaCalculoDisponibilidadeHidrica = mcdh;
	}
	
	/**
	 * 
	 */
	public ProcessoOutorgaDeclaracaoUso(Outorga processoOutorga, DeclaracaoUso declaracaoUso) {
		this.processoOutorga = processoOutorga;
		this.declaracaoUso = declaracaoUso;
	}
	
	
	
	public ProcessoOutorgaDeclaracaoUso(
			DeclaracaoUso declaracaoUso,
			Outorga processoOutorga,
			MemoriaCalculoDisponibilidadeHidrica memoriaCalculoDisponibilidadeHidrica) {
		super();
		this.declaracaoUso = declaracaoUso;
		this.processoOutorga = processoOutorga;
		this.memoriaCalculoDisponibilidadeHidrica = memoriaCalculoDisponibilidadeHidrica;
	}

	/**
	 * 
	 */
	public DeclaracaoUso getDeclaracaoUso() {
		return this.declaracaoUso;
	}

	/**
	 * 
	 */
	public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}
	
	/**
	 * 
	 */
	public MemoriaCalculoDisponibilidadeHidrica getMemoriaCalculoDisponibilidadeHidrica() {
		return this.memoriaCalculoDisponibilidadeHidrica;
	}

	/**
	 * 
	 */
	public void setMemoriaCalculoDisponibilidadeHidrica(MemoriaCalculoDisponibilidadeHidrica memoriaCalculoDisponibilidadeHidrica) {
		this.memoriaCalculoDisponibilidadeHidrica = memoriaCalculoDisponibilidadeHidrica;
	}
					
	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private Outorga owner;
		private List<DeclaracaoUso> members;
		
		public CollectionBuilder owner(Outorga owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<DeclaracaoUso> members) {
			this.members = members;
			return this;
		}
		
		public List<ProcessoOutorgaDeclaracaoUso> build() {
			List<ProcessoOutorgaDeclaracaoUso> list = new ArrayList<ProcessoOutorgaDeclaracaoUso>();
			for (DeclaracaoUso member : this.members) {
				list.add(new ProcessoOutorgaDeclaracaoUso(owner, member));
			}
			return list;
		}

	}
	
}
		
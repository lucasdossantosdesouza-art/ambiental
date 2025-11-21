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
 * Representa os Artigos de lei infringidos  a partir do cadastro de Referências Legais
 */
@Entity
@Table(name = "f_AutoInfracaoReferencia")
@NamedQueries({
	@NamedQuery(name = "AutoInfracaoReferencia.findAllByAutoInfracao", query = "Select a1 From AutoInfracaoReferencia a1 Where a1.autoInfracao = :autoInfracao")
})
public class AutoInfracaoReferencia extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade que representa os Autos de Infração emitidos.
	 */
	@JoinColumn(name = "autoInfracao_id")
	@ManyToOne(targetEntity = AutoInfracao.class)
	private AutoInfracao autoInfracao;
				
	/**
	 * Essa entidade representa as referências legais.
	 */
	@JoinColumn(name = "referenciaLegal_id")
	@ManyToOne(targetEntity = ReferenciaLegal.class)
	private ReferenciaLegal referenciaLegal;
	/**
	 * Esse campo representa o valor referente a Referência Legal vinculada a Auto de Infração.
	 * A soma desses valores é igual ao atributo valorMulta da entidade AutoInfracao
	 */
	private Double valorMulta;
				
	/**
	 * 
	 */
	public AutoInfracaoReferencia() {
	}
		
	
	/**
	 * 
	 */
	public AutoInfracaoReferencia(AutoInfracao autoInfracao, ReferenciaLegal referenciaLegal){
		this.autoInfracao = autoInfracao;
		this.referenciaLegal = referenciaLegal;
	}
	
	/**
	 * 
	 */
	public AutoInfracaoReferencia(AutoInfracao autoInfracao) {
		this.autoInfracao = autoInfracao;
	}

	public AutoInfracaoReferencia(ReferenciaLegal referenciaLegal, Double valorMulta) {

	}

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
	public ReferenciaLegal getReferenciaLegal() {
		return this.referenciaLegal;
	}

	/**
	 * 
	 */
	public void setReferenciaLegal(ReferenciaLegal referenciaLegal) {
		this.referenciaLegal = referenciaLegal;
	}
					
	public Double getValorMulta() {
		return valorMulta;
	}

	public void setValorMulta(Double valorMulta) {
		this.valorMulta = valorMulta;
	}

	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private AutoInfracao owner;
		private List<ReferenciaLegal> members;
		
		public CollectionBuilder owner(AutoInfracao owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<ReferenciaLegal> members) {
			this.members = members;
			return this;
		}
		

	}
	
}
		
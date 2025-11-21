package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoIntervencao;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a associação dos Tipos de Intervenções na Infra-estrutura realizadas.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "InfraEstruturaTipoIntervencao.findAllByInfraEstrutura", query = "SELECT a from InfraEstruturaTipoIntervencao a Where a.infraEstrutura = :infraEstrutura ORDER BY a.tipoIntervencao ASC")	
})
@Table(name = "f_InfraEstruturaTipoIntervencao")
public class InfraEstruturaTipoIntervencao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Entidade que representa a Finalidade de Uso do tipo Infraestrutura.
	 */
	@JoinColumn(name = "infraEstrutura_id")
	@ManyToOne(targetEntity = InfraEstrutura.class)
	private InfraEstrutura infraEstrutura;
		
	/**
	 * Enum que identifica os Tipos de Intervenções realizadas que interferem em um corpo d'água.
	 */
	@Column(name = "tipoIntervencao_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoIntervencao tipoIntervencao;
		
	/**
	 * 
	 */
	public InfraEstrutura getInfraEstrutura() {
		return this.infraEstrutura;
	}

	/**
	 * 
	 */
	public void setInfraEstrutura(InfraEstrutura infraEstrutura) {
		this.infraEstrutura = infraEstrutura;
	}
		
	/**
	 * 
	 */
	public TipoIntervencao getTipoIntervencao() {
		return this.tipoIntervencao;
	}

	/**
	 * 
	 */
	public void setTipoIntervencao(TipoIntervencao tipoIntervencao) {
		this.tipoIntervencao = tipoIntervencao;
	}
		
}
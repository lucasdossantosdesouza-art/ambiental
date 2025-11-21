package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 * Entidade que representa a Finalidade de Uso do tipo Infraestrutura.
 */
@Entity
@Table(name = "f_InfraEstrutura")
@DiscriminatorValue(value = "infra")
public class InfraEstrutura extends FinalidadeUso {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Entidade que representa a Finalidade de Uso do tipo Infraestrutura.
	 */
	@OneToMany(mappedBy = "infraEstrutura", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<InfraEstruturaTipoIntervencao> tipoIntervencoes = new ArrayList<InfraEstruturaTipoIntervencao>();
	
	/**
	 * 
	 */
	public List<InfraEstruturaTipoIntervencao> getTipoIntervencoes() {
		return tipoIntervencoes;
	}

}
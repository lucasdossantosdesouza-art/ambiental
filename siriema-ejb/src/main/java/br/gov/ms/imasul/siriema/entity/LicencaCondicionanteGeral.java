package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "f_licencacondicionantegeral")
@AttributeOverride(name = "id", column = @Column(name = "pkLicencaCondicionanteGeral"))
public class LicencaCondicionanteGeral extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = CondicionanteGeral.class)
	@JoinColumn(name = "fkcondicionanteGeral")
	private CondicionanteGeral condicionanteGeral;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Licenca.class)
	@JoinColumn(name = "fklicenca")
	private Licenca licenca;

	public CondicionanteGeral getCondicionanteGeral() {
		return condicionanteGeral;
	}

	public void setCondicionanteGeral(CondicionanteGeral condicionanteGeral) {
		this.condicionanteGeral = condicionanteGeral;
	}

	public Licenca getLicenca() {
		return licenca;
	}

	public void setLicenca(Licenca licenca) {
		this.licenca = licenca;
	}
}

package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoCondicionante;
import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "f_CondicionantePortariaOutorga")
public class CondicionantePortariaOutorga extends BaseEntity {

	private static final long serialVersionUID = 1L;
	
	@Column(name = "tipoCondicionante_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoCondicionante tipoCondicionante;
	
	private Integer ordem;
	
	@JoinColumn(name = "portariaOutorga_id")
	@ManyToOne(targetEntity = PortariaOutorga.class)
	private PortariaOutorga portariaOutorga;
	/**
	 * Descrição da Condicionante  
	 */
	private String descricao;

	public TipoCondicionante getTipoCondicionante() {
		return tipoCondicionante;
	}

	public void setTipoCondicionante(TipoCondicionante tipoCondicionante) {
		this.tipoCondicionante = tipoCondicionante;
	}

	public Integer getOrdem() {
		return ordem;
	}

	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}

	public PortariaOutorga getPortariaOutorga() {
		return portariaOutorga;
	}

	public void setPortariaOutorga(PortariaOutorga portariaOutorga) {
		this.portariaOutorga = portariaOutorga;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	
}

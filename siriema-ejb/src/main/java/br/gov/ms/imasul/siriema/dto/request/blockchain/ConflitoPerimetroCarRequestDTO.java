package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.TipoConflito;

public class ConflitoPerimetroCarRequestDTO {

	private Integer id;

	private Double areaConflito;
	
	private Double areaConflitoSemBuffer;
	
	@Enumerated(EnumType.ORDINAL)
	private TipoConflito tipoConflito;

	public Double getAreaConflito() {
	    return areaConflito;
	}

	public void setAreaConflito(Double areaConflito) {
	    this.areaConflito = areaConflito;
	}

	public TipoConflito getTipoConflito() {
	    return tipoConflito;
	}

	public void setTipoConflito(TipoConflito tipoConflito) {
	    this.tipoConflito = tipoConflito;
	}

	public Double getAreaConflitoSemBuffer() {
		return areaConflitoSemBuffer;
	}

	public void setAreaConflitoSemBuffer(Double areaConflitoSemBuffer) {
		this.areaConflitoSemBuffer = areaConflitoSemBuffer;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}

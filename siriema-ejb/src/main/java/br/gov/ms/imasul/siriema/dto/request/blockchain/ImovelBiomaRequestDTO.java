package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.entity.Bioma;
import javax.persistence.*;

public class ImovelBiomaRequestDTO {

	private Integer id;

	/**
	 * Enum que identifica a qual Bioma uma Ação de Educação Ambiental pode pertencer.
	 */
	@JoinColumn(name = "bioma_id")
	@ManyToOne(targetEntity = Bioma.class)
	private Bioma bioma;

	/**
	 * 
	 */
	public Bioma getBioma() {
		return this.bioma;
	}

	/**
	 * 
	 */
	public void setBioma(Bioma bioma) {
		this.bioma = bioma;
	}


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
		
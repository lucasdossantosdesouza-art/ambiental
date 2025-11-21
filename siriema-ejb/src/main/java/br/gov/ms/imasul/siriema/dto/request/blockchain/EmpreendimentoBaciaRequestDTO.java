package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

public class EmpreendimentoBaciaRequestDTO {

	@JoinColumn(name = "fkBacia")
	@ManyToOne(targetEntity = BaciaRequestDTO.class)
	private BaciaRequestDTO bacia;


	public BaciaRequestDTO getBacia() {
		return bacia;
	}

	public void setBacia(BaciaRequestDTO bacia) {
		this.bacia = bacia;
	}

}
		
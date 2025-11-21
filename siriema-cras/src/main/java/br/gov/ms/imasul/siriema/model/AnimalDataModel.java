package br.gov.ms.imasul.siriema.model;

import java.io.Serializable;

import br.gov.ms.imasul.siriema.entity.Animal;

public class AnimalDataModel extends Animal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	Integer quantidade;

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

}

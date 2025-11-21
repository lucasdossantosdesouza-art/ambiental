package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import br.gov.ms.imasul.siriema.entity.UnidadeConservacao;

public class ImovelUnidadeConservacaoRequestDTO {

	/**
	 * 
	 */
	private Double area;

				
	/**
	 * 
	 */
	@JoinColumn(name = "unidadeConservacao_id")
	@ManyToOne(targetEntity = UnidadeConservacao.class)
	private UnidadeConservacao unidadeConservacao;


	public Double getArea() {
		return area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	public UnidadeConservacao getUnidadeConservacao() {
		return unidadeConservacao;
	}

	public void setUnidadeConservacao(UnidadeConservacao unidadeConservacao) {
		this.unidadeConservacao = unidadeConservacao;
	}
}
		
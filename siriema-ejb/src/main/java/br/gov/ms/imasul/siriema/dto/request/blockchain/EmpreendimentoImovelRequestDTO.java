package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import br.gov.ms.imasul.siriema.entity.PapelEmpreendimentoImovel;

public class EmpreendimentoImovelRequestDTO {

	/**
	 * Identifica o Papel que o Imóvel possui no Empreendimento.
	 */
	@JoinColumn(name = "fkPapelEmpreendimentoImovel")
	@ManyToOne(targetEntity = PapelEmpreendimentoImovel.class)
	private PapelEmpreendimentoImovel papelEmpreendimentoImovel;
				
	public PapelEmpreendimentoImovel getPapelEmpreendimentoImovel() {
		return this.papelEmpreendimentoImovel;
	}

	public void setPapelEmpreendimentoImovel(PapelEmpreendimentoImovel papelEmpreendimentoImovel) {
		this.papelEmpreendimentoImovel = papelEmpreendimentoImovel;
	}
					
}
		
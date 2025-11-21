package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;

import br.gov.ms.imasul.siriema.entity.Aquicultura;
import br.gov.ms.imasul.siriema.entity.DessedentacaoAnimal;
import br.gov.ms.imasul.siriema.entity.EstacaoTratamentoEsgoto;
import br.gov.ms.imasul.siriema.entity.FinalidadeUso;
import br.gov.ms.imasul.siriema.entity.Industria;
import br.gov.ms.imasul.siriema.entity.Mineracao;
import br.gov.ms.imasul.siriema.entity.OutrasFinalidades;
import br.gov.ms.imasul.siriema.entity.Termeletrica;

public class ValidaCamposObrDEURHLancBO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -382058147544282046L;

	public boolean isValid(FinalidadeUso finalidadeUso,
			boolean realizadoEmBarramento) {

		if (finalidadeUso instanceof Aquicultura
				|| finalidadeUso instanceof DessedentacaoAnimal
				|| finalidadeUso instanceof EstacaoTratamentoEsgoto
				|| finalidadeUso instanceof Industria) {
			if (finalidadeUso.getDbo() == null) {
				return false;
			}
			if (finalidadeUso.getTemperatura() == null) {
				return false;
			}
			if (finalidadeUso.getMediaDbo() == null) {
				return false;
			}
			if (finalidadeUso.getMediaTemperatura() == null) {
				return false;
			}

			if (realizadoEmBarramento) {
				if (finalidadeUso.getNitrogenioAmoniacalTotal() == null) {
					return false;
				}
				if (finalidadeUso.getFosforoTotal() == null) {
					return false;
				}
				if (finalidadeUso.getMediaNitrogenioAmoniacalTotal() == null) {
					return false;
				}
				if (finalidadeUso.getMediaFosforoTotal() == null) {
					return false;
				}
			}
		} else if (finalidadeUso instanceof Termeletrica) {
			if (finalidadeUso.getTemperatura() == null) {
				return false;
			}
			if (finalidadeUso.getMediaTemperatura() == null) {
				return false;
			}
		}
		
		if(!(finalidadeUso instanceof Mineracao)){
			if(finalidadeUso instanceof Termeletrica){
				if(((Termeletrica) finalidadeUso).getTipoTratamento() == null){
					return false;
				}
			}
			if(finalidadeUso instanceof Aquicultura){
				if(((Aquicultura) finalidadeUso).getTipoTratamento() == null){
					return false;
				}
			}
			if(finalidadeUso instanceof DessedentacaoAnimal){
				if(((DessedentacaoAnimal) finalidadeUso).getTipoTratamento() == null){
					return false;
				}
			}
			if(finalidadeUso instanceof EstacaoTratamentoEsgoto){
				if(((EstacaoTratamentoEsgoto) finalidadeUso).getTipoTratamento() == null){
					return false;
				}
			}
			if(finalidadeUso instanceof Industria){
				if(((Industria) finalidadeUso).getTipoTratamento() == null){
					return false;
				}
			}
			if(finalidadeUso instanceof OutrasFinalidades){
				if(((OutrasFinalidades) finalidadeUso).getTipoTratamento() == null){
					return false;
				}
			}
		}

		return true;
	}

}

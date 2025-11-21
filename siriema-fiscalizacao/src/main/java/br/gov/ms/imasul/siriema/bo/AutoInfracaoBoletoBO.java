package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import br.gov.ms.imasul.siriema.entity.AutoInfracaoBoleto;

public class AutoInfracaoBoletoBO implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public List<Integer> extractListIdsBoletoByListAutoInfracaoBoletos(List<AutoInfracaoBoleto> autoInfracaoBoletos) {
		List<Integer> ids = new ArrayList<Integer>();
		
		for (AutoInfracaoBoleto autoInfracaoBoleto : autoInfracaoBoletos) {
			ids.add(autoInfracaoBoleto.getBoleto().getId());
		}
		
		return ids;
	}
}

package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.ListaVerificacoesBioma;

public class ListaVerificacoesBiomaBO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public List<ListaVerificacoesBioma> criarListaVerificacaoBiomaPorListaBioma(
									List<Bioma> biomas) {
		List<ListaVerificacoesBioma> list = new ArrayList<ListaVerificacoesBioma>();
		ListaVerificacoesBioma listaVerificacoesBioma;
		
		for (Bioma bioma : biomas) {
			listaVerificacoesBioma = new ListaVerificacoesBioma(null, bioma);
			list.add(listaVerificacoesBioma);
		}
		
		return list;
	}
	
}

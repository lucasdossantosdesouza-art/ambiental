package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import br.gov.ms.imasul.siriema.entity.ListaVerficacoesZonaAmortecimento;
import br.gov.ms.imasul.siriema.entity.UnidadeConservacao;

public class ListaVerificacoesZonaAmortecimentoBO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public List<ListaVerficacoesZonaAmortecimento> 
				criarListaVerificacaoZonaAmortecimentoPorListaUnidadeConservacao(
									List<UnidadeConservacao> unidadesConservacao) {
		List<ListaVerficacoesZonaAmortecimento> list = new ArrayList<ListaVerficacoesZonaAmortecimento>();
		ListaVerficacoesZonaAmortecimento listaVerficacoesZonaAmortecimento;
		
		for (UnidadeConservacao unidadeConservacao : unidadesConservacao) {
			listaVerficacoesZonaAmortecimento = new ListaVerficacoesZonaAmortecimento(null, unidadeConservacao);
			list.add(listaVerficacoesZonaAmortecimento);
		}
		
		return list;
	}
	
}

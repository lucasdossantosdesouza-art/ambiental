package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import br.gov.ms.imasul.siriema.entity.ListaVerificacoes;
import br.gov.ms.imasul.siriema.entity.ListaVerificacoesUnidadeConservacao;
import br.gov.ms.imasul.siriema.entity.UnidadeConservacao;

public class ListaVerificacoesUnidadeConservacaoBO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public List<ListaVerificacoesUnidadeConservacao> criarListaVerificacoesUnidadeConservacao(
			ListaVerificacoes listaVerificacoes,
			List<UnidadeConservacao> unidadesConservacao) {
		
		List<ListaVerificacoesUnidadeConservacao> listaVerificacoesUnidadeConservacaos = new ArrayList<ListaVerificacoesUnidadeConservacao>();
		
		for(UnidadeConservacao uc: unidadesConservacao){
			ListaVerificacoesUnidadeConservacao listaVerificacoesUnidadeConservacao = new ListaVerificacoesUnidadeConservacao(listaVerificacoes, uc);
			listaVerificacoesUnidadeConservacaos.add(listaVerificacoesUnidadeConservacao);
		}
		
		return listaVerificacoesUnidadeConservacaos;
	}

	public List<UnidadeConservacao> getListaUnidadeConservacaoTest(
			List<ListaVerificacoesUnidadeConservacao> listaVerificacoesUnidadeConservacao) {
		List<UnidadeConservacao> unidadesConservacao = new ArrayList<>();
		
		for(ListaVerificacoesUnidadeConservacao lvuc: listaVerificacoesUnidadeConservacao){
			unidadesConservacao.add(lvuc.getUnidadeConservacao());
		}
		
		return unidadesConservacao;
	}

	
	
}

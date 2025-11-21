package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import com.vividsolutions.jts.util.Assert;

import br.gov.ms.imasul.siriema.entity.ListaVerificacoes;
import br.gov.ms.imasul.siriema.entity.UnidadeConservacao;

public class ListaVerificacoesUnidadeConservacaoBOTest {
	
	ListaVerificacoesUnidadeConservacaoBO bo;
	
	@Before
	public void init() {
		bo = new ListaVerificacoesUnidadeConservacaoBO();
	}
	
	@Test
	public void criarListaVerificacoesUnidadeConservacaoBO(){
		List<UnidadeConservacao> unidadesConservacao = generateListaUnidadeConservacao();
		
		ListaVerificacoes listaVerificacoes = new ListaVerificacoes();
		
		Assert.equals(2, bo.criarListaVerificacoesUnidadeConservacao(listaVerificacoes, unidadesConservacao).size());
	}

	private List<UnidadeConservacao> generateListaUnidadeConservacao() {
		List<UnidadeConservacao> unidadesConservacao = new ArrayList<>();
		UnidadeConservacao uc1 = new UnidadeConservacao();
		uc1.setNome("Teste 1");
		UnidadeConservacao uc2 = new UnidadeConservacao();
		uc2.setNome("Teste 2");
		
		unidadesConservacao.add(uc1);
		unidadesConservacao.add(uc2);
		return unidadesConservacao;
	}
	
	@Test
	public void getListaUnidadeConservacaoTest(){
		List<UnidadeConservacao> unidadesConservacao = generateListaUnidadeConservacao();
		
		ListaVerificacoes listaVerificacoes = new ListaVerificacoes();
		
		Assert.equals(2, bo.getListaUnidadeConservacaoTest(bo.criarListaVerificacoesUnidadeConservacao(listaVerificacoes, unidadesConservacao)).size());
	}
}

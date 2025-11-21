package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.domain.DominioUnidadeConservacao;
import br.gov.ms.imasul.siriema.domain.GrupoUnidadeConservacao;
import br.gov.ms.imasul.siriema.entity.ListaVerficacoesZonaAmortecimento;
import br.gov.ms.imasul.siriema.entity.UnidadeConservacao;

public class ListaVerificacoesZonaAmortecimentoBOTest {

	ListaVerificacoesZonaAmortecimentoBO bo;
	
	@Before
	public void init() {
		bo = new ListaVerificacoesZonaAmortecimentoBO();
	}
	
	@Test
	public void testCriaListaVerificacaoZonaAmortecimentoPorListaUnidadeConservacao() {
		List<UnidadeConservacao> unidadesConservacao = new ArrayList<UnidadeConservacao>();
		
		unidadesConservacao.add(
				new UnidadeConservacao("Unidade 1", 
								"Unidade de Conservação 3", 
								DominioUnidadeConservacao.PUBLICO, 
								GrupoUnidadeConservacao.USO_SUSTENTAVEL)
				);
		
		unidadesConservacao.add(
				new UnidadeConservacao("Unidade 2", 
								"Unidade de Conservação 2", 
								DominioUnidadeConservacao.PRIVADO, 
								GrupoUnidadeConservacao.PROTECAO_INTEGRAL)
				);
		
		unidadesConservacao.add(
				new UnidadeConservacao("Unidade 3", 
								"Unidade de Conservação 3", 
								DominioUnidadeConservacao.PRIVADO, 
								GrupoUnidadeConservacao.USO_SUSTENTAVEL)
				);
		
		List<ListaVerficacoesZonaAmortecimento> list = bo.criarListaVerificacaoZonaAmortecimentoPorListaUnidadeConservacao(unidadesConservacao);
		
		assertEquals(list.size(), unidadesConservacao.size());
		assertEquals(unidadesConservacao.get(0).getNome(), list.get(0).getUnidadeConservacao().getNome());
	}
}

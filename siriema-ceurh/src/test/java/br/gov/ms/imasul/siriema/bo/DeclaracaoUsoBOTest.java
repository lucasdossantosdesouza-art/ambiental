package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import br.gov.ms.imasul.siriema.domain.FormaCaptacao;
import br.gov.ms.imasul.siriema.entity.CaptacaoSuperficial;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.sgi.crud.dao.BaseDAO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;


public class DeclaracaoUsoBOTest {
	
	private DeclaracaoUsoBO declaracaoUsoBO = new DeclaracaoUsoBO();
	
	BaseDAO dao = new BaseDAO();
	
	@Before
	public void init(){
		dao.setEntityManager(Mockito.mock(EntityManager.class));
		declaracaoUsoBO.setDAO(dao);
	}
	
	private void mockQuery(String namedQuery, List<DeclaracaoUso> results){
		Query queryMocked = Mockito.mock(Query.class);
		Mockito.when(queryMocked.getResultList()).thenReturn(results);
		Mockito.when(dao.getEntityManager().createNamedQuery(namedQuery)).thenReturn(queryMocked);
	}
	
	@SuppressWarnings("unchecked")
	@Test(expected = SGIErrorException.class)
	public void validaSeEstaComProcessoOutorgaCanceladoTest(){
		
		mockQuery("ProcessoOutorgaDeclaracaoUso.findByDeclaracaoUsoComProcessoOutorgaCancelado", Collections.EMPTY_LIST);
		
		declaracaoUsoBO.validaSeEstaComProcessoOutorgaCancelado(new DeclaracaoUso());
	}
	
	@Test
	public void ehCaminhaoPipaTest(){
		CaptacaoSuperficial cs1 = new CaptacaoSuperficial();
		cs1.setFormaCaptacao(FormaCaptacao.ARIETE);
		Assert.assertFalse(declaracaoUsoBO.ehCaminhaoPipa(cs1));
		
		CaptacaoSuperficial cs2 = new CaptacaoSuperficial();
		cs2.setFormaCaptacao(FormaCaptacao.CAMINHAO_PIPA);
		Assert.assertTrue(declaracaoUsoBO.ehCaminhaoPipa(cs2));
	}
}

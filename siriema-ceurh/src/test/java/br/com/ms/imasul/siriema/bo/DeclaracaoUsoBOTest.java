package br.com.ms.imasul.siriema.bo;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import br.gov.ms.imasul.siriema.bo.DeclaracaoUsoBO;
import br.gov.ms.imasul.siriema.domain.FonteCaptacaoSubterranea;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.domain.UnidadeVazao;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoVazaoCaptacao;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.sgi.crud.dao.BaseDAO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;


public class DeclaracaoUsoBOTest {
	
	@Mock
	private DeclaracaoUsoBO declaracaoUsoBO;
	
	@Mock
	private DeclaracaoUso declaracaoUso;
	
	private List<ConfiguracaoVazaoCaptacao> listConfiguracaoVazaoCaptacao;
	
	BaseDAO dao = new BaseDAO();
		
	
	@Before
	public void init(){
		
		MockitoAnnotations.initMocks(this);
		dao.setEntityManager(Mockito.mock(EntityManager.class));
		declaracaoUsoBO = new DeclaracaoUsoBO();
		listConfiguracaoVazaoCaptacao = new ArrayList<ConfiguracaoVazaoCaptacao>();
		
		declaracaoUsoBO.setDAO(dao);
			
		
	}
	
	private void mockQuery(String namedQuery, List<DeclaracaoUso> results){
		Query queryMocked = Mockito.mock(Query.class);
		Mockito.when(queryMocked.getResultList()).thenReturn(results);
		Mockito.when(dao.getEntityManager().createNamedQuery(namedQuery)).thenReturn(queryMocked);
	}
	
	@Test(expected = SGIErrorException.class)
	public void validaSeEstaComProcessoOutorgaCanceladoTest(){
		
		List<DeclaracaoUso> declaracoes = new ArrayList<DeclaracaoUso>();
		declaracoes.add(new DeclaracaoUso());
		declaracoes.add(new DeclaracaoUso());
		
		mockQuery("ProcessoOutorgaDeclaracaoUso.findByDeclaracaoUsoComProcessoOutorgaCancelado", Collections.EMPTY_LIST);
		
		declaracaoUsoBO.validaSeEstaComProcessoOutorgaCancelado(new DeclaracaoUso());
	}
	
	
	// TESTE EM LITROS POR SEGUNDOS 
    @Test
	public void deveValidarUmaDURHComLimiteDeVazaoInsiguinificanteParaCaptacaoSubterraneaPocoTubular_LitrosPorSegundo_Vazao() throws Exception {
		 Double limiteVazaoInsiguinificante = 10.00; 
		 declaracaoUso = new DeclaracaoUsoBuilder().comVazao(2.78, 0, 0, 0)
				 								   .pontoInterferencia(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)
				 								   .fonteCaptacao(FonteCaptacaoSubterranea.POCOTUBULAR)
				                                   .unidadeVazao(UnidadeVazao.LITROS_POR_SEGUNDO)
				                                   .construir();
		 
		declaracaoUso.getConfiguracaoVazaoCaptacoes().remove(1); //Teste com uma configuracaoVazaoCaptacao, comentar essa linha se quiser testar com duas. 
		assertEquals(true, declaracaoUsoBO.isVazaoInsiguinificante(declaracaoUso, limiteVazaoInsiguinificante));
	
	}
    

    
	@Test
	public void deveValidarDURHComLimiteDeVazaoInsiguinificanteParaCaptacaoSubterraneaPocoTubular_LitrosPorSegundo_Hora_Min() throws Exception {
		 Double limiteVazaoInsiguinificante = 10.00; 
		 declaracaoUso = new DeclaracaoUsoBuilder().comVazao(0.0, 0, 2, 30)
				 								   .pontoInterferencia(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)
				 								   .fonteCaptacao(FonteCaptacaoSubterranea.POCOTUBULAR)
				                                   .unidadeVazao(UnidadeVazao.LITROS_POR_SEGUNDO)
				                                   .construir();
		 
		declaracaoUso.getConfiguracaoVazaoCaptacoes().remove(1); //Teste com uma configuracaoVazaoCaptacao, comentar essa linha se quiser testar com duas.		
		assertEquals(true, declaracaoUsoBO.isVazaoInsiguinificante(declaracaoUso, limiteVazaoInsiguinificante));
	
	}

	@Test
	public void deveValidarDURHComLimiteDeVazaoInsiguinificanteParaCaptacaoSubterraneaPocoTubular_LitrosPorSegundo_Vazao_Hora_Min() throws Exception {
	    	   	 
			 Double limiteVazaoInsiguinificante = 10.0;  // em m3
			 declaracaoUso = new DeclaracaoUsoBuilder().comVazao(2.78, 0, 1, 0)
					 								   .pontoInterferencia(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)
					 								   .fonteCaptacao(FonteCaptacaoSubterranea.POCOTUBULAR)
					                                   .unidadeVazao(UnidadeVazao.LITROS_POR_SEGUNDO)
					                                   .construir();
			 
			declaracaoUso.getConfiguracaoVazaoCaptacoes().remove(1); 
			assertEquals(true, declaracaoUsoBO.isVazaoInsiguinificante(declaracaoUso, limiteVazaoInsiguinificante));
				
		}
	 
	 
	 // TESTE EM METROS CUBICOS 
	 @Test
	 public void deveValidarDURHComLimiteDeVazaoInsiguinificanteParaCaptacaoSubterraneaPocoTubular_MetrosCubicosPorHora_Vazao() throws Exception {
	       	  // teste com uma configuracao 
	       	  //  1.0 m3 = 3.6 Lt/s 
	   		 Double limiteVazaoInsiguinificante = 10.0;  // em m3
	   		 declaracaoUso = new DeclaracaoUsoBuilder().comVazao(10.0, 0, 0, 0)
	   				 								   .pontoInterferencia(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)
	   				 								   .fonteCaptacao(FonteCaptacaoSubterranea.POCOTUBULAR)
	   				                                   .unidadeVazao(UnidadeVazao.METROS_CUBICOS_POR_HORA)
	   				                                   .construir();
	   		 
	   		declaracaoUso.getConfiguracaoVazaoCaptacoes().remove(1);
	   		assertEquals(true, declaracaoUsoBO.isVazaoInsiguinificante(declaracaoUso, limiteVazaoInsiguinificante));
	   	
	   	}
	 
	    @Test
		public void deveValidarDURHComLimiteDeVazaoInsiguinificanteParaCaptacaoSubterraneaPocoTubular_MetrosCubicosPorHora_Hora_Min() throws Exception {
	    	   	 
			 Double limiteVazaoInsiguinificante = 10.0;  // em m3
			 declaracaoUso = new DeclaracaoUsoBuilder().comVazao(0.0, 0, 12, 30)
					 								   .pontoInterferencia(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)
					 								   .fonteCaptacao(FonteCaptacaoSubterranea.POCOTUBULAR)
					                                   .unidadeVazao(UnidadeVazao.METROS_CUBICOS_POR_HORA)
					                                   .construir();
			 
			declaracaoUso.getConfiguracaoVazaoCaptacoes().remove(1); 
			assertEquals(true, declaracaoUsoBO.isVazaoInsiguinificante(declaracaoUso, limiteVazaoInsiguinificante));
		
		}

		
    @Test
	public void deveValidarDURHComLimiteDeVazaoInsiguinificanteParaCaptacaoSubterraneaPocoTubular_MetrosCubicosPorHora_Vazao_Hora_Min() throws Exception {
    	   	 
		 Double limiteVazaoInsiguinificante = 10.0;  // em m3
		 declaracaoUso = new DeclaracaoUsoBuilder().comVazao(4.0, 0, 2, 30)
				 								   .pontoInterferencia(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)
				 								   .fonteCaptacao(FonteCaptacaoSubterranea.POCOTUBULAR)
				                                   .unidadeVazao(UnidadeVazao.METROS_CUBICOS_POR_HORA)
				                                   .construir();
		 
		declaracaoUso.getConfiguracaoVazaoCaptacoes().remove(1); 
		assertEquals(true, declaracaoUsoBO.isVazaoInsiguinificante(declaracaoUso, limiteVazaoInsiguinificante));
	
	}
   
	
}


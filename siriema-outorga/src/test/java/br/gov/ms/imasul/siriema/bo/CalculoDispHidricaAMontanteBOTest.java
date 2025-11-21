package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;

import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.builder.CriadorCalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoCaptacaoSuperficial;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoLancamento;
import br.gov.ms.imasul.siriema.gis.rio.repository.CalculoDispHidricaRepository;

public class CalculoDispHidricaAMontanteBOTest {
	
	CalculoDispHidricaAMontanteBO calculoDispHidricaAMontanteBO;
	
	@Before
	public void init() {
		calculoDispHidricaAMontanteBO = new CalculoDispHidricaAMontanteBO();
	}

	@Test
	public void testGetNumerosDeclaracaoUsoAndNotDeclaracaoAnalisada() {
		List<DeclaracaoUso> declaracoes = new ArrayList<>();
		declaracoes.add(new DeclaracaoUso("DURH000123"));
		declaracoes.add(new DeclaracaoUso("DURH000321"));
		declaracoes.add(new DeclaracaoUso("DURH000432"));
		
		DeclaracaoUso declaracaoAnalisada = declaracoes.get(0);
		
		List<String> numeros = calculoDispHidricaAMontanteBO
				.getNumerosDeclaracaoUsoAndNotDeclaracaoAnalisada(declaracoes, declaracaoAnalisada);
		
		assertEquals(declaracoes.size() - 1, numeros.size());
	}	

	@Test
	public void testConstruirMapMontanteLancamento() {
		CalculoDispHidricaRepository repository = mock(CalculoDispHidricaRepository.class);
		when(repository.findMemoriaCalculoByDeclaracaoUso(any(EntityManager.class), any(DeclaracaoUso.class)))
			.thenReturn(new MemoriaCalculoLancamento());
		
		CalculoDisHidricaDTO dto = new CriadorCalculoDisHidricaDTO()
			.comEmSiriema(mock(EntityManager.class))
			.comCalculoDispHidricaRepository(repository)
			.carregaMapMontante(new HashMap<DeclaracaoUso, Double>())
			.comDeclaracoesLancamentoAMontanteComDistancias(200D)
			.construir();
		
		Map<MemoriaCalculoLancamento, Double> map = 
				calculoDispHidricaAMontanteBO.construirMapMontanteLancamento(dto);
		
		assertEquals(1, map.size());
	}

	@Test
	public void testConstruirListMontanteCapSuperficial() {
		CalculoDispHidricaRepository repository = mock(CalculoDispHidricaRepository.class);
		when(repository.findMemoriaCalculoByDeclaracaoUso(any(EntityManager.class), any(DeclaracaoUso.class)))
			.thenReturn(new MemoriaCalculoCaptacaoSuperficial());
		
		CalculoDisHidricaDTO dto = new CriadorCalculoDisHidricaDTO()
			.comEmSiriema(mock(EntityManager.class))
			.comCalculoDispHidricaRepository(repository)
			.carregaMapMontante(new HashMap<DeclaracaoUso, Double>())
			.comDeclaracoesCapSuperficialAMontanteComDistancias(200D, 150D, 50D)
			.construir();
		
		List<MemoriaCalculoCaptacaoSuperficial> list = 
				calculoDispHidricaAMontanteBO.construirListMontanteCapSuperficial(dto);
		
		assertEquals(3, list.size());
	}
}

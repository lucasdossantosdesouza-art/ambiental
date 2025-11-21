package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.builder.CriadorCalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoCaptacaoSuperficial;

public class CalculoDispHidricaCaptacaoSuperficialAMontanteBOTest {

	CalculoDispHidricaCaptacaoSuperficialAMontanteBO calculoDispHidricaCSAMontanteBO;
	
	@Before
	public void init() {
		calculoDispHidricaCSAMontanteBO = new CalculoDispHidricaCaptacaoSuperficialAMontanteBO();
	}

	@Test
	public void testCalculaComprometimentoIndividual() {
		CalculoDisHidricaDTO dto = new CriadorCalculoDisHidricaDTO()
			.comMemoriaCalculoCapSuperficial(new MemoriaCalculoCaptacaoSuperficial())
			.comVazaoReferenciaEVazaoRequerida(200D, 30D);
		
		Double comprometimentoIndividual = calculoDispHidricaCSAMontanteBO.calculaComprometimentoIndividual(dto);
		
		assertEquals(comprometimentoIndividual, new Double(15.0));
	}

}

package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.assertEquals;

import java.io.Serializable;

import org.junit.BeforeClass;
import org.junit.Test;

public class CalculoColetivoDisponibilidadeHidricaBOTest implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 601414944733325011L;
		
	public static CalculoColetivoDisponibilidadeHidricaBO calculoColetivoBO;
	
	
	@BeforeClass
	public static void prepareTestClass() {
		calculoColetivoBO = new CalculoColetivoDisponibilidadeHidricaBO();
	}
	
	@Test	
	public void testCalculaCoeficieteDiluicaoDURH() {
		assertEquals(new Double(133.33), new Double(calculoColetivoBO.calculaCoeficieteDiluicaoDURH(null,50, 60, 20, 5)));
	}

	@Test
	public void testCalculaVazaoMediaDURH() {
		assertEquals(new Double(52.65), new Double(calculoColetivoBO.calculaVazaoMediaDURH(88.99, 14.2)));
	}

	@Test
	public void testCalculaConcentracaoDBO() {
		assertEquals(new Double(30.17), new Double(calculoColetivoBO.calculaConcentracaoDBO(null,11.1, -1, 1)));
	}

	@Test
	public void testCalculaCoeficienteDeDesoxigenacao() {
		assertEquals(new Double(6.76), new Double(calculoColetivoBO.calculaCoeficienteDeDesoxigenacao(null,100.2)));
	}

	@Test
	public void testCalculaTempoChegadaAoPonto() {
		assertEquals(new Double(5.79), new Double(calculoColetivoBO.calculaTempoDeslocamento(null,250000)));
	}

	@Test
	public void testCalculaVazaoIndisponivel() {
		assertEquals(new Double(16), new Double(calculoColetivoBO.calculaVazaoIndisponivel(null,2, 14)));
	}
}

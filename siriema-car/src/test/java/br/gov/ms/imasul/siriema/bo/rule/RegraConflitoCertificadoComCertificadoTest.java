package br.gov.ms.imasul.siriema.bo.rule;

import org.junit.Assert;
import org.junit.Test;

public class RegraConflitoCertificadoComCertificadoTest {
	
	@Test
	public void areaConflitoEhMenorIgual20PorCentoDoMenorImovelTest(){
		double areaImovel1 = 100.0d;
		double areaImove2 = 200.05d;
		double areaConflito = 20d;
		Assert.assertEquals(true, new RegraConflitoCertificadoComCertificado(null).areaConflitoEhMenorIgualXPorCentoDoMenor(areaImovel1, areaImove2, areaConflito, 20));
	}
	
	@Test
	public void getMenorAreaTest(){
		double area1 = 20.03d;
		double area2 = 23.04d;
		double menorArea = new RegraConflitoCertificadoComCertificado(null).getMenorArea(area1, area2);
		Assert.assertEquals(new Double(20.03d), new Double(menorArea));
	}
}

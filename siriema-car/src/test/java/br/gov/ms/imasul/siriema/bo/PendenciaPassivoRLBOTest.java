package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.RegularizacaoPassivoRL;
import br.gov.ms.imasul.siriema.repository.PendenciaCarRepository;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import javax.ejb.EJB;
import javax.persistence.EntityManager;

public class PendenciaPassivoRLBOTest{
	
	private PendenciaPassivoRLBO bo;
	
	@Before
	public void init(){
		bo = new PendenciaPassivoRLBO();
	}
	
	@Test
	public void temPendenciaRLTest(){
		CAR car;
		RegularizacaoPassivoRL regularizacaoPassivoRL = new RegularizacaoPassivoRL();
		regularizacaoPassivoRL.setCompensacao(false);
		regularizacaoPassivoRL.setPendenciaAlternativaCompensacaoRL(false);
		regularizacaoPassivoRL.setPossuiPassivoRL(false);

		car = new CAR();
		car.setRegularizacaoPassivoRL(regularizacaoPassivoRL);

		Assert.assertFalse(bo.temPendenciaRL(car));
	}
	
	@Test
	public void criaPendenciaRL(){
		Assert.assertEquals("Apresentação da Proposta de Regularização do Passivo de Reserva Legal", bo.criaPendenciaRL(new CAR()).getTitulo());
	}
}

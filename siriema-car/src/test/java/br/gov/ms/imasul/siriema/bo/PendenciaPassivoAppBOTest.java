package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.RegularizacaoPassivoApp;
import br.gov.ms.imasul.siriema.repository.PendenciaCarRepository;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import javax.ejb.EJB;


public class PendenciaPassivoAppBOTest{

	private PendenciaPassivoAppBO bo;
	
	private PendenciaCarRepository repository;
	
	@Before
	public void init(){
		repository = Mockito.mock(PendenciaCarRepository.class);
		this.bo = new PendenciaPassivoAppBO();
	}
	
	@Test
	public void criaPendenciaTest(){
		Assert.assertEquals("Apresentação da Proposta de Regularização do Passivo de APP", bo.criaPendencia(new CAR()).getTitulo());
	}
	
	@Test
	public void temPendenciaAPPTest(){
		CAR car = new CAR();
		RegularizacaoPassivoApp regularizacaoPassivoApp = new RegularizacaoPassivoApp(false);
		regularizacaoPassivoApp.setPendenciaPradaAPP(false);
		regularizacaoPassivoApp.setRecomposicao(false);
		regularizacaoPassivoApp.setRegeracaoVegetacaoNativa(false);
		car.setRegularizacaoPassivoApp(regularizacaoPassivoApp);
		Assert.assertFalse(bo.temPendenciaAPP(car));
	}
}

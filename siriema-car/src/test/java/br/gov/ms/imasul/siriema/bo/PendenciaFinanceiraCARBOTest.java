package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.repository.PendenciaCarRepository;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import javax.ejb.EJB;

public class PendenciaFinanceiraCARBOTest{

	private PendenciaFinanceiraCARBO bo;
	
	private PendenciaCarRepository repository;
	
	@Before
	public void init(){
		this.repository = new PendenciaCarRepository();
		this.bo = new PendenciaFinanceiraCARBO();
	}
	
	@Test
	public void estaPendenteDePagamentoTest(){
		CAR car = new CAR();
		Assert.assertFalse(bo.estaPendenteDePagamento(car));
		car.setSituacaoPagamento(SituacaoPagamentoCar.PAGO);
		Assert.assertFalse(bo.estaPendenteDePagamento(car));
		car.setSituacaoPagamento(SituacaoPagamentoCar.PENDENTE);
		Assert.assertTrue(bo.estaPendenteDePagamento(car));
	}
	
	@Test
	public void criaPendenciaTest(){
		Assert.assertEquals("Boleto de custas processuais", bo.criaPendencia(new CAR()).getTitulo());
	}
	
}

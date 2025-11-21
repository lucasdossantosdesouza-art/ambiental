package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.AlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.repository.PendenciaCarRepository;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import javax.ejb.EJB;

public class PendenciaCompensacaoCARBOTest {
	
	private PendenciaCarRepository repository;

	private PendenciaCompensacaoCARBO bo;
	
	@Before
	public void init(){
		this.repository = new PendenciaCarRepository();
		this.bo = new PendenciaCompensacaoCARBO();
	}
	
	@Test
	public void criaESalvaPendenciaTest(){
		CAR model = new CAR();
		model.setSituacaoCar(SituacaoCar.INSCRITO);
		Assert.assertEquals("Solicitação de Compensação de Reserva Legal por Cotas de Reserva Ambiental Estadual - CRAE", bo.criaPendencia(model).getTitulo());
	}
	
	@Test
	public void ehCRAETest(){
		Assert.assertTrue(bo.ehCRAE(getAlternativa()));
	}
	
	@Test
	public void carNaoEstaAprovadoTest(){
		AlternativaCompensacaoCar alternativaCompensacaoCar = new AlternativaCompensacaoCar();
		Assert.assertTrue(bo.tcraecarNaoEstaAprovado(alternativaCompensacaoCar));
	}
	
	private AlternativaCompensacaoCar getAlternativa() {
		AlternativaCompensacaoCar compensacaoCar = new AlternativaCompensacaoCar();
		compensacaoCar.setTipoAlternativaCompensacaoCar(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
		return compensacaoCar;
	}
}

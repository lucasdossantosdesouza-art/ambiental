package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.repository.BaseRepository;

public class LiberarCarParaRetificacaoTest {

	private BaseRepository repository;
	
	@Before
	public void init(){
		this.repository = Mockito.mock(BaseRepository.class);
	}
	
	public void alteraSituacao(CAR car){
		car.setSituacaoCar(SituacaoCar.PENDENTE);
	}
	
	@Test
	public void liberarCarParaRetificacao(){
		CAR car = new CAR();
		car.setSituacaoCar(SituacaoCar.INSCRITO);
		Mockito.when(repository.findById(Mockito.any(Class.class), Mockito.any(Integer.class))).thenReturn(car);
		
		CAR car2 = repository.findById(CAR.class, 1);
		
		this.alteraSituacao(car2);
		
		assertEquals(SituacaoCar.PENDENTE, car2.getSituacaoCar());
	}
}

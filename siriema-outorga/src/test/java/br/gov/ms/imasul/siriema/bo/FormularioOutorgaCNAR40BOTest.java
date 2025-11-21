package br.gov.ms.imasul.siriema.bo;

import java.util.Map;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.FormularioOutorgaCNAR40;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.repository.FormularioOutorgaCNAR40Repository;

public class FormularioOutorgaCNAR40BOTest {
	
	private FormularioOutorgaCNAR40BO bo;
	
	FormularioOutorgaCNAR40Repository repository;
	
	@Before
	public void init(){
		repository = Mockito.mock(FormularioOutorgaCNAR40Repository.class);
		this.bo = new FormularioOutorgaCNAR40BO(repository);
	}
	
	@Test
	public void inicializaTest(){
		
		mockReturnFindOneByFilter();
		
		Outorga outorga = new Outorga();
		
		FormularioOutorgaCNAR40 formulario = bo.inicializa(outorga, new DeclaracaoUso(), null);
		
		Assert.assertNotNull(formulario.getOutorga());
		Assert.assertNotNull(formulario.getDeclaracaoUso());
	}

	@SuppressWarnings("unchecked")
	private void mockReturnFindOneByFilter() {
		Mockito.when(repository.findOneByFilter(Mockito.any(Class.class), Mockito.any(Map.class))).thenReturn(null);
	}
	
}

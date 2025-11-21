package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.entity.OficioPendencia;

public class OficioPendenciaBOTest {
	OficioPendenciaBO bo;
	
	@Before
	public void init(){
		bo = new OficioPendenciaBO();
	}
	
	@Test
	public void existiuOficioEnviadoTest(){
		List<OficioPendencia> oficios = new ArrayList<OficioPendencia>();
		oficios.add(new OficioPendencia());
		oficios.add(new OficioPendencia());
		oficios.add(new OficioPendencia());
		oficios.add(new OficioPendencia());
		oficios.add(new OficioPendencia());
		
		Assert.assertFalse(bo.possuiOficioComSituacoes(oficios, EnumSet.of(SituacaoOficioPendencia.RESOLVIDO, SituacaoOficioPendencia.RESPONDIDO)));
	}
}

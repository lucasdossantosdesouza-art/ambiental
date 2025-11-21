package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import br.gov.ms.imasul.siriema.entity.AutoInfracaoBoleto;
import br.gov.ms.imasul.siriema.entity.Boleto;

public class AutoInfracaoBoletoBOTest {

	@Test
	public void testSizeListIdsBoletoByListAutoInfracaoBoletos() {
		AutoInfracaoBoletoBO autoInfracaoBoletoBO = new AutoInfracaoBoletoBO();
		
		List<AutoInfracaoBoleto> list = new ArrayList<AutoInfracaoBoleto>();
		list.add(new AutoInfracaoBoleto(new Boleto(123)));
		list.add(new AutoInfracaoBoleto(new Boleto(321)));
		list.add(new AutoInfracaoBoleto(new Boleto(789)));
		
		Integer tamanhoListaAutoInfracaoBoleto = list.size();
		Integer tamanhoListaIdsBoleto = 
				autoInfracaoBoletoBO
					.extractListIdsBoletoByListAutoInfracaoBoletos(list).size();
		
		
		assertEquals(tamanhoListaAutoInfracaoBoleto, tamanhoListaIdsBoleto);
	}

}

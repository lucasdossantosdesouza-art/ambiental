package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.*;

import java.io.Serializable;

import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.bo.ValidaCamposObrDEURHLancBO;
import br.gov.ms.imasul.siriema.entity.Termeletrica;
import br.gov.ms.imasul.siriema.entity.TipoTratamentoEfluente;

public class ValidaCamposObrDURHLancBOTermeletricaTest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3561059245929616614L;
	
	private ValidaCamposObrDEURHLancBO validaCampos;
	private Termeletrica termeletrica;

	@Before
	public void init() {
		validaCampos = new ValidaCamposObrDEURHLancBO();
		termeletrica = new Termeletrica();
		
		termeletrica.setTemperatura(1.0d);
		
		termeletrica.setMediaTemperatura(1.0d);
		termeletrica.setTipoTratamento(new TipoTratamentoEfluente());
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoValido() {
		assertEquals(validaCampos.isValid(termeletrica, true), true);
	}
	
	@Test
	public void testLancamentoAquituraValido() {
		assertEquals(validaCampos.isValid(termeletrica, false), true);
	}
	
	@Test
	public void testLancamentoAquituraTemperaturaNaoPreenchido() {
		termeletrica.setTemperatura(null);
		assertEquals(validaCampos.isValid(termeletrica, true), false);
	}
	
	@Test
	public void testLancamentoAquituraMediaTemperaturaNaoPreenchido() {
		termeletrica.setMediaTemperatura(null);
		assertEquals(validaCampos.isValid(termeletrica, true), false);
	}
}

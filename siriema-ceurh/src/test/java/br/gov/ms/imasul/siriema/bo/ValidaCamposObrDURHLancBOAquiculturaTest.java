package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.*;

import java.io.Serializable;

import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.bo.ValidaCamposObrDEURHLancBO;
import br.gov.ms.imasul.siriema.entity.Aquicultura;
import br.gov.ms.imasul.siriema.entity.TipoTratamentoEfluente;

public class ValidaCamposObrDURHLancBOAquiculturaTest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3561059245929616614L;
	
	private ValidaCamposObrDEURHLancBO validaCampos;
	private Aquicultura aquicultura;

	@Before
	public void init() {
		validaCampos = new ValidaCamposObrDEURHLancBO();
		aquicultura = new Aquicultura();
		
		aquicultura.setDbo(1.0d);
		aquicultura.setTemperatura(1.0d);
		aquicultura.setNitrogenioAmoniacalTotal(1.0d);
		aquicultura.setFosforoTotal(1.0d);
		
		aquicultura.setMediaDbo(1.0d);
		aquicultura.setMediaTemperatura(1.0d);
		aquicultura.setMediaNitrogenioAmoniacalTotal(1.0d);
		aquicultura.setMediaFosforoTotal(1.0d);
		aquicultura.setTipoTratamento(new TipoTratamentoEfluente());
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoValido() {
		assertEquals(validaCampos.isValid(aquicultura, true), true);
	}
	
	@Test
	public void testLancamentoAquituraValido() {
		assertEquals(validaCampos.isValid(aquicultura, false), true);
	}
	
	@Test
	public void testLancamentoAquituraDboNaoPreenchido() {
		aquicultura.setDbo(null);
		assertEquals(validaCampos.isValid(aquicultura, true), false);
	}
	
	@Test
	public void testLancamentoAquituraMediaDboNaoPreenchido() {
		aquicultura.setMediaDbo(null);
		assertEquals(validaCampos.isValid(aquicultura, true), false);
	}
	
	@Test
	public void testLancamentoAquituraTemperaturaNaoPreenchido() {
		aquicultura.setTemperatura(null);
		assertEquals(validaCampos.isValid(aquicultura, true), false);
	}
	
	@Test
	public void testLancamentoAquituraMediaTemperaturaNaoPreenchido() {
		aquicultura.setMediaTemperatura(null);
		assertEquals(validaCampos.isValid(aquicultura, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoNitrogenioNaoPreenchido() {
		aquicultura.setNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(aquicultura, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoMediaNitrogenioNaoPreenchido() {
		aquicultura.setMediaNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(aquicultura, true), false);
	}
	
	@Test
	public void testLancamentoAquituraNitrogenioNaoPreenchido() {
		aquicultura.setNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(aquicultura, false), true);
	}
	
	@Test
	public void testLancamentoAquituraMediaNitrogenioNaoPreenchido() {
		aquicultura.setMediaNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(aquicultura, false), true);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoFosforoNaoPreenchido() {
		aquicultura.setFosforoTotal(null);
		assertEquals(validaCampos.isValid(aquicultura, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoMediaFosforoNaoPreenchido() {
		aquicultura.setMediaFosforoTotal(null);
		assertEquals(validaCampos.isValid(aquicultura, true), false);
	}
	
	@Test
	public void testLancamentoAquituraFosforoNaoPreenchido() {
		aquicultura.setFosforoTotal(null);
		assertEquals(validaCampos.isValid(aquicultura, false), true);
	}
	
	@Test
	public void testLancamentoAquituraMediaFosforoNaoPreenchido() {
		aquicultura.setMediaFosforoTotal(null);
		assertEquals(validaCampos.isValid(aquicultura, false), true);
	}
}

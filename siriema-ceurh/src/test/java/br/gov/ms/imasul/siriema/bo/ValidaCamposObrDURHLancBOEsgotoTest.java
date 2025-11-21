package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.*;

import java.io.Serializable;

import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.bo.ValidaCamposObrDEURHLancBO;
import br.gov.ms.imasul.siriema.entity.EstacaoTratamentoEsgoto;
import br.gov.ms.imasul.siriema.entity.TipoTratamentoEfluente;

public class ValidaCamposObrDURHLancBOEsgotoTest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3561059245929616614L;
	
	private ValidaCamposObrDEURHLancBO validaCampos;
	private EstacaoTratamentoEsgoto esgoto;

	@Before
	public void init() {
		validaCampos = new ValidaCamposObrDEURHLancBO();
		esgoto = new EstacaoTratamentoEsgoto();
		
		esgoto.setDbo(1.0d);
		esgoto.setTemperatura(1.0d);
		esgoto.setNitrogenioAmoniacalTotal(1.0d);
		esgoto.setFosforoTotal(1.0d);
		
		esgoto.setMediaDbo(1.0d);
		esgoto.setMediaTemperatura(1.0d);
		esgoto.setMediaNitrogenioAmoniacalTotal(1.0d);
		esgoto.setMediaFosforoTotal(1.0d);
		esgoto.setTipoTratamento(new TipoTratamentoEfluente());
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoValido() {
		assertEquals(validaCampos.isValid(esgoto, true), true);
	}
	
	@Test
	public void testLancamentoAquituraValido() {
		assertEquals(validaCampos.isValid(esgoto, false), true);
	}
	
	@Test
	public void testLancamentoAquituraDboNaoPreenchido() {
		esgoto.setDbo(null);
		assertEquals(validaCampos.isValid(esgoto, true), false);
	}
	
	@Test
	public void testLancamentoAquituraMediaDboNaoPreenchido() {
		esgoto.setMediaDbo(null);
		assertEquals(validaCampos.isValid(esgoto, true), false);
	}
	
	@Test
	public void testLancamentoAquituraTemperaturaNaoPreenchido() {
		esgoto.setTemperatura(null);
		assertEquals(validaCampos.isValid(esgoto, true), false);
	}
	
	@Test
	public void testLancamentoAquituraMediaTemperaturaNaoPreenchido() {
		esgoto.setMediaTemperatura(null);
		assertEquals(validaCampos.isValid(esgoto, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoNitrogenioNaoPreenchido() {
		esgoto.setNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(esgoto, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoMediaNitrogenioNaoPreenchido() {
		esgoto.setMediaNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(esgoto, true), false);
	}
	
	@Test
	public void testLancamentoAquituraNitrogenioNaoPreenchido() {
		esgoto.setNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(esgoto, false), true);
	}
	
	@Test
	public void testLancamentoAquituraMediaNitrogenioNaoPreenchido() {
		esgoto.setMediaNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(esgoto, false), true);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoFosforoNaoPreenchido() {
		esgoto.setFosforoTotal(null);
		assertEquals(validaCampos.isValid(esgoto, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoMediaFosforoNaoPreenchido() {
		esgoto.setMediaFosforoTotal(null);
		assertEquals(validaCampos.isValid(esgoto, true), false);
	}
	
	@Test
	public void testLancamentoAquituraFosforoNaoPreenchido() {
		esgoto.setFosforoTotal(null);
		assertEquals(validaCampos.isValid(esgoto, false), true);
	}
	
	@Test
	public void testLancamentoAquituraMediaFosforoNaoPreenchido() {
		esgoto.setMediaFosforoTotal(null);
		assertEquals(validaCampos.isValid(esgoto, false), true);
	}
}

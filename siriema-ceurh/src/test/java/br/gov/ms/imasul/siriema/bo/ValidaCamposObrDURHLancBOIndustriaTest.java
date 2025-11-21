package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.*;

import java.io.Serializable;

import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.bo.ValidaCamposObrDEURHLancBO;
import br.gov.ms.imasul.siriema.entity.Industria;
import br.gov.ms.imasul.siriema.entity.TipoTratamentoEfluente;

public class ValidaCamposObrDURHLancBOIndustriaTest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3561059245929616614L;
	
	private ValidaCamposObrDEURHLancBO validaCampos;
	private Industria industria;

	@Before
	public void init() {
		validaCampos = new ValidaCamposObrDEURHLancBO();
		industria = new Industria();
		
		industria.setDbo(1.0d);
		industria.setTemperatura(1.0d);
		industria.setNitrogenioAmoniacalTotal(1.0d);
		industria.setFosforoTotal(1.0d);
		
		industria.setMediaDbo(1.0d);
		industria.setMediaTemperatura(1.0d);
		industria.setMediaNitrogenioAmoniacalTotal(1.0d);
		industria.setMediaFosforoTotal(1.0d);
		industria.setTipoTratamento(new TipoTratamentoEfluente());
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoValido() {
		assertEquals(validaCampos.isValid(industria, true), true);
	}
	
	@Test
	public void testLancamentoAquituraValido() {
		assertEquals(validaCampos.isValid(industria, false), true);
	}
	
	@Test
	public void testLancamentoAquituraDboNaoPreenchido() {
		industria.setDbo(null);
		assertEquals(validaCampos.isValid(industria, true), false);
	}
	
	@Test
	public void testLancamentoAquituraMediaDboNaoPreenchido() {
		industria.setMediaDbo(null);
		assertEquals(validaCampos.isValid(industria, true), false);
	}
	
	@Test
	public void testLancamentoAquituraTemperaturaNaoPreenchido() {
		industria.setTemperatura(null);
		assertEquals(validaCampos.isValid(industria, true), false);
	}
	
	@Test
	public void testLancamentoAquituraMediaTemperaturaNaoPreenchido() {
		industria.setMediaTemperatura(null);
		assertEquals(validaCampos.isValid(industria, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoNitrogenioNaoPreenchido() {
		industria.setNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(industria, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoMediaNitrogenioNaoPreenchido() {
		industria.setMediaNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(industria, true), false);
	}
	
	@Test
	public void testLancamentoAquituraNitrogenioNaoPreenchido() {
		industria.setNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(industria, false), true);
	}
	
	@Test
	public void testLancamentoAquituraMediaNitrogenioNaoPreenchido() {
		industria.setMediaNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(industria, false), true);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoFosforoNaoPreenchido() {
		industria.setFosforoTotal(null);
		assertEquals(validaCampos.isValid(industria, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoMediaFosforoNaoPreenchido() {
		industria.setMediaFosforoTotal(null);
		assertEquals(validaCampos.isValid(industria, true), false);
	}
	
	@Test
	public void testLancamentoAquituraFosforoNaoPreenchido() {
		industria.setFosforoTotal(null);
		assertEquals(validaCampos.isValid(industria, false), true);
	}
	
	@Test
	public void testLancamentoAquituraMediaFosforoNaoPreenchido() {
		industria.setMediaFosforoTotal(null);
		assertEquals(validaCampos.isValid(industria, false), true);
	}
}

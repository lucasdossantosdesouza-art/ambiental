package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.*;

import java.io.Serializable;

import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.bo.ValidaCamposObrDEURHLancBO;
import br.gov.ms.imasul.siriema.entity.DessedentacaoAnimal;
import br.gov.ms.imasul.siriema.entity.TipoTratamentoEfluente;

public class ValidaCamposObrDURHLancBODessentacaoAnimalTest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3561059245929616614L;
	
	private ValidaCamposObrDEURHLancBO validaCampos;
	private DessedentacaoAnimal dessedentacaoAnimal;

	@Before
	public void init() {
		validaCampos = new ValidaCamposObrDEURHLancBO();
		dessedentacaoAnimal = new DessedentacaoAnimal();
		
		dessedentacaoAnimal.setDbo(1.0d);
		dessedentacaoAnimal.setTemperatura(1.0d);
		dessedentacaoAnimal.setNitrogenioAmoniacalTotal(1.0d);
		dessedentacaoAnimal.setFosforoTotal(1.0d);
		
		dessedentacaoAnimal.setMediaDbo(1.0d);
		dessedentacaoAnimal.setMediaTemperatura(1.0d);
		dessedentacaoAnimal.setMediaNitrogenioAmoniacalTotal(1.0d);
		dessedentacaoAnimal.setMediaFosforoTotal(1.0d);
		dessedentacaoAnimal.setTipoTratamento(new TipoTratamentoEfluente());
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoValido() {
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, true), true);
	}
	
	@Test
	public void testLancamentoAquituraValido() {
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, false), true);
	}
	
	@Test
	public void testLancamentoAquituraDboNaoPreenchido() {
		dessedentacaoAnimal.setDbo(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, true), false);
	}
	
	@Test
	public void testLancamentoAquituraMediaDboNaoPreenchido() {
		dessedentacaoAnimal.setMediaDbo(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, true), false);
	}
	
	@Test
	public void testLancamentoAquituraTemperaturaNaoPreenchido() {
		dessedentacaoAnimal.setTemperatura(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, true), false);
	}
	
	@Test
	public void testLancamentoAquituraMediaTemperaturaNaoPreenchido() {
		dessedentacaoAnimal.setMediaTemperatura(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoNitrogenioNaoPreenchido() {
		dessedentacaoAnimal.setNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoMediaNitrogenioNaoPreenchido() {
		dessedentacaoAnimal.setMediaNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, true), false);
	}
	
	@Test
	public void testLancamentoAquituraNitrogenioNaoPreenchido() {
		dessedentacaoAnimal.setNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, false), true);
	}
	
	@Test
	public void testLancamentoAquituraMediaNitrogenioNaoPreenchido() {
		dessedentacaoAnimal.setMediaNitrogenioAmoniacalTotal(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, false), true);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoFosforoNaoPreenchido() {
		dessedentacaoAnimal.setFosforoTotal(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, true), false);
	}
	
	@Test
	public void testLancamentoAquituraEmBarramentoMediaFosforoNaoPreenchido() {
		dessedentacaoAnimal.setMediaFosforoTotal(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, true), false);
	}
	
	@Test
	public void testLancamentoAquituraFosforoNaoPreenchido() {
		dessedentacaoAnimal.setFosforoTotal(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, false), true);
	}
	
	@Test
	public void testLancamentoAquituraMediaFosforoNaoPreenchido() {
		dessedentacaoAnimal.setMediaFosforoTotal(null);
		assertEquals(validaCampos.isValid(dessedentacaoAnimal, false), true);
	}
}

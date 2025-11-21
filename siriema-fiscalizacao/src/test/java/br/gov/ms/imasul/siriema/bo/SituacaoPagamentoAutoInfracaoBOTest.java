package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoAutoInfracao;
import br.gov.ms.imasul.siriema.domain.TipoAutoInfracao;
import br.gov.ms.imasul.siriema.entity.AutoInfracao;
import br.gov.ms.imasul.siriema.entity.AutoInfracaoBoleto;
import br.gov.ms.imasul.siriema.entity.Boleto;

public class SituacaoPagamentoAutoInfracaoBOTest {

	SituacaoPagamentoAutoInfracaoBO bo;
	
	@Before
	public void init() {
		bo = new SituacaoPagamentoAutoInfracaoBO();
	}
	
	@Test
	public void testTipoIsMultaAndSituacaoPagamentoAutoInfracaoIsACobrar() {
		List<AutoInfracaoBoleto> autoInfracaoBoletos = new ArrayList<AutoInfracaoBoleto>();
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.CANCELADO));
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.CANCELADO));
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.CANCELADO));
		
		AutoInfracao autoInfracao = generateAutoInfracaoByTipo(TipoAutoInfracao.MULTA);
		
		bo.chooseSituacaoPagamentoAutoInfracao(autoInfracao, autoInfracaoBoletos);
		
		assertEquals(autoInfracao.getSituacaoPagamento(), SituacaoPagamentoAutoInfracao.A_COBRAR);
	}
	
	@Test
	public void testTipoIsMultaAndSituacaoPagamentoAutoInfracaoIsInadimplente() {
		List<AutoInfracaoBoleto> autoInfracaoBoletos = new ArrayList<AutoInfracaoBoleto>();
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.CANCELADO));
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.PAGO));
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.VENCIDO));
		
		AutoInfracao autoInfracao = generateAutoInfracaoByTipo(TipoAutoInfracao.MULTA);
		
		bo.chooseSituacaoPagamentoAutoInfracao(autoInfracao, autoInfracaoBoletos);
		
		assertEquals(autoInfracao.getSituacaoPagamento(), SituacaoPagamentoAutoInfracao.INADIMPLENTE);
	}
	
	@Test
	public void testTipoIsMultaAndSituacaoPagamentoAutoInfracaoIsCobrado() {
		List<AutoInfracaoBoleto> autoInfracaoBoletos = new ArrayList<AutoInfracaoBoleto>();
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.EMITIDO));
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.EMITIDO));
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.EMITIDO));
		
		AutoInfracao autoInfracao = generateAutoInfracaoByTipo(TipoAutoInfracao.MULTA);
		
		bo.chooseSituacaoPagamentoAutoInfracao(autoInfracao, autoInfracaoBoletos);
		
		assertEquals(autoInfracao.getSituacaoPagamento(), SituacaoPagamentoAutoInfracao.COBRADO);
	}
	
	@Test
	public void testTipoIsMultaAndSituacaoPagamentoAutoInfracaoIsPago() {
		List<AutoInfracaoBoleto> autoInfracaoBoletos = new ArrayList<AutoInfracaoBoleto>();
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.PAGO));
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.DUPLICADO));
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.DUPLICADO));
		
		AutoInfracao autoInfracao = generateAutoInfracaoByTipo(TipoAutoInfracao.MULTA);
		
		bo.chooseSituacaoPagamentoAutoInfracao(autoInfracao, autoInfracaoBoletos);
		
		assertEquals(autoInfracao.getSituacaoPagamento(), SituacaoPagamentoAutoInfracao.PAGO);
	}
	
	@Test
	public void testTipoIsMultaAndSituacaoPagamentoAutoInfracaoIsParcialmentePago() {
		List<AutoInfracaoBoleto> autoInfracaoBoletos = new ArrayList<AutoInfracaoBoleto>();
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.PAGO));
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.CANCELADO));
		autoInfracaoBoletos.add(generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto.EMITIDO));
		
		AutoInfracao autoInfracao = generateAutoInfracaoByTipo(TipoAutoInfracao.MULTA);
		
		bo.chooseSituacaoPagamentoAutoInfracao(autoInfracao, autoInfracaoBoletos);
		
		assertEquals(autoInfracao.getSituacaoPagamento(), SituacaoPagamentoAutoInfracao.PARCIALMENTE_PAGO);
	}
	
	@Test
	public void testTipoIsAdvertenciaAndNenhumBoletos() {
		AutoInfracao autoInfracao = generateAutoInfracaoByTipo(TipoAutoInfracao.ADVERTENCIA);
		
		bo.chooseSituacaoPagamentoAutoInfracao(autoInfracao, new ArrayList<AutoInfracaoBoleto>());
		
		assertEquals(autoInfracao.getSituacaoPagamento(), SituacaoPagamentoAutoInfracao.NAO_SE_APLICA);
	}
	
	private AutoInfracao generateAutoInfracaoByTipo(TipoAutoInfracao tipo) {
		AutoInfracao autoInfracao = new AutoInfracao();
		autoInfracao.setTipo(tipo);
		
		return autoInfracao;
	}
	
	private AutoInfracaoBoleto generateAutoInfracaoBoletoBySituacaoBoleto(SituacaoBoleto situacaoBoleto) {
		return new AutoInfracaoBoleto(new Boleto(situacaoBoleto));
	}

}

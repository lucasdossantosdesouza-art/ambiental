/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import org.junit.Test;

import java.util.Calendar;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * @author jrcsilva
 *
 */
public class VerificacoesPendenciaBOTest {
	
	ProcessoAdministrativoPendencia pap = new ProcessoAdministrativoPendencia();

	@Test
	public void deveVerificaPendenciaVencida() {
		TipoPendenciaProcessoAdministrativo tipo = TipoPendenciaProcessoAdministrativo.FINANCEIRO;
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DAY_OF_MONTH, -11);
		pap.setDataCriacao(calendar.getTime());
		pap.setPrazo(10);
		pap.setTipo(tipo);
		
		assertTrue(new VerificacoesPendenciaBO().verificaSePendenciaEstaVencida(pap));
	}

	@Test
	public void testVerificaSeTipoPendenciaEDocumental() {
		pap.setTipo(TipoPendenciaProcessoAdministrativo.DOCUMENTAL);
		
		assertTrue(new VerificacoesPendenciaBO().verificaSeTipoPendenciaEDocumental(pap));
	}

	@Test
	public void testVerificaSeTipoPendenciaETransacaoTCRAE(){
		pap.setTipo(TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);

		assertTrue(new VerificacoesPendenciaBO().verificaSeTipoPendenciaDocumentacaoTCRAE(pap));
	}

	@Test
	public void testVerificaSeTipoPendenciaETransacaoTCRAEQuandoPedenciaForDiferente(){
		pap.setTipo(TipoPendenciaProcessoAdministrativo.ANALISE_TECNICA);

		assertFalse(new VerificacoesPendenciaBO().verificaSeTipoPendenciaDocumentacaoTCRAE(pap));
	}
	
	@Test
	public void testVerificaSeTipoPendenciaETransacaoTCRLC(){
		pap.setTipo(TipoPendenciaProcessoAdministrativo.TRANSACAO_TCRLC);
		
		assertTrue(new VerificacoesPendenciaBO().verificaSeTipoPendenciaETransacaoTCRLC(pap));
	}
	
	@Test
	public void testVerificaSeTipoPendenciaETransacaoTCRLCQuandoPedenciaForDiferente(){
		pap.setTipo(TipoPendenciaProcessoAdministrativo.ANALISE_TECNICA);
		
		assertFalse(new VerificacoesPendenciaBO().verificaSeTipoPendenciaETransacaoTCRLC(pap));
	}

}

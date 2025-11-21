package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.imasul.siriema.repository.PendenciaTransacaoRepository;
import junit.framework.Assert;
import org.junit.Test;

public class PendenciasTransacaoBOTest {
	
	@Test
	public void testExistePendenciasAberta(){
		CAR car = new CAR();
		ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
		pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
		car.getProcessoAdministrativoPendencias().add(pendencia);

		Assert.assertEquals(false, new PendenciaTransacaoBO()
				.existemPendenciasAbertas(car));
	}

	@Test
	public void getPendenciasDeTransacao(){
		CAR car = new CAR();
		ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
		pendencia.setTipo(TipoPendenciaProcessoAdministrativo.TRANSACAO_TCRAE);
		pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
		car.getProcessoAdministrativoPendencias().add(pendencia);

		Assert.assertNotNull(new PendenciaTransacaoBO()
				.getPendenciasDeTransacaoParaResolucao(car));
	}

	public PendenciaTransacaoRepository mockPendenciaTransacaoRepository(){
		return new PendenciaTransacaoRepository();
	}
}

package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.assertEquals;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.domain.UnidadeVazao;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoVazaoCaptacao;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.FinalidadeUso;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoLancamento;

public class MemoriaCalculoLancamentoBOTest {

	private MemoriaCalculoLancamentoBO memoriaCalculoLancamentoBO;
	private Double epsilon;
	
	@Before
	public void init(){
		memoriaCalculoLancamentoBO = new MemoriaCalculoLancamentoBO();	
		epsilon=0.01d;
	}
	
	@Test
	public void testCalculoLancamentoGeral() {
		MemoriaCalculoLancamento mcl = new MemoriaCalculoLancamento();
		mcl.setCeperm(5d);
		mcl.setTemperatura(25d);
		Double vazaoReferenciaNoPonto = 7.58d;
		Double areaDrenagem = 122.82d;
		// vazaoReferencia 930,9756
		mcl.setVazaoReferencia(vazaoReferenciaNoPonto*areaDrenagem);
		
		DeclaracaoUso declaracaoUso = new DeclaracaoUso();
		FinalidadeUso finalidadeUso = new FinalidadeUso();
		finalidadeUso.setMediaTemperatura(10d);
		finalidadeUso.setDbo(350d);
		finalidadeUso.setMediaDbo(80d);
		finalidadeUso.setTemperatura(26d);
		declaracaoUso.setFinalidadeUso(finalidadeUso);
		
		ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao = new ConfiguracaoVazaoCaptacao();
		configuracaoVazaoCaptacao.setUnidadeVazaoCaptacao(UnidadeVazao.LITROS_POR_SEGUNDO);
		configuracaoVazaoCaptacao.setVazaoMedia(10d);
		configuracaoVazaoCaptacao.setHorasDia(24);
		configuracaoVazaoCaptacao.setMinutosDia(0);
		
		try {
			memoriaCalculoLancamentoBO.realizaCalculoIndividualLancamento(mcl, declaracaoUso, configuracaoVazaoCaptacao, null);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("MemoriaCalculoLancamentoBOTest.testCalculoLancamentoGeral()");
		System.out.println("Vazao diluicao DBO: " +mcl.getVazaoDiluicaoDBO());
		System.out.println("Vazão de Diluição de temperatura: " + mcl.getVazaoDiluicaoTemperatura());
		System.out.println("Vazão de Diluição Considerada: "+ mcl.getVazaoDiluicaoConsiderada());
		System.out.println("Comprometimento Individual: "+ mcl.getComprometimentoIndividual());
		
		assertEquals(162.5d, mcl.getVazaoDiluicaoDBO(),epsilon);
		assertEquals(-15.33d, mcl.getVazaoDiluicaoTemperatura(),epsilon);
		assertEquals(162.5d, mcl.getVazaoDiluicaoConsiderada(),epsilon);
		//assertEquals(17.45d, mcl.getComprometimentoIndividual(),epsilon);

	}
	
	@Test
	public void getEmLitrosPorSegundoTest() throws Exception{
		ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao = new ConfiguracaoVazaoCaptacao();
		
		configuracaoVazaoCaptacao.setUnidadeVazaoCaptacao(UnidadeVazao.METROS_CUBICOS_POR_HORA);
		configuracaoVazaoCaptacao.setVazaoMedia(22.0);
		
		Assert.assertEquals(new Double(6.116), new MemoriaCalculoLancamentoBO().getEmLitrosPorSegundo(configuracaoVazaoCaptacao));
	}
	
	@Test
	public void test(){
		FinalidadeUso finalidadeUso = new FinalidadeUso();
		finalidadeUso.setTemperatura(23.0);
		finalidadeUso.setMediaTemperatura(13.0);
		
		Assert.assertEquals(new Double(20.01), new MemoriaCalculoLancamentoBO().getTemperaturaLancamento(finalidadeUso));
	}
}

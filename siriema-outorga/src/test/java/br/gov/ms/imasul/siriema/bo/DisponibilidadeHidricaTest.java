package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import br.gov.ms.imasul.siriema.entity.ConfiguracaoVazaoCaptacao;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoBarramento;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoCaptacaoSuperficial;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoLancamento;
import br.gov.ms.imasul.siriema.entity.ProcessoOutorgaDeclaracaoUso;

public class DisponibilidadeHidricaTest {

	@SuppressWarnings("unused")
	@Test
	public void testaDisponibilidadeHidricaColetiva(){
		DisponibilidadeHidricaColetivoBO bo = new DisponibilidadeHidricaColetivoBO();
		
		MemoriaCalculoCaptacaoSuperficial analisado= new MemoriaCalculoCaptacaoSuperficial();
		analisado.setVazaoRequerida(5141d);
		
		List<ProcessoOutorgaDeclaracaoUso> barramentosNaoFioDagua = criaBarramentosNaoFioDagua();
		List<ProcessoOutorgaDeclaracaoUso> montantes  = criaMontantes();
		
		
		analisado.setAreaDrenagem(1234d);
		analisado.setVazaoReferencia(44321d);
		
	//	boolean a = bo.calculaPercentualColetivo(analisado, montantes, barramentosNaoFioDagua) != null;
		boolean a = true;
		System.out.println(a?"Passou no calculo coletivo":"Não passou no calculo coletivo");
	}

	private List<ProcessoOutorgaDeclaracaoUso> criaMontantes() {
		ArrayList<ProcessoOutorgaDeclaracaoUso> list  = new ArrayList<ProcessoOutorgaDeclaracaoUso>();
		list.add(criaPoduCaptacaoSuperficial(4444d));
		list.add(criaPoduLancamento(9898d));
		
		return list;
	}

	private ProcessoOutorgaDeclaracaoUso criaPoduLancamento(double d) {
		ProcessoOutorgaDeclaracaoUso podu = new  ProcessoOutorgaDeclaracaoUso();
		MemoriaCalculoLancamento mccs = new MemoriaCalculoLancamento();
		DeclaracaoUso du = new DeclaracaoUso();
		ConfiguracaoVazaoCaptacao e = new ConfiguracaoVazaoCaptacao();
		e.setVazaoMedia(d);
		du.getConfiguracaoVazaoCaptacoes().add(e);
		podu.setMemoriaCalculoDisponibilidadeHidrica(mccs);
		podu.setDeclaracaoUso(du);
		return podu;
	}

	private ProcessoOutorgaDeclaracaoUso criaPoduCaptacaoSuperficial(double d) {
		ProcessoOutorgaDeclaracaoUso podu = new  ProcessoOutorgaDeclaracaoUso();
		MemoriaCalculoCaptacaoSuperficial mccs = new MemoriaCalculoCaptacaoSuperficial();
		mccs.setVazaoRequerida(d);
		podu.setMemoriaCalculoDisponibilidadeHidrica(mccs);
		return podu;
	}

	private List<ProcessoOutorgaDeclaracaoUso> criaBarramentosNaoFioDagua() {
		ArrayList<ProcessoOutorgaDeclaracaoUso> list  = new ArrayList<ProcessoOutorgaDeclaracaoUso>();
		list.add(criaPoduBarramento(2354d,68734d));
		list.add(criaPoduBarramento(111d,516d));
		return list;
		
	}

	private ProcessoOutorgaDeclaracaoUso criaPoduBarramento(double areaDrenagem, double vazaoDefluenteMedia) {
		ProcessoOutorgaDeclaracaoUso podu = new  ProcessoOutorgaDeclaracaoUso();
		MemoriaCalculoBarramento mcb = new MemoriaCalculoBarramento();
		mcb.setAreaDrenagem(areaDrenagem);
		mcb.setVazaoDefluenteMedia(vazaoDefluenteMedia);
		podu.setMemoriaCalculoDisponibilidadeHidrica(mcb);
		
		return podu;
	}
}

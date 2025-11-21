package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.ContaCorrenteCompensacao;
import br.gov.ms.imasul.siriema.entity.MovimentacaoCompensacao;

import javax.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Named
public class SaldoCompensacaoCarBO implements Serializable {

	public SaldoCompensacaoCarBO() {}

	public Map<Bioma, Double> construirListaDeSaldoCompensacaoCarPorBioma(List<MovimentacaoCompensacao> movimentacoes, List<ContaCorrenteCompensacao> contas) {
		Map<Bioma, Double> saldos = new HashMap<Bioma, Double>();
		Map<Bioma, List<Double>> debitosPorBioma = agruparDebitosPorBioma(movimentacoes);
		
		for (ContaCorrenteCompensacao conta : contas) {
			if(!saldos.containsKey(conta.getBioma())){
				if(debitosPorBioma.containsKey(conta.getBioma())) {
					saldos.put(conta.getBioma(), conta.getSaldo() - somaDebitosPorBioma(debitosPorBioma.get(conta.getBioma())));
				} else {
					saldos.put(conta.getBioma(), conta.getSaldo());
				}
			}
		}
		
		return saldos;
	}
	
	public Map<Bioma, List<Double>> agruparDebitosPorBioma(List<MovimentacaoCompensacao> movimentacoes) {
		Map<Bioma, List<Double>> saldos = new HashMap<Bioma, List<Double>>();
		
		for (MovimentacaoCompensacao movimentacao : movimentacoes) {
			if (saldos.containsKey(movimentacao.getBioma())) {
				saldos.get(movimentacao.getBioma()).add(movimentacao.getValor());
			} else {
				List<Double> valores = new ArrayList<Double>();
				valores.add(movimentacao.getValor());

				saldos.put(movimentacao.getBioma(), valores);
			}
		}
		
		return saldos;
	}
	
	public Double somaDebitosPorBioma(List<Double> valores) {
		Double total = 0.0;
		
		for (Double valor : valores) {
			total += valor;
		}
		
		return total;
	}
}

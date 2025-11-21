package br.gov.ms.imasul.siriema.chart;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;

import org.primefaces.model.chart.CartesianChartModel;
import org.primefaces.model.chart.LineChartSeries;

import br.gov.ms.imasul.siriema.entity.ProcessoOutorgaDeclaracaoUso;

@ManagedBean
public class HistoricoDeclaracaoUsoChart implements Serializable {

	private static final long serialVersionUID = -1908406760018431479L;
	private Map<String, String> dados;

	public HistoricoDeclaracaoUsoChart(
			List<ProcessoOutorgaDeclaracaoUso> listaHistoricoDURHs) {

	}

	public HistoricoDeclaracaoUsoChart(Map<String, String> dados) {
		this.dados = dados;

	}

	@PostConstruct
	public void init() {
		createAreaModel();
	}

	public CartesianChartModel createAreaModel() {
		CartesianChartModel cm = new CartesianChartModel();
		LineChartSeries vol = new LineChartSeries();
		vol.setFill(true);
		vol.setLabel("Volume");
		if (dados == null) {
			vol.set("01/2015", 0);
		} else {
			for (Entry<String, String> g : dados.entrySet()) {
				vol.set(g.getKey(), new BigDecimal(g.getValue()));
			}
		}
		cm.addSeries(vol);

		return cm;
	}

}
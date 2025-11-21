package br.gov.ms.imasul.siriema.datamodel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import br.gov.ms.imasul.siriema.entity.Analise;
import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.VariavelAnalise;

public class AnaliseDataModel implements Serializable {

	private static final long serialVersionUID = 1L;

	private ColetaParametroMonitoramento coletaParametroMonitoramento;
	private Analise analise;
	private List<VariavelAnalise> variaveisAnalise = new ArrayList<VariavelAnalise>();
	
	public ColetaParametroMonitoramento getColetaParametroMonitoramento() {
		return coletaParametroMonitoramento;
	}

	public void setColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) {
		this.coletaParametroMonitoramento = coletaParametroMonitoramento;
	}

	public Analise getAnalise() {
		return analise;
	}

	public void setAnalise(Analise analise) {
		this.analise = analise;
	}

	public List<VariavelAnalise> getVariaveisAnalise() {
		return variaveisAnalise;
	}

	public void setVariaveisAnalise(List<VariavelAnalise> variaveisAnalise) {
		this.variaveisAnalise = variaveisAnalise;
	}
	
}
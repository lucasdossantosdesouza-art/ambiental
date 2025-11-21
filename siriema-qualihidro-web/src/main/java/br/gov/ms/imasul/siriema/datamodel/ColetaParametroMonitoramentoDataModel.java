package br.gov.ms.imasul.siriema.datamodel;

import java.io.Serializable;
import java.util.List;

import javax.faces.model.ListDataModel;

import org.primefaces.model.SelectableDataModel;

import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;

public class ColetaParametroMonitoramentoDataModel extends ListDataModel<ColetaParametroMonitoramento> implements SelectableDataModel<ColetaParametroMonitoramento>, Serializable {

	
	private static final long serialVersionUID = 1L;
	
	ColetaParametroMonitoramento[] selected;
	
	public ColetaParametroMonitoramento[] getSelected() {
		if(this.selected==null){
			this.selected = new ColetaParametroMonitoramento[1];
		}
		return selected;
	}

	public void setSelected(ColetaParametroMonitoramento[] selected) {
		this.selected = selected;
	}

	@Override
	public Object getRowKey(ColetaParametroMonitoramento object) {
		return ((ColetaParametroMonitoramento) object).getId() ;
	}

	/* (non-Javadoc)
	 * @see org.primefaces.model.SelectableDataModel#getRowData(java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public ColetaParametroMonitoramento getRowData(String rowKey) {
		List<ColetaParametroMonitoramento> coletaParametroMonitoramento = (List<ColetaParametroMonitoramento>) getWrappedData();

        for(ColetaParametroMonitoramento coletaParametroMonitoramentoTemp : coletaParametroMonitoramento) {
            if(coletaParametroMonitoramentoTemp.getId().equals(rowKey))
                return coletaParametroMonitoramentoTemp;
        }

		return null;
	}
}
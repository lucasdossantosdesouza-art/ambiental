package br.gov.ms.imasul.siriema.datamodel;

import java.io.Serializable;
import java.util.List;

import javax.faces.model.ListDataModel;

import org.primefaces.model.SelectableDataModel;

import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;

public class ParametroMonitoramentoDataModel extends ListDataModel<ParametroMonitoramento> implements SelectableDataModel<ParametroMonitoramento>, Serializable {

	
	private static final long serialVersionUID = 1L;
	
	ParametroMonitoramento[] selected;

	public ParametroMonitoramento[] getSelected() {
		return selected;
	}

	public void setSelected(ParametroMonitoramento[] selected) {
		this.selected = selected;
	}

	@Override
	public Object getRowKey(ParametroMonitoramento object) {
		return ((ParametroMonitoramento) object).getId() ;
	}

	/* (non-Javadoc)
	 * @see org.primefaces.model.SelectableDataModel#getRowData(java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public ParametroMonitoramento getRowData(String rowKey) {
		List<ParametroMonitoramento> parametrosMonitoramento = (List<ParametroMonitoramento>) getWrappedData();

        for(ParametroMonitoramento parametroMonitoramento : parametrosMonitoramento) {
            if(parametroMonitoramento.getId().equals(rowKey))
                return parametroMonitoramento;
        }

		return null;
	}
}
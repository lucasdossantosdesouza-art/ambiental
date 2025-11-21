package br.gov.ms.imasul.siriema.datamodel;

import java.io.Serializable;
import java.util.List;

import javax.faces.model.ListDataModel;

import org.primefaces.model.SelectableDataModel;

import br.gov.ms.imasul.siriema.entity.GrupoParametroMonitoramento;

public class GrupoParametroMonitoramentoDataModel extends ListDataModel<GrupoParametroMonitoramento> implements SelectableDataModel<GrupoParametroMonitoramento>, Serializable {

	
	private static final long serialVersionUID = 1L;
	
	GrupoParametroMonitoramento[] selected;
	
	public GrupoParametroMonitoramento[] getSelected() {
		return selected;
	}

	public void setSelected(GrupoParametroMonitoramento[] selected) {
		this.selected = selected;
	}

	@Override
	public Object getRowKey(GrupoParametroMonitoramento object) {
		return ((GrupoParametroMonitoramento) object).getId() ;
	}

	/* (non-Javadoc)
	 * @see org.primefaces.model.SelectableDataModel#getRowData(java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public GrupoParametroMonitoramento getRowData(String rowKey) {
		List<GrupoParametroMonitoramento> grupoParametroMonitoramento = (List<GrupoParametroMonitoramento>) getWrappedData();

        for(GrupoParametroMonitoramento grupoParametroMonitoramentoTemp : grupoParametroMonitoramento) {
            if(grupoParametroMonitoramentoTemp.getId().equals(rowKey))
                return grupoParametroMonitoramentoTemp;
        }

		return new GrupoParametroMonitoramento();
	}
}
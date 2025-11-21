package br.gov.ms.imasul.siriema.datamodel;

import java.io.Serializable;
import java.util.List;

import javax.faces.model.ListDataModel;

import org.primefaces.model.SelectableDataModel;

import br.gov.ms.imasul.siriema.entity.Demanda;

public class DemandaDataModel extends ListDataModel<Demanda> implements SelectableDataModel<Demanda>, Serializable {

	
	private static final long serialVersionUID = 1L;
	
	Demanda[] selected;

	public Demanda[] getSelected() {
		return selected;
	}

	public void setSelected(Demanda[] selected) {
		this.selected = selected;
	}

	@Override
	public Object getRowKey(Demanda object) {
		return ((Demanda) object).getId() ;
	}

	/* (non-Javadoc)
	 * @see org.primefaces.model.SelectableDataModel#getRowData(java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public Demanda getRowData(String rowKey) {
		List<Demanda> demandas = (List<Demanda>) getWrappedData();

        for(Demanda demanda : demandas) {
            if(demanda.getId().equals(rowKey))
                return demanda;
        }

		return null;
	}
}
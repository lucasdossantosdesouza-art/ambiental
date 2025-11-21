package br.gov.ms.imasul.siriema.datamodel;

import java.io.Serializable;
import java.util.List;

import javax.faces.model.ListDataModel;

import org.primefaces.model.SelectableDataModel;

import br.gov.ms.imasul.siriema.entity.Amostra;

public class AmostraDataModel extends ListDataModel<Amostra> implements SelectableDataModel<Amostra>, Serializable {

	
	private static final long serialVersionUID = 1L;
	
	Amostra[] selected;
	
	public Amostra[] getSelected() {
		if(this.selected==null){
			this.selected = new Amostra[1];
		}
		return selected;
	}

	public void setSelected(Amostra[] selected) {
		this.selected = selected;
	}

	@Override
	public Object getRowKey(Amostra object) {
		return ((Amostra) object).getId() ;
	}

	/* (non-Javadoc)
	 * @see org.primefaces.model.SelectableDataModel#getRowData(java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public Amostra getRowData(String rowKey) {
		List<Amostra> amostra = (List<Amostra>) getWrappedData();

        for(Amostra amostraTemp : amostra) {
            if(amostraTemp.getId().equals(rowKey))
                return amostraTemp;
        }

		return null;
	}
}
package br.gov.ms.imasul.siriema.converter;

import br.gov.ms.imasul.siriema.domain.wrapper.KeyValueWrapper;
import org.primefaces.component.picklist.PickList;
import org.primefaces.model.DualListModel;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;
import java.util.Iterator;

@FacesConverter(value = "keyValueWrapperPickListConverter")
public class KeyValueWrapperConverter implements Converter {

    public KeyValueWrapper getAsObject(FacesContext arg0, UIComponent arg1, String arg2) {
        Object ret = null;
        if (arg1 instanceof PickList) {
            Object dualList = ((PickList) arg1).getValue();
            DualListModel dl = (DualListModel) dualList;
            for (Iterator iterator = dl.getSource().iterator(); iterator
                    .hasNext();) {
                Object o = iterator.next();
                String id = (new StringBuilder()).append(
                        ((KeyValueWrapper) o).getId()).toString();
                if (arg2.equals(id)) {
                    ret = o;
                    break;
                }
            }

            if (ret == null) {
                for (Iterator iterator1 = dl.getTarget().iterator(); iterator1
                        .hasNext();) {
                    Object o = iterator1.next();
                        break;
                }

            }
        }
        return (KeyValueWrapper) ret;
    }

    public String getAsString(FacesContext arg0, UIComponent arg1, Object arg2) {
        String str = "";
        if (arg2 instanceof KeyValueWrapper)
            str = ((KeyValueWrapper) arg2).getId().toString();
        return str;
    }

}


package br.gov.ms.imasul.siriema.util.jsf;

import javax.faces.component.UIComponent;
import javax.faces.component.UIViewRoot;
import javax.faces.component.html.*;
import javax.faces.context.FacesContext;
import javax.inject.Named;
import java.io.Serializable;
import java.util.Iterator;

@Named
public class ComponentsJsfUtil implements Serializable{

    public static void clearComponent() {
        UIViewRoot root = FacesContext.getCurrentInstance().getViewRoot();

        Iterator<UIComponent> children = root.getFacetsAndChildren();
        clearAllComponentInChilds(children);
    }

    private static void clearAllComponentInChilds(Iterator<UIComponent> childrenIt) {

        while(childrenIt.hasNext()) {
            UIComponent component = childrenIt.next();

            if (component instanceof HtmlInputText) {
                HtmlInputText com = (HtmlInputText) component;
                com.resetValue();
            }
            if (component instanceof HtmlSelectOneMenu) {
                HtmlSelectOneMenu com = (HtmlSelectOneMenu) component;
                com.clearInitialState();
                com.resetValue();
            }
            if (component instanceof HtmlSelectOneListbox) {
                HtmlSelectOneMenu com = (HtmlSelectOneMenu) component;
                com.resetValue();
            }
            if (component instanceof HtmlSelectBooleanCheckbox) {
                HtmlSelectBooleanCheckbox com = (HtmlSelectBooleanCheckbox) component;
                com.resetValue();
            }
            if (component instanceof HtmlSelectManyCheckbox) {
                HtmlSelectManyCheckbox com = (HtmlSelectManyCheckbox) component;
                com.resetValue();
            }

            clearAllComponentInChilds(component.getFacetsAndChildren());

        }

    }
}

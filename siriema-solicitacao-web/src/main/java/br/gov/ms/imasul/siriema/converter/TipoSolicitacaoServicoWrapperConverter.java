package br.gov.ms.imasul.siriema.converter;


import br.gov.ms.imasul.siriema.consumer.ConsumerSolicitacaoServicoExterno;
import br.gov.ms.imasul.siriema.domain.wrapper.TipoProcessoSolicitacaoServicoWrapper;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;
import javax.inject.Inject;

@FacesConverter( value="tipoSolicitacaoWrapperConverter" )
public class TipoSolicitacaoServicoWrapperConverter implements Converter {

    @Inject
    private ConsumerSolicitacaoServicoExterno consumerLiberacaoRetificacaoExterno;

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object modelValue) {
        if (modelValue == null) {
            return "";
        }

        if (modelValue instanceof TipoProcessoSolicitacaoServicoWrapper) {
            return String.valueOf(((TipoProcessoSolicitacaoServicoWrapper) modelValue).getId());
        }
        return "";
    }

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String submittedValue) {
        if (submittedValue == null || submittedValue.isEmpty()) {
            return null;
        }
        try {
            return consumerLiberacaoRetificacaoExterno.findTipoSolicitacaoById(Integer.valueOf(submittedValue));
        } catch (NumberFormatException e) {
            return "";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}


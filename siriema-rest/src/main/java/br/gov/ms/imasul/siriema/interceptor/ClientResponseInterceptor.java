package br.gov.ms.imasul.siriema.interceptor;

import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.exception.MicroServicesErrorException;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;
import java.io.Serializable;
import java.util.List;

@EnableClientResponseInterceptor
@Interceptor
public class ClientResponseInterceptor implements Serializable{

    private final static String REQUEST_URL_ERROR_MESSAGE =
            "O sistema não se comportou da forma desejada, por isso seus dados não foram recuperados. " +
            "Por favor, entre em contato com o suporte técnico informando esse problema.";
    private final static String REQUEST_URL_ERROR_HEADER ="Falha na chamada do sistema.";

    @AroundInvoke
    public Object aroundInvoke(InvocationContext ic) throws Exception {

        System.out.println("<-----Response Interceptor----->");
        Object result=null;
        try {
            System.out.println("<-----Request start method = " +ic.getMethod().toGenericString() +"----->");
            result = ic.proceed();
            System.out.println("<-----Request stop method = " +ic.getMethod().toGenericString() +"----->");
        } catch (MicroServicesErrorException e) {
            System.out.println("<-----Request Error method = " +ic.getMethod().toGenericString() +"----->");
            e.printStackTrace();

            FacesContext context = FacesContext.getCurrentInstance();
            List<FacesMessage> messagesCurrentInstance = context.getMessageList();
            if (messagesCurrentInstance != null && messagesCurrentInstance.size() > 0){
                for (FacesMessage message: context.getMessageList()) {
                    if (message != getMessageClientResponseError()){
                        if (!message.getSummary().equalsIgnoreCase(REQUEST_URL_ERROR_MESSAGE)
                                && !message.getDetail().contains(REQUEST_URL_ERROR_MESSAGE)){
                            addMessageContext(context);
                            break;
                        }
                    }
                }
            }else{
                addMessageContext(context);
            }
            System.out.println("<-----Request end Interceptor method = " +ic.getMethod().toGenericString() +"----->");
        }
        return result;
    }
    public void addMessageContext(FacesContext context){
        context.getExternalContext().getFlash().setKeepMessages(true);
        context.addMessage(null, getMessageClientResponseError());
    }

    public FacesMessage getMessageClientResponseError(){
        return new FacesMessage(FacesMessage.SEVERITY_ERROR,
                REQUEST_URL_ERROR_MESSAGE, REQUEST_URL_ERROR_HEADER);
    }
}

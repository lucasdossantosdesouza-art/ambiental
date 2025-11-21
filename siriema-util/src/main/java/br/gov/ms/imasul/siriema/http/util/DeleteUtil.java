package br.gov.ms.imasul.siriema.http.util;


import org.apache.cxf.jaxrs.client.WebClient;

import javax.inject.Named;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Named
public class DeleteUtil extends ClientResourceUtil {

    public DeleteUtil() {
        super();
    }

    public DeleteUtil(WebClient client){
        this.client = client;
    }

    public String execute(String url) throws Exception {
        client.path(url);
        client.type(MediaType.APPLICATION_JSON_TYPE).accept(MediaType.APPLICATION_JSON_TYPE);
        Response response = client.delete();

        verifyResponseStatus(response);

        return response.getEntity().toString();
    }
}

package br.gov.ms.imasul.siriema.http.util;

import org.apache.cxf.jaxrs.client.WebClient;
import org.apache.cxf.jaxrs.impl.ResponseImpl;

import javax.inject.Named;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Named
public class PutUtil extends ClientResourceUtil {

    public PutUtil() {
        super();
    }

    public PutUtil(WebClient client){
        this.client = client;
    }

    public String executePut(String url, Object param) throws Exception {
        client.path(url);
        client.type(MediaType.APPLICATION_JSON_TYPE).accept(MediaType.APPLICATION_JSON_TYPE);
        Response response = client.put(param);

        verifyResponseStatus(response);

        return ((ResponseImpl) response).readEntity(String.class);
    }
}

package br.gov.ms.imasul.siriema.http.util;

import org.apache.cxf.jaxrs.client.WebClient;
import org.apache.cxf.jaxrs.impl.ResponseImpl;

import javax.inject.Named;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Map;

@Named
public class PostUtil extends ClientResourceUtil{

    public PostUtil() {
    }

    public PostUtil(WebClient client){
        this.client = client;
    }

    public String executePostByUrlParam(String url, Map<String, Object> params) throws Exception {
        client.path(url);
        client.type(MediaType.APPLICATION_FORM_URLENCODED).accept(MediaType.APPLICATION_JSON);
        Response response = client.post(params);

        return ((ResponseImpl) response).readEntity(String.class);
    }

    public String executePostByJsonParam(String url, String jsonParams) throws Exception {
        client.path(url);
        client.type(MediaType.APPLICATION_JSON_TYPE).accept(MediaType.APPLICATION_JSON_TYPE);
        Response response = client.post(jsonParams);

        verifyResponseStatus(response);

        return ((ResponseImpl) response).readEntity(String.class);
    }
}

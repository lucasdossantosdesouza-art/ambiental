package br.gov.ms.imasul.siriema.http.util;

import br.gov.ms.imasul.siriema.exception.MicroServicesErrorException;
import br.gov.ms.imasul.siriema.exception.MicroServicesInfoException;
import org.apache.cxf.jaxrs.client.WebClient;
import org.apache.cxf.jaxrs.impl.ResponseImpl;
import org.codehaus.jackson.map.DeserializationConfig;
import org.codehaus.jackson.map.ObjectMapper;

import javax.ws.rs.core.Response;
import java.io.IOException;

public class ClientResourceUtil {

    protected WebClient client;

    public void verifyResponseStatus(Response response) throws Exception {
        switch (response.getStatus()) {
            case 200:
                break;

            case 416:
                System.err.println("Return error microservice : " + response.getStatus());
                MicroServicesInfoException e416 = transformException(getJsonException(response));
                throw e416;

            case 403:
                System.err.println("Return error microservice : " + response.getStatus());
                MicroServicesInfoException e403 = transformException(getJsonException(response));
                throw e403;

            case 406:
                System.err.println("Return error microservice : " + response.getStatus());
                MicroServicesInfoException e406 = transformException(getJsonException(response));
                throw e406;

            case 400:
                System.err.println("Return error microservice : " + response.getStatus());
                throw new MicroServicesInfoException(getErrorMessageBadRequest(response));

            default:
                System.err.println("Failed : HTTP error code : " + response.getStatus());
                MicroServicesErrorException e = new MicroServicesErrorException("Failed : HTTP error code : " + response.getStatus());
                throw e;
        }
    }

    private MicroServicesInfoException transformException(String json) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationConfig.Feature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        MicroServicesInfoException exception = null;
        try {
            System.out.println("JsonException: " + json);
            exception = mapper.readValue(json, MicroServicesInfoException.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return exception;
    }

    private String getErrorMessageBadRequest(Response response) {
        return ((ResponseImpl) response).readEntity(String.class);
    }

    private String getJsonException(Response response) {
        return ((ResponseImpl) response).readEntity(String.class);
    }

    public WebClient getClient() {
        return client;
    }

    public void setClient(WebClient client) {
        this.client = client;
    }
}

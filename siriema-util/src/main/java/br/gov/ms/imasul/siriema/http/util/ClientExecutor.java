package br.gov.ms.imasul.siriema.http.util;

import org.apache.cxf.jaxrs.client.WebClient;

import java.io.Serializable;

public class ClientExecutor implements Serializable {

    public PostUtil post;
    public GetUtil get;
    public PutUtil put;
    public DeleteUtil delete;

    public ClientExecutor() {
        this.post = new PostUtil();
        this.get = new GetUtil();
        this.put = new PutUtil();
        this.delete = new DeleteUtil();
    }

    public ClientExecutor(WebClient client) {
        this.post = new PostUtil(client);
        this.get = new GetUtil(client);
        this.put = new PutUtil(client);
        this.delete = new DeleteUtil(client);
    }
}

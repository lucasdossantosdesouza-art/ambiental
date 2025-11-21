package br.gov.ms.imasul.siriema.dto.response.blockchain;

import java.io.Serializable;

public class BlockchainResponseDTO implements Serializable {

    private static final long SERIALVERSIONUID = 1L;

    //Campo executed na API da BlueTrix
    private boolean executed;

    //Campo message na API da BlueTrix
    private String message;

    //Campo HTTPStatus na API da BlueTrix
    private String HTTPStatus;

    //Campo httpPStatus na API da BlueTrix
    private String httpPStatus;

    //Campo object na API da BlueTrix
    private BlockchainObjetoResponseDTO object;

    public boolean isExecuted() {
        return executed;
    }

    public void setExecuted(boolean executed) {
        this.executed = executed;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getHTTPStatus() {
        return HTTPStatus;
    }

    public void setHTTPStatus(String HTTPStatus) {
        this.HTTPStatus = HTTPStatus;
    }

    public String getHttpPStatus() {
        return httpPStatus;
    }

    public void setHttpPStatus(String httpPStatus) {
        this.httpPStatus = httpPStatus;
    }

    public BlockchainObjetoResponseDTO getObject() {
        return object;
    }

    public void setObject(BlockchainObjetoResponseDTO object) {
        this.object = object;
    }
}

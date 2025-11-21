package br.gov.ms.imasul.siriema.dto.response.blockchain;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

public class BlockchainMiltecResponseDTO implements Serializable {

    private static final long SERIALVERSIONUID = 1L;

    @JsonProperty("Executed")
    private boolean Executed;

    @JsonProperty("Message")
    private String Message;

    @JsonProperty("HTTPStatus")
    private Integer HTTPStatus;

    @JsonProperty("ValidToken")
    private boolean ValidToken;

    @JsonProperty("IdBlock")
    private Integer IdBlock;

    @JsonProperty("HashBlock")
    private String HashBlock;



    public boolean isExecuted() {
        return Executed;
    }

    public void setExecuted(boolean executed) {
        Executed = executed;
    }

    public String getMessage() {
        return Message;
    }

    public void setMessage(String message) {
        Message = message;
    }

    public Integer getHTTPStatus() {
        return HTTPStatus;
    }

    public void setHTTPStatus(Integer HTTPStatus) {
        this.HTTPStatus = HTTPStatus;
    }

    public boolean isValidToken() {
        return ValidToken;
    }

    public void setValidToken(boolean validToken) {
        ValidToken = validToken;
    }

    public Integer getIdBlock() {
        return IdBlock;
    }

    public void setIdBlock(Integer idBlock) {
        IdBlock = idBlock;
    }

    public String getHashBlock() {
        return HashBlock;
    }

    public void setHashBlock(String hashBlock) {
        HashBlock = hashBlock;
    }
}

package br.gov.ms.imasul.siriema.domain.wrapper;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

public class AutenticacaoWrapper implements Serializable {
    @JsonProperty(value = "access_token")
    private String token;

    @JsonProperty(value = "expires_in")
    private Integer expiresIn;

    @JsonProperty(value = "refresh_expires_in")
    private Integer refleshExpiresIn;

    @JsonProperty(value = "refresh_token")
    private String refleshToken;

    @JsonProperty(value = "token_type")
    private String tokenType;

    @JsonProperty(value = "not-before-policy")
    private Integer notBeforePolicy;

    @JsonProperty(value = "session_state")
    private String sessionState;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Integer getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(Integer expiresIn) {
        this.expiresIn = expiresIn;
    }

    public Integer getRefleshExpiresIn() {
        return refleshExpiresIn;
    }

    public void setRefleshExpiresIn(Integer refleshExpiresIn) {
        this.refleshExpiresIn = refleshExpiresIn;
    }

    public String getRefleshToken() {
        return refleshToken;
    }

    public void setRefleshToken(String refleshToken) {
        this.refleshToken = refleshToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public Integer getNotBeforePolicy() {
        return notBeforePolicy;
    }

    public void setNotBeforePolicy(Integer notBeforePolicy) {
        this.notBeforePolicy = notBeforePolicy;
    }

    public String getSessionState() {
        return sessionState;
    }

    public void setSessionState(String sessionState) {
        this.sessionState = sessionState;
    }

    @Override
    public String toString() {
        return "AutenticacaoWrapper{" +
                "token='" + token + '\'' +
                ", expiresIn=" + expiresIn +
                ", refleshExpiresIn=" + refleshExpiresIn +
                ", refleshToken='" + refleshToken + '\'' +
                ", tokenType='" + tokenType + '\'' +
                ", notBeforePolicy=" + notBeforePolicy +
                ", sessionState='" + sessionState + '\'' +
                '}';
    }
}

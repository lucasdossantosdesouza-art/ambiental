package br.gov.ms.imasul.siriema.dto.response.blockchain;

import java.io.Serializable;

public class BlockchainCamposParaPesquisaResponseDTO implements Serializable {

    private static final long SERIALVERSIONUID = 1L;

    //Campo identifier na API da BlueTrix
    private String identificador;

    //Campo description na API da BlueTrix
    private String descricao;


    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}

package br.gov.ms.imasul.siriema.dto.response.blockchain;


import java.io.Serializable;

public class BlockchainCamposVisiveisResponseDTO implements Serializable {

    private static final long SERIALVERSIONUID = 1L;

    //Campo visibility/text_content na API da BlueTrix
    private String conteudoJSONVisivel = "0";

    //Campo visibility/note na API da BlueTrix
    private String notaVisivel = "0";


    public String getConteudoJSONVisivel() {
        return conteudoJSONVisivel;
    }

    public void setConteudoJSONVisivel(String conteudoJSONVisivel) {
        this.conteudoJSONVisivel = conteudoJSONVisivel;
    }

    public String getNotaVisivel() {
        return notaVisivel;
    }

    public void setNotaVisivel(String notaVisivel) {
        this.notaVisivel = notaVisivel;
    }
}

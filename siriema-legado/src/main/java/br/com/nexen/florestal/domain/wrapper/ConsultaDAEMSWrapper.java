package br.com.nexen.florestal.domain.wrapper;

import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

@XmlRootElement
public class ConsultaDAEMSWrapper implements Serializable {

    private String numeroTarjaEditada;
    private String linhaDigitavelComDv;
    private String razaoSocial;

    public String getNumeroTarjaEditada() {
        return numeroTarjaEditada;
    }

    public void setNumeroTarjaEditada(String numeroTarjaEditada) {
        this.numeroTarjaEditada = numeroTarjaEditada;
    }

    public String getLinhaDigitavelComDv() {
        return linhaDigitavelComDv;
    }

    public void setLinhaDigitavelComDv(String linhaDigitavelComDv) {
        this.linhaDigitavelComDv = linhaDigitavelComDv;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }
}

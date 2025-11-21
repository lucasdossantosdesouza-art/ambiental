package br.gov.ms.imasul.siriema.domain.wrapper;

import java.io.Serializable;
import java.util.Date;

public class ResponseConflitoWrapper implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer idCar;
    private Date dataUltimoConflitoFormatado;
    private boolean conflitou;

    public ResponseConflitoWrapper() {
    }

    public ResponseConflitoWrapper(Integer idCar, Date dataUltimoConflitoFormatado) {
        this.idCar = idCar;
        this.dataUltimoConflitoFormatado = dataUltimoConflitoFormatado;
    }

    public Integer getIdCar() {
        return idCar;
    }

    public void setIdCar(Integer idCar) {
        this.idCar = idCar;
    }

    public Date getDataUltimoConflitoFormatado() {
        return dataUltimoConflitoFormatado;
    }

    public void setDataUltimoConflitoFormatado(Date dataUltimoConflitoFormatado) {
        this.dataUltimoConflitoFormatado = dataUltimoConflitoFormatado;
    }

    public boolean getConflitou() {
        return conflitou;
    }

    public void setConflitou(boolean conflitou) {
        this.conflitou = conflitou;
    }

    @Override

    public String toString() {
        return "ResponseConflitoWrapper{" +
                "idCar=" + idCar +
                ", dataUltimoConflitoFormatado='" + dataUltimoConflitoFormatado + '\'' +
                ", conflitou='" + conflitou + '\'' +
                '}';
    }
}

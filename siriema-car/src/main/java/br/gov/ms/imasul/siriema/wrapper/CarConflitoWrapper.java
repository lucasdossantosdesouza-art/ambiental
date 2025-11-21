package br.gov.ms.imasul.siriema.wrapper;


import br.gov.ms.imasul.siriema.domain.CarAreaImovel;

public class CarConflitoWrapper {

    private CarAreaImovel car;

    private CarAreaImovel conflito;

    private TipoConflito tipoConflito;

    private Double areaConflito;

    private Double areaConflitoSemBuffer;

    public CarAreaImovel getCar() {
        return car;
    }

    public void setCar(CarAreaImovel car) {
        this.car = car;
    }

    public CarConflitoWrapper() {
    }

    public CarConflitoWrapper(CarAreaImovel car,
                              CarAreaImovel conflito,
                              TipoConflito tipoConflito,
                              Double areaConflito, Double areaConflitoSemBuffer) {

        super();
        this.car = car;
        this.conflito = conflito;
        this.tipoConflito = tipoConflito;
        this.areaConflito = areaConflito;
        this.setAreaConflitoSemBuffer(areaConflitoSemBuffer);
    }

    public CarConflitoWrapper(CarAreaImovel car,
                              CarAreaImovel conflito,
                              TipoConflito tipoConflito,
                              Double areaConflito) {
        super();
        this.car = car;
        this.conflito = conflito;
        this.tipoConflito = tipoConflito;
        this.areaConflito = areaConflito;
    }

    public CarConflitoWrapper(CarAreaImovel carAreaImovel, CarAreaImovel conflito) {
        this.car = carAreaImovel;
        this.setConflito(conflito);
    }

    public CarAreaImovel getConflito() {
        return conflito;
    }

    public void setConflito(CarAreaImovel conflito) {
        this.conflito = conflito;
    }

    public TipoConflito getTipoConflito() {
        return tipoConflito;
    }

    public void setTipoConflito(TipoConflito tipoConflito) {
        this.tipoConflito = tipoConflito;
    }

    public Double getAreaConflito() {
        return areaConflito;
    }

    public void setAreaConflito(Double areaConflito) {
        this.areaConflito = areaConflito;
    }

    public enum TipoConflito {
        CERTIFICADO_COM_CERTIFICADO,
        NAO_CERTIFICADO_COM_CERTIFICADO,
        CERTIFICADO_COM_NAO_CERTIFICADO,
        NAO_CERTIFICADO_COM_NAO_CERTIFICADO;
    }

    @Override
    public String toString() {
        return "{\"car\":" + car.getCar() + ", \"carConflitante\":" + conflito.getCar() + ", \"tipoConflito\":\""
                + tipoConflito + "\", \"areaConflito\":" + areaConflito + ", \"areaConflitoSemBuffer\":"
                + areaConflitoSemBuffer + "}";
    }

    public Double getAreaConflitoSemBuffer() {
        return areaConflitoSemBuffer;
    }

    public void setAreaConflitoSemBuffer(Double areaConflitoSemBuffer) {
        this.areaConflitoSemBuffer = areaConflitoSemBuffer;
    }
}

package br.gov.ms.imasul.siriema.wrapper;

import br.gov.ms.imasul.siriema.domain.CarAreaImovel;
import br.gov.ms.imasul.siriema.domain.Wrapper.AreaImovelLicenciamentoWrapper;
import br.gov.ms.sgi.crud.entity.BaseWrapper;

import java.io.Serializable;

public class EmpreendimentoWrapper extends BaseWrapper implements Serializable {

    private Long gid;

    private Integer idEmpreendimento;

    private String geometry;

    private Boolean ativo;

    private String tipo;

    private Integer idCar;

    private Integer idImovel;

    private CarAreaImovel carAreaImovel;

    private AreaImovelLicenciamentoWrapper areaImovelLicenciamento;

    private Double areaConflito;

    private Double porcentagemAreaConflito;

    private Integer projecao;

    private Boolean impeditivoLicenciamento;

    private Double areaConflitoAUC;

    private Double porcentagemAreaConflitoAUC;

    public Long getGid() {
        return gid;
    }

    public void setGid(Long gid) {
        this.gid = gid;
    }

    public Integer getIdEmpreendimento() {
        return idEmpreendimento;
    }

    public void setIdEmpreendimento(Integer idEmpreendimento) {
        this.idEmpreendimento = idEmpreendimento;
    }

    public String getGeometry() {
        return geometry;
    }

    public void setGeometry(String geometry) {
        this.geometry = geometry;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getIdCar() {
        return idCar;
    }

    public void setIdCar(Integer idCar) {
        this.idCar = idCar;
    }

    public CarAreaImovel getCarAreaImovel() {
        return carAreaImovel;
    }

    public void setCarAreaImovel(CarAreaImovel carAreaImovel) {
        this.carAreaImovel = carAreaImovel;
    }

    public Double getAreaConflito() {
        return areaConflito;
    }

    public void setAreaConflito(Double areaConflito) {
        this.areaConflito = areaConflito;
    }

    public Double getPorcentagemAreaConflito() {
        return porcentagemAreaConflito;
    }

    public void setPorcentagemAreaConflito(Double porcentagemAreaConflito) {
        this.porcentagemAreaConflito = porcentagemAreaConflito;
    }

    public Integer getProjecao() {
        return projecao;
    }

    public void setProjecao(Integer projecao) {
        this.projecao = projecao;
    }

    public Boolean getImpeditivoLicenciamento() {
        return impeditivoLicenciamento;
    }

    public void setImpeditivoLicenciamento(Boolean impeditivoLicenciamento) {
        this.impeditivoLicenciamento=impeditivoLicenciamento;
    }

    public Double getAreaConflitoAUC() {
        return areaConflitoAUC;
    }

    public void setAreaConflitoAUC(Double areaConflitoAUC) {
        this.areaConflitoAUC = areaConflitoAUC;
    }

    public Double getPorcentagemAreaConflitoAUC() {
        return porcentagemAreaConflitoAUC;
    }

    public void setPorcentagemAreaConflitoAUC(Double porcentagemAreaConflitoAUC) {
        this.porcentagemAreaConflitoAUC = porcentagemAreaConflitoAUC;
    }

    public Integer getIdImovel() {
        return idImovel;
    }

    public void setIdImovel(Integer idImovel) {
        this.idImovel = idImovel;
    }

    public AreaImovelLicenciamentoWrapper getAreaImovelLicenciamento() {
        return areaImovelLicenciamento;
    }

    public void setAreaImovelLicenciamento(AreaImovelLicenciamentoWrapper areaImovelLicenciamento) {
        this.areaImovelLicenciamento = areaImovelLicenciamento;
    }
}

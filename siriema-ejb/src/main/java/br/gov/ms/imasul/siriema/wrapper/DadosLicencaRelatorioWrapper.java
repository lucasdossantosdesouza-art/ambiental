package br.gov.ms.imasul.siriema.wrapper;

import br.gov.ms.sgi.crud.entity.BaseWrapper;
import com.vividsolutions.jts.geom.Geometry;

import java.io.Serializable;

public class DadosLicencaRelatorioWrapper extends BaseWrapper implements Serializable {

    private Integer gid;
    private Integer idCar;
    private Integer idLicenca;
    private Integer idEmpreendimento;
    private Integer idImovel;
    private Integer classe;
    private Integer grupoCar;
    private Geometry geometry;
    private String wkt;

    public DadosLicencaRelatorioWrapper() {
    }

    public DadosLicencaRelatorioWrapper(Integer idCar, Integer idLicenca, Integer idEmpreendimento, Integer idImovel) {
        this.idCar = idCar;
        this.idLicenca = idLicenca;
        this.idEmpreendimento = idEmpreendimento;
        this.idImovel = idImovel;
    }

    public Integer getGid() {
        return gid;
    }

    public void setGid(Integer gid) {
        this.gid = gid;
    }

    public Integer getIdCar() {
        return idCar;
    }

    public void setIdCar(Integer idCar) {
        this.idCar = idCar;
    }

    public Integer getIdLicenca() {
        return idLicenca;
    }

    public void setIdLicenca(Integer idLicenca) {
        this.idLicenca = idLicenca;
    }

    public Integer getIdEmpreendimento() {
        return idEmpreendimento;
    }

    public void setIdEmpreendimento(Integer idEmpreendimento) {
        this.idEmpreendimento = idEmpreendimento;
    }

    public Integer getClasse() {
        return classe;
    }

    public void setClasse(Integer classe) {
        this.classe = classe;
    }

    public Integer getGrupoCar() {
        return grupoCar;
    }

    public void setGrupoCar(Integer grupoCar) {
        this.grupoCar = grupoCar;
    }

    public Geometry getGeometry() {
        return geometry;
    }

    public void setGeometry(Geometry geometry) {
        this.geometry = geometry;
    }

    public String getWkt() {
        return wkt;
    }

    public void setWkt(String wkt) {
        this.wkt=wkt;
    }

    public Integer getIdImovel() {
        return idImovel;
    }

    public void setIdImovel(Integer idImovel) {
        this.idImovel = idImovel;
    }
}

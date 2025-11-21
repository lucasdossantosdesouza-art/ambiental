package br.gov.ms.imasul.siriema.domain;

import br.gov.ms.imasul.siriema.deserializer.GeometryDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.vividsolutions.jts.geom.Geometry;

import java.io.Serializable;


public class PontoInterferencia implements Serializable {

    private Integer id;

    private Boolean ativo;

    @JsonDeserialize(using = GeometryDeserializer.class)
    private Geometry geometryPol;

    @JsonDeserialize(using = GeometryDeserializer.class)
    private Geometry geometryLin;

    @JsonDeserialize(using = GeometryDeserializer.class)
    private Geometry geometryPto ;

    private String numero ;

    private Integer projecao;

    private String wktPol;

    private String wktLin;

    private String wktPto ;

    private Integer distancia ;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id=id;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo=ativo;
    }

    public Geometry getGeometryPol() {
        return geometryPol;
    }

    public void setGeometryPol(Geometry geometryPol) {
        this.geometryPol=geometryPol;
    }

    public Geometry getGeometryLin() {
        return geometryLin;
    }

    public void setGeometryLin(Geometry geometryLin) {
        this.geometryLin=geometryLin;
    }

    public Geometry getGeometryPto() {
        return geometryPto;
    }

    public void setGeometryPto(Geometry geometryPto) {
        this.geometryPto=geometryPto;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero=numero;
    }

    public PontoInterferencia() {
    }

    public PontoInterferencia(Integer id, Boolean ativo, Geometry geometryPol, Geometry geometryLin, Geometry geometryPto, String numero, Integer projecao, String wktPol, String wktLin, String wktPto,Integer distancia) {
        this.id = id;
        this.ativo = ativo;
        this.geometryPol = geometryPol;
        this.geometryLin = geometryLin;
        this.geometryPto = geometryPto;
        this.numero = numero;
        this.projecao = projecao;
        this.wktPol = wktPol;
        this.wktLin = wktLin;
        this.wktPto = wktPto;
        this.distancia = distancia;
    }


    public Integer getProjecao() {
        return projecao;
    }

    public void setProjecao(Integer projecao) {
        this.projecao = projecao;
    }

    public String getWktPol() {
        return wktPol;
    }

    public void setWktPol(String wktPol) {
        this.wktPol = wktPol;
    }

    public String getWktLin() {
        return wktLin;
    }

    public void setWktLin(String wktLin) {
        this.wktLin = wktLin;
    }

    public String getWktPto() {
        return wktPto;
    }

    public void setWktPto(String wktPto) {
        this.wktPto = wktPto;
    }

    public Integer getDistancia() {
        return distancia;
    }

    public void setDistancia(Integer distancia) {
        this.distancia = distancia;
    }
}

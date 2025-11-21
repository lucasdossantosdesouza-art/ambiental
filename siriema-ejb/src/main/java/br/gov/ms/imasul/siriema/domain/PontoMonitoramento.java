package br.gov.ms.imasul.siriema.domain;


import br.gov.ms.imasul.siriema.deserializer.GeometryDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.vividsolutions.jts.geom.Geometry;

import java.io.Serializable;


public class PontoMonitoramento implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    @JsonDeserialize(using = GeometryDeserializer.class)
    private Geometry geometry;

    private String wkt;

    private Integer projecao;

    private Integer distancia ;

    private String numero ;

    private Boolean ativo;

    private String codigoImasul ;

    private Integer tipoSistemaId;

    private String latitude ;

    private String longitude ;

    public PontoMonitoramento(Geometry geometry, String wkt,
                              Integer projecao, Integer distancia,
                              String numero, Boolean ativo, String codigoImasul,
                              Integer tipoSistemaId, String latitude,
                              String longitude) {
        this.geometry = geometry;
        this.wkt = wkt;
        this.projecao = projecao;
        this.distancia = distancia;
        this.numero = numero;
        this.ativo = ativo;
        this.codigoImasul = codigoImasul;
        this.tipoSistemaId = tipoSistemaId;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public PontoMonitoramento() {

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id=id;
    }

    public Geometry getGeometry() {
        return geometry;
    }

    public void setGeometry(Geometry geometry) {
        this.geometry=geometry;
    }

    public String getWkt() {
        return wkt;
    }

    public void setWkt(String wkt) {
        this.wkt=wkt;
    }

    public Integer getProjecao() {
        return projecao;
    }

    public void setProjecao(Integer projecao) {
        this.projecao=projecao;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero=numero;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo=ativo;
    }

    public String getCodigoImasul() {
        return codigoImasul;
    }

    public void setCodigoImasul(String codigoImasul) {
        this.codigoImasul=codigoImasul;
    }

    public Integer getTipoSistemaId() {
        return tipoSistemaId;
    }

    public void setTipoSistemaId(Integer tipoSistemaId) {
        this.tipoSistemaId=tipoSistemaId;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude=latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude=longitude;
    }

    public Integer getDistancia() {
        return distancia;
    }

    public void setDistancia(Integer distancia) {
        this.distancia=distancia;
    }
}

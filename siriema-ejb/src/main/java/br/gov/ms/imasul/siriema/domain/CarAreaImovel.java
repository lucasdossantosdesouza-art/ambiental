package br.gov.ms.imasul.siriema.domain;

import br.gov.ms.imasul.siriema.deserializer.GeometryDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.vividsolutions.jts.geom.Geometry;

import java.io.Serializable;
import java.util.Objects;

public class  CarAreaImovel implements Serializable {

    private static final long serialVersionUID = 1L;


    private Long id;


    private Integer car;


    private Integer referencia;

    private Integer situacao;


    private Integer origemdocumento;

    @JsonDeserialize(using = GeometryDeserializer.class)
    private Geometry geometry;

    private String geometryStr;

    private Boolean ativo;

    private String numerocar;

    private Double largura;

    private Integer cl;

    private Boolean certificadoINCRA;

    private Long area;

    private Double areaDouble;

    private String wkt;

    private Integer projecao;

    private Integer gr;

    private Double buffer;

    private String geoAreaprotegida;

    private String geoApp;

    private Integer app;

    private Integer newCar;

    private Integer oldCar;

    private Double porcentagem;

    private Double larguraApp = 0.0d;

    private CarClasseAreaImovel classe;


    public CarAreaImovel(Integer car, Double porcentagem) {
        this.car = car;
        this.porcentagem = porcentagem;
    }


    public CarAreaImovel(Integer cl, String wkt, Integer projecao) {
        this.cl = cl;
        this.wkt = wkt;
        this.projecao = projecao;
    }

    public CarAreaImovel(String wkt, Integer projecao) {
        this.wkt = wkt;
        this.projecao = projecao;
    }

    public CarAreaImovel(Long id, Integer car, Integer referencia, Integer origemdocumento,
                         Geometry geometry,Boolean ativo, String numerocar, Double largura, ClasseAreaImovel classe,
                         GrupoAreaImovel grupo) {
        this.id = id;
        this.car = car;
        this.referencia = referencia;
        this.origemdocumento = origemdocumento;
        this.geometry = geometry;
        this.geometryStr = geometry.toString();
        this.ativo = ativo;
        this.numerocar = numerocar;
        this.largura = largura;
        this.cl = classe.getCodigo();
        this.gr = grupo.getCodigo();
    }

    public Integer getSituacao() {
        return situacao;
    }

        public void setSituacao(Integer situacao) {
        this.situacao = situacao;
    }

    public CarAreaImovel(Long id, Integer car, Integer referencia, Integer origemdocumento,
                         Boolean ativo, String numerocar, Double largura, Integer cl,
                         Boolean certificadoINCRA, Long area, String wkt, Integer projecao, Integer gr,
                         Double buffer, String geoAreaprotegida, String geoApp, Integer app, Integer situacao) {
        this.id = id;
        this.car = car;
        this.referencia = referencia;
        this.origemdocumento = origemdocumento;
        this.geometry = null;
        this.ativo = ativo;
        this.numerocar = numerocar;
        this.largura = largura;
        this.cl = cl;
        this.certificadoINCRA = certificadoINCRA;
        this.area = area;
        this.wkt = wkt;
        this.projecao = projecao;
        this.gr = gr;
        this.buffer = buffer;
        this.geoAreaprotegida = geoAreaprotegida;
        this.geoApp = geoApp;
        this.app = app;
        this.situacao= situacao;

    }

    public CarAreaImovel(Long id) {
        this.id = id;
    }


    public CarAreaImovel(Long id, Integer car, Long area,Geometry geometry) {
        this.id = id;
        this.car = car;
        this.geometry = geometry;
        this.area = area;
    }

    public CarAreaImovel(Integer car,Integer cl, String wkt, Integer projecao) {
        this.cl = cl;
        this.wkt = wkt;
        this.projecao = projecao;
        this.car = car;
    }

    public CarAreaImovel(String wkt,Integer gr,Integer car, Integer projecao) {
        this.gr = gr;
        this.wkt = wkt;
        this.projecao = projecao;
        this.car = car;
    }

    public CarAreaImovel(Integer car, String numerocar) {
        this.car = car;
        this.numerocar = numerocar;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCar() {
        return car;
    }

    public void setCar(Integer car) {
        this.car = car;
    }

    public Integer getReferencia() {
        return referencia;
    }

    public void setReferencia(Integer referencia) {
        this.referencia = referencia;
    }

    public Integer getOrigemdocumento() {
        return origemdocumento;
    }

    public void setOrigemdocumento(Integer origemdocumento) {
        this.origemdocumento = origemdocumento;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public String getNumerocar() {
        return numerocar;
    }

    public void setNumerocar(String numerocar) {
        this.numerocar = numerocar;
    }

    public Double getLargura() {
        return largura;
    }

    public void setLargura(Double largura) {
        this.largura = largura;
    }

    public void setCertificadoINCRA(Boolean certificadoINCRA) {
        this.certificadoINCRA = certificadoINCRA;
    }

    public Boolean getCertificadoINCRA() {
        return certificadoINCRA;
    }

    public Geometry getGeometry() {
        return geometry;
    }

    public void setGeometry(Geometry geometry) {
        this.geometry = geometry;
    }

    public Long getArea() {
        return area;
    }

    public void setArea(Long area) {
        this.area=area;
    }

    public Integer getCl() {
        return cl;
    }

    public void setCl(Integer cl) {
        this.cl=cl;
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

    public Integer getGr() {
        return gr;
    }

    public void setGr(Integer gr) {
        this.gr = gr;
    }

    public Double getBuffer() {
        return buffer;
    }

    public void setBuffer(Double buffer) {
        this.buffer = buffer;
    }

    public String getGeoAreaprotegida() {
        return geoAreaprotegida;
    }

    public void setGeoAreaprotegida(String geoAreaprotegida) {
        this.geoAreaprotegida = geoAreaprotegida;
    }

    public String getGeoApp() {
        return geoApp;
    }

    public void setGeoApp(String geoApp) {
        this.geoApp = geoApp;
    }

    public Integer getApp() {
        return app;
    }

    public void setApp(Integer app) {
        this.app = app;
    }

    public Integer getNewCar() {
        return newCar;
    }

    public void setNewCar(Integer newCar) {
        this.newCar = newCar;
    }

    public Integer getOldCar() {
        return oldCar;
    }

    public void setOldCar(Integer oldCar) {
        this.oldCar = oldCar;
    }

    public Double getPorcentagem() {
        return porcentagem;
    }

    public void setPorcentagem(Double porcentagem) {
        this.porcentagem = porcentagem;
    }

    public String getGeometryStr() {
        return geometryStr;
    }

    public void setGeometryStr(String geometryStr) {
        this.geometryStr = geometryStr;
    }

    public Double getLarguraApp() {
        return larguraApp;
    }

    public void setLarguraApp(Double larguraApp) {
        this.larguraApp = larguraApp;
    }

    public CarClasseAreaImovel getClasse() {
        return classe;
    }

    public void setClasse(CarClasseAreaImovel classe) {
        this.classe = classe;
    }

    public Double getAreaDouble() {
        return areaDouble;
    }

    public void setAreaDouble(Double areaDouble) {
        this.areaDouble = areaDouble;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CarAreaImovel that = (CarAreaImovel) o;
        return Objects.equals(cl, that.cl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cl);
    }
}
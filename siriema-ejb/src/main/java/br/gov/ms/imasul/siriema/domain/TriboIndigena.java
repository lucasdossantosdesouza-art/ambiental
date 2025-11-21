package br.gov.ms.imasul.siriema.domain;


import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


public class TriboIndigena implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private Double terraiCod;
    private String terraiNom;
    private String etniaNome;
    private String municipio;
    private String ufSigla;
    private Double superficie;
    private String faseTi;
    private String modalidade;
    private String reestudoT;
    private String superfic;
    private String nearFid;
    private String nearDist;
    private String geometry;
    private String cr;
    private String faixaFron;
    private Long undadmCod;
    private String undadmNom;
    private String undadmSig;
    private String dominioUn;
    private String dataAtual; // manter como String, pois às vezes é null
    private Integer epsg;

    // Transientes (caso queira expor)
    private String wkt;
    private Integer projecao;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getTerraiCod() {
        return terraiCod;
    }

    public void setTerraiCod(Double terraiCod) {
        this.terraiCod = terraiCod;
    }

    public String getTerraiNom() {
        return terraiNom;
    }

    public void setTerraiNom(String terraiNom) {
        this.terraiNom = terraiNom;
    }

    public String getEtniaNome() {
        return etniaNome;
    }

    public void setEtniaNome(String etniaNome) {
        this.etniaNome = etniaNome;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getUfSigla() {
        return ufSigla;
    }

    public void setUfSigla(String ufSigla) {
        this.ufSigla = ufSigla;
    }

    public Double getSuperficie() {
        return superficie;
    }

    public void setSuperficie(Double superficie) {
        this.superficie = superficie;
    }

    public String getFaseTi() {
        return faseTi;
    }

    public void setFaseTi(String faseTi) {
        this.faseTi = faseTi;
    }

    public String getModalidade() {
        return modalidade;
    }

    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }

    public String getReestudoT() {
        return reestudoT;
    }

    public void setReestudoT(String reestudoT) {
        this.reestudoT = reestudoT;
    }

    public String getSuperfic() {
        return superfic;
    }

    public void setSuperfic(String superfic) {
        this.superfic = superfic;
    }

    public String getNearFid() {
        return nearFid;
    }

    public void setNearFid(String nearFid) {
        this.nearFid = nearFid;
    }

    public String getNearDist() {
        return nearDist;
    }

    public void setNearDist(String nearDist) {
        this.nearDist = nearDist;
    }

    public String getGeometry() {
        return geometry;
    }

    public void setGeometry(String geometry) {
        this.geometry = geometry;
    }

    public String getCr() {
        return cr;
    }

    public void setCr(String cr) {
        this.cr = cr;
    }

    public String getFaixaFron() {
        return faixaFron;
    }

    public void setFaixaFron(String faixaFron) {
        this.faixaFron = faixaFron;
    }

    public Long getUndadmCod() {
        return undadmCod;
    }

    public void setUndadmCod(Long undadmCod) {
        this.undadmCod = undadmCod;
    }

    public String getUndadmNom() {
        return undadmNom;
    }

    public void setUndadmNom(String undadmNom) {
        this.undadmNom = undadmNom;
    }

    public String getUndadmSig() {
        return undadmSig;
    }

    public void setUndadmSig(String undadmSig) {
        this.undadmSig = undadmSig;
    }

    public String getDominioUn() {
        return dominioUn;
    }

    public void setDominioUn(String dominioUn) {
        this.dominioUn = dominioUn;
    }

    public String getDataAtual() {
        return dataAtual;
    }

    public void setDataAtual(String dataAtual) {
        this.dataAtual = dataAtual;
    }

    public Integer getEpsg() {
        return epsg;
    }

    public void setEpsg(Integer epsg) {
        this.epsg = epsg;
    }

    public String getWkt() {
        return wkt;
    }

    public void setWkt(String wkt) {
        this.wkt = wkt;
    }

    public Integer getProjecao() {
        return projecao;
    }

    public void setProjecao(Integer projecao) {
        this.projecao = projecao;
    }


}

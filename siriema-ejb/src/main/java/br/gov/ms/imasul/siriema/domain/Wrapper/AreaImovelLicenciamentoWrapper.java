package br.gov.ms.imasul.siriema.domain.Wrapper;

import br.gov.ms.imasul.siriema.entity.AreaImovelLicenciamento;

import java.io.Serializable;

public class AreaImovelLicenciamentoWrapper implements Serializable{

    private Integer id;

    private Integer imovel;

    private Integer versao;

    private String wkt;

    private Boolean ativo;

    private Integer classe;

    private Integer projecao;

    public AreaImovelLicenciamentoWrapper() {
        super();
    }

    public AreaImovelLicenciamentoWrapper(AreaImovelLicenciamento areaImovelLicenciamento) {
        this();
        this.id = areaImovelLicenciamento.getId();
        this.imovel = areaImovelLicenciamento.getImovelLicenciamento().getId();
        this.versao = areaImovelLicenciamento.getImovelLicenciamento().getVersao();
        this.wkt = areaImovelLicenciamento.getWkt();
        this.classe = areaImovelLicenciamento.getClasse().getCodigo();
        this.projecao = areaImovelLicenciamento.getProjecao();
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getImovel() {
        return imovel;
    }

    public void setImovel(Integer imovel) {
        this.imovel = imovel;
    }

    public Integer getVersao() {
        return versao;
    }

    public void setVersao(Integer versao) {
        this.versao = versao;
    }

    public String getWkt() {
        return wkt;
    }

    public void setWkt(String wkt) {
        this.wkt = wkt;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public Integer getClasse() {
        return classe;
    }

    public void setClasse(Integer classe) {
        this.classe = classe;
    }

    public Integer getProjecao() {
        return projecao;
    }

    public void setProjecao(Integer projecao) {
        this.projecao = projecao;
    }
}

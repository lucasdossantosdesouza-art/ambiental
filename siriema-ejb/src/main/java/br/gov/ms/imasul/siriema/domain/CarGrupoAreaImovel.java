/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.gov.ms.imasul.siriema.domain;

import java.io.Serializable;

public class CarGrupoAreaImovel implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer gid;

    private String descricao;

    private String constante;

    public CarGrupoAreaImovel() {
    }

    public CarGrupoAreaImovel(Integer gid) {
        this.gid = gid;
    }

    public CarGrupoAreaImovel(Integer gid, String descricao, String constante) {
        this.gid = gid;
        this.descricao = descricao;
        this.constante = constante;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (gid != null ? gid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CarGrupoAreaImovel)) {
            return false;
        }
        CarGrupoAreaImovel other = (CarGrupoAreaImovel) object;
        if ((this.gid == null && other.gid != null) || (this.gid != null && !this.gid.equals(other.gid))) {
            return false;
        }
        return true;
    }

    public Integer getGid() {
        return gid;
    }

    public void setGid(Integer gid) {
        this.gid = gid;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getConstante() {
        return constante;
    }

    public void setConstante(String constante) {
        this.constante = constante;
    }
}

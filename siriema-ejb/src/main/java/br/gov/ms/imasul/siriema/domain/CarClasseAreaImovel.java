/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.gov.ms.imasul.siriema.domain;

import java.io.Serializable;

public class CarClasseAreaImovel implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long gid;

    private Integer classe;

    private String descricao;

    private String constante;

    private Integer referencia;

    private CarGrupoAreaImovel grupo;

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (gid != null ? gid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CarClasseAreaImovel)) {
            return false;
        }
        CarClasseAreaImovel other = (CarClasseAreaImovel) object;
        if ((this.gid == null && other.gid != null) || (this.gid != null && !this.gid.equals(other.gid))) {
            return false;
        }
        return true;
    }

    public Integer getReferencia() {
        return referencia;
    }

    public void setReferencia(Integer referencia) {
        this.referencia=referencia;
    }

    public Long getGid() {
        return gid;
    }

    public void setGid(Long gid) {
        this.gid = gid;
    }

    public Integer getClasse() {
        return classe;
    }

    public void setClasse(Integer classe) {
        this.classe = classe;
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

    public CarGrupoAreaImovel getGrupo() {
        return grupo;
    }

    public void setGrupo(CarGrupoAreaImovel grupo) {
        this.grupo = grupo;
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.gov.ms.imasul.siriema.domain;

import com.vividsolutions.jts.geom.Geometry;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author jrcsilva
 */

public class Bioma implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer gid;
    
    private BigDecimal sprarea;

    private String cdLegenda;


    private String wkt;


    private Integer projecao;

    public Bioma() {

    }

    public Bioma(String wkt, Integer projecao) {
        this.wkt = wkt;
        this.projecao = projecao;
    }

    public Integer getGid() {
        return gid;
    }

    public void setGid(Integer gid) {
        this.gid = gid;
    }

    public BigDecimal getSprarea() {
        return sprarea;
    }

    public void setSprarea(BigDecimal sprarea) {
        this.sprarea = sprarea;
    }

    public String getCdLegenda() {
        return cdLegenda;
    }

    public void setCdLegenda(String cdLegenda) {
        this.cdLegenda = cdLegenda;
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

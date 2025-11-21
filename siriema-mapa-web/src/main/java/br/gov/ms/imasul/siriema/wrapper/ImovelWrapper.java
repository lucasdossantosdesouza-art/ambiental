package br.gov.ms.imasul.siriema.wrapper;

import br.gov.ms.sgi.crud.entity.BaseWrapper;
import com.vividsolutions.jts.geom.Geometry;

import java.io.Serializable;

public class ImovelWrapper implements Serializable {

    private Integer id;

    private Integer imovel;

    private String geometry;

    private Integer classe;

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

    public String getGeometry() {
        return geometry;
    }

    public void setGeometry(String geometry) {
        this.geometry = geometry;
    }

    public Integer getClasse() {
        return classe;
    }

    public void setClasse(Integer classe) {
        this.classe = classe;
    }
}

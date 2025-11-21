package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

@Entity
@Table(name = "f_TipoProcessoSolicitacaoServico")
@DiscriminatorValue(value="solse")
public class TipoProcessoSolicitacaoServico extends TipoProcessoAdministrativo {

    private static final long serialVersionUID = 1L;

    private String path;

    //Removido categoriaServico pois a o mapeamento completo deve estar no micro serviço.


    public TipoProcessoSolicitacaoServico() {
    }

    public TipoProcessoSolicitacaoServico(String path) {
        this.path = path;
    }

    public TipoProcessoSolicitacaoServico(Integer id, String path) {
        super(id);
        this.path = path;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

}



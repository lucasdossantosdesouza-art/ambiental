package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "f_processoempreendimento")
@NamedQueries({
        @NamedQuery(name = "ProcessoEmpreendimento.findAllByEmpreendimento",
                query = "Select pe From ProcessoEmpreendimento pe Where pe.empreendimento = :empreendimento"),
        @NamedQuery(name = "ProcessoEmpreendimento.findProcessosVinculadosByCar",
                query = "Select processoempreendimento From ProcessoEmpreendimento processoempreendimento " +
                        "Join processoempreendimento.empreendimento empreendimento " +
                        "Join empreendimento.car car Where empreendimento.car = :car " )
})
public class ProcessoEmpreendimento extends BaseEntity {

    private String numeroProcesso;

    @ManyToOne(targetEntity = Empreendimento.class)
    @JoinColumn(name = "empreendimento_id")
    private Empreendimento empreendimento;

    public ProcessoEmpreendimento() {

    }

    public ProcessoEmpreendimento(String numeroProcesso, Empreendimento empreendimento) {
        this.numeroProcesso = numeroProcesso;
        this.empreendimento = empreendimento;
    }

    public ProcessoEmpreendimento(String numeroProcesso){
        this.numeroProcesso = numeroProcesso;
    }

    public String getNumeroProcesso() {
        return numeroProcesso;
    }

    public void setNumeroProcesso(String numeroProcesso) {
        this.numeroProcesso = numeroProcesso;
    }

    public Empreendimento getEmpreendimento() {
        return empreendimento;
    }

    public void setEmpreendimento(Empreendimento empreendimento) {
        this.empreendimento = empreendimento;
    }
}

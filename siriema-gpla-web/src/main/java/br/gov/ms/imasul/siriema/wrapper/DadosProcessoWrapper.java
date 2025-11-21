package br.gov.ms.imasul.siriema.wrapper;

import br.gov.ms.imasul.siriema.entity.Licenca;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.imasul.siriema.entity.TipoEmpreendimento;
import br.gov.ms.sgi.crud.entity.BaseWrapper;


public class DadosProcessoWrapper extends BaseWrapper {

    private String numeroProcesso;
    private Integer empreendimentoId;
    private TipoEmpreendimento tipoEmpreendimento;
    private Integer carId;
    private String etapa;

    public DadosProcessoWrapper(){}

    public DadosProcessoWrapper(Processo processo) {
        this.id = processo.getPkProcesso();
        this.numeroProcesso = processo.getNumero();
        this.empreendimentoId = processo.getEmpreendimento().getId();
        this.tipoEmpreendimento = processo.getEmpreendimento().getTipoEmpreendimento();
        this.carId = processo.getEmpreendimento().getCar().getId();
    }

    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumeroProcesso() {
        return numeroProcesso;
    }

    public void setNumeroProcesso(String numeroProcesso) {
        this.numeroProcesso = numeroProcesso;
    }

    public Integer getEmpreendimentoId() {
        return empreendimentoId;
    }

    public void setEmpreendimentoId(Integer empreendimentoId) {
        this.empreendimentoId = empreendimentoId;
    }

    public TipoEmpreendimento getTipoEmpreendimento() {
        return tipoEmpreendimento;
    }

    public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
        this.tipoEmpreendimento = tipoEmpreendimento;
    }

    public Integer getCarId() {
        return carId;
    }

    public void setCarId(Integer carId) {
        this.carId = carId;
    }

    public String getEtapa() {
        return etapa;
    }

    public void setEtapa(String etapa) {
        this.etapa = etapa;
    }
}

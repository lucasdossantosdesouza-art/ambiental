package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "f_ColetaParametroMonitoramentoRelatorioEnsaio")
public class ColetaParametroMonitoramentoRelatorioEnsaio extends BaseEntity{

    @JoinColumn(name = "coletaParametroMonitoramento_id")
    @OneToOne(targetEntity = ColetaParametroMonitoramento.class)
    private ColetaParametroMonitoramento coletaParametroMonitoramento;
    @JoinColumn(name = "relatorioQualihidro_id")
    @ManyToOne(targetEntity = RelatorioEnsaio.class)
    private RelatorioEnsaio relatorioEnsaio;

    public ColetaParametroMonitoramento getColetaParametroMonitoramento() {
        return coletaParametroMonitoramento;
    }

    public void setColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) {
        this.coletaParametroMonitoramento = coletaParametroMonitoramento;
    }

    public RelatorioEnsaio getRelatorioEnsaio() {
        return relatorioEnsaio;
    }

    public void setRelatorioEnsaio(RelatorioEnsaio relatorioEnsaio) {
        this.relatorioEnsaio = relatorioEnsaio;
    }
}

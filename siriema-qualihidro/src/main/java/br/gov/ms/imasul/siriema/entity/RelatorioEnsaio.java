package br.gov.ms.imasul.siriema.entity;

import javax.persistence.CascadeType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import java.util.List;

@Entity
@DiscriminatorValue(value = "ENSAIO")
public class RelatorioEnsaio extends RelatorioQualihidro {

    @OneToMany(mappedBy = "relatorioEnsaio", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.REMOVE})
    private List<ColetaParametroMonitoramentoRelatorioEnsaio> coletaParametroMonitoramentoRelatorioEnsaio;

    public List<ColetaParametroMonitoramentoRelatorioEnsaio> getColetaParametroMonitoramentoRelatorioEnsaio() {
        return coletaParametroMonitoramentoRelatorioEnsaio;
    }

    public void setColetaParametroMonitoramentoRelatorioEnsaio(List<ColetaParametroMonitoramentoRelatorioEnsaio> coletaParametroMonitoramentoRelatorioEnsaio) {
        this.coletaParametroMonitoramentoRelatorioEnsaio = coletaParametroMonitoramentoRelatorioEnsaio;
    }
}

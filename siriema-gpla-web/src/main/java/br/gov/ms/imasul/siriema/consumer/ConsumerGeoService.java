package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoDadosLicenca;
import br.gov.ms.imasul.siriema.wrapper.DadosLicencaRelatorioWrapper;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

import javax.annotation.PostConstruct;
import javax.inject.Named;
import java.io.Serializable;

@Named
public class ConsumerGeoService extends BaseConsumer<DadosLicencaRelatorioWrapper> implements Serializable {

    public ConsumerGeoService() { super(""); }

    @PostConstruct
    public void init(){
        consumerUtil.setClasse(DadosLicencaRelatorioWrapper.class);
    }

    public void saveDadosLicencaRelatorio(DadosLicencaRelatorioWrapper model) throws SGIInfoException {
        try {
            new MicroServiceGeoDadosLicenca().saveDadosLicenca(model);
        } catch (Exception e) {
            throw new SGIInfoException("Erro ao salvar dados da licença o geoms: " + e.getMessage());
        }
    }

    public void deleteDadosLicencaRelatorio(Integer idLicenca) {
        try {
            new MicroServiceGeoDadosLicenca().deleteDadosLicenca(idLicenca);
        } catch (Exception e) {
            throw new SGIInfoException("Erro ao deletar dados da licença do geoms: " + e.getMessage());
        }
    }

}

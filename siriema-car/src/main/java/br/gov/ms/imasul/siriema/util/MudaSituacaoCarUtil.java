package br.gov.ms.imasul.siriema.util;

import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;

import javax.inject.Named;

@Named
public class MudaSituacaoCarUtil {
    public static CAR setSituacaoParaEdicao(CAR model) {
        if (model.isEmRetificacao()) {
            model.setSituacaoCar(SituacaoCar.EM_RETIFICACAO);
        } else {
            model.setSituacaoCar(SituacaoCar.INCOMPLETO);
        }
        return model;
    }
}

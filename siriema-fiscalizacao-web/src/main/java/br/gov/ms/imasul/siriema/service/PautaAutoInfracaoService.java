package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.bo.IAutoInfracaoBO;
import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.entity.AutoInfracao;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;

import java.util.List;


public class PautaAutoInfracaoService implements IPautaAutoInfracaoService {

    @Override
    public List<AutoInfracao> getByPessoa(Pessoa pessoa, IAutoInfracaoBO autoInfracaoBO) {
        List<AutoInfracao> autoInfList = autoInfracaoBO.findAllByPessoa(pessoa);
        autoInfList = this.filtraSituacaoAutoInfraca(autoInfList);
        return autoInfList;
    }

    private List<AutoInfracao> filtraSituacaoAutoInfraca(List<AutoInfracao> autoInfList) {
        int size = autoInfList != null ? autoInfList.size(): 0;

        while (size > 0) {
            size--;

            AutoInfracao autoInfracao = autoInfList.get(size);

            if(situacaoDoAutoEhInvalida(autoInfracao))
                autoInfList.remove(autoInfracao);
        }
        return autoInfList;
    }

    private boolean situacaoDoAutoEhInvalida(AutoInfracao autoInfracao) {
//        if (car.getTramitacaoAtual() == null || car.getSituacaoCar() == null)
//            return true;

        switch (autoInfracao.getSituacao().getNome()) {
            case "Cancelado": return true;
        }

        return false;
    }
}

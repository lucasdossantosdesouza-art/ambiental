package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;

import java.util.List;


public class PautaCarService implements IPautaCarService {

    @Override
    public List<CAR> getByPessoa(Pessoa pessoa, ICarBO carBO) {
        List<CAR> carList = carBO.findByPessoa(pessoa, new DefaultPaging());
        carList = this.filtraCarComTramitracaoOuSituacaoValida(carList);
        return carList;
    }

    private List<CAR> filtraCarComTramitracaoOuSituacaoValida(List<CAR> carList) {
        int size = carList != null ? carList.size(): 0;

        while (size > 0) {
            size--;

            CAR car = carList.get(size);

            if(situacaoDoCarEhInvalida(car))
                carList.remove(car);
        }
        return carList;
    }

    private boolean situacaoDoCarEhInvalida(CAR car) {
        if (car.getTramitacaoAtual() == null || car.getSituacaoCar() == null)
            return true;

        switch (car.getSituacaoCar()) {
            case INCOMPLETO: return true;
            case RETIFICADO: return true;
            case CANCELADO: return true;
            case PENDENTE: return true;
        }

        return false;
    }
}


package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.RazaoCompensacao;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;

/**
 *
 */
@Local
public interface IPendenciaCarBO extends IBaseBO<CAR> {

    CAR criaPendenciaCasoNecessario(CAR car);

    CAR resolvePendenciasDeTransacao(CAR car) throws SGIException;

    void criaPendenciaDocumentacaoTCRAEEDeixaCarPendente(CAR model, RazaoCompensacao razaoCompensacao);
}
			
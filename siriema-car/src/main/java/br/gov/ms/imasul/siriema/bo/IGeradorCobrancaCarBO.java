
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.Boleto;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;

/**
 *
 */
@Local
public interface IGeradorCobrancaCarBO extends IBaseBO<CAR> {

	CAR gerarCobrancaBoletoCar(CAR model);

	CAR inscreverCAR(CAR model);

    Double getUFERMSCar(CAR model) throws SGIException;

    Double getUFERMSCar(CAR model, boolean reativacao) throws SGIException;

    Boleto getUltimoBoletoEmitido(CAR model) throws SGIException;
}
			
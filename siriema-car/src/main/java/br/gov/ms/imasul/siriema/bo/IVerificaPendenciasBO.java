
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ComprovanteDispensaDocumento;
import br.gov.ms.imasul.siriema.entity.DispensaDocumento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.jms.ObjectMessage;
import java.util.List;

/**
 *
 */
@Local
public interface IVerificaPendenciasBO extends IBaseBO<CAR> {

    void verificaPendencias(Integer idCar);
}
			
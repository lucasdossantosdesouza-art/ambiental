
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ComprovanteDispensaDocumento;
import br.gov.ms.imasul.siriema.entity.DispensaDocumento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IDispensaDocumentoBO extends IBaseBO<DispensaDocumento> {
	
	List<ComprovanteDispensaDocumento> getComprovanteDispensaDocumentos(DispensaDocumento model) throws SGIException;

	DispensaDocumento save(DispensaDocumento model,
		List<ComprovanteDispensaDocumento> comprovanteDispensaDocumentos) throws SGIException;

	DispensaDocumento getDispensaDocumentos(CAR model) throws SGIException;
	
}
			

package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.DAEMS;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IDAEMSBO extends IBaseBO<DAEMS> {

	DAEMS gerarTMF(DAEMS daems) throws Exception;

	DAEMS gerarTFRM(DAEMS daems) throws Exception;

	byte[] gerarPDF(DAEMS daems) throws Exception;

	DAEMS recuperaDAEMS(DAEMS daems);

	DAEMS findByNumeroDocumento(String numeroDocumento) throws SGIException;
}
			
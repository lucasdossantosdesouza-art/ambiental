
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.DocumentoReservaLegalAprovada;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IDocumentoReservaLegalAprovadaBO extends IBaseBO<DocumentoReservaLegalAprovada> {

	DocumentoReservaLegalAprovada save(DocumentoReservaLegalAprovada model, Processo processo) throws SGIException;
	
	void validateAddDocumentoReservaLegalAprovada(DocumentoReservaLegalAprovada documentoReservaLegalAprovada,
			List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovada) throws SGIException;
	
	void deleteDocumentoReservaLegalAprovadas(CAR car, DocumentoReservaLegalAprovada model) throws SGIException;
	
	Double getSomaAreaTermoCompensacaoByCAR(CAR model) throws SGIException;

	List<DocumentoReservaLegalAprovada> save(List<DocumentoReservaLegalAprovada> list);

	List<DocumentoReservaLegalAprovada> findAllByCarSemTermo(CAR model) throws SGIException;

	List<DocumentoReservaLegalAprovada> findAllByCarComTermo(CAR model) throws SGIException;

	List<DocumentoReservaLegalAprovada> getDocumentoReservaLegalAprovadas(CAR model) throws SGIException;
	
}
			

package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.DocumentoReferente;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.DocumentoTipoArquivo;
import br.gov.ms.imasul.siriema.entity.TipoArquivo;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IDocumentoBO extends IBaseBO<Documento> {
	
	List<DocumentoTipoArquivo> getDocumentoTipoArquivos(Documento model) throws SGIException;

	List<TipoArquivo> getTipoArquivos(Documento model) throws SGIException;
	
	Documento save(Documento model,
		List<DocumentoTipoArquivo> documentoTipoArquivos) throws SGIException;
	
	List<DocumentoReferente> getDocumentoReferentePorDocumento(Documento documento);

	List<Documento> getDocumentosRequeridosPessoa() throws SGIException;

	List<Documento> getDocumentosRequeridosPF() throws SGIException;

	List<Documento> getDocumentosRequeridosPJ() throws SGIException;

	Documento findByProperty(String property);

	List<Documento> findFilteredDocumento(Map<String, Object> filters)
			throws SGIException, ClassNotFoundException;

	List<Documento> getDocumentoByRequeridoPFAndDocumentoReferente()
			throws SGIException;

	List<Documento> getDocumentoByRequeridoPJAndDocumentoReferente()
			throws SGIException;

	List<Documento> getDocumentosProcessos();

	Documento findByCodigo(String codigoDocumento);

}
			
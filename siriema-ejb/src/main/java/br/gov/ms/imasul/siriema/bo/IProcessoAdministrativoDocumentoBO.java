
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.CodigoDocumentoTCRAE;
import br.gov.ms.imasul.siriema.domain.DocumentoReferente;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.wrapper.ProcessoAdministrativoDocumentoWrapper;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.validation.ConstraintViolationException;
import java.util.EnumSet;
import java.util.List;

/**
 *
 */
@Local
public interface IProcessoAdministrativoDocumentoBO extends IBaseBO<ProcessoAdministrativoDocumento> {

	<E extends IBaseEntity> E saveAndCommit(E model) throws SGIException, ConstraintViolationException;

	List<ProcessoAdministrativoDocumento> findAllByProcessoAdministrativo(
			ProcessoAdministrativo processoAdministrativo,
			QuerySorting sorting, QueryPaging paging) throws SGIException;

	Long getRowCount(ProcessoAdministrativo processoAdministrativo) throws SGIException;
	
	List<ProcessoAdministrativoDocumento> findAllByProcessoAndPessoa(ProcessoAdministrativo processoAdministrativo, Pessoa pessoa) throws SGIException;

	List<ProcessoAdministrativoDocumento> findAllDocumentosComplementares(
			ProcessoAdministrativo processoAdministrativo) throws SGIException;

	List<ProcessoAdministrativoDocumento> findAllByProcessoAdministrativoAndExistsDocumentos(
			ProcessoAdministrativo processoAdministrativo,
			EnumSet<DocumentoReferente> documentoReferente);

    List<ProcessoAdministrativoDocumento> findAllByProcessoAdministrativoAndExistsDocumentos(
            ProcessoAdministrativo processoAdministrativo,
            EnumSet<DocumentoReferente> documentoReferente,  boolean anexoClonado, boolean anexoOriginalAlterado);

    void removeAllProcessoAdministrativoDocumentos(List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos);

	List<ProcessoAdministrativoDocumento> findAllByProcessoAdministrativoAndDocumento(ProcessoAdministrativo processoAdministrativo, Documento documento);

    ProcessoAdministrativoDocumentoWrapper buildProcessoAdministrativoDocumento(ProcessoAdministrativo processoAdministrativo, String caminhoArquivo, CodigoDocumentoTCRAE codigoDocumentoTCRAE);

    ProcessoAdministrativoDocumento insertProcessoAdministrativoDocumentoTCRAE(ProcessoAdministrativoDocumentoWrapper processoAdministrativoDocumentoWrapper);

}
			
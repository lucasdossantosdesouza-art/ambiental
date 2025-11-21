package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;

@Local
public interface IRetificacaoProcessoAdministrativoDocumentoBO  extends IBaseBO<ProcessoAdministrativoDocumento> {

    void snapshotTransferencia(ProcessoAdministrativoDocumento model, ProcessoAdministrativo processoAdministrativo) throws SGIException;

}

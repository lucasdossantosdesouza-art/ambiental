package br.gov.ms.imasul.siriema.bo.rule;

import br.gov.ms.imasul.siriema.domain.CodigoDocumentoTCRAE;
import br.gov.ms.imasul.siriema.domain.SituacaoProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.domain.TipoDocumentoTCRAE;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumentoTcrae;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.imasul.siriema.entity.TransferenciaCotasTCRAE;
import br.gov.ms.sgi.crud.bo.IBaseBO;

import javax.ejb.Local;
import java.util.EnumSet;
import java.util.List;

@Local
public interface IProcessoAdministrativoDocumentoTcraeBO extends IBaseBO<ProcessoAdministrativoDocumentoTcrae> {

    ProcessoAdministrativoDocumentoTcrae findProcessoAdministrativoDocumentoTcraeByPADAndTipoDocumentoTCRAE(ProcessoAdministrativoDocumento processoAdministrativoDocumento,
                                                                                                            TipoDocumentoTCRAE tipoDocumentoTCRAE);

    ProcessoAdministrativoDocumento findProcessoAdministrativoDocumentoByTcraeAndTipoDocumentoTCRAE(TcraeCar tcraeCarCompensacao, CodigoDocumentoTCRAE codigoDocumentoTCRAE,
                                                                                                    TipoDocumentoTCRAE tipoDocumentoTCRAE, Integer processoAdministrativoId);

    List<ProcessoAdministrativoDocumento> findAllProcessoAdministrativoDocumentoByTcraeAndSituacoesAndTipoDocumentoTCRAE(TcraeCar tcraeCarCompensacao,
                                                                                                EnumSet<SituacaoProcessoAdministrativoDocumento> situacoes,
                                                                                                TipoDocumentoTCRAE tipoDocumentoTCRAE);

    ProcessoAdministrativoDocumento findProcessoAdministrativoDocumentoByTransferenciaAndTipoDocumentoTCRAE(TransferenciaCotasTCRAE transferenciaCotasTCRAE,
                                                                                                            CodigoDocumentoTCRAE codigoDocumentoTCRAE,
                                                                                                            TipoDocumentoTCRAE tipoDocumentoTCRAE,
                                                                                                            Integer processoAdministrativoId);
}

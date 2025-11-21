package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.bo.rule.IProcessoAdministrativoDocumentoTcraeBO;
import br.gov.ms.imasul.siriema.domain.CodigoDocumentoTCRAE;
import br.gov.ms.imasul.siriema.domain.SituacaoProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.domain.TipoDocumentoTCRAE;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumentoTcrae;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.imasul.siriema.entity.TransferenciaCotasTCRAE;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.NoResultException;
import java.util.EnumSet;
import java.util.List;

@Default
@Stateless
@Local(IProcessoAdministrativoDocumentoTcraeBO.class)
public class ProcessoAdministrativoDocumentoTcraeBO extends BaseBO<ProcessoAdministrativoDocumentoTcrae> implements IProcessoAdministrativoDocumentoTcraeBO {

    @Override
    public ProcessoAdministrativoDocumentoTcrae findProcessoAdministrativoDocumentoTcraeByPADAndTipoDocumentoTCRAE(
            ProcessoAdministrativoDocumento processoAdministrativoDocumento, TipoDocumentoTCRAE tipoDocumentoTCRAE) {
        try {
            return (ProcessoAdministrativoDocumentoTcrae)
                    dao.createNamedQuery("ProcessoAdministrativoDocumentoTcrae.findProcessoAdministrativoDocumentoTcraeByPADAndTipoDocumentoTCRAE")
                            .setParameter("processoAdministrativoDocumento",processoAdministrativoDocumento)
                            .setParameter("tipoDocumentoTCRAE", tipoDocumentoTCRAE)
                            .getSingleResult();
        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public ProcessoAdministrativoDocumento findProcessoAdministrativoDocumentoByTcraeAndTipoDocumentoTCRAE(TcraeCar tcraeCarCompensacao,
                                                                                                           CodigoDocumentoTCRAE codigoDocumentoTCRAE,
                                                                                                           TipoDocumentoTCRAE tipoDocumentoTCRAE,
                                                                                                           Integer processoAdministrativoId) {
        try {
            return (ProcessoAdministrativoDocumento)
                    dao.createNamedQuery("ProcessoAdministrativoDocumentoTcrae.findProcessoAdministrativoDocumentoByTcraeAndTipoDocumentoTCRAE")
                    .setParameter("tcraeCarCompensacao",tcraeCarCompensacao)
                    .setParameter("codigoDocumentoTCRAE",codigoDocumentoTCRAE.getCodigo())
                    .setParameter("tipoDocumentoTCRAE", tipoDocumentoTCRAE)
                    .setParameter("processoAdministrativoId", processoAdministrativoId)
                    .getSingleResult();
        } catch (NoResultException e) {
            logger.error(e.getMessage());
            return null;
        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<ProcessoAdministrativoDocumento> findAllProcessoAdministrativoDocumentoByTcraeAndSituacoesAndTipoDocumentoTCRAE(TcraeCar tcraeCarCompensacao,
                                                                                                          EnumSet<SituacaoProcessoAdministrativoDocumento> situacoes,
                                                                                                          TipoDocumentoTCRAE tipoDocumentoTCRAE) {
        try {
            return dao.createNamedQuery("ProcessoAdministrativoDocumentoTcrae.findProcessoAdministrativoDocumentoByTcraeAndSituacoesAndTipoDocumentoTCRAE")
                            .setParameter("tcraeCarCompensacao",tcraeCarCompensacao)
                            .setParameter("situacoes",situacoes)
                            .setParameter("tipoDocumentoTCRAE", tipoDocumentoTCRAE)
                            .getResultList();
        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public ProcessoAdministrativoDocumento findProcessoAdministrativoDocumentoByTransferenciaAndTipoDocumentoTCRAE(TransferenciaCotasTCRAE transferenciaCotasTCRAE,
                                                                                                                   CodigoDocumentoTCRAE codigoDocumentoTCRAE,
                                                                                                                   TipoDocumentoTCRAE tipoDocumentoTCRAE,
                                                                                                                   Integer processoAdministrativoId) {
        try {
            return (ProcessoAdministrativoDocumento)
                    dao.createNamedQuery("ProcessoAdministrativoDocumentoTcrae.findProcessoAdministrativoDocumentoByTransferenciaAndTipoDocumentoTCRAE")
                            .setParameter("transferenciaCotasTCRAE",transferenciaCotasTCRAE)
                            .setParameter("codigoDocumentoTCRAE",codigoDocumentoTCRAE.getCodigo())
                            .setParameter("tipoDocumentoTCRAE", tipoDocumentoTCRAE)
                            .setParameter("processoAdministrativoId", processoAdministrativoId)
                            .getSingleResult();
        } catch (NoResultException e) {
            logger.error(e.getMessage());
            return null;
        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException(e.getMessage());
        }
    }
}

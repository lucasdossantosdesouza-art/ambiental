package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.TipoDocumentoTCRAE;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

/**
 * Entidade que representa relacionamento entre ProcessoAdministrativoDocumento e TcraeCar
 */
@Entity
@Table(name = "f_ProcessoAdministrativoDocumentoTcrae")
@NamedQueries({
        @NamedQuery(name = "ProcessoAdministrativoDocumentoTcrae.findProcessoAdministrativoDocumentoByTcraeAndTipoDocumentoTCRAE",
                query = "Select pad From ProcessoAdministrativoDocumentoTcrae padTcrae " +
                        " join padTcrae.processoAdministrativoDocumento pad" +
                        " Where padTcrae.tcraeCar = :tcraeCarCompensacao" +
                        " and pad.documento.codigoDocumento = :codigoDocumentoTCRAE" +
                        " and padTcrae.tipoDocumentoTCRAE = :tipoDocumentoTCRAE" +
                        " and pad.processoAdministrativo.id = :processoAdministrativoId"),
        @NamedQuery(name = "ProcessoAdministrativoDocumentoTcrae.findProcessoAdministrativoDocumentoTcraeByPADAndTipoDocumentoTCRAE",
                query = "Select padTcrae From ProcessoAdministrativoDocumentoTcrae padTcrae " +
                        " Where padTcrae.processoAdministrativoDocumento = :processoAdministrativoDocumento" +
                        " and padTcrae.tipoDocumentoTCRAE = :tipoDocumentoTCRAE"),
        @NamedQuery(name = "ProcessoAdministrativoDocumentoTcrae.findProcessoAdministrativoDocumentoByTcraeAndSituacoesAndTipoDocumentoTCRAE",
                query = "Select pad From ProcessoAdministrativoDocumentoTcrae padTcrae " +
                        " join padTcrae.processoAdministrativoDocumento pad " +
                        " Where padTcrae.tcraeCar = :tcraeCarCompensacao and pad.situacao in :situacoes" +
                        " and padTcrae.tipoDocumentoTCRAE = :tipoDocumentoTCRAE"),
        @NamedQuery(name = "ProcessoAdministrativoDocumentoTcrae.findProcessoAdministrativoDocumentoByTransferenciaAndTipoDocumentoTCRAE",
                query = "Select pad From ProcessoAdministrativoDocumentoTcrae padTcrae " +
                        " join padTcrae.processoAdministrativoDocumento pad " +
                        " Where padTcrae.transferenciaCotasTCRAE = :transferenciaCotasTCRAE" +
                        " and pad.documento.codigoDocumento = :codigoDocumentoTCRAE" +
                        " and padTcrae.tipoDocumentoTCRAE = :tipoDocumentoTCRAE" +
                        " and pad.processoAdministrativo.id = :processoAdministrativoId"),
})
public class ProcessoAdministrativoDocumentoTcrae extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @JoinColumn(name = "tcraeCar_id")
    @ManyToOne(targetEntity = TcraeCar.class)
    private TcraeCar tcraeCar;

    @JoinColumn(name = "processoAdministrativoDocumento_id")
    @OneToOne(targetEntity = ProcessoAdministrativoDocumento.class)
    private ProcessoAdministrativoDocumento processoAdministrativoDocumento;

    @Column(name = "tipoDocumentoTCRAE_id")
    @Enumerated(EnumType.ORDINAL)
    private TipoDocumentoTCRAE tipoDocumentoTCRAE;

    @JoinColumn(name = "transferenciaCotasTCRAE_id")
    @ManyToOne(targetEntity = TransferenciaCotasTCRAE.class)
    private TransferenciaCotasTCRAE transferenciaCotasTCRAE;

    public TcraeCar getTcraeCar() {
        return tcraeCar;
    }

    public void setTcraeCar(TcraeCar tcraeCar) {
        this.tcraeCar = tcraeCar;
    }

    public ProcessoAdministrativoDocumento getProcessoAdministrativoDocumento() {
        return processoAdministrativoDocumento;
    }

    public void setProcessoAdministrativoDocumento(ProcessoAdministrativoDocumento processoAdministrativoDocumento) {
        this.processoAdministrativoDocumento = processoAdministrativoDocumento;
    }

    public TipoDocumentoTCRAE getTipoDocumentoTCRAE() {
        return tipoDocumentoTCRAE;
    }

    public void setTipoDocumentoTCRAE(TipoDocumentoTCRAE tipoDocumentoTCRAE) {
        this.tipoDocumentoTCRAE = tipoDocumentoTCRAE;
    }

    public TransferenciaCotasTCRAE getTransferenciaCotasTCRAE() {
        return transferenciaCotasTCRAE;
    }

    public void setTransferenciaCotasTCRAE(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        this.transferenciaCotasTCRAE = transferenciaCotasTCRAE;
    }
}

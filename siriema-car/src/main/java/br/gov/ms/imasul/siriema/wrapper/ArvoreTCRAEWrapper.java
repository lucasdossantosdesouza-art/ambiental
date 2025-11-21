package br.gov.ms.imasul.siriema.wrapper;


import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.imasul.siriema.entity.TransferenciaCotasTCRAE;

import java.io.Serializable;

public class ArvoreTCRAEWrapper implements Serializable {

    private static final long serialVersionUID = 1L;

    private TcraeCar tcraeCar;
    private TransferenciaCotasTCRAE transferenciaCotasTCRAE;

    public ArvoreTCRAEWrapper(TcraeCar tcraeCar) {
        this.tcraeCar = tcraeCar;
    }

    public ArvoreTCRAEWrapper(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        this.transferenciaCotasTCRAE = transferenciaCotasTCRAE;
    }

    public TcraeCar getTcraeCar() {
        return tcraeCar;
    }

    public void setTcraeCar(TcraeCar tcraeCar) {
        this.tcraeCar = tcraeCar;
    }

    public TransferenciaCotasTCRAE getTransferenciaCotasTCRAE() {
        return transferenciaCotasTCRAE;
    }

    public void setTransferenciaCotasTCRAE(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        this.transferenciaCotasTCRAE = transferenciaCotasTCRAE;
    }
}

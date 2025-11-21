package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "f_AssinaturaDigitalPortariaOutorga")
public class AssinaturaDigitalPortariaOutorga extends BaseEntity implements Serializable {

    @JoinColumn(name = "portariaOutorga_id")
    @ManyToOne(targetEntity = PortariaOutorga.class)
    private PortariaOutorga portariaOutorga;

    @ManyToOne( targetEntity = TipoProcessoAdministrativo.class )
    @JoinColumn( name = "tipoProcessoAdministrativo_id" )
    private TipoProcessoAdministrativo tipoProcessoAdministrativo;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    private byte[] arquivoLicenca;

    public PortariaOutorga getPortariaOutorga() {
        return portariaOutorga;
    }

    public void setPortariaOutorga(PortariaOutorga portariaOutorga) {
        this.portariaOutorga = portariaOutorga;
    }

    public TipoProcessoAdministrativo getTipoProcessoAdministrativo() {
        return tipoProcessoAdministrativo;
    }

    public void setTipoProcessoAdministrativo(TipoProcessoAdministrativo tipoProcessoAdministrativo) {
        this.tipoProcessoAdministrativo = tipoProcessoAdministrativo;
    }

    public byte[] getArquivoLicenca() {
        return arquivoLicenca;
    }

    public void setArquivoLicenca(byte[] arquivoLicenca) {
        this.arquivoLicenca = arquivoLicenca;
    }
}

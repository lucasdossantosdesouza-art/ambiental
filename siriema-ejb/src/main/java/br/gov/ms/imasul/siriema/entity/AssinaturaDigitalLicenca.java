package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "f_AssinaturaDigitalLicenca")
public class AssinaturaDigitalLicenca extends BaseEntity implements Serializable {

    @ManyToOne(targetEntity = Licenca.class)
    @JoinColumn(name = "licenca_id")
    private Licenca licenca;

    @JoinColumn(name = "tipoEmpreendimento_id")
    @ManyToOne(targetEntity = TipoEmpreendimento.class)
    private TipoEmpreendimento tipoEmpreendimento;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    private byte[] arquivoLicenca;

    public Licenca getLicenca() {
        return licenca;
    }

    public void setLicenca(Licenca licenca) {
        this.licenca = licenca;
    }

    public TipoEmpreendimento getTipoEmpreendimento() {
        return tipoEmpreendimento;
    }

    public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
        this.tipoEmpreendimento = tipoEmpreendimento;
    }

    public byte[] getArquivoLicenca() {
        return arquivoLicenca;
    }

    public void setArquivoLicenca(byte[] arquivoLicenca) {
        this.arquivoLicenca = arquivoLicenca;
    }
}

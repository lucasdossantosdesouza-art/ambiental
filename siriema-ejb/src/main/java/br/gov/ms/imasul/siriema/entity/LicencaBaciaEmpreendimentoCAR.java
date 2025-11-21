package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "f_LicencaBaciaEmpreendimentoCAR")
@NamedQueries({
        @NamedQuery(name = "LicencaBaciaEmpreendimentoCAR.findByLicenca", query = "Select licencaBaciaEmpreendimentoCAR From LicencaBaciaEmpreendimentoCAR licencaBaciaEmpreendimentoCAR Where licencaBaciaEmpreendimentoCAR.licenca.id = :licencaId")
})
public class LicencaBaciaEmpreendimentoCAR extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ManyToOne(targetEntity = Bacia.class)
    @JoinColumn(name = "fkBacia")
    private Bacia bacia;

    @ManyToOne(targetEntity = Licenca.class)
    @JoinColumn(name = "fkLicenca")
    private Licenca licenca;

    public LicencaBaciaEmpreendimentoCAR() {
        super();
    }

    public LicencaBaciaEmpreendimentoCAR(Bacia bacia, Licenca licenca) {
        super();
        this.bacia = bacia;
        this.licenca = licenca;
    }

    public Bacia getBacia() {
        return bacia;
    }

    public void setBacia(Bacia bacia) {
        this.bacia = bacia;
    }

    public Licenca getLicenca() {
        return licenca;
    }

    public void setLicenca(Licenca licenca) {
        this.licenca = licenca;
    }
}

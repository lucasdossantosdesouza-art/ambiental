package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "f_LicencaCAR")
@NamedQueries({
        @NamedQuery(name = "LicencaCAR.findByLicenca", query = "Select licencaCAR From LicencaCAR licencaCAR Where licencaCAR.licenca.id = :licencaId")
})
public class LicencaCAR extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String numeroCAR;

    private String nomeImovel;

    private String municipioSede;

    private Double imovelAreaTotalCalculada;

    private Double areaTotalApp;

    private Double imovelAreaTotalReservaLegal;

    @ManyToOne(targetEntity = Licenca.class)
    @JoinColumn(name = "fkLicenca")
    private Licenca licenca;

    public LicencaCAR(){
        super();
    }

    public LicencaCAR(Licenca licenca){
        super();
        this.numeroCAR = licenca.getProcesso().getEmpreendimento().getCar().getNumero();
        this.nomeImovel = licenca.getProcesso().getEmpreendimento().getCar().getImovel().getNome();
        this.municipioSede = licenca.getProcesso().getEmpreendimento().getCar().getImovel().getMunicipio().getNome();
        this.imovelAreaTotalCalculada = licenca.getProcesso().getEmpreendimento().getCar().getImovel().getAreaTotalCalculada();
        this.areaTotalApp = licenca.getProcesso().getEmpreendimento().getCar().getAreaTotalApp();
        this.licenca = licenca;
    }

    public String getNumeroCAR() {
        return numeroCAR;
    }

    public void setNumeroCAR(String numeroCAR) {
        this.numeroCAR = numeroCAR;
    }

    public String getNomeImovel() {
        return nomeImovel;
    }

    public void setNomeImovel(String nomeImovel) {
        this.nomeImovel = nomeImovel;
    }

    public String getMunicipioSede() {
        return municipioSede;
    }

    public void setMunicipioSede(String municipioSede) {
        this.municipioSede = municipioSede;
    }

    public Double getImovelAreaTotalCalculada() {
        return imovelAreaTotalCalculada;
    }

    public void setImovelAreaTotalCalculada(Double imovelAreaTotalCalculada) {
        this.imovelAreaTotalCalculada = imovelAreaTotalCalculada;
    }

    public Double getAreaTotalApp() {
        return areaTotalApp;
    }

    public void setAreaTotalApp(Double areaTotalApp) {
        this.areaTotalApp = areaTotalApp;
    }

    public Double getImovelAreaTotalReservaLegal() {
        return imovelAreaTotalReservaLegal;
    }

    public void setImovelAreaTotalReservaLegal(Double imovelAreaTotalReservaLegal) {
        this.imovelAreaTotalReservaLegal = imovelAreaTotalReservaLegal;
    }

    public Licenca getLicenca() {
        return licenca;
    }

    public void setLicenca(Licenca licenca) {
        this.licenca = licenca;
    }
}

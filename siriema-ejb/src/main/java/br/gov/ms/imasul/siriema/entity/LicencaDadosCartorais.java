package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.TipoRelacaoPosse;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "f_LicencaDadosCartorais")
@NamedQueries({
        @NamedQuery(name = "LicencaDadosCartorais.findByLicencaCAR", query = "Select licencaDadosCartorais From LicencaDadosCartorais licencaDadosCartorais Where licencaDadosCartorais.licencaCAR.id = :licencaCARId")
})
public class LicencaDadosCartorais extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String cartorio;

    private String numero;

    private Double areaTotalDocumentada;

    private String comarca;

    private String orgaoEmissor;
    
    @Enumerated(EnumType.ORDINAL)
    private TipoRelacaoPosse tipoRelacaoPosse;

    @ManyToOne(targetEntity = LicencaCAR.class)
    @JoinColumn(name = "fkLicencaCAR")
    private LicencaCAR licencaCAR;

    public LicencaDadosCartorais(){
        super();
    }

    public LicencaDadosCartorais(DocumentoPropriedadeImovel documentoPropriedadeImovel, LicencaCAR licencaCAR){
        super();
        if(documentoPropriedadeImovel.getNomeCartorio() != null) {
            this.cartorio = documentoPropriedadeImovel.getNomeCartorio();
        }
        if(documentoPropriedadeImovel.getMatriculaCartorio() != null) {
            this.numero = documentoPropriedadeImovel.getMatriculaCartorio();
        }

        this.areaTotalDocumentada = documentoPropriedadeImovel.getAreaTotal();

        if(documentoPropriedadeImovel.getMunicipioCartorio() != null && documentoPropriedadeImovel.getMunicipioCartorio().getNomeCompleto() != null) {
            this.comarca = documentoPropriedadeImovel.getMunicipioCartorio().getNomeCompleto();
        }

        this.tipoRelacaoPosse = documentoPropriedadeImovel.getRelacaoPosse().getTipo();
        this.orgaoEmissor = documentoPropriedadeImovel.getOrgao()!=null ? documentoPropriedadeImovel.getOrgao().getNome():null;
        this.licencaCAR = licencaCAR;
    }

    public String getCartorio() {
        return cartorio;
    }

    public void setCartorio(String cartorio) {
        this.cartorio = cartorio;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Double getAreaTotalDocumentada() {
        return areaTotalDocumentada;
    }

    public void setAreaTotalDocumentada(Double areaTotalDocumentada) {
        this.areaTotalDocumentada = areaTotalDocumentada;
    }

    public String getComarca() {
        return comarca;
    }

    public void setComarca(String comarca) {
        this.comarca = comarca;
    }

    public String getOrgaoEmissor() {
        return orgaoEmissor;
    }

    public void setOrgaoEmissor(String orgaoEmissor) {
        this.orgaoEmissor = orgaoEmissor;
    }

    public TipoRelacaoPosse getTipoRelacaoPosse() {
        return tipoRelacaoPosse;
    }

    public void setTipoRelacaoPosse(TipoRelacaoPosse tipoRelacaoPosse) {
        this.tipoRelacaoPosse = tipoRelacaoPosse;
    }

    public LicencaCAR getLicencaCAR() {
        return licencaCAR;
    }

    public void setLicencaCAR(LicencaCAR licencaCAR) {
        this.licencaCAR = licencaCAR;
    }
}

package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.TipoDocumentoAssinaturaDigital;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.Date;

@Entity
@Table(name = "f_AssinaturaDigital")
public class AssinaturaDigital extends BaseEntity {

    private String numeroProcesso;
    private String numeroDocumento;

    @ManyToOne(targetEntity = Pessoa.class)
    @JoinColumn(name = "requerente_id")
    private Pessoa requerente;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataEmissao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataAssinatura;

    @Transient
    private TipoDocumentoAssinaturaDigital tipoDocumentoAssinaturaDigital;

    @Transient
    private String caminhoArquivoNaoAssinado;

    @Transient
    private Integer idLicencaOuPortaria;

    @Transient
    private Integer pessoaProcessoLicencaId;

    @JoinColumn(name = "tecnicoResponsavel_id")
    @ManyToOne(targetEntity = PessoaFisica.class)
    private Pessoa tecnicoResponsavel;

    @JoinColumn(name = "assinaturaDigitalPortariaOutorga_id")
    @OneToOne(targetEntity = AssinaturaDigitalPortariaOutorga.class, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
    private AssinaturaDigitalPortariaOutorga assinaturaDigitalPortariaOutorga;

    @JoinColumn(name = "assinaturaDigitalLicenca_id")
    @OneToOne(targetEntity = AssinaturaDigitalLicenca.class, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
    private AssinaturaDigitalLicenca assinaturaDigitalLicenca;

    @Transient
    private String host;

    public AssinaturaDigital() {
        super();
    }

    public AssinaturaDigital(Integer idLicencaOuPortaria,
                             Date dataEmissao,
                             String numeroProcesso,
                             TipoEmpreendimento tipoEmpreendimento,
                             Integer idTipoProcesso,
                             String tipoProcesso,
                             TipoDocumentoAssinaturaDigital tipoDocumentoAssinaturaDigital,
                             String numeroDocumento,
                             Integer idRequerente,
                             String nomeRequerente,
                             Integer processoId,
                             Integer pessoaProcessoLicencaId){

        this.idLicencaOuPortaria = idLicencaOuPortaria;
        this.pessoaProcessoLicencaId = pessoaProcessoLicencaId;

        this.numeroProcesso = numeroProcesso;
        this.numeroDocumento = numeroDocumento;
        this.dataEmissao = dataEmissao;

        this.requerente = new PessoaFisica();
        this.requerente.setId(idRequerente);
        this.requerente.setNomePessoa(nomeRequerente);
        this.tipoDocumentoAssinaturaDigital = tipoDocumentoAssinaturaDigital;


        if(TipoDocumentoAssinaturaDigital.LICENCA.equals(tipoDocumentoAssinaturaDigital)){
            assinaturaDigitalLicenca = new AssinaturaDigitalLicenca();
            assinaturaDigitalLicenca.setLicenca(new Licenca());
            assinaturaDigitalLicenca.getLicenca().setId(idLicencaOuPortaria);
            assinaturaDigitalLicenca.setTipoEmpreendimento(tipoEmpreendimento); //só tem na licenca

            assinaturaDigitalLicenca.getLicenca().setProcesso(new Processo());
            assinaturaDigitalLicenca.getLicenca().getProcesso().setId(processoId);
            assinaturaDigitalLicenca.getLicenca().getProcesso().setTipoProcesso(new TipoProcesso());
            assinaturaDigitalLicenca.getLicenca().getProcesso().getTipoProcesso().setId(idTipoProcesso);
            assinaturaDigitalLicenca.getLicenca().getProcesso().getTipoProcesso().setNome(tipoProcesso);

        }else{
            assinaturaDigitalPortariaOutorga = new AssinaturaDigitalPortariaOutorga();
            assinaturaDigitalPortariaOutorga.setPortariaOutorga(new PortariaOutorga());
            assinaturaDigitalPortariaOutorga.getPortariaOutorga().setId(idLicencaOuPortaria);
            assinaturaDigitalPortariaOutorga.getPortariaOutorga().setOutorga(new Outorga());
            assinaturaDigitalPortariaOutorga.getPortariaOutorga().getOutorga().setId(processoId);

            assinaturaDigitalPortariaOutorga.setTipoProcessoAdministrativo(new TipoProcessoAdministrativo());
            assinaturaDigitalPortariaOutorga.getTipoProcessoAdministrativo().setId(idTipoProcesso);
            assinaturaDigitalPortariaOutorga.getTipoProcessoAdministrativo().setNome(tipoProcesso);

        }

    }

    public String getNumeroProcesso() {
        return numeroProcesso;
    }

    public void setNumeroProcesso(String numeroProcesso) {
        this.numeroProcesso = numeroProcesso;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public Pessoa getRequerente() {
        return requerente;
    }

    public void setRequerente(Pessoa requerente) {
        this.requerente = requerente;
    }

    public Date getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(Date dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public Date getDataAssinatura() {
        return dataAssinatura;
    }

    public void setDataAssinatura(Date dataAssinatura) {
        this.dataAssinatura = dataAssinatura;
    }

    public TipoDocumentoAssinaturaDigital getTipoDocumentoAssinaturaDigital() {
        return tipoDocumentoAssinaturaDigital;
    }

    public void setTipoDocumentoAssinaturaDigital(TipoDocumentoAssinaturaDigital tipoDocumentoAssinaturaDigital) {
        this.tipoDocumentoAssinaturaDigital = tipoDocumentoAssinaturaDigital;
    }

    public String getCaminhoArquivoNaoAssinado() {
        return caminhoArquivoNaoAssinado;
    }

    public void setCaminhoArquivoNaoAssinado(String caminhoArquivoNaoAssinado) {
        this.caminhoArquivoNaoAssinado = caminhoArquivoNaoAssinado;
    }

    public Integer getIdLicencaOuPortaria() {
        return idLicencaOuPortaria;
    }

    public void setIdLicencaOuPortaria(Integer idLicencaOuPortaria) {
        this.idLicencaOuPortaria = idLicencaOuPortaria;
    }

    public AssinaturaDigitalPortariaOutorga getAssinaturaDigitalPortariaOutorga() {
        return assinaturaDigitalPortariaOutorga;
    }

    public void setAssinaturaDigitalPortariaOutorga(AssinaturaDigitalPortariaOutorga assinaturaDigitalPortariaOutorga) {
        this.assinaturaDigitalPortariaOutorga = assinaturaDigitalPortariaOutorga;
    }

    public AssinaturaDigitalLicenca getAssinaturaDigitalLicenca() {
        return assinaturaDigitalLicenca;
    }

    public void setAssinaturaDigitalLicenca(AssinaturaDigitalLicenca assinaturaDigitalLicenca) {
        this.assinaturaDigitalLicenca = assinaturaDigitalLicenca;
    }

    public Integer getPessoaProcessoLicencaId() {
        return pessoaProcessoLicencaId;
    }

    public void setPessoaProcessoLicencaId(Integer pessoaProcessoLicencaId) {
        this.pessoaProcessoLicencaId = pessoaProcessoLicencaId;
    }

    public Pessoa getTecnicoResponsavel() {
        return tecnicoResponsavel;
    }

    public void setTecnicoResponsavel(Pessoa tecnicoResponsavel) {
        this.tecnicoResponsavel = tecnicoResponsavel;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }
}

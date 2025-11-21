package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.imasul.siriema.domain.TipoDocumentoAssinaturaDigital;
import br.gov.ms.imasul.siriema.entity.TipoEmpreendimento;
import br.gov.ms.sgi.crud.entity.BaseWrapper;

import java.util.Date;

public class AssinaturaDigitalWrapper extends BaseWrapper {

    private Integer id;
    private Date dataEmissao;
    private String numeroProcesso;
    private TipoEmpreendimento tipoEmpreendimento;
    private Integer idTipoProcesso;
    private String tipoProcesso;
    private TipoDocumentoAssinaturaDigital tipoDocumento;
    private String numeroDocumento;
    private Integer idRequerente;
    private String nomeRequerente;

    private boolean selected;
    private byte [] arquivoLicenca;

    public AssinaturaDigitalWrapper() {
    }

    public AssinaturaDigitalWrapper(Integer id, Date dataEmissao, String numeroProcesso, TipoEmpreendimento tipoEmpreendimento, Integer idTipoProcesso, String tipoProcesso, TipoDocumentoAssinaturaDigital tipoDocumento, String numeroDocumento, Integer idRequerente, String nomeRequerente, boolean selected, byte[] arquivoLicenca) {
        this.id = id;
        this.dataEmissao = dataEmissao;
        this.numeroProcesso = numeroProcesso;
        this.tipoEmpreendimento = tipoEmpreendimento;
        this.idTipoProcesso = idTipoProcesso;
        this.tipoProcesso = tipoProcesso;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.idRequerente = idRequerente;
        this.nomeRequerente = nomeRequerente;
        this.selected = selected;
        this.arquivoLicenca = arquivoLicenca;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(Date dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public String getNumeroProcesso() {
        return numeroProcesso;
    }

    public void setNumeroProcesso(String numeroProcesso) {
        this.numeroProcesso = numeroProcesso;
    }

    public TipoEmpreendimento getTipoEmpreendimento() {
        return tipoEmpreendimento;
    }

    public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
        this.tipoEmpreendimento = tipoEmpreendimento;
    }

    public Integer getIdTipoProcesso() {
        return idTipoProcesso;
    }

    public void setIdTipoProcesso(Integer idTipoProcesso) {
        this.idTipoProcesso = idTipoProcesso;
    }

    public String getTipoProcesso() {
        return tipoProcesso;
    }

    public void setTipoProcesso(String tipoProcesso) {
        this.tipoProcesso = tipoProcesso;
    }

    public TipoDocumentoAssinaturaDigital getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumentoAssinaturaDigital tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public Integer getIdRequerente() {
        return idRequerente;
    }

    public void setIdRequerente(Integer idRequerente) {
        this.idRequerente = idRequerente;
    }

    public String getNomeRequerente() {
        return nomeRequerente;
    }

    public void setNomeRequerente(String nomeRequerente) {
        this.nomeRequerente = nomeRequerente;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public byte[] getArquivoLicenca() {
        return arquivoLicenca;
    }

    public void setArquivoLicenca(byte[] arquivoLicenca) {
        this.arquivoLicenca = arquivoLicenca;
    }
}

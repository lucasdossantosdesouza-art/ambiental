package br.gov.ms.imasul.siriema.wrapper;

import br.gov.ms.imasul.siriema.domain.CodigoDocumentoTCRAE;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativo;

import java.util.Date;

public class ProcessoAdministrativoDocumentoWrapper {

    private ProcessoAdministrativo processoAdministrativo;
    private Documento documento;
    private Pessoa pessoa;
    private Date dataCriacao;
    private String arquivo;
    private CodigoDocumentoTCRAE codigoDocumentoTCRAE;

    public ProcessoAdministrativoDocumentoWrapper() {
    }

    public ProcessoAdministrativoDocumentoWrapper(ProcessoAdministrativo processoAdministrativo, Documento documento, Date dataCriacao, String arquivo, CodigoDocumentoTCRAE codigoDocumentoTCRAE) {
        this.processoAdministrativo = processoAdministrativo;
        this.documento = documento;
        this.dataCriacao = dataCriacao;
        this.arquivo = arquivo;
        this.codigoDocumentoTCRAE = codigoDocumentoTCRAE;
    }

    public ProcessoAdministrativo getProcessoAdministrativo() {
        return processoAdministrativo;
    }

    public void setProcessoAdministrativo(ProcessoAdministrativo processoAdministrativo) {
        this.processoAdministrativo = processoAdministrativo;
    }

    public Documento getDocumento() {
        return documento;
    }

    public void setDocumento(Documento documento) {
        this.documento = documento;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getArquivo() {
        return arquivo;
    }

    public void setArquivo(String arquivo) {
        this.arquivo = arquivo;
    }

    public CodigoDocumentoTCRAE getCodigoDocumentoTCRAE() {
        return codigoDocumentoTCRAE;
    }

    public void setCodigoDocumentoTCRAE(CodigoDocumentoTCRAE codigoDocumentoTCRAE) {
        this.codigoDocumentoTCRAE = codigoDocumentoTCRAE;
    }
}

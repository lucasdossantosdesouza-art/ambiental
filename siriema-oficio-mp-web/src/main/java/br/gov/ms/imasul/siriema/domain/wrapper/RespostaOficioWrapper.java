package br.gov.ms.imasul.siriema.domain.wrapper;


import java.util.Date;

public class RespostaOficioWrapper {

    private String arquivo;
    private String nomeTecnicoAprovacao;
    private Date dataAprovacao;

    public RespostaOficioWrapper() {
    }

    public RespostaOficioWrapper(String arquivo, String nomeTecnicoAprovacao, Date dataAprovacao) {
        this.arquivo = arquivo;
        this.nomeTecnicoAprovacao = nomeTecnicoAprovacao;
        this.dataAprovacao = dataAprovacao;
    }

    public String getArquivo() {
        return arquivo;
    }

    public void setArquivo(String arquivo) {
        this.arquivo = arquivo;
    }

    public String getNomeTecnicoAprovacao() {
        return nomeTecnicoAprovacao;
    }

    public void setNomeTecnicoAprovacao(String nomeTecnicoAprovacao) {
        this.nomeTecnicoAprovacao = nomeTecnicoAprovacao;
    }

    public Date getDataAprovacao() {
        return dataAprovacao;
    }

    public void setDataAprovacao(Date dataAprovacao) {
        this.dataAprovacao = dataAprovacao;
    }
}

package br.gov.ms.imasul.siriema.domain.wrapper;


import br.gov.ms.imasul.siriema.domain.SituacaoTramitacao;
import br.gov.ms.imasul.siriema.domain.TipoTramitacao;

import java.util.Date;

public class DadosTramitacaoWrapper {

    private String siglaSetor;
    private String nomeEtapa;
    private String nomeTecnico;
    private String comentario;
    private Date dataCriacao;
    private Date dataAceite;
    private Boolean parecerPublico;
    private TipoTramitacao tipoTramitacao;
    private SituacaoTramitacao situacaoTramitacao;
    private DadosTramitacaoWrapper tramitacaoAntecessora;

    public DadosTramitacaoWrapper() {
    }

    public DadosTramitacaoWrapper(String siglaSetor, String nomeEtapa, String nomeTecnico, String comentario,
                                  Date dataCriacao, TipoTramitacao tipoTramitacao, SituacaoTramitacao situacaoTramitacao,
                                  DadosTramitacaoWrapper tramitacaoAntecessora) {
        this.siglaSetor = siglaSetor;
        this.nomeEtapa = nomeEtapa;
        this.nomeTecnico = nomeTecnico;
        this.comentario = comentario;
        this.dataCriacao = dataCriacao;
        this.tipoTramitacao = tipoTramitacao;
        this.situacaoTramitacao = situacaoTramitacao;
        this.tramitacaoAntecessora = tramitacaoAntecessora;
    }

    public String getSiglaSetor() {
        return siglaSetor;
    }

    public void setSiglaSetor(String siglaSetor) {
        this.siglaSetor = siglaSetor;
    }

    public String getNomeEtapa() {
        return nomeEtapa;
    }

    public void setNomeEtapa(String nomeEtapa) {
        this.nomeEtapa = nomeEtapa;
    }

    public String getNomeTecnico() {
        return nomeTecnico;
    }

    public void setNomeTecnico(String nomeTecnico) {
        this.nomeTecnico = nomeTecnico;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Date getDataAceite() {
        return dataAceite;
    }

    public Boolean getParecerPublico() {
        return parecerPublico;
    }

    public void setParecerPublico(Boolean parecerPublico) {
        this.parecerPublico = parecerPublico;
    }

    public void setDataAceite(Date dataAceite) {
        this.dataAceite = dataAceite;
    }

    public TipoTramitacao getTipoTramitacao() {
        return tipoTramitacao;
    }

    public void setTipoTramitacao(TipoTramitacao tipoTramitacao) {
        this.tipoTramitacao = tipoTramitacao;
    }

    public SituacaoTramitacao getSituacaoTramitacao() {
        return situacaoTramitacao;
    }

    public void setSituacaoTramitacao(SituacaoTramitacao situacaoTramitacao) {
        this.situacaoTramitacao = situacaoTramitacao;
    }

    public DadosTramitacaoWrapper getTramitacaoAntecessora() {
        return tramitacaoAntecessora;
    }

    public void setTramitacaoAntecessora(DadosTramitacaoWrapper tramitacaoAntecessora) {
        this.tramitacaoAntecessora = tramitacaoAntecessora;
    }
}

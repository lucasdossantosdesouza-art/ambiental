package br.gov.ms.imasul.siriema.domain.wrapper;

public class TramitacaoSolicitacaoServicoWrapper {

    private Integer idSolicitacaoServicoTramitada;
    private Integer idCentroInformacao;
    private Integer idTecnicoTramitacao;
    private Integer idEtapa;
    private String observacao;
    private Boolean parecerPublico;
    private String arquivoResposta;
    private Integer idTecnicoResposta;

    public TramitacaoSolicitacaoServicoWrapper() {
    }

    public TramitacaoSolicitacaoServicoWrapper(Integer idSolicitacaoTramitada, Integer idCentroInformacao, Integer idTecnicoTramitacao, Integer idEtapa, String observacao, Boolean parecerPublico, String arquivoResposta, Integer idTecnicoResposta) {
        this.idSolicitacaoServicoTramitada = idSolicitacaoTramitada;
        this.idCentroInformacao = idCentroInformacao;
        this.idTecnicoTramitacao = idTecnicoTramitacao;
        this.idEtapa = idEtapa;
        this.observacao = observacao;
        this.parecerPublico = parecerPublico;
        this.arquivoResposta = arquivoResposta;
        this.idTecnicoResposta = idTecnicoResposta;
    }

    public TramitacaoSolicitacaoServicoWrapper(Integer idSolicitacaoTramitada, Integer idCentroInformacao, Integer idTecnicoTramitacao, Integer idEtapa, String observacao, Boolean parecerPublico) {
        this.idSolicitacaoServicoTramitada = idSolicitacaoTramitada;
        this.idCentroInformacao = idCentroInformacao;
        this.idTecnicoTramitacao = idTecnicoTramitacao;
        this.idEtapa = idEtapa;
        this.observacao = observacao;
        this.parecerPublico = parecerPublico;
    }

    public TramitacaoSolicitacaoServicoWrapper(Integer idSolicitacaoTramitada, Integer idCentroInformacao,
                                               Integer idTecnicoTramitacao, String observacao) {
        this.idSolicitacaoServicoTramitada = idSolicitacaoTramitada;
        this.idCentroInformacao = idCentroInformacao;
        this.idTecnicoTramitacao = idTecnicoTramitacao;
        this.observacao = observacao;
    }

    public TramitacaoSolicitacaoServicoWrapper(Integer idSolicitacaoTramitada, Integer idTecnicoTramitacao, String comentario, Boolean parecerPublico) {
        this.idSolicitacaoServicoTramitada = idSolicitacaoTramitada;
        this.idTecnicoTramitacao = idTecnicoTramitacao;
        this.observacao = comentario;
        this.parecerPublico = parecerPublico;
    }


    public TramitacaoSolicitacaoServicoWrapper(Integer idSolicitacaoTramitada, Integer idTecnicoTramitacao) {
        this.idSolicitacaoServicoTramitada = idSolicitacaoTramitada;
        this.idTecnicoTramitacao = idTecnicoTramitacao;
    }

    public Integer getIdSolicitacaoServicoTramitada() {
        return idSolicitacaoServicoTramitada;
    }

    public void setIdSolicitacaoServicoTramitada(Integer idSolicitacaoServicoTramitada) {
        this.idSolicitacaoServicoTramitada = idSolicitacaoServicoTramitada;
    }

    public Integer getIdCentroInformacao() {
        return idCentroInformacao;
    }

    public void setIdCentroInformacao(Integer idCentroInformacao) {
        this.idCentroInformacao = idCentroInformacao;
    }

    public Integer getIdTecnicoTramitacao() {
        return idTecnicoTramitacao;
    }

    public void setIdTecnicoTramitacao(Integer idTecnicoTramitacao) {
        this.idTecnicoTramitacao = idTecnicoTramitacao;
    }

    public Integer getIdEtapa() {
        return idEtapa;
    }

    public void setIdEtapa(Integer idEtapa) {
        this.idEtapa = idEtapa;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Boolean getParecerPublico() {
        return parecerPublico;
    }

    public void setParecerPublico(Boolean parecerPublico) {
        this.parecerPublico = parecerPublico;
    }

    public String getArquivoResposta() {
        return arquivoResposta;
    }

    public void setArquivoResposta(String arquivoResposta) {
        this.arquivoResposta = arquivoResposta;
    }

    public Integer getIdTecnicoResposta() {
        return idTecnicoResposta;
    }

    public void setIdTecnicoResposta(Integer idTecnicoResposta) {
        this.idTecnicoResposta = idTecnicoResposta;
    }
}

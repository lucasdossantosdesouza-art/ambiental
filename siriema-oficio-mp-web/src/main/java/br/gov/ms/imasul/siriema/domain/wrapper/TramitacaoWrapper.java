package br.gov.ms.imasul.siriema.domain.wrapper;

public class TramitacaoWrapper {

    private Integer idOficioTramitado;
    private Integer idCentroInformacao;
    private Integer idTecnicoTramitacao;
    private Integer idEtapa;
    private String observacao;
    private Boolean parecerPublico;
    private String arquivoResposta;
    private Integer idTecnicoResposta;

    public TramitacaoWrapper() {
    }

    public TramitacaoWrapper(Integer idOficioTramitado, Integer idCentroInformacao, Integer idTecnicoTramitacao, Integer idEtapa, String observacao, Boolean parecerPublico, String arquivoResposta, Integer idTecnicoResposta) {
        this.idOficioTramitado = idOficioTramitado;
        this.idCentroInformacao = idCentroInformacao;
        this.idTecnicoTramitacao = idTecnicoTramitacao;
        this.idEtapa = idEtapa;
        this.observacao = observacao;
        this.parecerPublico = parecerPublico;
        this.arquivoResposta = arquivoResposta;
        this.idTecnicoResposta = idTecnicoResposta;
    }

    public TramitacaoWrapper(Integer idOficioTramitado, Integer idCentroInformacao, Integer idTecnicoTramitacao, Integer idEtapa, String observacao, Boolean parecerPublico) {
        this.idOficioTramitado = idOficioTramitado;
        this.idCentroInformacao = idCentroInformacao;
        this.idTecnicoTramitacao = idTecnicoTramitacao;
        this.idEtapa = idEtapa;
        this.observacao = observacao;
        this.parecerPublico = parecerPublico;
    }

    public TramitacaoWrapper(Integer idOficioTramitado, Integer idCentroInformacao,
                             Integer idTecnicoTramitacao, String observacao) {
        this.idOficioTramitado = idOficioTramitado;
        this.idCentroInformacao = idCentroInformacao;
        this.idTecnicoTramitacao = idTecnicoTramitacao;
        this.observacao = observacao;
    }

    public TramitacaoWrapper(Integer idOficioTramitado, Integer idTecnicoTramitacao, String comentario, Boolean parecerPublico) {
        this.idOficioTramitado = idOficioTramitado;
        this.idTecnicoTramitacao = idTecnicoTramitacao;
        this.observacao = comentario;
        this.parecerPublico = parecerPublico;
    }


    public TramitacaoWrapper(Integer idOficioTramitado, Integer idTecnicoTramitacao) {
        this.idOficioTramitado = idOficioTramitado;
        this.idTecnicoTramitacao = idTecnicoTramitacao;
    }

    public Integer getIdOficioTramitado() {
        return idOficioTramitado;
    }

    public void setIdOficioTramitado(Integer idOficioTramitado) {
        this.idOficioTramitado = idOficioTramitado;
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

package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CARRequestDTO {

    private String hashBlockchain;

    private Integer id;

    private Boolean possuiAtividadeAnteriorMarco;

    private Boolean aderirPrograma;

    private Integer passoAtual;

    private String codSegurancaTitulo;

    private Boolean possuiRLEmOutroImovelCondominio;

    private ImovelRequestDTO imovel;

    private List<DocumentoTecnicoCarRequestDTO> documentosTecnicoCar;

    @Enumerated(EnumType.ORDINAL)
    private SituacaoCar situacaoCar;

    @Enumerated(EnumType.ORDINAL)
    private SituacaoPagamentoCar situacaoPagamento;

    private PessoaRequestDTO pessoaCadastrante;

    private String arquivoGeorreferenciamento;

    private Projecao projecaoGeorreferenciamento;

    private RegularizacaoPassivoApp regularizacaoPassivoApp;

    private RegularizacaoPassivoRL regularizacaoPassivoRL;

    private PessoaRequestDTO responsavelAprovacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataAprovacao;

    private SobreposicaoAreaImovel sobreposicaoAreaImovel;

    private Boolean possuiTituloCotaReservaLegal;

    @Enumerated(EnumType.ORDINAL)
    private MetodoRecuperacaoAreaRestauracao metodoRecuperacaoAreaRestauracao;

    private TermoAjusteConduta termoAjusteConduta;

    private Boolean sobrePosicaoAreaTotal;

    private String reciboCarNacional;

    private Boolean aceitoTermoAdesaoPRA;

    private String codigoSeguranca;

    private ConfiguracaoCobrancaCAR configuracaoCobrancaCAR;

    private String centroide;

    private Double areaTotalApp;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataRetornoSicar;

    private Integer prazoVigenciaTCRAE;

    @Enumerated(EnumType.ORDINAL)
    private TipoTemporariedadeTCRAE temporariedadeTCRAE;

    @Enumerated(EnumType.ORDINAL)
    private RegimeDeUso regimeDeUso;

    @Enumerated(EnumType.ORDINAL)
    private CondicaoAnaliseSicar condicaoAnaliseSicar;

    private Boolean solicitacaoDeCancelamentoDeferida;

    private Boolean mostrarSaldoCotasCRAE;

    private Integer numeroTituloCotas;

    private Boolean bloqueadoEdicao;

    private String origemBloqueio;

    private PessoaRequestDTO tecnicoBloqueioEdicao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataBloqueioEdicao;

    private Double RegimeUsoarea = 0.0d;

    private Boolean possuiMultasEmAberto;

    private Boolean existeTermoAjusteConduta;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataHoraSuspensao;

    private List<DocumentoReservaLegalAprovadaRequestDTO> documentoReservaLegalAprovadas = new ArrayList<DocumentoReservaLegalAprovadaRequestDTO>();

    private List<DocumentoPropriedadeImovelRequestDTO> documentoPropriedadeImoveis = new ArrayList<DocumentoPropriedadeImovelRequestDTO>();

    private List<DocumentoComprobatorioCarRequestDTO> documentoComprobatorioCares = new ArrayList<DocumentoComprobatorioCarRequestDTO>();

    private List<AreaImovelRequestDTO> areaImoveis = new ArrayList<AreaImovelRequestDTO>();

    private List<AlternativaCompensacaoCarRequestDTO> alternativasCompensacaoCar = new ArrayList<AlternativaCompensacaoCarRequestDTO>();

    private List<PassivoInfracaoCarRequestDTO> passivoInfracaoCares = new ArrayList<PassivoInfracaoCarRequestDTO>();

    private List<ProcessoReservaLegalAndamentoCARRequestDTO> processosReservaLegalAndamentoCAR = new ArrayList<ProcessoReservaLegalAndamentoCARRequestDTO>();

    private List<PradeCarRequestDTO> pradeCares = new ArrayList<PradeCarRequestDTO>();

    private List<ConflitoPerimetroCarRequestDTO> conflitoPerimetroCars = new ArrayList<ConflitoPerimetroCarRequestDTO>();

    private List<TituloCotaReservaLegalRequestDTO> titulosCotaReservaLegal = new ArrayList<TituloCotaReservaLegalRequestDTO>();


    public String getHashBlockchain() {
        return hashBlockchain;
    }

    public void setHashBlockchain(String hashBlockchain) {
        this.hashBlockchain = hashBlockchain;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Boolean getPossuiAtividadeAnteriorMarco() {
        return possuiAtividadeAnteriorMarco;
    }

    public void setPossuiAtividadeAnteriorMarco(Boolean possuiAtividadeAnteriorMarco) {
        this.possuiAtividadeAnteriorMarco = possuiAtividadeAnteriorMarco;
    }

    public Boolean getAderirPrograma() {
        return aderirPrograma;
    }

    public void setAderirPrograma(Boolean aderirPrograma) {
        this.aderirPrograma = aderirPrograma;
    }

    public Integer getPassoAtual() {
        return passoAtual;
    }

    public void setPassoAtual(Integer passoAtual) {
        this.passoAtual = passoAtual;
    }

    public String getCodSegurancaTitulo() {
        return codSegurancaTitulo;
    }

    public void setCodSegurancaTitulo(String codSegurancaTitulo) {
        this.codSegurancaTitulo = codSegurancaTitulo;
    }

    public Boolean getPossuiRLEmOutroImovelCondominio() {
        return possuiRLEmOutroImovelCondominio;
    }

    public void setPossuiRLEmOutroImovelCondominio(Boolean possuiRLEmOutroImovelCondominio) {
        this.possuiRLEmOutroImovelCondominio = possuiRLEmOutroImovelCondominio;
    }

    public ImovelRequestDTO getImovel() {
        return imovel;
    }

    public void setImovel(ImovelRequestDTO imovel) {
        this.imovel = imovel;
    }

    public List<DocumentoTecnicoCarRequestDTO> getDocumentosTecnicoCar() {
        return documentosTecnicoCar;
    }

    public void setDocumentosTecnicoCar(List<DocumentoTecnicoCarRequestDTO> documentosTecnicoCar) {
        this.documentosTecnicoCar = documentosTecnicoCar;
    }

    public SituacaoCar getSituacaoCar() {
        return situacaoCar;
    }

    public void setSituacaoCar(SituacaoCar situacaoCar) {
        this.situacaoCar = situacaoCar;
    }

    public SituacaoPagamentoCar getSituacaoPagamento() {
        return situacaoPagamento;
    }

    public void setSituacaoPagamento(SituacaoPagamentoCar situacaoPagamento) {
        this.situacaoPagamento = situacaoPagamento;
    }

    public PessoaRequestDTO getPessoaCadastrante() {
        return pessoaCadastrante;
    }

    public void setPessoaCadastrante(PessoaRequestDTO pessoaCadastrante) {
        this.pessoaCadastrante = pessoaCadastrante;
    }

    public String getArquivoGeorreferenciamento() {
        return arquivoGeorreferenciamento;
    }

    public void setArquivoGeorreferenciamento(String arquivoGeorreferenciamento) {
        this.arquivoGeorreferenciamento = arquivoGeorreferenciamento;
    }

    public Projecao getProjecaoGeorreferenciamento() {
        return projecaoGeorreferenciamento;
    }

    public void setProjecaoGeorreferenciamento(Projecao projecaoGeorreferenciamento) {
        this.projecaoGeorreferenciamento = projecaoGeorreferenciamento;
    }

    public RegularizacaoPassivoApp getRegularizacaoPassivoApp() {
        return regularizacaoPassivoApp;
    }

    public void setRegularizacaoPassivoApp(RegularizacaoPassivoApp regularizacaoPassivoApp) {
        this.regularizacaoPassivoApp = regularizacaoPassivoApp;
    }

    public RegularizacaoPassivoRL getRegularizacaoPassivoRL() {
        return regularizacaoPassivoRL;
    }

    public void setRegularizacaoPassivoRL(RegularizacaoPassivoRL regularizacaoPassivoRL) {
        this.regularizacaoPassivoRL = regularizacaoPassivoRL;
    }

    public PessoaRequestDTO getResponsavelAprovacao() {
        return responsavelAprovacao;
    }

    public void setResponsavelAprovacao(PessoaRequestDTO responsavelAprovacao) {
        this.responsavelAprovacao = responsavelAprovacao;
    }

    public Date getDataAprovacao() {
        return dataAprovacao;
    }

    public void setDataAprovacao(Date dataAprovacao) {
        this.dataAprovacao = dataAprovacao;
    }

    public SobreposicaoAreaImovel getSobreposicaoAreaImovel() {
        return sobreposicaoAreaImovel;
    }

    public void setSobreposicaoAreaImovel(SobreposicaoAreaImovel sobreposicaoAreaImovel) {
        this.sobreposicaoAreaImovel = sobreposicaoAreaImovel;
    }

    public Boolean getPossuiTituloCotaReservaLegal() {
        return possuiTituloCotaReservaLegal;
    }

    public void setPossuiTituloCotaReservaLegal(Boolean possuiTituloCotaReservaLegal) {
        this.possuiTituloCotaReservaLegal = possuiTituloCotaReservaLegal;
    }

    public MetodoRecuperacaoAreaRestauracao getMetodoRecuperacaoAreaRestauracao() {
        return metodoRecuperacaoAreaRestauracao;
    }

    public void setMetodoRecuperacaoAreaRestauracao(MetodoRecuperacaoAreaRestauracao metodoRecuperacaoAreaRestauracao) {
        this.metodoRecuperacaoAreaRestauracao = metodoRecuperacaoAreaRestauracao;
    }

    public TermoAjusteConduta getTermoAjusteConduta() {
        return termoAjusteConduta;
    }

    public void setTermoAjusteConduta(TermoAjusteConduta termoAjusteConduta) {
        this.termoAjusteConduta = termoAjusteConduta;
    }

    public Boolean getSobrePosicaoAreaTotal() {
        return sobrePosicaoAreaTotal;
    }

    public void setSobrePosicaoAreaTotal(Boolean sobrePosicaoAreaTotal) {
        this.sobrePosicaoAreaTotal = sobrePosicaoAreaTotal;
    }

    public String getReciboCarNacional() {
        return reciboCarNacional;
    }

    public void setReciboCarNacional(String reciboCarNacional) {
        this.reciboCarNacional = reciboCarNacional;
    }

    public Boolean getAceitoTermoAdesaoPRA() {
        return aceitoTermoAdesaoPRA;
    }

    public void setAceitoTermoAdesaoPRA(Boolean aceitoTermoAdesaoPRA) {
        this.aceitoTermoAdesaoPRA = aceitoTermoAdesaoPRA;
    }

    public String getCodigoSeguranca() {
        return codigoSeguranca;
    }

    public void setCodigoSeguranca(String codigoSeguranca) {
        this.codigoSeguranca = codigoSeguranca;
    }

    public ConfiguracaoCobrancaCAR getConfiguracaoCobrancaCAR() {
        return configuracaoCobrancaCAR;
    }

    public void setConfiguracaoCobrancaCAR(ConfiguracaoCobrancaCAR configuracaoCobrancaCAR) {
        this.configuracaoCobrancaCAR = configuracaoCobrancaCAR;
    }

    public String getCentroide() {
        return centroide;
    }

    public void setCentroide(String centroide) {
        this.centroide = centroide;
    }

    public Double getAreaTotalApp() {
        return areaTotalApp;
    }

    public void setAreaTotalApp(Double areaTotalApp) {
        this.areaTotalApp = areaTotalApp;
    }

    public Date getDataRetornoSicar() {
        return dataRetornoSicar;
    }

    public void setDataRetornoSicar(Date dataRetornoSicar) {
        this.dataRetornoSicar = dataRetornoSicar;
    }

    public Integer getPrazoVigenciaTCRAE() {
        return prazoVigenciaTCRAE;
    }

    public void setPrazoVigenciaTCRAE(Integer prazoVigenciaTCRAE) {
        this.prazoVigenciaTCRAE = prazoVigenciaTCRAE;
    }

    public TipoTemporariedadeTCRAE getTemporariedadeTCRAE() {
        return temporariedadeTCRAE;
    }

    public void setTemporariedadeTCRAE(TipoTemporariedadeTCRAE temporariedadeTCRAE) {
        this.temporariedadeTCRAE = temporariedadeTCRAE;
    }

    public RegimeDeUso getRegimeDeUso() {
        return regimeDeUso;
    }

    public void setRegimeDeUso(RegimeDeUso regimeDeUso) {
        this.regimeDeUso = regimeDeUso;
    }

    public CondicaoAnaliseSicar getCondicaoAnaliseSicar() {
        return condicaoAnaliseSicar;
    }

    public void setCondicaoAnaliseSicar(CondicaoAnaliseSicar condicaoAnaliseSicar) {
        this.condicaoAnaliseSicar = condicaoAnaliseSicar;
    }

    public Boolean getSolicitacaoDeCancelamentoDeferida() {
        return solicitacaoDeCancelamentoDeferida;
    }

    public void setSolicitacaoDeCancelamentoDeferida(Boolean solicitacaoDeCancelamentoDeferida) {
        this.solicitacaoDeCancelamentoDeferida = solicitacaoDeCancelamentoDeferida;
    }

    public Boolean getMostrarSaldoCotasCRAE() {
        return mostrarSaldoCotasCRAE;
    }

    public void setMostrarSaldoCotasCRAE(Boolean mostrarSaldoCotasCRAE) {
        this.mostrarSaldoCotasCRAE = mostrarSaldoCotasCRAE;
    }

    public Integer getNumeroTituloCotas() {
        return numeroTituloCotas;
    }

    public void setNumeroTituloCotas(Integer numeroTituloCotas) {
        this.numeroTituloCotas = numeroTituloCotas;
    }

    public Boolean getBloqueadoEdicao() {
        return bloqueadoEdicao;
    }

    public void setBloqueadoEdicao(Boolean bloqueadoEdicao) {
        this.bloqueadoEdicao = bloqueadoEdicao;
    }

    public String getOrigemBloqueio() {
        return origemBloqueio;
    }

    public void setOrigemBloqueio(String origemBloqueio) {
        this.origemBloqueio = origemBloqueio;
    }

    public PessoaRequestDTO getTecnicoBloqueioEdicao() {
        return tecnicoBloqueioEdicao;
    }

    public void setTecnicoBloqueioEdicao(PessoaRequestDTO tecnicoBloqueioEdicao) {
        this.tecnicoBloqueioEdicao = tecnicoBloqueioEdicao;
    }

    public Date getDataBloqueioEdicao() {
        return dataBloqueioEdicao;
    }

    public void setDataBloqueioEdicao(Date dataBloqueioEdicao) {
        this.dataBloqueioEdicao = dataBloqueioEdicao;
    }

    public Double getRegimeUsoarea() {
        return RegimeUsoarea;
    }

    public void setRegimeUsoarea(Double regimeUsoarea) {
        RegimeUsoarea = regimeUsoarea;
    }

    public Boolean getPossuiMultasEmAberto() {
        return possuiMultasEmAberto;
    }

    public void setPossuiMultasEmAberto(Boolean possuiMultasEmAberto) {
        this.possuiMultasEmAberto = possuiMultasEmAberto;
    }

    public Boolean getExisteTermoAjusteConduta() {
        return existeTermoAjusteConduta;
    }

    public void setExisteTermoAjusteConduta(Boolean existeTermoAjusteConduta) {
        this.existeTermoAjusteConduta = existeTermoAjusteConduta;
    }

    public Date getDataHoraSuspensao() {
        return dataHoraSuspensao;
    }

    public void setDataHoraSuspensao(Date dataHoraSuspensao) {
        this.dataHoraSuspensao = dataHoraSuspensao;
    }

    public List<DocumentoReservaLegalAprovadaRequestDTO> getDocumentoReservaLegalAprovadas() {
        return documentoReservaLegalAprovadas;
    }

    public void setDocumentoReservaLegalAprovadas(List<DocumentoReservaLegalAprovadaRequestDTO> documentoReservaLegalAprovadas) {
        this.documentoReservaLegalAprovadas = documentoReservaLegalAprovadas;
    }

    public List<DocumentoComprobatorioCarRequestDTO> getDocumentoComprobatorioCares() {
        return documentoComprobatorioCares;
    }

    public void setDocumentoComprobatorioCares(List<DocumentoComprobatorioCarRequestDTO> documentoComprobatorioCares) {
        this.documentoComprobatorioCares = documentoComprobatorioCares;
    }

    public List<AreaImovelRequestDTO> getAreaImoveis() {
        return areaImoveis;
    }

    public void setAreaImoveis(List<AreaImovelRequestDTO> areaImoveis) {
        this.areaImoveis = areaImoveis;
    }

    public List<AlternativaCompensacaoCarRequestDTO> getAlternativasCompensacaoCar() {
        return alternativasCompensacaoCar;
    }

    public void setAlternativasCompensacaoCar(List<AlternativaCompensacaoCarRequestDTO> alternativasCompensacaoCar) {
        this.alternativasCompensacaoCar = alternativasCompensacaoCar;
    }

    public List<PassivoInfracaoCarRequestDTO> getPassivoInfracaoCares() {
        return passivoInfracaoCares;
    }

    public void setPassivoInfracaoCares(List<PassivoInfracaoCarRequestDTO> passivoInfracaoCares) {
        this.passivoInfracaoCares = passivoInfracaoCares;
    }

    public List<ProcessoReservaLegalAndamentoCARRequestDTO> getProcessosReservaLegalAndamentoCAR() {
        return processosReservaLegalAndamentoCAR;
    }

    public void setProcessosReservaLegalAndamentoCAR(List<ProcessoReservaLegalAndamentoCARRequestDTO> processosReservaLegalAndamentoCAR) {
        this.processosReservaLegalAndamentoCAR = processosReservaLegalAndamentoCAR;
    }

    public List<PradeCarRequestDTO> getPradeCares() {
        return pradeCares;
    }

    public void setPradeCares(List<PradeCarRequestDTO> pradeCares) {
        this.pradeCares = pradeCares;
    }

    public List<ConflitoPerimetroCarRequestDTO> getConflitoPerimetroCars() {
        return conflitoPerimetroCars;
    }

    public void setConflitoPerimetroCars(List<ConflitoPerimetroCarRequestDTO> conflitoPerimetroCars) {
        this.conflitoPerimetroCars = conflitoPerimetroCars;
    }

    public List<TituloCotaReservaLegalRequestDTO> getTitulosCotaReservaLegal() {
        return titulosCotaReservaLegal;
    }

    public void setTitulosCotaReservaLegal(List<TituloCotaReservaLegalRequestDTO> titulosCotaReservaLegal) {
        this.titulosCotaReservaLegal = titulosCotaReservaLegal;
    }

    public List<DocumentoPropriedadeImovelRequestDTO> getDocumentoPropriedadeImoveis() {
        return documentoPropriedadeImoveis;
    }

    public void setDocumentoPropriedadeImoveis(List<DocumentoPropriedadeImovelRequestDTO> documentoPropriedadeImoveis) {
        this.documentoPropriedadeImoveis = documentoPropriedadeImoveis;
    }
}

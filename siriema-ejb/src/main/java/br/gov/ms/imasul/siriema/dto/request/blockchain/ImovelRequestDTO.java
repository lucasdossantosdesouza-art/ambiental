package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.domain.PeriodoReservaLegal;
import br.gov.ms.imasul.siriema.domain.TipoImovel;
import br.gov.ms.imasul.siriema.entity.*;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ImovelRequestDTO {

    /**
     * Número do Imóvel na Receita Federal.
     */
    private String nirf;

    /**
     * Número de inscrição do Imóvel no Cadastro de Imóvel Rural do INCRA.
     */
    private String ccirIncra;

    /**
     * Número de certificação do perímetro do Imóvel no INCRA.
     */
    private String certificacaoIncra;

    /**
     * Número de Inscrição Imobiliária Municipal do Imóvel. Esse número consta na guia do IPTU.
     */
    private String inscricaoMunicipal;

    /**
     * Nome do Imóvel.
     */
    private String nome;

    /**
     * Área total georeferenciada do Imóvel em hectare (ha).
     */
    private Double areaTotal;

    /**
     * Área de Reserva Legal do Imóvel em hectare (ha).
     */
    private Double areaReservaLegal;

    /**
     * Área de Preservação Permanente do Imóvel em hectare (ha).
     */
    private Double areaPreservacaoPermanente;

    private Double areaTotalApp;

    /**
     * Área Sazionalmente Inundável do Imóvel em hectare (ha).
     */
    private Double asinds;

    /**
     * Roteiro de acesso do Imóvel.
     */
    private String roteiroAcesso;

    /**
     * Província do endereço. Apenas para endereços estrangeiros.
     */
    private String provincia;

    /**
     * Cidade do endereço. Apenas para endereços estrangeiros.
     */
    private String cidade;

    /**
     * Arquivo shape com extensão .shp.
     */
    private String shapeFileSHP;

    /**
     * Arquivo shape com extensão .dbf.
     */
    private String shapeFileDBF;

    /**
     * Arquivo shape com extensão .shx.
     */
    private String shapeFileSHX;

    /**
     * Área Total calculada em hectare (ha).
     */
    private Double areaTotalCalculada;

    /**
     *
     */
    private String terrasIndigenas;

    /**
     * 0 = Versão antiga do imóvel, que não possuia shape e não havia a possibilidade do processo de licenciamento ter CAR.
     * 1 = Versão do imóvel, que possui shape e o processo de licenciamento pode ou não ter CAR.
     */
    private Integer versao;

    /**
     * Estado onde o Imóvel se encontra.
     */
    @JoinColumn(name = "fkestado")
    @ManyToOne(targetEntity = Estado.class)
    private Estado estado;

    /**
     * Município onde o Imóvel se encontra.
     */
    @JoinColumn(name = "fkmunicipio")
    @ManyToOne(targetEntity = Municipio.class)
    private Municipio municipio;

    /**
     * País onde o Imóvel se encontra.
     */
    @JoinColumn(name = "fkpais")
    @ManyToOne(targetEntity = Pais.class)
    private Pais pais;

    /**
     * Identifica a Projeção utilizada nos arquivos shape do Imóvel.
     */
    @JoinColumn(name = "fkprojecao")
    @ManyToOne(targetEntity = Projecao.class)
    private Projecao projecao;

    /**
     * Identifica o Tipo de Imóvel.
     */
    @Column(name = "tipo")
    @Enumerated(EnumType.ORDINAL)
    private TipoImovel tipo;


    @Lob
    private String outrosDadosPosse;

    /**
     * Endereço do Imóvel.
     */
    private String endereco;

    /**
     * Complemento do endereço.
     */
    private String complemento;

    /**
     * CEP do endereço.
     */
    private String cep;

    /**
     * Arquivo shape com extensão .prj que contém a projeção utilizada.
     */
    private String shapeFilePRJ;

    /**
     * Área Total do Imóvel em 22 de Julho de 2008 (ha)
     */
    private Double areaTotalAnteriorMarco;

    /**
     * Nome do Projeto de Assentamento criado no imóvel.
     */
    private String nomeAssentamento;

    /**
     * Número do lote do qual o imóvel rural faz parte
     */
    private Integer numeroLotesAssentamento;

    /**
     * Especifica se a área total do imóvel era diferente anteriormente ao marco(22/07/2008).
     */
    private Boolean areaTotalDiferenteAnteriorMarco;

    /**
     * Especifica se o imóvel é um lote de assentamento de reforma agrária.
     */
    private Boolean loteReformaAgraria;

    /**
     * Número do Projeto do Assentamento
     */
    private String codigoProjetoAssentamento;


    /**
     * Fração Ideal Média do Imovel Calculada
     */
    private Double fracaoIdealMediaImovel;

    /**
     *
     */
    @JoinColumn(name = "orgaoAssentamento_id")
    @ManyToOne(targetEntity = Orgao.class)
    private Orgao orgaoAssentamento;

    /**
     * Especifica se o imóvel é destinado a um serviço público.
     */
    private Boolean destinacaoServicoPublico;

    /**
     *
     */
    @Column(name = "periodoReservaLegal_id")
    @Enumerated(EnumType.ORDINAL)
    private PeriodoReservaLegal periodoReservaLegal;

    private Double quantidadeModuloFiscal;

    /**
     * Quantidade de módulos fiscais anterior ao Marco calculada do Imóvel.
     */
    private Double quantidadeModuloFiscalAnteriorMarco;

    /**
     * Data de Criação do assentamento
     */
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataCriacaoAssentamento;

    private Boolean possuiCAR = false;

    private String arquivoGeorreferenciamento;

    @JoinColumn(name = "projecaoGeorreferenciamento_id")
    @ManyToOne(targetEntity = Projecao.class)
    private Projecao projecaoGeorreferenciamento;

    private List<AreaImovelLicenciamentoRequestDTO> areaImoveisLicenciamento = new ArrayList<AreaImovelLicenciamentoRequestDTO>();

    /**
     * Entidade que representa os dados cartoriais do Imóvel.
     */
    private List<CartorioImovelRequestDTO> cartorioImoveis = new ArrayList<CartorioImovelRequestDTO>();

    private List<PessoaImovelRequestDTO> pessoaImoveis = new ArrayList<PessoaImovelRequestDTO>();

    /**
     * Relação que representa os Biomas de um imóvel
     */
    private List<ImovelBiomaRequestDTO> imovelBiomas = new ArrayList<ImovelBiomaRequestDTO>();

    /**
     * Relação que representa os Municípios de um imóvel
     */
    @OneToMany(mappedBy = "imovel", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
    private List<ImovelMunicipioRequestDTO> imovelMunicipios = new ArrayList<ImovelMunicipioRequestDTO>();

    /**
     * Relação que representa as Unidades de Conservação de um Imovel
     */
    @OneToMany(mappedBy = "imovel", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
    private List<ImovelUnidadeConservacao> imovelUnidadeConservacoes = new ArrayList<ImovelUnidadeConservacao>();


    public String getNirf() {
        return nirf;
    }

    public void setNirf(String nirf) {
        this.nirf = nirf;
    }

    public String getCcirIncra() {
        return ccirIncra;
    }

    public void setCcirIncra(String ccirIncra) {
        this.ccirIncra = ccirIncra;
    }

    public String getCertificacaoIncra() {
        return certificacaoIncra;
    }

    public void setCertificacaoIncra(String certificacaoIncra) {
        this.certificacaoIncra = certificacaoIncra;
    }

    public String getInscricaoMunicipal() {
        return inscricaoMunicipal;
    }

    public void setInscricaoMunicipal(String inscricaoMunicipal) {
        this.inscricaoMunicipal = inscricaoMunicipal;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getAreaTotal() {
        return areaTotal;
    }

    public void setAreaTotal(Double areaTotal) {
        this.areaTotal = areaTotal;
    }

    public Double getAreaReservaLegal() {
        return areaReservaLegal;
    }

    public void setAreaReservaLegal(Double areaReservaLegal) {
        this.areaReservaLegal = areaReservaLegal;
    }

    public Double getAreaPreservacaoPermanente() {
        return areaPreservacaoPermanente;
    }

    public void setAreaPreservacaoPermanente(Double areaPreservacaoPermanente) {
        this.areaPreservacaoPermanente = areaPreservacaoPermanente;
    }

    public Double getAreaTotalApp() {
        return areaTotalApp;
    }

    public void setAreaTotalApp(Double areaTotalApp) {
        this.areaTotalApp = areaTotalApp;
    }

    public Double getAsinds() {
        return asinds;
    }

    public void setAsinds(Double asinds) {
        this.asinds = asinds;
    }

    public String getRoteiroAcesso() {
        return roteiroAcesso;
    }

    public void setRoteiroAcesso(String roteiroAcesso) {
        this.roteiroAcesso = roteiroAcesso;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getShapeFileSHP() {
        return shapeFileSHP;
    }

    public void setShapeFileSHP(String shapeFileSHP) {
        this.shapeFileSHP = shapeFileSHP;
    }

    public String getShapeFileDBF() {
        return shapeFileDBF;
    }

    public void setShapeFileDBF(String shapeFileDBF) {
        this.shapeFileDBF = shapeFileDBF;
    }

    public String getShapeFileSHX() {
        return shapeFileSHX;
    }

    public void setShapeFileSHX(String shapeFileSHX) {
        this.shapeFileSHX = shapeFileSHX;
    }

    public Double getAreaTotalCalculada() {
        return areaTotalCalculada;
    }

    public void setAreaTotalCalculada(Double areaTotalCalculada) {
        this.areaTotalCalculada = areaTotalCalculada;
    }

    public String getTerrasIndigenas() {
        return terrasIndigenas;
    }

    public void setTerrasIndigenas(String terrasIndigenas) {
        this.terrasIndigenas = terrasIndigenas;
    }

    public Integer getVersao() {
        return versao;
    }

    public void setVersao(Integer versao) {
        this.versao = versao;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    public Projecao getProjecao() {
        return projecao;
    }

    public void setProjecao(Projecao projecao) {
        this.projecao = projecao;
    }

    public TipoImovel getTipo() {
        return tipo;
    }

    public void setTipo(TipoImovel tipo) {
        this.tipo = tipo;
    }

    public String getOutrosDadosPosse() {
        return outrosDadosPosse;
    }

    public void setOutrosDadosPosse(String outrosDadosPosse) {
        this.outrosDadosPosse = outrosDadosPosse;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getShapeFilePRJ() {
        return shapeFilePRJ;
    }

    public void setShapeFilePRJ(String shapeFilePRJ) {
        this.shapeFilePRJ = shapeFilePRJ;
    }

    public Double getAreaTotalAnteriorMarco() {
        return areaTotalAnteriorMarco;
    }

    public void setAreaTotalAnteriorMarco(Double areaTotalAnteriorMarco) {
        this.areaTotalAnteriorMarco = areaTotalAnteriorMarco;
    }

    public String getNomeAssentamento() {
        return nomeAssentamento;
    }

    public void setNomeAssentamento(String nomeAssentamento) {
        this.nomeAssentamento = nomeAssentamento;
    }

    public Integer getNumeroLotesAssentamento() {
        return numeroLotesAssentamento;
    }

    public void setNumeroLotesAssentamento(Integer numeroLotesAssentamento) {
        this.numeroLotesAssentamento = numeroLotesAssentamento;
    }

    public Boolean getAreaTotalDiferenteAnteriorMarco() {
        return areaTotalDiferenteAnteriorMarco;
    }

    public void setAreaTotalDiferenteAnteriorMarco(Boolean areaTotalDiferenteAnteriorMarco) {
        this.areaTotalDiferenteAnteriorMarco = areaTotalDiferenteAnteriorMarco;
    }

    public Boolean getLoteReformaAgraria() {
        return loteReformaAgraria;
    }

    public void setLoteReformaAgraria(Boolean loteReformaAgraria) {
        this.loteReformaAgraria = loteReformaAgraria;
    }

    public String getCodigoProjetoAssentamento() {
        return codigoProjetoAssentamento;
    }

    public void setCodigoProjetoAssentamento(String codigoProjetoAssentamento) {
        this.codigoProjetoAssentamento = codigoProjetoAssentamento;
    }

    public Double getFracaoIdealMediaImovel() {
        return fracaoIdealMediaImovel;
    }

    public void setFracaoIdealMediaImovel(Double fracaoIdealMediaImovel) {
        this.fracaoIdealMediaImovel = fracaoIdealMediaImovel;
    }

    public Orgao getOrgaoAssentamento() {
        return orgaoAssentamento;
    }

    public void setOrgaoAssentamento(Orgao orgaoAssentamento) {
        this.orgaoAssentamento = orgaoAssentamento;
    }

    public Boolean getDestinacaoServicoPublico() {
        return destinacaoServicoPublico;
    }

    public void setDestinacaoServicoPublico(Boolean destinacaoServicoPublico) {
        this.destinacaoServicoPublico = destinacaoServicoPublico;
    }

    public PeriodoReservaLegal getPeriodoReservaLegal() {
        return periodoReservaLegal;
    }

    public void setPeriodoReservaLegal(PeriodoReservaLegal periodoReservaLegal) {
        this.periodoReservaLegal = periodoReservaLegal;
    }

    public Double getQuantidadeModuloFiscal() {
        return quantidadeModuloFiscal;
    }

    public void setQuantidadeModuloFiscal(Double quantidadeModuloFiscal) {
        this.quantidadeModuloFiscal = quantidadeModuloFiscal;
    }

    public Double getQuantidadeModuloFiscalAnteriorMarco() {
        return quantidadeModuloFiscalAnteriorMarco;
    }

    public void setQuantidadeModuloFiscalAnteriorMarco(Double quantidadeModuloFiscalAnteriorMarco) {
        this.quantidadeModuloFiscalAnteriorMarco = quantidadeModuloFiscalAnteriorMarco;
    }

    public Date getDataCriacaoAssentamento() {
        return dataCriacaoAssentamento;
    }

    public void setDataCriacaoAssentamento(Date dataCriacaoAssentamento) {
        this.dataCriacaoAssentamento = dataCriacaoAssentamento;
    }

    public Boolean getPossuiCAR() {
        return possuiCAR;
    }

    public void setPossuiCAR(Boolean possuiCAR) {
        this.possuiCAR = possuiCAR;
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

    public List<AreaImovelLicenciamentoRequestDTO> getAreaImoveisLicenciamento() {
        return areaImoveisLicenciamento;
    }

    public void setAreaImoveisLicenciamento(List<AreaImovelLicenciamentoRequestDTO> areaImoveisLicenciamento) {
        this.areaImoveisLicenciamento = areaImoveisLicenciamento;
    }

    public List<CartorioImovelRequestDTO> getCartorioImoveis() {
        return cartorioImoveis;
    }

    public void setCartorioImoveis(List<CartorioImovelRequestDTO> cartorioImoveis) {
        this.cartorioImoveis = cartorioImoveis;
    }

    public List<PessoaImovelRequestDTO> getPessoaImoveis() {
        return pessoaImoveis;
    }

    public void setPessoaImoveis(List<PessoaImovelRequestDTO> pessoaImoveis) {
        this.pessoaImoveis = pessoaImoveis;
    }

    public List<ImovelBiomaRequestDTO> getImovelBiomas() {
        return imovelBiomas;
    }

    public void setImovelBiomas(List<ImovelBiomaRequestDTO> imovelBiomas) {
        this.imovelBiomas = imovelBiomas;
    }

    public List<ImovelMunicipioRequestDTO> getImovelMunicipios() {
        return imovelMunicipios;
    }

    public void setImovelMunicipios(List<ImovelMunicipioRequestDTO> imovelMunicipios) {
        this.imovelMunicipios = imovelMunicipios;
    }

    public List<ImovelUnidadeConservacao> getImovelUnidadeConservacoes() {
        return imovelUnidadeConservacoes;
    }

    public void setImovelUnidadeConservacoes(List<ImovelUnidadeConservacao> imovelUnidadeConservacoes) {
        this.imovelUnidadeConservacoes = imovelUnidadeConservacoes;
    }
}
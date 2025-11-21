
package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.PeriodoReservaLegal;
import br.gov.ms.imasul.siriema.domain.TipoImovel;
import br.gov.ms.imasul.siriema.domain.TipoImposto;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Entidade que representa um Imóvel rural ou urbano.
 */
@Entity
@Table(name = "f_Imovel")
@AttributeOverride(name = "id", column = @Column(name = "pkImovel"))
@NamedQueries({
        @NamedQuery(name = "Imovel.findAllByPessoa", query = "SELECT imo FROM Imovel imo WHERE EXISTS "
                + "(SELECT pi FROM PessoaImovel pi WHERE pi.imovelPessoa = imo AND pi.pessoa = :pessoa) "
                + "ORDER BY imo.nome "),
        @NamedQuery(name = "Imovel.findAllByEmpreendimento", query = "Select i From Imovel i, EmpreendimentoImovel ei, Empreendimento e"
                + " Where ei.imovel.id = i.id"
                + " And ei.empreendimento = :empreendimento"),
        @NamedQuery(name = "Imovel.findAllByPessoaSemCAR", query = "SELECT imo FROM Imovel imo WHERE imo.possuiCAR = false "
                + " AND EXISTS (SELECT pi FROM PessoaImovel pi WHERE pi.imovelPessoa = imo AND pi.pessoa = :pessoa) "
                + " ORDER BY imo.nome "),
        @NamedQuery(name = "Imovel.findAllByPessoaSemCARAndVersaoAtual", query = "SELECT imo FROM Imovel imo WHERE imo.versao = 1 "
                + " AND EXISTS (SELECT pi FROM PessoaImovel pi WHERE pi.imovelPessoa = imo AND pi.pessoa = :pessoa) "
                + " ORDER BY imo.nome "),
        @NamedQuery(name = "Imovel.countAllByPessoaSemCAR", query = "SELECT count(imo) FROM Imovel imo WHERE imo.possuiCAR = false "
                + " AND EXISTS (SELECT pi FROM PessoaImovel pi WHERE pi.imovelPessoa = imo AND pi.pessoa = :pessoa) "),
        @NamedQuery(name = "Imovel.findAllByPessoaSemCARSelecao", query = "SELECT imo FROM Imovel imo WHERE imo.possuiCAR = false "
                + " AND NOT EXISTS (SELECT suc FROM Imovel suc WHERE suc.antecessor = imo) "
                + " AND EXISTS (SELECT pi FROM PessoaImovel pi WHERE pi.imovelPessoa = imo AND pi.pessoa = :pessoa) "
                + " ORDER BY imo.nome "),
        @NamedQuery(name = "Imovel.findAllSemCAR", query = "SELECT imo FROM Imovel imo where imo.possuiCAR = false "
                + " ORDER BY imo.nome ")
})

public class Imovel extends BaseEntity {

    /**
     *
     */
    private static final long serialVersionUID = 1L;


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
    @Size(max=800,message="Roteiro de Acesso Detalhado dever ter no máximo 800 caracteres")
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

    @Transient
    private TipoImposto tipoImposto;

    @Transient
    private Pessoa primeiroProprietario;

    @Lob
    private String outrosDadosPosse;

    /**
     * Imóvel original a partir do qual este imoóvel foi copiado
     */
    @ManyToOne( targetEntity = Imovel.class )
    @JoinColumn( name = "antecessor_id" )
    private Imovel antecessor;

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
    @SQLDate(message = "Data de Criação do assentamento - A data informada não é válida.")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataCriacaoAssentamento;

    @Column(name = "possuiCar")
    private Boolean possuiCAR = false;

    private String arquivoGeorreferenciamento;

    @JoinColumn(name = "projecaoGeorreferenciamento_id")
    @ManyToOne(targetEntity = Projecao.class)
    private Projecao projecaoGeorreferenciamento;

    @OrderBy("classe")
    @OneToMany(mappedBy = "imovelLicenciamento", cascade =CascadeType.ALL)
    private List<AreaImovelLicenciamento> areaImoveisLicenciamento = new ArrayList<AreaImovelLicenciamento>();

    public String getOutrosDadosPosse() {
        return outrosDadosPosse;
    }

    public void setOutrosDadosPosse(String outrosDadosPosse) {
        this.outrosDadosPosse = outrosDadosPosse;
    }

    /**
     *
     */
    public String getNirf() {
        return this.nirf;
    }

    /**
     *
     */
    public void setNirf(String nirf) {
        this.nirf = nirf;
    }

    /**
     *
     */
    public String getCcirIncra() {
        return this.ccirIncra;
    }

    /**
     *
     */
    public void setCcirIncra(String ccirIncra) {
        this.ccirIncra = ccirIncra;
    }

    /**
     *
     */
    public String getCertificacaoIncra() {
        return this.certificacaoIncra;
    }

    /**
     *
     */
    public void setCertificacaoIncra(String certificacaoIncra) {
        this.certificacaoIncra = certificacaoIncra;
    }

    /**
     *
     */
    public String getInscricaoMunicipal() {
        return this.inscricaoMunicipal;
    }

    /**
     *
     */
    public void setInscricaoMunicipal(String inscricaoMunicipal) {
        this.inscricaoMunicipal = inscricaoMunicipal;
    }

    /**
     *
     */
    public String getNome() {
        return this.nome;
    }

    /**
     *
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     *
     */
    public Double getAreaTotal() {
        return this.areaTotal;
    }

    /**
     *
     */
    public void setAreaTotal(Double areaTotal) {
        this.areaTotal = areaTotal;
    }

    /**
     *
     */
    public Double getAreaReservaLegal() {
        return this.areaReservaLegal;
    }

    /**
     *
     */
    public void setAreaReservaLegal(Double areaReservaLegal) {
        this.areaReservaLegal = areaReservaLegal;
    }

    /**
     *
     */
    public Double getAreaPreservacaoPermanente() {
        return this.areaPreservacaoPermanente;
    }

    /**
     *
     */
    public void setAreaPreservacaoPermanente(Double areaPreservacaoPermanente) {
        this.areaPreservacaoPermanente = areaPreservacaoPermanente;
    }

    /**
     *
     */
    public Double getAsinds() {
        return this.asinds;
    }

    /**
     *
     */
    public void setAsinds(Double asinds) {
        this.asinds = asinds;
    }

    /**
     *
     */
    public String getRoteiroAcesso() {
        return this.roteiroAcesso;
    }

    /**
     *
     */
    public void setRoteiroAcesso(String roteiroAcesso) {
        this.roteiroAcesso = roteiroAcesso;
    }

    /**
     *
     */
    public String getProvincia() {
        return this.provincia;
    }

    /**
     *
     */
    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    /**
     *
     */
    public String getCidade() {
        return this.cidade;
    }

    /**
     *
     */
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    /**
     *
     */
    public String getShapeFileSHP() {
        return this.shapeFileSHP;
    }

    /**
     *
     */
    public void setShapeFileSHP(String shapeFileSHP) {
        this.shapeFileSHP = shapeFileSHP;
    }

    /**
     *
     */
    public String getShapeFileDBF() {
        return this.shapeFileDBF;
    }

    /**
     *
     */
    public void setShapeFileDBF(String shapeFileDBF) {
        this.shapeFileDBF = shapeFileDBF;
    }

    /**
     *
     */
    public String getShapeFileSHX() {
        return this.shapeFileSHX;
    }

    /**
     *
     */
    public void setShapeFileSHX(String shapeFileSHX) {
        this.shapeFileSHX = shapeFileSHX;
    }

    /**
     *
     */
    public Estado getEstado() {
        return this.estado;
    }

    /**
     *
     */
    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    /**
     *
     */
    public Municipio getMunicipio() {
        return this.municipio;
    }

    /**
     *
     */
    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    /**
     *
     */
    public Pais getPais() {
        return this.pais;
    }

    /**
     *
     */
    public void setPais(Pais pais) {
        this.pais = pais;
    }

    /**
     *
     */
    public Projecao getProjecao() {
        return this.projecao;
    }

    /**
     *
     */
    public void setProjecao(Projecao projecao) {
        this.projecao = projecao;
    }

    /**
     *
     */
    public TipoImovel getTipo() {
        return this.tipo;
    }

    /**
     *
     */
    public void setTipo(TipoImovel tipo) {
        this.tipo = tipo;
    }

    /**
     * Entidade que representa os dados cartoriais do Imóvel.
     */
    @OneToMany(mappedBy = "imovelCartorio", cascade = CascadeType.ALL , fetch = FetchType.EAGER)
    private List<CartorioImovel> cartorioImoveis = new ArrayList<CartorioImovel>();

    /**
     *
     */
    public List<CartorioImovel> getCartorioImoveis() {
        return cartorioImoveis;
    }

    @OneToMany(mappedBy = "imovelPessoa", cascade = CascadeType.ALL , fetch = FetchType.EAGER)
    @JsonManagedReference(value = "Imovel.pessoaImoveis")
    private List<PessoaImovel> pessoaImoveis = new ArrayList<PessoaImovel>();

    public List<PessoaImovel> getPessoaImoveis() {
        return pessoaImoveis;
    }

    public TipoImposto getTipoImposto() {
        return tipoImposto;
    }

    public void setTipoImposto(TipoImposto tipoImposto) {
        this.tipoImposto = tipoImposto;
    }

    public Pessoa getPrimeiroProprietario() {
        if (getPessoaImoveis().size() == 0)
            return null;
        else
            return getPessoaImoveis().get(0).getPessoa();
    }

    public void setPrimeiroProprietario(Pessoa primeiroProprietario) {
        this.primeiroProprietario = primeiroProprietario;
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

    public Orgao getOrgaoAssentamento() {
        return orgaoAssentamento;
    }

    public void setOrgaoAssentamento(Orgao orgaoAssentamento) {
        this.orgaoAssentamento = orgaoAssentamento;
    }

    public Boolean getAreaTotalDiferenteAnteriorMarco() {
        return areaTotalDiferenteAnteriorMarco;
    }

    public void setAreaTotalDiferenteAnteriorMarco(
            Boolean areaTotalDiferenteAnteriorMarco) {
        this.areaTotalDiferenteAnteriorMarco = areaTotalDiferenteAnteriorMarco;
    }

    public Boolean getLoteReformaAgraria() {
        return (loteReformaAgraria != null && loteReformaAgraria);
    }

    public void setLoteReformaAgraria(Boolean loteReformaAgraria) {
        this.loteReformaAgraria = loteReformaAgraria;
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
        if(quantidadeModuloFiscal != null){
            BigDecimal bigDecimal = new BigDecimal(quantidadeModuloFiscal).setScale(2, RoundingMode.HALF_UP);
            setQuantidadeModuloFiscal(bigDecimal.doubleValue());
        }
        return quantidadeModuloFiscal;
    }

    public void setQuantidadeModuloFiscal(Double quantidadeModuloFiscal) {
        if(quantidadeModuloFiscal != null){
            BigDecimal bigDecimal = new BigDecimal(quantidadeModuloFiscal).setScale(2, RoundingMode.HALF_UP);
            quantidadeModuloFiscal = bigDecimal.doubleValue();
        }
        this.quantidadeModuloFiscal = quantidadeModuloFiscal;
    }

    /**
     *
     */
    public Double getAreaTotalCalculada() {
        return this.areaTotalCalculada;
    }

    /**
     *
     */
    public void setAreaTotalCalculada(Double areaTotalCalculada) {
        this.areaTotalCalculada = areaTotalCalculada;
    }

    /**
     *
     */
    public String getTerrasIndigenas() {
        return this.terrasIndigenas == null ? "---" : this.terrasIndigenas;
    }

    /**
     *
     */
    public void setTerrasIndigenas(String terrasIndigenas) {
        this.terrasIndigenas = terrasIndigenas;
    }

    /**
     * Relação que representa os Biomas de um imóvel
     */
    @OneToMany(mappedBy = "imovel", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
    private List<ImovelBioma> imovelBiomas = new ArrayList<ImovelBioma>();

    /**
     *
     */
    public List<ImovelBioma> getImovelBiomas() {
        return imovelBiomas;
    }

    /**
     * Relação que representa os Municípios de um imóvel
     */
    @OneToMany(mappedBy = "imovel", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
    private List<ImovelMunicipio> imovelMunicipios = new ArrayList<ImovelMunicipio>();

    /**
     *
     */
    public List<ImovelMunicipio> getImovelMunicipios() {
        return imovelMunicipios;
    }

    /**
     * Relação que representa as Unidades de Conservação de um Imovel
     */
    @OneToMany(mappedBy = "imovel", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
    private List<ImovelUnidadeConservacao> imovelUnidadeConservacoes = new ArrayList<ImovelUnidadeConservacao>();

    /**
     *
     */
    public List<ImovelUnidadeConservacao> getImovelUnidadeConservacoes() {
        return imovelUnidadeConservacoes;
    }

    public Boolean getPossuiCAR() {
        return possuiCAR;
    }

    public void setPossuiCAR(Boolean possuiCAR) {
        this.possuiCAR = possuiCAR;
    }

    /**
     *
     */
    public Double getQuantidadeModuloFiscalAnteriorMarco() {
        return this.quantidadeModuloFiscalAnteriorMarco;
    }

    /**
     *
     */
    public void setQuantidadeModuloFiscalAnteriorMarco(Double quantidadeModuloFiscalAnteriorMarco) {
        this.quantidadeModuloFiscalAnteriorMarco = quantidadeModuloFiscalAnteriorMarco;
    }

    public Integer getNumeroLotesAssentamento() {
        return numeroLotesAssentamento;
    }

    public void setNumeroLotesAssentamento(Integer numeroLotesAssentamento) {
        this.numeroLotesAssentamento = numeroLotesAssentamento;
    }

    public Double getFracaoIdealMediaImovel() {
        return fracaoIdealMediaImovel;
    }

    public void setFracaoIdealMediaImovel(Double fracaoIdealMediaImovel) {
        this.fracaoIdealMediaImovel = fracaoIdealMediaImovel;
    }

    public String getAreaTotalDocumentada() {
        if (this.areaTotal > 0.0) {
            NumberFormat nf = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
            nf.setMaximumFractionDigits(4);
            nf.setMinimumFractionDigits(4);
            return nf.format(this.areaTotal);
        }
        return null;
    }

    public Double getQuantidadeModulosFiscaisParaCalculoRecuperacaoApp(){
        Double quantidadeModulosFiscais = this.getQuantidadeModuloFiscal();
        if (this.getLoteReformaAgraria() != null && this.getLoteReformaAgraria()) {
            quantidadeModulosFiscais = this.getFracaoIdealMediaImovel()/this.getMunicipio().getTamanhoModuloFiscal();
        } else if (this.getAreaTotalDiferenteAnteriorMarco() != null && this.getAreaTotalDiferenteAnteriorMarco()){
            quantidadeModulosFiscais = this.getQuantidadeModuloFiscalAnteriorMarco();
        }
        return quantidadeModulosFiscais;
    }

    /**
     * @return the antecessor
     */
    public Imovel getAntecessor() {
        return antecessor;
    }

    /**
     * @param antecessor the antecessor to set
     */
    public void setAntecessor(Imovel antecessor) {
        this.antecessor = antecessor;
    }

    public Date getDataCriacaoAssentamento() {
        return dataCriacaoAssentamento;
    }

    public void setDataCriacaoAssentamento(Date dataCriacaoAssentamento) {
        this.dataCriacaoAssentamento = dataCriacaoAssentamento;
    }

    public String getCodigoProjetoAssentamento() {
        return codigoProjetoAssentamento;
    }

    public void setCodigoProjetoAssentamento(String codigoProjetoAssentamento) {
        this.codigoProjetoAssentamento = codigoProjetoAssentamento;
    }

    public Integer getVersao() {
        return versao;
    }

    public void setVersao(Integer versao) {
        this.versao = versao;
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

    public List<AreaImovelLicenciamento>  getAreaImoveisLicenciamento() {
        return areaImoveisLicenciamento;
    }

    public void setAreaImoveisLicenciamento(List<AreaImovelLicenciamento> areaImoveisLicenciamento) {
        this.areaImoveisLicenciamento = areaImoveisLicenciamento;
    }

    public String getImovelBiomasFormatados(){
        String formatado = "";
        for(ImovelBioma em : imovelBiomas){
            formatado += em.getBioma().getNome()+", ";
        }
        if(formatado != "") {
            formatado = formatado.substring( 0, formatado.length() - 2 );
        }else{
            return "---";
        }
        return formatado;
    }

    public String getImovelUnidadesConservacaoFormatados(){
        String formatado = "";
        for(ImovelUnidadeConservacao em : imovelUnidadeConservacoes){
            if(em != null && em.getUnidadeConservacao() != null &&
                    em.getUnidadeConservacao().getNome() != null) {

                formatado += em.getUnidadeConservacao().getNome() + ", ";
            }
        }
        if(formatado != "") {
            formatado = formatado.substring( 0, formatado.length() - 2 );
        }else{
            return "---";
        }
        return formatado;
    }

    public Double getAreaTotalApp() {
        return areaTotalApp;
    }

    public void setAreaTotalApp(Double areaTotalApp) {
        this.areaTotalApp = areaTotalApp;
    }
}
package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import org.javers.core.metamodel.annotation.DiffIgnore;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Entidade que representa instituição de cotas TCRAE
 */
@Entity
@Table(name = "f_TcraeCar")
@NamedNativeQueries({
        @NamedNativeQuery(name = "TcraeCar.buscarProximoNumeroSequence", query = "SELECT NEXT VALUE FOR SequenceRelatorioTcrae "),
        @NamedNativeQuery(name = "TcraeCar.restartarValorSequence", query = "ALTER SEQUENCE SequenceRelatorioTcrae RESTART WITH 1")
})
@NamedQueries( {
        @NamedQuery(name = "TcraeCar.findTcraeCarByContaCorrenteCompensacao",
                query = "select tcrae from TcraeCar tcrae inner join ContaCorrenteCompensacao cc on cc.tcraeCar = tcrae " +
                        "where cc.car = :car"),
        @NamedQuery(name = "TcraeCar.findTcraeCarByNumeroRelatorio",
                query = "select tcrae from TcraeCar tcrae where tcrae.numeroRelatorio = :numeroRelatorio"),
        @NamedQuery(name = "TcraeCar.findAllByCAR",
                query = "select tcrae from TcraeCar tcrae where tcrae.car = :car"),
        @NamedQuery(name = "TcraeCar.findAllByCARAndDiferenteDeSituacoes",
                query = "select tcrae from TcraeCar tcrae where tcrae.car = :car and tcrae.situacaoTcraeCar not in :situacoes"),
        @NamedQuery(name = "TcraeCar.findByCarAndTipoCompensacaoAtivoQuePossuiTermoAnexado",
                query = " SELECT tcrae FROM TcraeCar tcrae" +
                        "  INNER JOIN ContaCorrenteCompensacao cc ON cc.tcraeCar = tcrae " +
                        "  WHERE cc.car = :car And cc.tipoAlternativaCompensacaoCar IN :tipos " +
                        "  AND tcrae IS NOT NULL AND tcrae.caminhoRelatorioSolicitacaoTituloCotas IS NOT NULL"),
        @NamedQuery(name = "TcraeCar.buscaTcraeCar",
                query = " SELECT tc FROM ContaCorrenteCompensacao ccc " +
                        "  INNER JOIN ccc.tcraeCar tc "+
                        "  WHERE ccc.car = :car"),
        @NamedQuery(name = "TcraeCar.findNumeroTermoTcraeCarByCAR",
                query = " SELECT tc.numeroRelatorio FROM TcraeCar tc "+
                        "  WHERE tc.car = :car"),
        @NamedQuery(name = "TcraeCar.findNumeroTermoByTcraeCar",
                query = " SELECT tcraeCar.numeroRelatorio FROM TcraeCar tcraeCar " +
                        "  WHERE tcraeCar = :tcraeCar"),
        @NamedQuery(name = "TcraeCar.findNumeroTermoByTransacaoMovimentacaoCompensacao",
                query = " SELECT tcraeCar.numeroRelatorio FROM TcraeCar tcraeCar" +
                        " INNER JOIN ContaCorrenteCompensacao cc ON cc.tcraeCar = tcraeCar" +
                        " INNER JOIN MovimentacaoCompensacao m ON m.contaCorrenteConpensacao = cc" +
                        " WHERE m.transacaoMovimentacaoCompensacao = :transacaoMovimentacaoCompensacao"),
        @NamedQuery(name = "TcraeCar.findTcraeCarAndSituacao",
                query = " SELECT tcrae FROM TcraeCar tcrae" +
                        "  INNER JOIN ContaCorrenteCompensacao cc ON cc.tcraeCar = tcrae "
                      + "  WHERE cc.car = :model"
                      + "  And tcrae.situacaoTcraeCar in :situacaoesTcraeCar"),
        @NamedQuery(name = "TcraeCar.findByPessoaJuridicaDIPU", query = "Select tcrae from TcraeCar tcrae where tcrae.car.id IN (Select c.id From CAR c "
                +"Where  c.ativo = true And c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO And "
                + " ((Exists( Select p From ProcessoAdministrativoParticipe p "
                + " Where p.processoAdministrativo.id = c.id "
                +" 	 And p.pessoa = :pessoa "
                + "   And p.papel.codigo IN ('requerente','procurador'))) Or "
                +" ( Exists(Select rl From RelacaoPessoa rl"
                +" 	Inner Join PessoaJuridica pj ON pj.id = rl.representado.id"
                +" Where c.pessoaCadastrante = rl.representante"
                +"	And rl.representado = :pessoa"
                +" 	And pj.naturezaJuridica.sigla = 'DIPU'"
                +" 	And pj.permitirVerCarsCadastrante = true )))) ORDER BY tcrae.id DESC"),
        @NamedQuery(name="TcraeCar.findByProcuradorCadastrante", query="Select tcrae from TcraeCar tcrae where tcrae.car IN(Select c From CAR c "
                +"Where  c.ativo = true And c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO And "
                + " ((Exists( Select p From ProcessoAdministrativoParticipe p "
                + " Where p.pessoa = :pessoa "
                + "   And p.processoAdministrativo = c "
                + "   And p.papel.codigo IN ('requerente','procurador')) Or "
                + " ( Exists( Select rp From RelacaoPessoa rp, PessoaJuridica pj  "
                +           	 "       Where pj = rp.representado And rp.representante = :pessoa "
                + "       And  pj.naturezaJuridica.sigla = 'DIPU'"
                + "		 And  pj.permitirVerCarsCadastrante = true)"
                + "   And c.pessoaCadastrante = :pessoa )))) ORDER BY tcrae.id DESC"),
        @NamedQuery(name = "TcraeCar.findByPessoa", query = "Select tcrae from TcraeCar tcrae where tcrae.car IN(Select c From CAR c "
                +"Where  c.ativo = true And c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO "
                + "And Exists( Select p From ProcessoAdministrativoParticipe p "
                + " Where p.pessoa = :pessoa "
                + "   And p.processoAdministrativo = c "
                + "   And p.papel.codigo IN ('requerente','procurador'))) ORDER BY tcrae.id DESC"),
        @NamedQuery(name = "TcraeCar.findAllTcraeSituacao", query = "Select tcrae from TcraeCar tcrae " +
                "where tcrae.car = :car and tcrae.situacaoTcraeCar = :situacaoTcraeCar" +
                " and tcrae != :tcraeCar "),
        @NamedQuery(name = "TcraeCar.findTcraeCarByTransacaoMovimentacaoCompensacao",
                query = " SELECT tcraeCar FROM TcraeCar tcraeCar" +
                        " LEFT JOIN ContaCorrenteCompensacao cc ON cc.tcraeCar = tcraeCar" +
                        " LEFT JOIN ContaCorrentePessoa ccp On ccp.tcraeCar = tcraeCar " +
                        " INNER JOIN MovimentacaoCompensacao m ON m.contaCorrenteConpensacao = cc OR m.contaCorrentePessoaOrigem = ccp " +
                        " WHERE m.transacaoMovimentacaoCompensacao = :transacaoMovimentacaoCompensacao"),
        @NamedQuery(name = "TcraeCar.findTcraeCarByCarOrigemAndCarDestino",
                query = " SELECT DISTINCT  tc" +
                        " FROM TcraeCar tc " +
                        " INNER JOIN CAR car on tc.car = car" +
                        " INNER JOIN MovimentacaoCompensacao mcd on car.id = mcd.carOrigem " +
                        " WHERE mcd.carOrigem = :carOrigem and mcd.carDestino = :carDestino"),
        @NamedQuery(name = "TcraeCar.findAllTcraeCARByCARBeneficiarioAndNotSituacoes",
                query = " SELECT DISTINCT tcrae" +
                        " FROM MovimentacaoCompensacao mov" +
                        " INNER JOIN ContaCorrenteCompensacao cc ON mov.contaCorrenteConpensacao = cc" +
                        " INNER JOIN TcraeCar tcrae ON tcrae = cc.tcraeCar" +
                        " WHERE mov.carDestino = :carDestino" +
                        " AND mov.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO" +
                        " AND tcrae.situacaoTcraeCar NOT IN :situacoes" +
                        " AND mov.situacaoMovimentoCompensacao NOT IN (br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.CANCELADO) ")

})
public class TcraeCar extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Data da Criação da Solicitação de Instituição de Cotas
     */
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataCriacao;

    /**
     * Enum de situação do TCRAE: [Pendente, Regular, Aguardando Documentação, Cancelado, Vencido]
     */
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "situacaoTcraeCar_id")
    private SituacaoTcraeCar situacaoTcraeCar;

    /**
     * Caminho da Solicitação do Termo de Compromisso de Instituição de Cotas
     */
    private String caminhoRelatorioTituloCotas;

    /**
     * Caminho da Solicitação do Titulo de Compromisso de Instituição de Cotas
     */
    private String caminhoRelatorioSolicitacaoTituloCotas;

    /**
     * Sequence do relatório de compensação TCRAE
     */
    private Integer numeroRelatorio;

    @SQLDate(message = " - A data informada não é válida.")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataHoraAprovacao;

    /**
     *
     */
    @JoinColumn(name = "responsavelAprovacao")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa responsavelAprovacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataAceiteRecusaTcraeCar;

    @JoinColumn(name = "tecnicoResponsavelAceiteRecusaTcraeCar_id")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa tecnicoResponsavelAceiteRecusaTcraeCar;

    @JoinColumn(name = "car_id")
    @ManyToOne(targetEntity = CAR.class)
    private CAR car;

    @Column(name = "temporariedadeTCRAE_id")
    @Enumerated(EnumType.ORDINAL)
    private TipoTemporariedadeTCRAE temporariedadeTCRAE;

    @Column(name = "regimeDeUso_id")
    @Enumerated(EnumType.ORDINAL)
    private RegimeDeUso regimeDeUso;

    @JoinColumn(name = "projecaoGeorreferenciamento_id")
    @ManyToOne(targetEntity = Projecao.class)
    private Projecao projecaoGeorreferenciamento;

    private String arquivoGeorreferenciamento;

    private Integer prazoVigenciaTCRAE;

    private Double area = 0.0d;
    private String caminhoCertidaoITR;


    /**
     * Data Hora da Exclusão.
     */
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataHoraExclusao;

    /**
     *
     */
    @JoinColumn(name = "pessoaExclusao_id")
    @ManyToOne(targetEntity = Pessoa.class)
    protected Pessoa pessoaExclusao;

    @OneToMany(mappedBy = "tcraeCar", cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    private List<ContaCorrenteCompensacao> contaCorrenteCompensacoes = new ArrayList<ContaCorrenteCompensacao>();

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataRecusaAnaliseTcraeCar;

    @JoinColumn(name = "tecnicoResponsavelRecusaTcraeCar_id")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa tecnicoResponsavelRecusaTcraeCar;

    private String motivoRecusaAnaliseTcraeCar;

    @OneToMany(mappedBy = "tcraeCar", cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    private List<NumeroMatriculaCar> matriculas = new ArrayList<>();

    @Transient
    private CarAreaImovelTcrae carAreaImovelTcrae;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataVencimento;

    private String codigoSeguranca;

    @Column(name = "situacaoPagamentoTcrae_id")
    @Enumerated(EnumType.ORDINAL)
    private SituacaoPagamentoTcrae situacaoPagamentoTcrae;

    @DiffIgnore
    @OneToMany(mappedBy = "tcraeCar", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<ProcessoAdministrativoBoleto> processoAdministrativoBoletosTcrae = new ArrayList<ProcessoAdministrativoBoleto>();

    private boolean anteriorCobrancaSeparada;

    @JoinColumn(name = "requerentePrincipal")
    @OneToOne(targetEntity = Pessoa.class)
    private Pessoa requerentePrincipal;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public SituacaoTcraeCar getSituacaoTcraeCar() {
        return situacaoTcraeCar;
    }

    public void setSituacaoTcraeCar(SituacaoTcraeCar situacaoTcraeCar) {
        this.situacaoTcraeCar = situacaoTcraeCar;
    }

    public String getCaminhoRelatorioSolicitacaoTituloCotas() {
        return caminhoRelatorioSolicitacaoTituloCotas;
    }

    public void setCaminhoRelatorioSolicitacaoTituloCotas(String caminhoRelatorioSolicitacaoTituloCotas) {
        this.caminhoRelatorioSolicitacaoTituloCotas = caminhoRelatorioSolicitacaoTituloCotas;
    }

    public String getCaminhoRelatorioTituloCotas() {
        return caminhoRelatorioTituloCotas;
    }

    public void setCaminhoRelatorioTituloCotas(String caminhoRelatorioTituloCotas) {
        this.caminhoRelatorioTituloCotas = caminhoRelatorioTituloCotas;
    }


    public Integer getNumeroRelatorio() {
        return numeroRelatorio;
    }

    public void setNumeroRelatorio(Integer numeroRelatorio) {
        this.numeroRelatorio = numeroRelatorio;
    }

    public Date getDataHoraAprovacao() {
        return dataHoraAprovacao;
    }

    public void setDataHoraAprovacao(Date dataHoraAprovacao) {
        this.dataHoraAprovacao = dataHoraAprovacao;
    }

    public Pessoa getResponsavelAprovacao() {
        return responsavelAprovacao;
    }

    public void setResponsavelAprovacao(Pessoa responsavelAprovacao) {
        this.responsavelAprovacao = responsavelAprovacao;
    }

    public Date getDataAceiteRecusaTcraeCar() {
        return dataAceiteRecusaTcraeCar;
    }

    public void setDataAceiteRecusaTcraeCar(Date dataAceiteRecusaTcraeCar) {
        this.dataAceiteRecusaTcraeCar = dataAceiteRecusaTcraeCar;
    }

    public Pessoa getTecnicoResponsavelAceiteRecusaTcraeCar() {
        return tecnicoResponsavelAceiteRecusaTcraeCar;
    }

    public void setTecnicoResponsavelAceiteRecusaTcraeCar(Pessoa tecnicoResponsavelAceiteRecusaTcraeCar) {
        this.tecnicoResponsavelAceiteRecusaTcraeCar = tecnicoResponsavelAceiteRecusaTcraeCar;
    }

    public CAR getCar() {
        return car;
    }

    public void setCar(CAR car) {
        this.car = car;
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

    public Projecao getProjecaoGeorreferenciamento() {
        return projecaoGeorreferenciamento;
    }

    public void setProjecaoGeorreferenciamento(Projecao projecaoGeorreferenciamento) {
        this.projecaoGeorreferenciamento = projecaoGeorreferenciamento;
    }

    public String getArquivoGeorreferenciamento() {
        return arquivoGeorreferenciamento;
    }

    public void setArquivoGeorreferenciamento(String arquivoGeorreferenciamento) {
        this.arquivoGeorreferenciamento = arquivoGeorreferenciamento;
    }

    public Integer getPrazoVigenciaTCRAE() {
        return prazoVigenciaTCRAE;
    }

    public void setPrazoVigenciaTCRAE(Integer prazoVigenciaTCRAE) {
        this.prazoVigenciaTCRAE = prazoVigenciaTCRAE;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }

    public String getCaminhoCertidaoITR() {
        return caminhoCertidaoITR;
    }

    public void setCaminhoCertidaoITR(String caminhoCertidaoITR) {
        this.caminhoCertidaoITR = caminhoCertidaoITR;
    }

    public Date getDataHoraExclusao() {
        return dataHoraExclusao;
    }

    public void setDataHoraExclusao(Date dataHoraExclusao) {
        this.dataHoraExclusao = dataHoraExclusao;
    }

    public Pessoa getPessoaExclusao() {
        return pessoaExclusao;
    }

    public void setPessoaExclusao(Pessoa pessoaExclusao) {
        this.pessoaExclusao = pessoaExclusao;
    }

    public List<ContaCorrenteCompensacao> getContaCorrenteCompensacoes() {
        return contaCorrenteCompensacoes;
    }

    public void setContaCorrenteCompensacoes(List<ContaCorrenteCompensacao> contaCorrenteCompensacoes) {
        this.contaCorrenteCompensacoes = contaCorrenteCompensacoes;
    }

    public Date getDataRecusaAnaliseTcraeCar() {
        return dataRecusaAnaliseTcraeCar;
    }

    public void setDataRecusaAnaliseTcraeCar(Date dataRecusaAnaliseTcraeCar) {
        this.dataRecusaAnaliseTcraeCar = dataRecusaAnaliseTcraeCar;
    }

    public Pessoa getTecnicoResponsavelRecusaTcraeCar() {
        return tecnicoResponsavelRecusaTcraeCar;
    }

    public void setTecnicoResponsavelRecusaTcraeCar(Pessoa tecnicoResponsavelRecusaTcraeCar) {
        this.tecnicoResponsavelRecusaTcraeCar = tecnicoResponsavelRecusaTcraeCar;
    }

    public String getMotivoRecusaAnaliseTcraeCar() {
        return motivoRecusaAnaliseTcraeCar;
    }

    public void setMotivoRecusaAnaliseTcraeCar(String motivoRecusaAnaliseTcraeCar) {
        this.motivoRecusaAnaliseTcraeCar = motivoRecusaAnaliseTcraeCar;
    }

    public CarAreaImovelTcrae getCarAreaImovelTcrae() {
        return carAreaImovelTcrae;
    }

    public void setCarAreaImovelTcrae(CarAreaImovelTcrae carAreaImovelTcrae) {
        this.carAreaImovelTcrae = carAreaImovelTcrae;
    }

    public List<NumeroMatriculaCar> getMatriculas() {
        return matriculas;
    }

    public void setMatriculas(List<NumeroMatriculaCar> matriculas) {
        this.matriculas = matriculas;
    }

    public Date getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(Date dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getCodigoSeguranca() {
        return codigoSeguranca;
    }

    public void setCodigoSeguranca(String codigoSeguranca) {
        this.codigoSeguranca = codigoSeguranca;
    }

    public SituacaoPagamentoTcrae getSituacaoPagamentoTcrae() {
        return situacaoPagamentoTcrae;
    }

    public void setSituacaoPagamentoTcrae(SituacaoPagamentoTcrae situacaoPagamentoTcrae) {
        this.situacaoPagamentoTcrae = situacaoPagamentoTcrae;
    }

    public List<ProcessoAdministrativoBoleto> getProcessoAdministrativoBoletosTcrae() {
        return processoAdministrativoBoletosTcrae;
    }

    public void setProcessoAdministrativoBoletosTcrae(List<ProcessoAdministrativoBoleto> processoAdministrativoBoletosTcrae) {
        this.processoAdministrativoBoletosTcrae = processoAdministrativoBoletosTcrae;
    }

    public boolean isAnteriorCobrancaSeparada() {
        return anteriorCobrancaSeparada;
    }

    public void setAnteriorCobrancaSeparada(boolean anteriorCobrancaSeparada) {
        this.anteriorCobrancaSeparada = anteriorCobrancaSeparada;
    }

    public Pessoa getRequerentePrincipal() {
        return requerentePrincipal;
    }

    public void setRequerentePrincipal(Pessoa requerentePrincipal) {
        this.requerentePrincipal = requerentePrincipal;
    }
}
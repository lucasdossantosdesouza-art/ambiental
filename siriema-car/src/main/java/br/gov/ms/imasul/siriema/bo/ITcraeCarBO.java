package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.Bioma;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import com.vividsolutions.jts.io.ParseException;
import org.codehaus.jettison.json.JSONException;
import org.opengis.feature.Feature;

import javax.ejb.Local;
import javax.validation.ConstraintViolationException;
import java.io.IOException;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

@Local
public interface ITcraeCarBO extends IBaseBO<TcraeCar> {

    List<TcraeCar> findlistTcraeCar(Pessoa pessoa);

    CAR findByNumero(String numero);

    List<CAR> findAllByNumeroAndRequerenteOrProcurador(String numero, Pessoa pessoa);

    Map<ClasseAreaImovel, AreaImovel> processaGeorreferenciamento(
            TcraeCar model, List<Feature> features, Projecao projecao) throws SGIException;

    Map<ClasseAreaImovel, AreaImovel> processaArquivoGeorreferenciamento(TcraeCar model) throws SGIException;

    void preProcessamentoArquivoGeorreferenciamento(TcraeCar model) throws SGIException;

    void preProcessamentoGeorreferenciamento(TcraeCar model, List<Feature> features, Projecao projecao);

    boolean contemMovimentacoesDeDoacaoAguardandoAprovacaoOuAprovada(TcraeCar model);

    boolean TcraeCarEstaComSituacaoAprovado(CAR model);

    void criaContasCorrenteTcrae(Map<ClasseAreaImovel, AreaImovel> feicoes, TcraeCar model) throws Exception;

    List<MovimentacaoCompensacao> verificaPossuiCompensacoesVinculadas(TcraeCar tcraeCar);

    TcraeCar findTcraeCarByNumeroRelatorio(String numeroTituloCotas);

    void insereAreaImovelGIS(TcraeCar model, Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao) throws Exception;

    void excluirTcrae(TcraeCar model, Pessoa loggedIn);

    void validaDocumentoNumeroMatriculaClasse145(CAR car);

    void validaSePossuiMovimentacaoesDoacaoPendente(TcraeCar model) throws IOException, JSONException;

    void armazenaRegimeDeUsoTcraeCar(TcraeCar tcraeCar, Map<ClasseAreaImovel, AreaImovel> feicoes, Projecao projecao) throws Exception;

    List<CarAreaImovelTcrae> findGeoCarmsAreaTCRAE(TcraeCar model);

    void criaPendenciaDocumentacaoTCRAEEDeixaCarPendente(TcraeCar model, RazaoCompensacao razaoCompensacao);

    boolean possuiMovimentacoesAtivasDeCRAE(TcraeCar model);

    boolean intersectAreaParamComCRAE(CAR car, ClasseAreaImovel classeAreaImovel, String geometry, Projecao projecao) throws Exception;

    void saveContaCorrenteComPantanalCerrado(List<ContaCorrenteCompensacao> contaCorrenteCompensacoesCrae, TcraeCar model);

    List<TcraeCar> findAllByCAR(CAR car);

    boolean contemBiomaPantanal(String geometry, Projecao projecaoGeorreferenciamento) throws Exception;

    List<Bioma> getTcraeBiomas(String geometry, Projecao projecaoGeorreferenciamento) throws Exception;

    void recusarTCRAE(TcraeCar tcraeCar, Pessoa tecnicoResponsavelRecusa, String motivoRecusaTCRAE, List<TransacaoMovimentacaoCompensacao> transacoes);

    List<TransacaoMovimentacaoCompensacao> findTransacoesByTcraeCar(TcraeCar tcraeCar);

    boolean existeTcraeAguardandoDocumentacao(TcraeCar tcraeCar);

    List<TcraeCar> findAllByCARAndDiferenteDeSituacoes(CAR car, EnumSet<SituacaoTcraeCar> situacoes);

    String buscaWktCrae(TcraeCar model) throws Exception;

    Map<Integer, AreaImovel> verificaSobreposicaoAreaTcraeEMatriculasIndividualizada(Map<ClasseAreaImovel, AreaImovel> feicoesCrae, CAR car, Projecao projecaoGeorreferenciamento) throws SGIWarnException, ParseException;

    double somaAreaTCRAEByCAR(CAR car) throws SGIException;

    List<TcraeCar> findAllTCRAEsByFilters(Class<TcraeCar> clazz, Map<String, Object> filters, QuerySorting sorting,
                                          QueryPaging paging) throws ClassNotFoundException;

    Long countAllTCRAEsByFilters(Map<String, Object> filters) throws SGIException;

    TcraeCar findTcraeCarByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao);

    List<ProcessoAdministrativoBoleto> findBoletosByTcraeCarAndSituacoes(TcraeCar tcraeCar, EnumSet<SituacaoBoleto> situacoes) throws SGIException;

    List<ProcessoAdministrativoBoleto> findAllBySituacaoUltimoBoletoByTcraeCar(EnumSet<SituacaoBoleto> situacaoBoleto, TcraeCar tcraeCar) throws SGIException;

    List<ProcessoAdministrativoBoleto> verificaBoletoVencidoTcraeEGeraUmNovoBoleto(CAR car) throws SGIException;

    TcraeCar saveTcrae(TcraeCar model) throws Exception;

    void verificaBoletoVencidoEGeraUmNovoBoleto(List<ProcessoAdministrativoBoleto> boletosEmitidos) throws SGIException;

    List<ProcessoAdministrativoBoleto> geraProcessosAdministrativosBoletosEGeraBoletoQuandoVencido(CAR car);

    List<ContaCorrenteCompensacao> verificaSaldoTcraeNegativo(TcraeCar model, Map<ClasseAreaImovel, AreaImovel> feicoes) throws SGIException;

    List<TcraeCar> findAllTcraeCarAndSituacao(CAR model, EnumSet<SituacaoTcraeCar> situacaoesTcraeCar) throws SGIException;

    CarAreaImovel convertWKT(CarAreaImovelTcrae carAreaImovelTcrae) throws Exception;

    boolean validaTeporariedadeDeCompensacoes(TcraeCar model);

    void possuiMovimentacaoCompensacaoPorContaCorrente(TcraeCar model, List<ContaCorrenteCompensacao> contasTela);
}

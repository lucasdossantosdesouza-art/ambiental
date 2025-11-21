package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.dto.request.blockchain.CARRequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.PessoaFisicaRequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.PessoaRequestDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchainCar;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.exception.MovimentacaoCompensacaoException;
import br.gov.ms.imasul.siriema.exception.SaldoMovimentacaoInvalidoException;
import br.gov.ms.imasul.siriema.wrapper.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import feign.Response;
import org.apache.http.client.ClientProtocolException;
import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jettison.json.JSONException;
import org.opengis.feature.Feature;

import javax.ejb.Local;
import javax.validation.ConstraintViolationException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

/**
 *
 */
@Local
public interface ICarBO extends IBaseBO<CAR> {

	CARRequestDTO CAR_Para_CARRequestDTO(CAR model);

	PessoaRequestDTO Pessoa_Para_PessoaRequestDTO(Pessoa model);

	PessoaFisicaRequestDTO PessoaFisica_Para_PessoaFisicaRequestDTO(PessoaFisica model);

	<E extends IBaseEntity> CAR saveAndCommit(E model) throws SGIException, ConstraintViolationException;

	List<DocumentoReservaLegalAprovada> getDocumentoReservaLegalAprovadas(
			CAR model) throws SGIException;

	CAR findCARByImovel(Imovel imovel) throws SGIException;

	CAR concluir(CarConcluido carConcluido, CAR model, boolean b, boolean validaRegulaizacaoPassivoRL)
			throws SGIException;

	List<HistoricoBlockchainCar> recuperaHistoricoBlockchainCarInscricao(Integer carId) throws SGIException;
	List<HistoricoBlockchainCar> recuperaHistoricoBlockchainCarAnaliseTecnica(Integer carId) throws SGIException;


	boolean validateAddDocumentoPropriedadePessoa(
			DocumentoPropriedadePessoa documentoPropriedadePessoa,
			List<DocumentoPropriedadePessoa> listDocumentoPropriedadePessoa,
			List<ProcessoAdministrativoParticipe> listParticipantes)
			throws SGIException;

	List<CAR> findByPessoa(Pessoa pessoa, QueryPaging paging)
			throws SGIException;

	String countByPessoa(Pessoa pessoa) throws SGIException;

	List<DocumentoPropriedadeImovel> getDocumentoPropriedadeImoveis(CAR model)
			throws SGIException;

	TituloCotaReservaLegal getTituloCotaReservaLegal(CAR model)
			throws SGIException;

	List<DocumentoComprobatorioCar> getDocumentosComprobatoriosCar(
			CAR model) throws SGIException;

	CAR findByNumeroESituacao(String numero,
			EnumSet<SituacaoCar> situacoesCar) throws SGIException;

	List<AlternativaCompensacaoCar> getAlternativasCompensacaoCar(
			CAR model) throws SGIException;

	void deletePassivoInfracaoByCar(CAR model) throws SGIException;

	List<PassivoInfracaoCar> getPassivoInfracoesCar(CAR model)
			throws SGIException;

	List<PradeCar> getPradesCar(CAR model) throws SGIException;

	CAR saveDadosGerais(
			CAR model,
			List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes)
			throws SGIException;

	CAR saveDocumentacao(
			CAR model,
			TituloCotaReservaLegal tituloCotaReservaLegal,
			List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovadas,
			Boolean processaDocumentoReseervalegal,
			DispensaDocumento dispensaDocumento,
			List<ComprovanteDispensaDocumento> listComprovanteDispensaDocumentos)
			throws SGIException;

	CAR saveGeorreferenciamento(CAR model, ProcessoAdministrativoParticipe responsavelTecnico, Projecao projecaoGeorreferenciamento)
			throws SGIException;

	CAR saveRegularizacaoPassivo(CAR model, TermoAjusteConduta termo,
			List<PradeCar> listPradeCar,
			List<AlternativaCompensacaoCar> alternativasCompensacaoCar)
			throws SGIException;

	List<AreaImovel> getAreaImoveis(CAR model) throws SGIException;

	List<AlternativaCompensacaoCar> findAreaCompensacaoByTipo(CAR model,
			TipoAlternativaCompensacaoCar tipo) throws SGIException;

	void verificaPassivoApp(CAR model, Projecao projecaoGeorreferenciamento);

	Double getAreaDeRecomposicaoDeApp(CAR model);

	void evictCARCacheByIdCAR(Integer id);

	void deleteAnaliseAutomaticaCar(CAR model) throws SGIException;

	List<CAR> getCarByReferencia(CAR model) throws SGIException;

	Boolean atualizaAreaImovelByCAR(CAR car);

	List<PessoaFisica> processaArquivoConcessionarios(InputStream file)
			throws SGIException;

	List<PessoaFisica> processaCSVConcessionarios(InputStream file)
			throws SGIException;

    void cancelaPendencias(CAR model);

    void resolvePendencias(CAR model);

    void enviaEmailPosAnaliseAutomatica(CAR model);

	List<ProcessoReservaLegalAndamentoCAR> getProcessosReservaLegalAndamentoCAR(
			CAR model) throws SGIException;

	List<CAR> getCarBySituacaoAndSituacaoBoleto(SituacaoCar situacaoCar,
			SituacaoBoleto situacaoBoleto) throws SGIException;

	Boleto getBoleto(CAR model) throws SGIException;

	public Boleto getBoletoAtivacao(CAR model) throws SGIException;

	CAR findByCodigoSeguranca(String codigo) throws SGIException;

	Double getAreaReservaLegalExigidaLei(Imovel imovel)
			throws SGIException;

	Double getTotalAreaReservaLegalAprovada(CAR model)
			throws SGIException;

	Double getTotalAreaReservaLegalPosposta(CAR model)
			throws SGIException;

	boolean deveCalcularDeficitReservaLegal(CAR model)
			throws SGIException;

	Double getDeficitReservaLegal(CAR model) throws SGIException;

	List<CAR> findAllDiferenteDeSituacao(EnumSet<SituacaoCar> situacoes)
			throws SGIException;

	List<CAR> findAllCarsAceite(PessoaFisica tecnico)
			throws SGIException;

	List<CAR> findAllCarsAceite(PessoaFisica tecnico, int startingAt,
			int maxPerPage) throws SGIException;

	List<Tramitacao> findAllCarsPendenteNaTramitacao(CAR model)
			throws SGIException;

	List<CAR> findAllCarsNaoAceite(PessoaFisica tecnico)
			throws SGIException;

	List<CAR> findAllCarsNaoAceite(PessoaFisica tecnico, int startingAt,
			int maxPerPage) throws SGIException;

	List<CAR> findAllCarsEncaminhados(PessoaFisica tecnico)
			throws SGIException;

	List<CAR> findAllCarsEncaminhados(PessoaFisica tecnico,
			int startingAt, int maxPerPage) throws SGIException;

	List<CAR> findAllCarsPendentesCI(CentroInformacao centroInformacao)
			throws SGIException;

	List<CAR> findAllCarsPendentesCI(CentroInformacao centroInformacao,
			int startingAt, int maxPerPage) throws SGIException;

	List<CAR> findAllCarsByInscrito(PessoaFisica tecnico,
			int startingAt, int maxPerPage) throws SGIException;

    void concluirCarRetificado(CAR model,
                               List<ProcessoAdministrativoParticipe> listParticipantes);

	CAR reprocessar(CAR model)throws SGIException;

    CAR reprocessar(CarConcluido carConcluido, Projecao projecaoGeorreferenciamento) throws SGIException;

	List<AlternativaCompensacaoCar> findAlternativasByCarCompensacao(
			CAR car) throws SGIException;

	List<AreaImovel> getAreaImovelByClasseAndCar(CAR model,
			EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException;

	Boleto emitirBoleto(CAR model, Boleto boleto, Pessoa pessoaBoleto)
			throws SGIException;

	public Boleto emitirBoletoReativacao(CAR model, Boleto boleto, Pessoa pessoaBoleto)
			throws SGIException;

	Map<CAR, Map<ClasseAreaImovel, Double>> validaGeorreferenciamento(
			CAR model) throws SGIException;

	List<CAR> findAllBySituacao(EnumSet<SituacaoCar> situacoes)
			throws SGIException;

	List<CAR> getAllCarInscrito() throws SGIException;

	boolean hasConflito(CAR model) throws SGIException;

	boolean hasNotificacao(CAR model) throws SGIException;

	List<PradeCar> findPradeCarByCar(CAR car) throws SGIException;

	List<AlternativaCompensacaoCar> findAlternativaCompensacaoByCarAndTipo(
			CAR car, TipoAlternativaCompensacaoCar tipoAlternativa)
			throws SGIException;

	List<PessoaFisica> saveListaConcessionarios(CAR model,
			List<PessoaFisica> listPF) throws SGIException;

	CAR findByNumero(String numero) throws SGIException;

	String getPrazoPradaRegeneracao();

	String getPrazoPradaRecomposicao();

	String getPrazoCompensacao();

	String getPrazoAlternativaRL(CAR model);

	String getPrazoAlternativaAPP(CAR model);

	CAR savePreProcesso(CAR model) throws SGIException;

	List<UnidadeConservacao> unidadeConservacaoBioma(List<Bioma> biomas)
			throws SGIException;

	List<UnidadeConservacao> unidadeConservacao()
			throws SGIException;

	List<AlternativaCompensacaoCar> getAlternativasCompensacaoCarByTipoAndCarNaoAprovado(
			CAR car, TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar)
			throws SGIException;

	void resolvePendenciaDocumental(CAR model) throws SGIException;

	EtapaGeorreferenciamentoCAR getEtapaGeorreferenciamento(CAR car)
			throws SGIException;

	void preProcessamentoArquivoGeorreferenciamento(CAR model)
			throws Exception;

	void preProcessamentoGeorreferenciamento(CAR model,
			List<Feature> features, Projecao projecao);

	Map<ClasseAreaImovel, AreaImovel> processaArquivoGeorreferenciamento(
			CAR model) throws SGIException, JSONException;

	Map<ClasseAreaImovel, AreaImovel> processaGeorreferenciamento(
			CAR model, List<Feature> features, Projecao projecao)
			throws SGIException, JSONException;

	void processaDetalhesImovel(CAR model,
			Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao)
			throws Exception;

	void processaSobreposicoesImovel(CAR model,
			Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao);

	Boolean isPassivoDeApp(CAR model);

	CAR getLastReferencia(CAR model);

	DispensaDocumento getDispensaDocumentos(CAR model)
			throws SGIException;

	void resolvePendenciaDocumentalDosParticipes(
			List<PessoaDocumento> listDocumentosPessoais);

	List<CAR> findByAnyPessoa(Pessoa pessoa, QueryPaging paging)
			throws SGIException;

	void resolvePendenciaCar(CAR model,
			TipoPendenciaProcessoAdministrativo tipoPendencia);

	String geraAppAreaProtegida(AreaImovel areaProtegida,
			Projecao projecao);

	String getBufferEscadinha(CAR model, AreaImovel areaImovel)
			throws JSONException;

	RetornoSicar getRetornoSicar(CAR model) throws SGIException;

	List<CAR> getCarsRetificado(CAR model);

	Long countAllBySituacao(EnumSet<SituacaoCar> situacoes)
			throws SGIException;

	List<CarGraphicWrapper> countAllBySituacaoAndPeriodo(
			EnumSet<SituacaoCar> situacoes, Date startDate, Date endDate)
			throws SGIException;

	ModulosFiscaisGraphicWrapper getCountModulosFiscaisToChartBySituacoes(
			EnumSet<SituacaoCar> situacoes) throws SGIException;

	List<CarGraphicWrapper> countAllPRABySituacao(
			EnumSet<SituacaoCar> validSituations, Date startDate, Date endDate);

	List<CarGraphicWrapper> countAreasByPeriodoAndSituacaoCar(
			Date startDate, Date endDate, EnumSet<SituacaoCar> validSituations,
			EnumSet<ClasseAreaImovel> classes);

	List<CAR> findAllByTipoPendenciaAndAlternativaCompensacao(
			TipoPendenciaProcessoAdministrativo tipoPendenciaProcessoAdministrativo,
			SituacaoPendencia situacaoPendencia);

	void preProcessamentoRegularizacaoPassivo(CAR model);

	void criaContasCorrentes(Map<ClasseAreaImovel, AreaImovel> feicoes,
			TipoAlternativaCompensacaoCar tipoAlternativa, CAR model)
			throws JsonParseException, JsonMappingException,
			ClientProtocolException, JSONException, IOException,
			SaldoMovimentacaoInvalidoException, Exception;

	void limparCacheBancoAposAnaliseAutomatica();

	List<CAR> findAllCarsEmProcessamento() throws SGIException;

	Boolean carMenorQueQuatroModulosOuAnteriorDataLimite(CAR model);

	CAR reprocessarTodos(CarConcluido carConcluido) throws SGIException;

	CAR verificaSeCarPendente(CAR car);

	CAR setupNewCar(CAR model);

	MovimentacaoCompensacao geraMovimentacaoByTipo(CAR carOrigem,
			CAR carDestino, Double area,
			TipoAlternativaCompensacaoCar tipoCompensacao, Bioma bioma, TipoTemporariedadeTCRAE tipoTemporariedadeTCRAE, Integer duracao)
			throws SGIException;

	List<MovimentacaoCompensacao> findAllMovimentacoesDoacao(CAR model,
			TipoAlternativaCompensacaoCar tituloDeCotaDeReservaLegalEmCondominio);

	void cancelaMovimentacao(MovimentacaoCompensacao movimentacao);

	Boolean possuiContaCorrenteCompensacaoCRAE(CAR car);

	List<Fitofisionomia> findFitofisionomiasByBioma(Bioma bioma)
			throws Exception;

	Map<Bioma, Double> getMapSaldoCompensacaoCarTCRAE(CAR car,
			List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAE);

	ContaCorrenteCompensacao getSaldoCompensacaoCarTCRLC(CAR model);

	List<MovimentacaoCompensacao>  getAllMovimentacoesTCRAE(CAR model);

	List<MovimentacaoCompensacao> getAllMovimentacoesTCRAE(TcraeCar tcraeCar);

	List<MovimentacaoCompensacao> getAllMovimentacoesDoacaoTCRLC(CAR model);

	List<MovimentacaoCompensacao> getAllMovimentacoesPedidoTCRLC(CAR model);

	List<MovimentacaoCompensacao> getAllMovimentacoesTCRLC(CAR model, RazaoCompensacao razaoCompensacao);

	List<ContaCorrenteCompensacao> getAllContasCorrenteComSaldoAtualTCRAE(
			CAR model);

	List<ContaCorrenteCompensacao> getAllContasCorrenteComSaldoAtualTCRAE(
			TcraeCar tcraeCar);

	List<ContaCorrenteCompensacao> getAllContasCorrenteComSaldoAtualTCRLC(CAR model);

	List<MovimentacaoCompensacao> findMovimentacoesCompensacaoTCRAEAprovadasByCarOrigem(
			CAR car) throws Exception;

	List<MovimentacaoCompensacao> findMovimentacoesCompensacaoTCRAEAguardandoAprovacaoAprovadasByCarOrigem(
			CAR car) throws Exception;

	void cancelarMovimentacaoCompensacaoTCRAE(
			MovimentacaoCompensacao movimentacaoCompensacao,
			RazaoCancelamentoCompensacao razaoCancelamentoCompensacao,
			PessoaFisica pessoaLogada) throws Exception;

	void cancelarMovimentacaoCompensacaoTCRLC(
			MovimentacaoCompensacao movimentacaoCompensacao,
			RazaoCancelamentoCompensacao razaoCancelamentoCompensacao,
			PessoaFisica pessoaLogada) throws Exception;

	MovimentacaoCompensacao validaRemocaoAlternativaCompensacao(
			AlternativaCompensacaoCar alternativaCompensacaoCar);

	void saveMovimentacaoCompensacaoTCRAE(CAR model,
			List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAE);

	void saveMovimentacaoCompensacaoTCRLC(CAR model,
			List<MovimentacaoCompensacao> movimentacoesDoacaoTCRLC);

	void deleteMovimentacoesPendente(
			ContaCorrenteCompensacao contaCorrenteToRemoveMovimentacoesPendente)
			throws SGIException;

	Map<ClasseAreaImovel, AreaImovel> getMapFeicoes(CAR model);

	void removeMovimentacao(MovimentacaoCompensacao movimentacao) throws Exception;

	void removeMovimentacoesByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao);

	void removeAlternativaCompensacao(
			AlternativaCompensacaoCar alternativaCompensacaoCar) throws Exception;

	void criaMovimentacaoAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar);

	boolean possuiMovimentacoesAtivasDeCRAE(CAR model);

	CAR refreshModelTemporariedadeCRAR(CAR model);

	void tornarCarsSemNumeroEDataInscricaoIncompleto() throws Exception;

	MovimentacaoCompensacao getMovimentacaoByAlternavivaCompensacao(
			AlternativaCompensacaoCar alternativaCompensacaoCar);

	List<DemonstrativoCadastroCAR> findAllDemonstrativosCAR()
			throws Exception;

	List<DemonstrativoCadastroCAR> findDemonstrativosCARByRepresentado(
			String cnpjRepresentado, Map<String, Object> filtersPesquisa) throws Exception;

	void enviaEmails(CAR model,
			List<ProcessoAdministrativoParticipe> listParticipantes,
			List<AlternativaCompensacaoCar> alternativasCompensacaoCar)
			throws FalhaEnvioEmailException;

	void resolveConflitosPerimetroAnteriores(CAR model);

	List<ConflitoPerimetroCar> getConflitosPerimetroByCAR(CAR model)
			throws SGIException;

	List<CAR> construirListaCarsPendentesPorConflitoDePerimetro(
			List<ConflitoPerimetroCar> conflitos);

	void enviaEmailPendenciaConflitoPerimetroFromCars(
			List<CAR> carsPendentes) throws Exception;

	List<TransacaoMovimentacaoCompensacao> getListTransacoesTCRAE(CAR model)
			throws SGIException;

	CAR processaRegrasConflitoPerimetro(CAR car);

	List<ConflitoPerimetroCar> getConflitosPerimetroByCarOrCarConflito(CAR model) throws SGIException;

	List<DocumentoTecnicoCar> getDocumentoTecnicoCars(CAR model);

	List<CAR> getAllCarsAte4Modulos(List<String> cars);

	void processaCARsSemContaCorrenteTCRAE();

	void processarCARSemMovimentacao();

	void trocarProcurador(CAR model, Pessoa novoProcurador, Pessoa procuradorParaRemover, List<ProcessoAdministrativoParticipe> listParticipantes);

	void validaAdicionarAlternativaCompensacao(ValidacaoCompensacao validacaoCompensacao);

	Boolean ehProcuradorDeEmpresaDireitoPublico(Pessoa pessoa);

	void saveAnexoTermoCrae(MovimentacaoCompensacao transacaoCRAE,
			Pessoa loggedIn);

	Integer getNumeroTermoTcrae(MovimentacaoCompensacao transacao);

	boolean validaImpressaoTermo(AlternativaCompensacaoCar alternativaCompensacaoCar);

	String retornaArquivoMovimentacao(AlternativaCompensacaoCar alternativaCompensacaoCar);

	void updateMovimentacao(MovimentacaoCompensacao transacao);

	String geraCodigoSeguranca(CAR model);

	void preProcessamentoMatriculasImovel(CAR model);

    void validarAreaConstituicaoReservaLegalEmCondominio(CAR model, Map<ClasseAreaImovel, AreaImovel> feicoes);

	boolean existeSaldoContaCorrenteCompensacaoTCRAE(
			ContaCorrenteCompensacao contaCorrenteCompensacao,
			List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAE,
			Double areaPedinte);

	boolean existeSaldoContaCorrenteCompensacaoTCRLC(ContaCorrenteCompensacao contaCorrenteConpensacao,
													 List<MovimentacaoCompensacao> movimentacoesDoacaoTCRLC,
													 Double areaTCRLCBeneficiado);

	boolean isPossuiRLEmOutroImovelCondominioEPossuiMenosDeQuatroModulosFiscais(CAR car);

	boolean isPossuiRLEmOutroImovelCondominio(CAR car);

	boolean isImovelPossuiMenosOuIgualQuatroModulosFiscais(CAR car);

	List<MovimentacaoCompensacao> getMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(CAR car);

	void atualizaAreaImoveisParaAtivo(CAR model);

	RetornoSicar getCodigoMascaraImovel (CAR model) throws SGIException;

	void atualizaContaCorrenteTCRAE(CAR car, ContaCorrenteCompensacao conta);

	void atualizaContaCorrenteTCRAE(TcraeCar tcraeCar, ContaCorrenteCompensacao conta);

	void desfazAtualizacaoContaCorrenteTCRAE(CAR car, ContaCorrenteCompensacao conta);

	void desfazAtualizacaoContaCorrenteTCRAE(TcraeCar tcraeCar, ContaCorrenteCompensacao conta);

	ContaCorrenteCompensacao getBiomaTCRAE(CAR model);

	List<Bioma> buscaBiomasTCRAE(CAR car);

	void criarPendenciaDocumental(CAR model);

    void deleteProcessoAdministrativoParticipes(CAR model);

    void saveProcessoAdministrativoParticipe(CAR model);

	void enviaEmailParaParticipesComAvisoTrocaMatricula(CAR model, Pessoa pessoa) throws FalhaEnvioEmailException;

    List<NumeroMatriculaCar> getNumeroMatriculasCAR(CAR model);

    void enviaEmailAtualizacaoParticipes(Pessoa pessoaLogada, List<ProcessoAdministrativoParticipe> participesAntigos, CAR model) throws FalhaEnvioEmailException;

	boolean validaCarComCompensacoes(CAR car);

	boolean possuiSolicitacaoCancelamentoCARDeferida(CAR model);

	boolean validaCarComContaCorrente(CAR car);

	void geraNumeroRelatorioTcrae(TcraeCar tcraeCar);

	TransacaoMovimentacaoCompensacao saveTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao);

	TransacaoMovimentacaoCompensacao updateTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao);

	void removeTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) throws Exception;

	TcraeCar saveTcrae(TcraeCar tcraeCar);

	List<MovimentacaoCompensacao> getMovimentacoesCompensacoesByBeneficiario(CAR model, SituacaoMovimentoCompensacao compensacao);

	List<MovimentacaoCompensacao> getMovimentacoesCompensacoesByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao);

	List<ContaCorrenteCompensacao> getPossuiContaCorrenteTCRAE(CAR model, TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar);

    MovimentacaoCompensacao updateMovimentacaoCompensacao(MovimentacaoCompensacao movimentacaoCompensacao);

    boolean reiniciarSequenceTransacaoMovimentacaoCompensacao();

	ContaCorrenteCompensacao findContaCorrenteCompensacaoByTipoAlternativaCompensacaoCarEBioma(AlternativaCompensacaoCar alternativaCompensacaoCar);

	ContaCorrenteCompensacao findContaCorrenteCompensacaoByTcraeCARAndTipoAlternativaCompensacaoCarEBioma(TcraeCar tcraeCar, AlternativaCompensacaoCar alternativaCompensacaoCar);

	List<ProcessoAdministrativoPendencia> getPendenciaByProcessoAdministrativoAndTipo(
			CAR model, TipoPendenciaProcessoAdministrativo tipoPendencia);

	List<MovimentacaoCompensacao> getCarPossuiMovimentacoesDoadorTCRAE(CAR car);

	List<MovimentacaoCompensacao> getCarPossuiMovimentacoesDoadorTCRAE(TcraeCar tcraeCar);

	List<MovimentacaoCompensacao> getMovimentacoesByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacao);

	Double calculaSaldoAtualTCRAE(ContaCorrenteCompensacao contaCorrenteCompensacao);

	void aceitarRecusarMovimentacoesCompensacaoTCRAE(CompensacaoTCRAEWrapper compensacaoTCRAEWrapper);

	ProcessoAdministrativoPendencia findPendenciaDocumentalTCRAEByProcessoAdministrativo(CAR model, TipoPendenciaProcessoAdministrativo documentalTcrae);

	List<ProcessoAdministrativoPendencia> findPendenciaDocumentalTCRAEByProcessoAdministrativoList(CAR model, TipoPendenciaProcessoAdministrativo documentalTcrae);

	List<ProcessoAdministrativoPendencia> findPendenciasDocumentalTCRAEAberta(ProcessoAdministrativo processoAdministrativo, SituacaoPendencia situacaoPendencia, TipoPendenciaProcessoAdministrativo tipoPendencia);

	void saveProcessoPendencia(List<ProcessoAdministrativoPendencia> pendencias);

	TcraeCar buscaTcraeCarByCar(CAR model);

	List<TcraeCar> buscaListTcraeCarByCar(CAR model);

    void salvarDocumentoTCRAEEFechaPendenciaDocumental
			(CAR car, TcraeCar tcraeCarCompensacao, Pessoa pessoa, List<DocumentoPropriedadeImovel> documentoPropriedadeImovelList);

	void confirmaDocumentacaoBeneficiarioSolicitacaoCompensacaoReservaLegal(CAR car, List<MovimentacaoCompensacao> movimentacoesCompensacao);

	void confirmaDocumentacaoBeneficiarioTermoCompensacaoReservaLegal(CAR car, List<MovimentacaoCompensacao> movimentacoes);

	List<ProcessoAdministrativoPendencia> verificaseNaoExistemPedencias(CAR model);

	void salvarDocumentoSolicitacaoTCRAEEFechaPendenciaDocumental(TcraeCar tcraeCarCompensacao, ProcessoAdministrativoPendencia pendencia, Pessoa pessoa);

	void criaTcraeCar(CAR model);


	boolean contemMovimentacoesDeDoacaoAguardandoAprovacaoOuAprovada(CAR model);

	boolean foiAlteradoShapeCRAEparaAnteior();

	MovimentacaoCompensacao getMovimentacaoByAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar);

	MovimentacaoCompensacao getMovimentacaoComTransacaoAndSolicitacaoByAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar);

	ProcessoAdministrativoDocumento salvarProcessoAdministrativoDocumentoTCRAE(CAR model, String caminhoArquivo, CodigoDocumentoTCRAE codigoDocumentoTCRAE);

	List<CAR> getDocumentacaoTCRAECAR();

	String getCaminhoTermoCompensacaoReserva(CAR carOrigem, CAR carDestino);

	List<MovimentacaoCompensacao> findMovimentacoesAndTransacoesAlternativaCompensacaoByCar(CAR carDestino);

	void saveMovimentacaoDocumentacaoTCRAECAR(CAR model, List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAE);

	boolean areaCraeEstaForaDoImovel();

	boolean TcraeCarEstaComSituacaoAprovado(CAR model);

    void resetarVariavelQueVerificaAreaCrae();

	List<TransacaoMovimentacaoCompensacao> findTransacaoesMovimentacaoCompensacaoCar(CAR model);

	AlternativaCompensacaoCar criarMovimentacoesCompensacaoTCRAE(String numeroTcrae, AlternativaCompensacaoCar alternativaCompensacaoCar) throws SGIWarnException, MovimentacaoCompensacaoException;

    AlternativaCompensacaoCar getAlternativasCompensacaoCarByMovimentacaoCompensacao(MovimentacaoCompensacao movimentacaoCompensacao);

    MovimentacaoCompensacao geraNumeroRelatorioSolicitacaoBeneficiario(MovimentacaoCompensacao transacaoCRAE);

    void salvarCompensacaoBeneficiario(CAR model, List<DocumentoPropriedadeImovel> documentoPropriedadeImovelCompensacoesList, List<MovimentacaoCompensacao> listMovimentacoesTCRAEDoBeneficiario);

	void enviaEmailPrazoTituloCotasMatricula(Pessoa cadastrante, CAR model) throws FalhaEnvioEmailException;

	List<ProcessoAdministrativoPendencia> findAllPendeciaDocumentalTcraeByCarNaoFinalizada();

	String buscaWktCrae(CAR model);

    List<ProcessoAdministrativoPendencia> findAllPendenciaDocumentalTransacaoByCarNaoFinalizada();

    void enviaEmailBeneficiario(CAR model) throws FalhaEnvioEmailException;

	List<AlternativaCompensacaoCar> getAlternativasCompensacaoCarComTransacao(CAR model);

	void enviaEmailAceiteRecusaCompensacaoTCRAE(MovimentacaoCompensacao movimentacaoCompensacao, String template) throws FalhaEnvioEmailException;

    List<AlternativaCompensacaoCar>  getAlternativasCompensacaoCarComSolicitacaoCancelamentoCompensacoes(CAR model);

    SolicitacaoCancelamentoTCRAE findSolicitacaoCancelamentoByTransacao(MovimentacaoCompensacao transacaoCRAE);

	void salvarSolicitacaoCancelamentoTCRAE(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao, Pessoa pessoa, SolicitacaoCancelamentoTCRAE solicitacaoCancelamentoTCRAE);

	List<ProcessoAdministrativoPendencia> findAllPendenciaDocumentalCancelamentoTcraeAberta();

	void cancelaCARSemNumero(CAR model);

	boolean possuiAlternativaCompensacaoCarRLDoacaoDeUC(CAR model);

	List<String> consultaBiomasUnidadeConservacao(String nomeUC);

	List<Bioma> getListBiomas();

	List<CAR> findAllByNumeroAndRequerenteOrProcurador(String numeroCAR, Pessoa idUsuarioLogado);

	Integer findNumeroTermoTcraeCarByCAR(CAR model);

	Integer findNumeroTermoTcraeCarByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao);

	Integer findNumeroTermoByTcraeCar(TcraeCar tcraeCar);

	TcraeCar buscaTcraeCar(TcraeCar tcraeCar);

    void salvarSolicitacaoDeTituloTCRAEDoador(TcraeCar model, Pessoa pessoa);

    void salvarProcessoAdministrativoDocumentoTCRAE(CAR model, TcraeCar tcraeCarCompensacao, TransferenciaCotasTCRAE transferenciaCotasTCRAE,
													String caminhoArquivo, CodigoDocumentoTCRAE doadorTermoCompromisso);

    void validaSolicitacaoDeTituloTCRAEDoador(CAR model, TcraeCar tcraeCarCompensacao, CodigoDocumentoTCRAE doadorTermoCompromisso, Pessoa pessoa) throws Exception;

    void validaTituloTCRAEDoador(CAR car, TcraeCar tcraeCarCompensacao, Pessoa pessoaLogada, List<DocumentoPropriedadeImovel> documentoPropriedadeImovelCompensacoesList,
								 CodigoDocumentoTCRAE codigoDocumentoTCRAE);

	boolean temSolicitacaoServicoByCARAndSituacoesProcesso(CAR model, List<Integer> situacaoSolicitacaos);

    void atualizaProcessoAdministrativoDocumentosByTcraeCAR(TcraeCar tcrae) throws Exception;

    void deixaInscritoSeNaoExistirPendencia(TcraeCar model);

	AlternativaCompensacaoCar criarMovimentacoesCompensacaoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE,
																		 AlternativaCompensacaoCar alternativaCompensacaoCar) throws SGIWarnException, MovimentacaoCompensacaoException;

    boolean verificasePossuiCompensacaoUC(CAR model);

	Date calculaDataVencimentoPeloPrazoEmAnos(int prazo, Date dataAprovacao);

    void resolveConflitoPerimetro(CAR model);

    List<TcraeCar> findAllTcraeCARByCARBeneficiarioAndNotSituacoes(CAR model, EnumSet<SituacaoTcraeCar> situacoes);

	void updateSolicitacaoCancelamentoCompensacao(SolicitacaoCancelamentoTCRAE cancelamentoTCRAE);

	void updateTransferenciaCotas(TransferenciaCotasTCRAE transferenciaCotasTCRAE);

	List<AlternativaCompensacaoCar> carregaTransacoesByAlternativasCompensacoes(List<AlternativaCompensacaoCar> alternativaCompensacoes);

    void alteraSituacaoPagamentoTcraeCasoNecessario(TcraeCar model);

    AnaliseAutomaticaCAR buscaAnaliseAutomaticaCARByIdCAR(CAR model);

	AnaliseAutomaticaCAR buscaAnaliseAutomaticaCARById(Integer id);

	Response getConflitoByIdCAR(CAR model);

	AnaliseAutomaticaCAR findByIdAndEvictCacheAnaliseAutomaticaCAR(Integer id);

	List<MovimentacaoCompensacao> findMovimentacoesCompensacaoTCRLCAguardandoAprovacaoAprovadasByCarOrigem (CAR model) throws SGIException;

	Double convertValorDeficit(Double valor);

}


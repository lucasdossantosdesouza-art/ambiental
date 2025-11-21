
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.EtapaAnaliseTecnicaCAR;
import br.gov.ms.imasul.siriema.domain.RazaoCompensacao;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

/**
 *
 */
@Local
public interface IAnaliseCarBO extends IBaseBO<CAR> {

	public List<CAR> findMinhaPauta(Pessoa tecnico, QuerySorting sorting, QueryPaging paging) throws SGIException;

	public List<CAR> findPautaGeral(Pessoa tecnico, CentroInformacao centroInformacao, QuerySorting sorting, QueryPaging paging) throws SGIException;

	public List<CAR> findPreProcesso(Pessoa tecnico, QuerySorting sorting, QueryPaging paging) throws SGIException;

	public Long getRowCountMinhaPauta(Pessoa tecnico) throws SGIException;

	public Long getRowCountPautaGeral(Pessoa tecnico, CentroInformacao centroInformacao) throws SGIException;

	public Integer getRowCountPreProcesso(Pessoa tecnico) throws SGIException;
	
	public void validaAssumirCAR(CAR model, PessoaFisica tecnicoLogado) throws SGIException;

	public void assumirCAR(CAR processoAdministrativo,
			PessoaFisica tecnico) throws SGIException;

	public void reterCAR(Tramitacao model,
			CAR processoAdministrativo, PessoaFisica tecnicoLogado)
			throws SGIException;

	public void validaReterCAR(CAR model, PessoaFisica tecnicoLogado)
			throws SGIErrorException;

	public void validaTramitarCAR(CAR model, PessoaFisica tecnicoLogado)
			throws SGIErrorException;

	public void tramitarCAR(Tramitacao tramitacaoNova, CAR model) throws SGIException;
	
	public List<AnaliseTecnicaCAR> findAnalisesTecnicaByCARAndEtapas(CAR model, EnumSet<EtapaAnaliseTecnicaCAR> etapas) throws SGIException;

	public boolean existePendenciaNaEtapa(AnaliseTecnicaCAR analiseTecnicaCAR) throws SGIException;

	public AnaliseTecnicaCAR criarAnaliseTecnicaSeNaoExistir(CAR model,
			EtapaAnaliseTecnicaCAR etapaAtualAnalise, Integer indice) throws SGIException;

	public boolean validaPendenciasNaConclusao(AnaliseTecnicaCAR analiseTecnicaCAR) throws SGIException;
	
	public List<Fluxo> findFluxos() throws SGIException;

	public void validaFormarCAR(CAR model) throws SGIException;

	public void recusarFormarCAR(CAR model, String motivoRecusa, PessoaFisica tecnicoLogado)
			throws SGIException;

	public void formarCAR(CAR model, CentroInformacao setor, PessoaFisica tecnicoLogado, Etapa etapa, List<ProcessoAdministrativoDocumento> documentosAnexo, 
			 Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> mapDocumentosParticipe) throws SGIException;

	public List<AnaliseTecnicaCAR> getListAnaliseTecnicaCARByCAR(CAR model) throws SGIException;

	public List<PendenciaAnaliseTecnica> getListPendenciaByAnaliseTecnica(
			AnaliseTecnicaCAR analiseTecnicaCAR);
	
	public List<CAR> findAllPendenteAR(int startingAt, int maxPerPage)
			throws SGIException;

	public List<CAR> findAllDocumentacaoTCRAE(int startingAt, int maxPerPage)
			throws SGIException;

	public OficioPendencia encerrarOficioPendenciaCAR(CAR model, OficioPendencia oficio)
			throws SGIException;

	public OficioPendencia receberAR(OficioPendencia oficio, PessoaFisica tecnico)
			throws SGIException;

	public void concluirAnaliseTecnicaCAR(CAR model, Tramitacao tramitacao,
			Pessoa responsavelAprovacao, AnaliseTecnicaCAR analiseTecnicaCAR,
			boolean concluiEtapa) throws SGIException, FalhaEnvioEmailException;

	public void saveAnaliseTecnicaCAR(AnaliseTecnicaCAR analiseTecnicaCAR,
			boolean concluiEtapa, Pessoa pessoaLogada) throws SGIException;

	void saveAnaliseTecnicaCAR(AnaliseTecnicaCAR analiseTecnicaCAR, boolean concluiEtapa) throws SGIException;

	AnaliseTecnicaCAR findByIdAndEvictCacheAnaliseTecnicaCAR(Integer id);

	public void deletePendenciaAnaliseTecnica(
			PendenciaAnaliseTecnica pendenciaAnaliseTecnica) throws SGIException;

	public ProcessoAdministrativoPendencia registrarPendenciaAnalise(CAR car, ProcessoAdministrativoPendencia pendencia, AnaliseTecnicaCAR analiseTecnica, PessoaFisica responsavelCriacao)
			throws SGIException;

	public OficioPendencia saveOficioPendenciaCAR(CAR model, OficioPendencia oficio,
			List<ProcessoAdministrativoPendencia> listPendencia, PessoaFisica responsavelCriacao)throws SGIException;

	public CAR cancelar(CAR model) throws SGIException;

	public void notificaCancelamentoCAR(CAR model) throws SGIException, FalhaEnvioEmailException;

	public PendenciaAnaliseTecnica updatePendenciaAnalise(PendenciaAnaliseTecnica pendenciaAnaliseTecnica, Pessoa pessoaLogada) throws SGIException;

	public ListaVerificacoes getListaVerificacoes(CAR model);

	public void desconcluirListaVerificacoes(CAR model);

	public List<UnidadeConservacao> getZonasAmortecimentoByListaVerificacoes(
			ListaVerificacoes listaVerificacoes);

	public void salvarListaVerificacoes(ListaVerificacoes listaVerificacoes, 
			List<UnidadeConservacao> zonasAmortecimento, 
			List<UnidadeConservacao> unidadesConservacao, List<Bioma> biomas);
	
	public List<String> buildListTriboFromString(String terrasIndigenas);
	
	public List<String> getAllTribos() throws Exception;
	
	public String buildStringFromListTribos(List<String> tribos);

	public List<UnidadeConservacao> getUnidadeConservacaoByListaVerificacoes(ListaVerificacoes listaVerificacoes);

	public List<Bioma> getBiomasByListaVerificacoes(ListaVerificacoes listaVerificacoes);

	void salvarListaVerificacoes(ListaVerificacoes listaVerificacoes) throws SGIException;

	String getSituacaoByAlternativaCompensacao(AlternativaCompensacaoCar alternativa);

	List<MovimentacaoCompensacao> getListMovimentacaoDoacao(CAR model);

	public void enviaEmailParticipesCAR(List<ProcessoAdministrativoParticipe> participes, CAR model, String path)throws FalhaEnvioEmailException;

	List<CAR> getDocumentacaoTCRAECAR(Integer startingAt, Integer maxPerPage);

	Integer countAllDocumentacaoTCRAE() throws SGIException;

    public void recusarDocumentacaoTCRAEDoador(CAR model, TcraeCar tcraeCarCompensacao, String motivoRecusa, PessoaFisica tecnico) throws FalhaEnvioEmailException;

    public void recusarDocumentacaoTCRAEBeneficiario(CAR model, String motivoRecusa, PessoaFisica tecnico);

	public void enviaEmailDeRecusaDocumentalTCRAEdoador(CAR model) throws FalhaEnvioEmailException;

	void enviaEmailDeRecusaDocumentalTcraeBeneficiario(CAR model) throws FalhaEnvioEmailException;

    void recusarCancelamentoTCRAE(CAR model, String motivoRecusaFormar, PessoaFisica tecnico, List<AlternativaCompensacaoCar>
			alternativasCompensacaoCar);

    void enviaEmailDeRecusaSolicitacaoCancelamento(CAR model, String motivoRecusa) throws FalhaEnvioEmailException;

	void preparaRecusarCancelamentoTCRAE(CAR model, String motivoRecusaFormar, PessoaFisica tecnico, List<AlternativaCompensacaoCar> alternativasCompensacaoCar);

    void enviaEmailRecusaTermoCancelamentoCompensacao(CAR model, String motivoRecusa)throws FalhaEnvioEmailException;

    void enviaEmailDeAceiteTermoCancelamento(CAR model)throws FalhaEnvioEmailException;

	List<CAR> findFilteredPautaDocumentacaoTCRAE(Class<CAR> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging) throws ClassNotFoundException;

	Long getRowCountFilteredDocumentacaoTCRAE(Map<String, Object> filters,
													 Class<CAR> clazz) throws ClassNotFoundException;

    void enviaEmailValidacaoSolicitacaoCancelamento(CAR model) throws FalhaEnvioEmailException;

	void criarPendenciaDocumentalTCRAEDoador(CAR model, RazaoCompensacao razaoCompensacao);

	void criarPendenciaDocumentalTCRAEBeneficiario(CAR model, RazaoCompensacao razaoCompensacao);

	void criarTCRAECARPorContaCorrenteComTCRAEInstituidoENaoAprovadoESemTransacao();

	void criarTCRAECARPorContaCorrenteComTCRAEInstituidoEAprovadoESemTransacao();

	boolean criaTransacaoEMovimentacaoTipoDoacaoComMesmoDadosMovimentacaoPedido();

    void recusarSolicitacaoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE, String motivoRecusaFormar, PessoaFisica tecnico) throws FalhaEnvioEmailException;

    void recusarTermoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE, String motivoRecusaFormar, PessoaFisica tecnico) throws FalhaEnvioEmailException;

	void adicionaFilaVerificaConflito(CAR model);

	boolean verificaDataUltimaVerificacaoConflito(CAR model, Date dataVerificacao);

	boolean findConflitos(CAR model);

	AnaliseAutomaticaCAR findByIdAndEvictCacheAnaliseAutomaticaCAR(Integer id);
}
			
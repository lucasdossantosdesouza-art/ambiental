
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.CodigoDocumentoTCRAE;
import br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao;
import br.gov.ms.imasul.siriema.domain.SituacaoTransferencia;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.wrapper.TransferenciaTCRAEWrapper;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.text.ParseException;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

/**
 *
 */
@Local
public interface ITransferenciaCotasBO extends IBaseBO<TransferenciaCotasTCRAE> {

	List<TransferenciaCotasTCRAE> findAllByPessoaLogada(Pessoa pessoa, QueryPaging paging) throws SGIException;

	String countByPessoa(Pessoa loggedIn);

	TransferenciaCotasTCRAE findNumeroTermoByContaCorrentePessoaOrigem(ContaCorrentePessoa contaCorrentePessoaOrigem);

	TransferenciaCotasTCRAE findByNumeroTermo(String numeroTermo);

	List<TransferenciaCotasTCRAE> findTransferenciaCotasTCRAEByContaCorrenteCAROrigemAndSituacoes(ContaCorrenteCompensacao conta,
																								  EnumSet<SituacaoTransferencia> situacoes);
	List<ContaCorrenteCompensacao> findByTcraeCARAndTipoCompensacaoAtivo(TcraeCar tcraeCar,
																		 EnumSet<TipoAlternativaCompensacaoCar> tipos);

	Double calculaSaldoAtualCotasDisponiveis (ContaCorrenteCompensacao contaCorrenteCarOrigem);

	Double getSaldoAtualContaCorrenteTransferencia(TransferenciaCotasTCRAE model) throws SGIException;

	List<TransferenciaTCRAEWrapper> getListTransferenciasTCRAE(TransferenciaCotasTCRAE model);

	List<TransferenciaCotasTCRAE> findAllTransferenciasByTCRAEAndNotInSituacoes(TcraeCar tcraeCar, EnumSet<SituacaoTransferencia> situacoes);

	List<MovimentacaoCompensacao> getListMovimentacoesByTransferencia(TransferenciaCotasTCRAE model, EnumSet<SituacaoMovimentoCompensacao> situacoes);

    void recusarTransferenciaCotas(TransferenciaCotasTCRAE model, Pessoa pessoa, String motivoRecusaTransferencia) throws SGIException;

    boolean aceitarTransferenciaCotas(TransferenciaCotasTCRAE model, Pessoa pessoa) throws SGIException;

	void enviaEmailAceiteRecusaTransferenciaCotas(TransferenciaCotasTCRAE model, String template) throws FalhaEnvioEmailException;

    String geraNumeroSequence() throws ParseException;

    void salvarRelatoriosTransferenciaCotasCARParaPessoa(TransferenciaCotasTCRAE model, CodigoDocumentoTCRAE codigo, SituacaoTransferencia situacao);

	void enviaEmailSolicitacaoTransferenciaCotas(TransferenciaCotasTCRAE model, String template) throws FalhaEnvioEmailException;

	void enviaEmailTermoTransferenciaCotas(TransferenciaCotasTCRAE model, String template) throws FalhaEnvioEmailException;

	List<TransferenciaCotasTCRAE> findAllTransferenciaCotasTCRAEBySituacaoAndCAROrigemNotNull(EnumSet<SituacaoTransferencia> situacoes);

	void enviaEmailParticipesTransferenciaCotas(TransferenciaCotasTCRAE model, String template) throws FalhaEnvioEmailException;

    void validarSolicitacaoTransferenciaAnalise(TransferenciaCotasTCRAE model, Pessoa tecnico) throws SGIException;

	void validarTermoTransferenciaAnalise(TransferenciaCotasTCRAE model, Pessoa pessoa) throws SGIException;

	boolean validaSePossuiSaldoSuficienteTransferenciaCotas(TransferenciaCotasTCRAE transferenciaCotasTCRAE);

	void salvarRelatoriosTransferenciaCotasPessoaParaPessoa(TransferenciaCotasTCRAE model, CodigoDocumentoTCRAE codigo, SituacaoTransferencia situacao) throws SGIException;

	void enviaEmailAceitatransferenciaPessoaParaPessoa(TransferenciaCotasTCRAE model, String template) throws FalhaEnvioEmailException;

	void enviaEmailTermoTransferenciaCotasPessoaParaPessoa(TransferenciaCotasTCRAE model, String template) throws FalhaEnvioEmailException;

    void enviaEmailRecusaTransferenciaPessoaParaPessoa(TransferenciaCotasTCRAE transferencia, String template) throws FalhaEnvioEmailException;

	void criaPendenciaDocumentacaoTransferenciaCotas(TransferenciaCotasTCRAE model);

	String findNumeroTransferenciaByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacao);

	List<TransferenciaCotasTCRAE> findTransferenciaCotasTCRAEByContaCorrentePessoaDestinoAndSituacoes(ContaCorrentePessoa conta,
																									  EnumSet<SituacaoTransferencia> situacoes);

	void aceitarPedidoDeCompensacaoCAR(MovimentacaoCompensacao movimentacao, Pessoa pessoa) throws SGIException;

	boolean validaSePossuiSaldoSuficienteDeCotasParaCompensacao(TransferenciaCotasTCRAE model, MovimentacaoCompensacao movimentacao);

	void enviaEmailAceiteRecusaPedidoCompensacao(TransferenciaCotasTCRAE model, MovimentacaoCompensacao movimentacao, String template,
												 String subject) throws FalhaEnvioEmailException;

    void recusarPedidoDeCompensacaoCAR(MovimentacaoCompensacao movimentacao, Pessoa pessoa, String motivoRecusa) throws SGIException;

	List<TransferenciaCotasTCRAE> findAllTransferenciaCotasTCRAEByContaAndTcrae(TcraeCar tcrae);

    TransferenciaCotasTCRAE buscarTransferenciaOrigem(MovimentacaoCompensacao movimentacaoDoacao);

	List<TransferenciaCotasTCRAE> findAllTransferenciaCotasTCRAEByFilters(Class<TransferenciaCotasTCRAE> clazz, Map<String,
			Object> filters, QuerySorting sorting, QueryPaging paging) throws ClassNotFoundException;

	Long countAllTransferenciaCotasTCRAEByFilters(Map<String, Object> filters) throws SGIException;

	TransferenciaCotasTCRAE findTransferenciaByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao);

	TransferenciaCotasTCRAE findTransferenciaCotasAntecessor(ContaCorrentePessoa contaCorrentePessoaDestino);

}
			
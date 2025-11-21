package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.repository.ContaCorrenteCompensacaoRepository;
import br.gov.ms.imasul.siriema.repository.TransferenciaCotasTCRAERepository;
import br.gov.ms.imasul.siriema.util.EmailCarUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.wrapper.CompensacaoTCRAEWrapper;
import br.gov.ms.imasul.siriema.wrapper.TransferenciaTCRAEWrapper;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.text.ParseException;
import java.util.*;

/**
 *
 */
@Default
@Stateless(name = "TransferenciaCotasBO")
@Local(ITransferenciaCotasBO.class)
public class TransferenciaCotasBO extends BaseBO<TransferenciaCotasTCRAE> implements ITransferenciaCotasBO {

    @EJB
    ICarBO carBO;

    @EJB
    IContaCorrentePessoaBO contaCorrentePessoaBO;

    @EJB
    IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;

    @EJB
    MovimentacaoCompensacaoBO movimentacaoCompensacaoBO;

    @Inject
    EmailCarUtil emailCarUtil;

    @Inject
    ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

    @Inject
    TransferenciaCotasTCRAERepository transferenciaCotasTCRAERepository;

    @Inject
    ContaCorrenteCompensacaoRepository contaCorrenteCompensacaoRepository;

    @Override
    public List<TransferenciaCotasTCRAE> findAllByPessoaLogada(Pessoa pessoa, QueryPaging paging) throws SGIException {
        return transferenciaCotasTCRAERepository.findAllByPessoaLogada(pessoa, paging);
    }

    @Override
    public String countByPessoa(Pessoa pessoa) {
        return transferenciaCotasTCRAERepository.countByPessoa(pessoa);
    }

    @Override
    public TransferenciaCotasTCRAE findNumeroTermoByContaCorrentePessoaOrigem(ContaCorrentePessoa contaCorrentePessoaOrigem) {
        return transferenciaCotasTCRAERepository.findNumeroTermoByContaCorrentePessoaOrigem(contaCorrentePessoaOrigem);
    }

    @Override
    public TransferenciaCotasTCRAE findByNumeroTermo(String numeroTermo) {
        return transferenciaCotasTCRAERepository.findByNumeroTermo(numeroTermo);
    }

    @Override
    public List<TransferenciaCotasTCRAE> findTransferenciaCotasTCRAEByContaCorrenteCAROrigemAndSituacoes(ContaCorrenteCompensacao conta,
                                                                                                         EnumSet<SituacaoTransferencia> situacoes) {
        return transferenciaCotasTCRAERepository.findTransferenciaCotasTCRAEByContaCorrenteCAROrigemAndSituacoes(conta, situacoes);
    }

    private List<TransferenciaCotasTCRAE> findTransferenciaCotasTCRAEByContaCorrentePessoa(ContaCorrentePessoa contaCorrentePessoa, EnumSet<SituacaoTransferencia> situacoes) {
        return transferenciaCotasTCRAERepository.findTransferenciaCotasTCRAEByContaCorrentePessoaOrigemAndSituacoes(contaCorrentePessoa, situacoes);
    }

    public List<ContaCorrenteCompensacao> findByTcraeCARAndTipoCompensacaoAtivo(TcraeCar tcraeCar,
                                                                                EnumSet<TipoAlternativaCompensacaoCar> tipos) {
        return contaCorrenteCompensacaoRepository.findByTcraeCARAndTipoCompensacaoAtivo(tcraeCar, tipos);
    }

    @Override
    public Double getSaldoAtualContaCorrenteTransferencia(TransferenciaCotasTCRAE model) throws SGIException {
        try {
            return contaCorrentePessoaBO.calculaSaldoAtualTransferencia(model.getContaCorrentePessoaDestino());
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao calcular saldo da conta corrente!");
        }
    }

    @Override
    public List<TransferenciaTCRAEWrapper> getListTransferenciasTCRAE(TransferenciaCotasTCRAE model) {
        return buildListTransferenciaTCRAEWrapper(getMovimentacoesByContaCorrentePessoa(model.getContaCorrentePessoaDestino(), EnumSet.allOf(SituacaoMovimentoCompensacao.class)),
                getTransferenciasByContaCorrentePessoaOrigem(model.getContaCorrentePessoaDestino(), EnumSet.allOf(SituacaoTransferencia.class)));
    }

    private List<TransferenciaTCRAEWrapper> buildListTransferenciaTCRAEWrapper(List<MovimentacaoCompensacao> movimentacoes,
                                                                               List<TransferenciaCotasTCRAE> transferencias) {
        List<TransferenciaTCRAEWrapper> listTransferenciaTCRAEWrapper = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(movimentacoes)) {
            for (MovimentacaoCompensacao movimentacao : movimentacoes) {
                listTransferenciaTCRAEWrapper.add(new TransferenciaTCRAEWrapper(movimentacao));
            }
        }
        if (CollectionUtils.isNotEmpty(transferencias)) {
            for (TransferenciaCotasTCRAE transferencia : transferencias) {
                listTransferenciaTCRAEWrapper.add(new TransferenciaTCRAEWrapper(transferencia));
            }
        }
        return listTransferenciaTCRAEWrapper;
    }

    private List<MovimentacaoCompensacao> getMovimentacoesByContaCorrentePessoa(ContaCorrentePessoa contaCorrentePessoaDestino,
                                                                                EnumSet<SituacaoMovimentoCompensacao> situacoes) {
        return contaCorrentePessoaBO.findAllMovimentacoesTransferenciaTCRAE(contaCorrentePessoaDestino, situacoes);
    }

    private List<TransferenciaCotasTCRAE> getTransferenciasByContaCorrentePessoaOrigem(ContaCorrentePessoa contaCorrentePessoaOrigem,
                                                                                       EnumSet<SituacaoTransferencia> situacoes) {
        return contaCorrentePessoaBO.findAllTransferenciasTCRAE(contaCorrentePessoaOrigem, situacoes);
    }

    @Override
    public List<TransferenciaCotasTCRAE> findAllTransferenciasByTCRAEAndNotInSituacoes(TcraeCar tcraeCar,
                                                                                       EnumSet<SituacaoTransferencia> situacoes) {
        return transferenciaCotasTCRAERepository.findAllTransferenciasByTCRAEAndNotInSituacoes(tcraeCar, situacoes);
    }

    public List<MovimentacaoCompensacao> getListMovimentacoesByTransferencia(TransferenciaCotasTCRAE model,
                                                                             EnumSet<SituacaoMovimentoCompensacao> situacoes) {
        return getMovimentacoesByContaCorrentePessoa(model.getContaCorrentePessoaDestino(), situacoes);
    }

    @Override
    public void recusarTransferenciaCotas(TransferenciaCotasTCRAE model, Pessoa pessoa,
                                          String motivoRecusaTransferencia) throws SGIException {
        try {
            model.setDataAceiteRecusa(new Date());
            model.setResponsavelAceiteRecusa(pessoa);
            model.setMotivoRecusa(motivoRecusaTransferencia);
            model.setSituacaoTransferencia(SituacaoTransferencia.RECUSADA);
            save(model);
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Erro ao recusar transferência de cotas.");
        }
    }

    @Override
    public boolean aceitarTransferenciaCotas(TransferenciaCotasTCRAE model, Pessoa pessoa)
            throws SGIException {
        try {
            if (validaSePossuiSaldoSuficienteTransferenciaCotas(model)) {
                model.setDataAceiteRecusa(new Date());
                model.setResponsavelAceiteRecusa(pessoa);
                model.setSituacaoTransferencia(SituacaoTransferencia.ACEITA);
                save(model);
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao aceitar transferência de cotas.");
        }
    }

    @Override
    public boolean validaSePossuiSaldoSuficienteTransferenciaCotas(TransferenciaCotasTCRAE model) {
        double saldoAtualizado = 0;
        if (ObjectUtil.allNotNull(model.getContaCorrenteCarOrigem())
                && TipoTransferencia.ORIGEM_CAR.equals(model.getTipoTransferencia())) {
            saldoAtualizado = contaCorrenteTCRAEBO.calculaSaldoAtual(model.getContaCorrenteCarOrigem());
        } else if (ObjectUtil.allNotNull(model.getContaCorrentePessoaOrigem())
                && TipoTransferencia.ORIGEM_PESSOA.equals(model.getTipoTransferencia())) {
            saldoAtualizado = contaCorrentePessoaBO.calculaSaldoAtualTransferencia(model
                    .getContaCorrentePessoaOrigem());
        }
        return saldoAtualizado >= model.getContaCorrentePessoaDestino().getSaldo();
    }

    @Override
    public void enviaEmailAceiteRecusaTransferenciaCotas(TransferenciaCotasTCRAE model, String template)
            throws FalhaEnvioEmailException {
        try {
            emailCarUtil.enviaEmailAceiteRecusaTransferenciaCotas(model, template);
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    @Override
    public String geraNumeroSequence() throws ParseException {
        return String.valueOf(transferenciaCotasTCRAERepository.geraNumeroSequence());
    }

    @Override
    public Double calculaSaldoAtualCotasDisponiveis(ContaCorrenteCompensacao contaCorrenteCarOrigem) {
        return contaCorrenteTCRAEBO.calculaSaldoAtual(contaCorrenteCarOrigem);
    }

    @Override
    public void salvarRelatoriosTransferenciaCotasCARParaPessoa(TransferenciaCotasTCRAE model, CodigoDocumentoTCRAE codigo,
                                                                SituacaoTransferencia situacao) {
        CAR carOrigem = model.getContaCorrenteCarOrigem().getCar();
        if (CodigoDocumentoTCRAE.TRANSFERENCIA_SOLICITACAO.equals(codigo)) {
            carBO.salvarProcessoAdministrativoDocumentoTCRAE(carOrigem, null, model,
                    model.getCaminhoSolicitacao(), codigo);
        } else {
            carBO.salvarProcessoAdministrativoDocumentoTCRAE(carOrigem, null, model,
                    model.getCaminhoTermo(), codigo);
        }

        model.setSituacaoTransferencia(situacao);
        save(model);
    }

    @Override
    public void enviaEmailSolicitacaoTransferenciaCotas(TransferenciaCotasTCRAE model, String template)
            throws FalhaEnvioEmailException {
        try {
            emailCarUtil.enviaEmailValidaSolicitacaoTransferenciaCotas(model, template);
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de validação documental. Favor contactar o administrador do sistema.");
        }
    }

    @Override
    public List<TransferenciaCotasTCRAE> findAllTransferenciaCotasTCRAEBySituacaoAndCAROrigemNotNull(
            EnumSet<SituacaoTransferencia> situacoes) {
        return transferenciaCotasTCRAERepository.findAllTransferenciaCotasTCRAEBySituacaoAndCAROrigemNotNull(situacoes);
    }

    @Override
    public void enviaEmailParticipesTransferenciaCotas(TransferenciaCotasTCRAE model, String template)
            throws FalhaEnvioEmailException {
        try {
            for (ProcessoAdministrativoParticipe participe : model.getContaCorrenteCarOrigem().getCar().getProcessoAdministrativoParticipes()) {
                if (("requerente").equals(participe.getPapel().getCodigo()) || ("procurador").equals(participe.getPapel().getCodigo())) {
                    emailCarUtil.enviaEmailParticipesTransferenciaCotas(participe, model, template);
                }
            }
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail aos partícipes do CAR detentor das cotas. Favor contactar o administrador " +
                            "do sistema.");
        }
    }

    @Override
    public void validarSolicitacaoTransferenciaAnalise(TransferenciaCotasTCRAE model, Pessoa tecnico)
            throws SGIException {
        try {
            model.setDataAceiteRecusaTransferencia(new Date());
            model.setTecnicoResponsavelAceiteRecusaTransferencia(tecnico);
            model.setSituacaoTransferencia(SituacaoTransferencia.AGUARDANDODOCUMENTACAO);
            save(model);
            criaPendenciaDocumentacaoTransferenciaCotas(model);
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao validar a Solicitação de Transferência." +
                    " Favor contactar nosso Suporte Técnico.");
        }
    }

    @Override
    public void validarTermoTransferenciaAnalise(TransferenciaCotasTCRAE model, Pessoa pessoa)
            throws SGIException {
        try {
            model.setDataHoraAprovacao(new Date());
            model.setResponsavelAprovacao(pessoa);
            model.setSituacaoTransferencia(SituacaoTransferencia.APROVADA);
            save(model);
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao validar o Termo de Transferência." +
                    " Favor contactar nosso Suporte Técnico.");
        }
    }

    @Override
    public void criaPendenciaDocumentacaoTransferenciaCotas(TransferenciaCotasTCRAE model) {
        ProcessoAdministrativoPendencia processoAdministrativoPendencia =
                processoAdministrativoPendenciaBO.
                        findPendenciaDocumentalTCRAEByProcessoAdministrativo(model.getContaCorrenteCarOrigem().
                                getCar(), TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
        if (!ObjectUtil.allNotNull(processoAdministrativoPendencia)){
            ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
            pendencia.setTitulo("Apresentação de Documentação de Transferência de Cotas");
            pendencia.setTipo(TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
            pendencia.setDescricao("Pendência gerada automaticamente pelo sistema. A validade da Transferência das Cotas " +
                    "está condicionada a apresentação da matrícula do imóvel atualizada, com a devida averbação. A matrícula" +
                    " deve ser inserida na tela Documentação, no módulo TCRAE. ");
            pendencia.setSituacao(SituacaoPendencia.ABERTA);
            pendencia.setDataCriacao(new Date());
            pendencia.setPrazo(90);
            pendencia.setProcessoAdministrativo(model.getContaCorrenteCarOrigem().getCar());

            processoAdministrativoPendenciaBO.save(pendencia);
        }
    }

    @Override
    public void enviaEmailTermoTransferenciaCotas(TransferenciaCotasTCRAE model, String template)
            throws FalhaEnvioEmailException {
        try {
            emailCarUtil.enviaEmailTermoTransferenciaCotas(model, template);
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de validação documental. Favor contactar o administrador do sistema.");
        }
    }

    @Override
    public void salvarRelatoriosTransferenciaCotasPessoaParaPessoa(TransferenciaCotasTCRAE model, CodigoDocumentoTCRAE codigo,
                                                                   SituacaoTransferencia situacao) throws SGIException {
        try {
            model.setSituacaoTransferencia(situacao);
            save(model);
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao salvar o Termo de Transferência de Cotas." +
                    " Favor contactar nosso Suporte Técnico.");
        }
    }

    @Override
    public void enviaEmailAceitatransferenciaPessoaParaPessoa(TransferenciaCotasTCRAE transferencia, String template)
            throws FalhaEnvioEmailException {
        try {
            emailCarUtil.enviaEmailAceitatransferenciaPessoaParaPessoa(transferencia, template);
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }

    }

    @Override
    public void enviaEmailTermoTransferenciaCotasPessoaParaPessoa(TransferenciaCotasTCRAE transferencia, String template)
            throws FalhaEnvioEmailException {
        try {
            emailCarUtil.enviaEmailTermoTransferenciaCotasPessoaParaPessoa(transferencia, template);
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }

    }

    @Override
    public void enviaEmailRecusaTransferenciaPessoaParaPessoa(TransferenciaCotasTCRAE transferencia, String template) throws FalhaEnvioEmailException {
        try {
            emailCarUtil.enviaEmailRecusaTransferenciaPessoaParaPessoa(transferencia, template);
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    @Override
    public String findNumeroTransferenciaByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacao) {
        return transferenciaCotasTCRAERepository.findNumeroTransferenciaByTransacaoMovimentacaoCompensacao(transacao);
    }

    @Override
    public List<TransferenciaCotasTCRAE> findTransferenciaCotasTCRAEByContaCorrentePessoaDestinoAndSituacoes(ContaCorrentePessoa conta,
                                                                                                             EnumSet<SituacaoTransferencia> situacoes) {
        return findTransferenciaCotasTCRAEByContaCorrentePessoa(conta, situacoes);
    }

    @Override
    public void aceitarPedidoDeCompensacaoCAR(MovimentacaoCompensacao movimentacao, Pessoa pessoaLogada) throws SGIException {
        try {
            contaCorrenteTCRAEBO.aceitarRecusarMovimentacoesCompensacaoTCRAE(new CompensacaoTCRAEWrapper(
                    AcaoTransacaoCompensacaoTCRAE.ACEITAR,
                    pessoaLogada,
                    null,
                    movimentacao));
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao aceitar o Pedido de Compensação de Cotas." +
                    " Favor contactar nosso Suporte Técnico.");
        }
    }

    @Override
    public boolean validaSePossuiSaldoSuficienteDeCotasParaCompensacao(TransferenciaCotasTCRAE model, MovimentacaoCompensacao movimentacao) {
        if (ObjectUtil.allNotNull(model, movimentacao.getContaCorrentePessoaOrigem())) {
            return contaCorrentePessoaBO.calculaSaldoAtualTransferencia(movimentacao.getContaCorrentePessoaOrigem())
                    >= movimentacao.getValor();
        }
        return false;
    }

    @Override
    public void enviaEmailAceiteRecusaPedidoCompensacao(TransferenciaCotasTCRAE model, MovimentacaoCompensacao movimentacao,
                                                        String template, String subject) throws FalhaEnvioEmailException {
        try {
            for (ProcessoAdministrativoParticipe participeCarDestino : movimentacao.getCarDestino().getProcessoAdministrativoParticipes()) {
                if (("requerente").equals(participeCarDestino.getPapel().getCodigo()) || ("procurador").equals(participeCarDestino.getPapel().getCodigo())) {
                    emailCarUtil.enviaEmailAceiteRecusaPedidoCompensacao(model, participeCarDestino.getPessoa(), template, subject);
                }
            }
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    @Override
    public void recusarPedidoDeCompensacaoCAR(MovimentacaoCompensacao movimentacao, Pessoa pessoaLogada, String motivoRecusa) throws SGIException {
        try {
            contaCorrenteTCRAEBO.aceitarRecusarMovimentacoesCompensacaoTCRAE(new CompensacaoTCRAEWrapper(
                    AcaoTransacaoCompensacaoTCRAE.RECUSAR,
                    pessoaLogada,
                    motivoRecusa,
                    movimentacao));
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao aceitar o Pedido de Compensação de Cotas." +
                    " Favor contactar nosso Suporte Técnico.");
        }
    }

    @Override
    public TransferenciaCotasTCRAE buscarTransferenciaOrigem(MovimentacaoCompensacao movimentacaoDoacao) {
        TransferenciaCotasTCRAE transferenciaCotasOrigem = null;
        if (ObjectUtil.allNotNull(movimentacaoDoacao, movimentacaoDoacao.getContaCorrentePessoaOrigem())) {
            return transferenciaCotasTCRAERepository.findNumeroTermoByContaCorrentePessoaOrigem(movimentacaoDoacao.getContaCorrentePessoaOrigem());
        }
        return transferenciaCotasOrigem;
    }

    @Override
    public List<TransferenciaCotasTCRAE> findAllTransferenciaCotasTCRAEByContaAndTcrae(
            TcraeCar tcrae) {
        return transferenciaCotasTCRAERepository.findAllTransferenciaCotasTCRAEByContaAndTcrae(tcrae);
    }

    @Override
    public List<TransferenciaCotasTCRAE> findAllTransferenciaCotasTCRAEByFilters(Class<TransferenciaCotasTCRAE> clazz, Map<String,
            Object> filters, QuerySorting sorting, QueryPaging paging) throws ClassNotFoundException {
        try {
            String sql = sqlDefaultTransferenciaCotasByFilters();
            sql += addFilteredListTransferenciaCotas(filters);
            if (sorting != null && !sorting.isEmpty()) {
                sql += " Order By " + sorting.orderBy("transferencia");
            }
            BaseQuery<TransferenciaCotasTCRAE> query = dao.<TransferenciaCotasTCRAE>runQuery(sql)
                    .setParam("situacoes", filters.get("situacoes"))
                    .setFirstResult(paging.getFirstResult())
                    .setMaxResults(paging.getMaxResults());
            return query.getResultList();
        } catch (SGIException e) {
            logger.error(e);
        }
        return null;
    }

    @Override
    public Long countAllTransferenciaCotasTCRAEByFilters(Map<String, Object> filters) throws SGIException {
        try {
            String sql = sqlCountDefaultTransferenciaCotasByFilters();
            sql += addFilteredListTransferenciaCotas(filters);
            BaseQuery<TransferenciaCotasTCRAE> query = dao.<TransferenciaCotasTCRAE>runQuery(sql)
                    .setParam("situacoes", filters.get("situacoes"));
            return Long.valueOf(String.valueOf(query.getSingleResult()));
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private String sqlDefaultTransferenciaCotasByFilters() {
        return "SELECT DISTINCT transferencia FROM TransferenciaCotasTCRAE transferencia" +
                " LEFT JOIN transferencia.contaCorrenteCarOrigem ccc" +
                " LEFT JOIN ccc.tcraeCar tcraecar" +
                " LEFT JOIN tcraecar.car car" +
                " LEFT JOIN car.processoAdministrativoParticipes participes" +
                " LEFT JOIN participes.pessoa pessoacarorigem" +
                " LEFT JOIN transferencia.contaCorrentePessoaOrigem ccporigem" +
                " LEFT JOIN ccporigem.pessoa pessoatransforigem" +
                " LEFT JOIN transferencia.transferenciaOrigem transferenciaOrigem" +
                " LEFT JOIN transferenciaOrigem.contaCorrenteCarOrigem cccorigem" +
                " LEFT JOIN cccorigem.tcraeCar tcraecarorigem" +
                " LEFT JOIN tcraecarorigem.car carorigem" +
                " LEFT JOIN transferencia.contaCorrentePessoaDestino ccpdestino" +
                " WHERE transferencia.situacaoTransferencia IN :situacoes";
    }

    private String sqlCountDefaultTransferenciaCotasByFilters() {
        return "SELECT COUNT(DISTINCT transferencia.id) FROM TransferenciaCotasTCRAE transferencia" +
                " LEFT JOIN transferencia.contaCorrenteCarOrigem ccc" +
                " LEFT JOIN ccc.tcraeCar tcraecar" +
                " LEFT JOIN tcraecar.car car" +
                " LEFT JOIN car.processoAdministrativoParticipes participes" +
                " LEFT JOIN participes.pessoa pessoacarorigem" +
                " LEFT JOIN transferencia.contaCorrentePessoaOrigem ccporigem" +
                " LEFT JOIN ccporigem.pessoa pessoatransforigem" +
                " LEFT JOIN transferencia.transferenciaOrigem transferenciaOrigem" +
                " LEFT JOIN transferenciaOrigem.contaCorrenteCarOrigem cccorigem" +
                " LEFT JOIN cccorigem.tcraeCar tcraecarorigem" +
                " LEFT JOIN tcraecarorigem.car carorigem" +
                " LEFT JOIN transferencia.contaCorrentePessoaDestino ccpdestino" +
                " WHERE transferencia.situacaoTransferencia IN :situacoes";
    }

    private String addFilteredListTransferenciaCotas(Map<String, Object> filters) {
        String sql = "";
        if (filters != null) {
            for (Map.Entry<String, Object> filter : filters.entrySet()) {
                if (filter.getValue() != null && filter.getValue() != "") {
                    String attName = filter.getKey();
                    if (attName.equals("transferencia.numero")) {
                        sql += " AND " + attName + " = '" + Integer.valueOf(filter.getValue().toString()) + "'";
                    } else if (attName.equals("transferencia.transmitente")) {
                        sql += " AND (pessoacarorigem.nomePessoa LIKE '%" + filter.getValue() + "%'" +
                        " OR pessoatransforigem.nomePessoa LIKE '%" + filter.getValue() + "%')";
                    } else if (attName.equals("transferencia.identificacaoTransmitente")) {
                        sql += " AND (pessoacarorigem.numeroIdentificacao LIKE '%" + filter.getValue() + "%'" +
                        " OR pessoatransforigem.numeroIdentificacao LIKE '%" + filter.getValue() + "%')";
                    } else if (attName.equals("transferencia.adquirente")) {
                        sql += " AND ccpdestino.pessoa.nomePessoa = '" + filter.getValue() + "'";
                    } else if (attName.equals("transferencia.identificacaoAdquirente")) {
                        sql += " AND ccpdestino.pessoa.numeroIdentificacao LIKE '%" + filter.getValue() + "%'";
                    } else if (attName.equals("transferencia.carOrigem")) {
                        sql += " AND (car.numero LIKE '%" + filter.getValue() + "' OR carorigem.numero LIKE '%"+ filter.getValue() + "')";
                    } else if (attName.equals("transferencia.numeroTCRAEOrigem")) {
                        sql += " AND (tcraecarorigem.numeroRelatorio = '" + filter.getValue() + "'" +
                        " OR tcraeCar.numeroRelatorio = '" + filter.getValue() + "')";
                    } else {
                        continue;
                    }
                }
            }
        }
        return sql;
    }

    @Override
    public TransferenciaCotasTCRAE findTransferenciaByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        return transferenciaCotasTCRAERepository.findTransferenciaByTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);
    }

    @Override
    public TransferenciaCotasTCRAE findTransferenciaCotasAntecessor(ContaCorrentePessoa contaCorrentePessoaDestino) {
        return transferenciaCotasTCRAERepository.findTransferenciaByAntecessora(contaCorrentePessoaDestino);
    }

}

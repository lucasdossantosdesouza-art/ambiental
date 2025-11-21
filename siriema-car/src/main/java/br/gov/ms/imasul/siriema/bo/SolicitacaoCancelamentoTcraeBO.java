package br.gov.ms.imasul.siriema.bo;


import br.gov.ms.imasul.siriema.bo.rule.TransacaoMovimentacaoCompensacaoBO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.SolicitacaoCancelamentoTCRAERepository;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.IBaseBO;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.Date;
import java.util.List;

@Stateless
@LocalBean
public class SolicitacaoCancelamentoTcraeBO extends BaseBO<SolicitacaoCancelamentoTCRAE> {

    @EJB
    private IBaseBO<AlternativaCompensacaoCar> alternativaCompensacaoCarBO;

    @EJB
    private MovimentacaoCompensacaoBO movimentacaoCompensacaoBO;

    @EJB
    private ICarBO carBO;

    @EJB
    private TransacaoMovimentacaoCompensacaoBO transacaoMovimentacaoCompensacaoBO;

    @EJB
    private ITramitacaoBO tramitacaoBO;
    @EJB
    private IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;

    @EJB
    PendenciaCompensacaoCARBO pendenciaCompensacaoCARBO;

    @Inject
    SolicitacaoCancelamentoTCRAERepository solicitacaoCancelamentoTCRAERepository;

    @EJB
    private ICentroInformacaoBO centroInformacaoBO;

    public void validarSolicitacaoCancelamentoCompensacoesDocumentalTCRAE(List<AlternativaCompensacaoCar>
                                                                                  alternativasCompensacaoCar, CAR car, PessoaFisica tecnico) {

        for (AlternativaCompensacaoCar alternativaCompensacaoCar : alternativasCompensacaoCar) {
            TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao =
                    carBO.getMovimentacaoByAlternativaCompensacao(alternativaCompensacaoCar).getTransacaoMovimentacaoCompensacao();

            SolicitacaoCancelamentoTCRAE solicitacaoCancelamentoTCRAE =
                    solicitacaoCancelamentoTCRAERepository.findSolicitacaoCancelamentoByTransacao(transacaoMovimentacaoCompensacao);
            if (SituacaoSolicitacaoCancelamentoTCRAE.ENVIADA.
                    equals(solicitacaoCancelamentoTCRAE.getSituacaoSolicitacaoCancelamentoTCRAE())){
                validaPossuiPendenciaRegularizacaoPassivoReservaLegal(car);
            }
            solicitacaoCancelamentoTCRAE.setSituacaoSolicitacaoCancelamentoTCRAE(SituacaoSolicitacaoCancelamentoTCRAE.AGUARDANDO_DOCUMENTACAO);
            solicitacaoCancelamentoTCRAE.getTransacaoMovimentacaoCompensacao().setSolicitacaoCancelamentoTCRAE(solicitacaoCancelamentoTCRAE);
            solicitacaoCancelamentoTCRAE.getTransacaoMovimentacaoCompensacao().setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.CANCELADA);
            solicitacaoCancelamentoTCRAE.setDataAceiteRecusaSolicitacaoCancelamento(new Date());
            solicitacaoCancelamentoTCRAE.setTecnicoResponsavelAceiteRecusaSolicitacaoCancelamento(tecnico);
            save(solicitacaoCancelamentoTCRAE);

            cancelarMovimentacoesAoValidarSolicitacaoCancelamento(transacaoMovimentacaoCompensacao);
            criaPendenciaValidacaoSolicitacaoCancelamento(car, transacaoMovimentacaoCompensacao);

        }
        voltarCARParaEtapaAnaliseTecnicaAoCancelarSolicitacao(car);
        carBO.save(car);
    }

    private void validaPossuiPendenciaRegularizacaoPassivoReservaLegal(CAR car) {
        List<ProcessoAdministrativoPendencia> processoAdministrativoPendencias =
                processoAdministrativoPendenciaBO.findAllByProcessoAndSituacaoAndTipo(car, SituacaoPendencia.ABERTA, TipoPendenciaProcessoAdministrativo.PASSIVO_DE_RESERVA_LEGAL);

        if (processoAdministrativoPendencias.isEmpty()){
            criaPendenciaPassivoReservaLegal(car);
        }
    }

    private void criaPendenciaPassivoReservaLegal(CAR car) {
        ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
        pendencia.setTipo(TipoPendenciaProcessoAdministrativo.PASSIVO_DE_RESERVA_LEGAL);
        pendencia.setTitulo("Apresentação da Proposta de Regularização do Passivo de Reserva Legal");
        pendencia.setDescricao("Pendência gerada automaticamente pelo sistema: "
                + "	A análise técnica desse CAR está condicionada a apresentação da(s) proposta(s) de regularização de passivo de Reserva Legal"
                + " no prazo de "
                + pendenciaCompensacaoCARBO.getPrazoAlternativaRL(car)
                + " meses, a partir da data de inscrição do CAR. Caso a proposta não seja entregue no prazo, o CAR será automaticamente identificado como Pendente.");

        String prazo = pendenciaCompensacaoCARBO.getPrazoAlternativaRL(car);
        pendencia.setPrazo(prazo != "" ? Integer.parseInt(prazo) : null);
        pendencia.setProcessoAdministrativo(car);
        pendencia.setSituacao(SituacaoPendencia.ABERTA);
        pendencia.setDataCriacao(new Date());
        processoAdministrativoPendenciaBO.save(pendencia);

    }

    public void criaPendenciaValidacaoSolicitacaoCancelamento(CAR car, TransacaoMovimentacaoCompensacao transacao) {
        MovimentacaoCompensacao movimentacaoCompensacao = movimentacaoCompensacaoBO.findAllMovimentacoesByTransacao(transacao).get(0);
        ProcessoAdministrativoPendencia processoAdministrativoPendencia = new ProcessoAdministrativoPendencia();
        processoAdministrativoPendencia.setProcessoAdministrativo(car);
        processoAdministrativoPendencia.setSituacao(SituacaoPendencia.ABERTA);
        processoAdministrativoPendencia.setTitulo("Apresentação de Documentação de Cancelamento de Compensação");
        processoAdministrativoPendencia.setTipo(TipoPendenciaProcessoAdministrativo.CANCELAMENTO_COMPENSACAO);
        processoAdministrativoPendencia.setPrazo(90);
        processoAdministrativoPendencia.setDataCriacao(new Date());
        processoAdministrativoPendencia.setDescricao("Pendência gerada automaticamente pelo sistema. " +
                "A validade da solicitação de Cancelamento está condicionada a apresentação do Termo de Cancelamento de " +
                "Compensação de Reserva Legal assinado (com firma reconhecida), e à apresentação da matrícula do imóvel " +
                "atualizada, com a devida averbação. Os documentos devem ser inseridos na tela Compensações do CAR. \n" +
                "CAR detentor das Cotas: "+movimentacaoCompensacao.getCarOrigem().getNumero()+"");
        car.getProcessoAdministrativoPendencias().add(processoAdministrativoPendencia);

    }

    private void voltarCARParaEtapaAnaliseTecnicaAoCancelarSolicitacao(CAR car) {

        Etapa etapa = dao.<Etapa> runNamedQuery("Etapa.findEtapaByFluxoAndTipo")
                .setParam("fluxo", car.getTipoProcesso().getFluxo())
                .setParam("tipo", TipoEtapa.PRE_PROCESSO)
                .getSingleResult();

        CentroInformacao centroInformacao = centroInformacaoBO.findBySigla("GRF");

        Tramitacao tramitacao = new Tramitacao();
        tramitacao.setCentroInformacao(centroInformacao);
        tramitacao.setEtapa(etapa);
        Date dataAtual = new Date();
        tramitacao.setDataCriacao(dataAtual);
        tramitacao.setDataAceite(dataAtual);
        tramitacao.setTipo(TipoTramitacao.NORMAL);
        tramitacao.setSituacao(SituacaoTramitacao.ACEITO);
        tramitacao.setProcessoAdministrativo(car);

        car.setTramitacaoAtual(tramitacao);
        car.setSituacaoCar(SituacaoCar.PENDENTE);

    }

    private void cancelarMovimentacoesAoValidarSolicitacaoCancelamento(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {

        List<MovimentacaoCompensacao> movimentacoesCompensacoes = movimentacaoCompensacaoBO.findAllMovimentacoesByTransacao(transacaoMovimentacaoCompensacao);
        for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesCompensacoes) {
            movimentacaoCompensacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.CANCELADO);
        }
        movimentacaoCompensacaoBO.saveAll(movimentacoesCompensacoes);
    }

    public void validarTermoCancelamentoCompensacoesDocumentalTCRAE(List<AlternativaCompensacaoCar> alternativasCompensacaoCar, CAR model, PessoaFisica tecnico) {
        SolicitacaoCancelamentoTCRAE solicitacao;
        for (AlternativaCompensacaoCar alternativaCompensacaoCar : alternativasCompensacaoCar) {
            TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao = carBO.getMovimentacaoByAlternativaCompensacao(alternativaCompensacaoCar).getTransacaoMovimentacaoCompensacao();

           solicitacao = transacaoMovimentacaoCompensacao.getSolicitacaoCancelamentoTCRAE();
           if(solicitacao != null && !SituacaoTransacaoMovimentacaoCompensacao.APROVADA.equals(transacaoMovimentacaoCompensacao.getSituacaoTransacaoMovimentacaoCompensacao())){
               solicitacao.setDataAceiteRecusaTermoCancelamento(new Date());
               solicitacao.setTecnicoResponsavelAceiteRecusaTermoCancelamento(tecnico);
               solicitacao.setSituacaoSolicitacaoCancelamentoTCRAE(SituacaoSolicitacaoCancelamentoTCRAE.APROVADA);
               save(solicitacao);
            }
        }

    }

    public List<SolicitacaoCancelamentoTCRAE> findSolicitacoesCancelamentoTcraeAndSituacaoSolictacao(CAR model, SituacaoSolicitacaoCancelamentoTCRAE situacaoSolicitacaoCancelamentoTCRAE){
        return solicitacaoCancelamentoTCRAERepository.
                findSolicitacoesCancelamentoTcraeAndSituacaoSolicitacao(model, situacaoSolicitacaoCancelamentoTCRAE) ;
    }

    public void salvarTermoDeCancelamentoCompensacaoBeneficiario(CAR model, List<SolicitacaoCancelamentoTCRAE> solicitacoesCancelamentoTcrae) {

        for(SolicitacaoCancelamentoTCRAE solicitacaoCancelamentoTCRAE : solicitacoesCancelamentoTcrae){
            solicitacaoCancelamentoTCRAE.setSituacaoSolicitacaoCancelamentoTCRAE(SituacaoSolicitacaoCancelamentoTCRAE.DOCUMENTACAO_RESPONDIDA);
        }
        saveAll(solicitacoesCancelamentoTcrae);

        resolvePendenciaTermoCancelamentoTcrae(model);

    }



    private void resolvePendenciaTermoCancelamentoTcrae(CAR model) {
        if(ObjectUtil.allNotNull(model.getProcessoAdministrativoPendencias(), model)) {
            for(ProcessoAdministrativoPendencia processoAdministrativoPendencia : model.getProcessoAdministrativoPendencias()){
                if(TipoPendenciaProcessoAdministrativo.CANCELAMENTO_COMPENSACAO.equals(processoAdministrativoPendencia.getTipo())
                        && SituacaoPendencia.ABERTA.equals(processoAdministrativoPendencia.getSituacao())){

                    processoAdministrativoPendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
                    processoAdministrativoPendenciaBO.save(processoAdministrativoPendencia);
                }
            }
        }
    }

    public void validaEResolvePendenciaTermoInstituicaoDeCota(CAR model) {
        Date dataFinalizacao = new Date();
        for (ProcessoAdministrativoPendencia processoAdministrativoPendencia : model.getProcessoAdministrativoPendencias()) {
            if (TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE.equals(processoAdministrativoPendencia.getTipo())
                    && SituacaoPendencia.ABERTA.equals(processoAdministrativoPendencia.getSituacao())
                    && RazaoCompensacao.DOACAO.isDoacaoByTituloPendencia(processoAdministrativoPendencia.getTitulo()) ) {
                processoAdministrativoPendencia.setDataFinalizacao(dataFinalizacao);
                processoAdministrativoPendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
                processoAdministrativoPendenciaBO.save(processoAdministrativoPendencia);
            }
        }
    }
}

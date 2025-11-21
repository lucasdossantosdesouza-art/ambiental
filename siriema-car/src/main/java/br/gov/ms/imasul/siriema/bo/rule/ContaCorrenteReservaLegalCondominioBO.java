package br.gov.ms.imasul.siriema.bo.rule;

import br.gov.ms.imasul.siriema.bo.ContaCorrenteCompensacaoBO;
import br.gov.ms.imasul.siriema.bo.IProcessoAdministrativoPendenciaBO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.MovimentacaoCompensacaoRepository;
import br.gov.ms.imasul.siriema.repository.ProcessoAdministrativoPendenciaRepository;
import br.gov.ms.imasul.siriema.util.ValorSaldoUtil;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.EJB;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.*;

@Named
public class ContaCorrenteReservaLegalCondominioBO extends ContaCorrenteCompensacaoBO {

    @Inject
    private MovimentacaoCompensacaoRepository movimentacaoCompensacaoRepository;

    @Inject
    ProcessoAdministrativoPendenciaRepository processoAdministrativoPendenciaRepository;

    @EJB
    private IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;


    @Override
    protected void criaContaCorrente(AreaImovel areaImovel) {
        if(areaImovel == null) return;
        contas.add(criaContaCorrente(areaImovel.getArea(), areaImovel.getCAR()));
    }

    @Override
    protected ContaCorrenteCompensacao getContaCorrente(CAR car) {
        return contaCorrenteCompensacaoRepository.getContaByTipo(car, getTipoAlternativaCompensacaoCar());
    }

    @Override
    public TipoAlternativaCompensacaoCar getTipoAlternativaCompensacaoCar() {
        return TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO;
    }

    @Override
    public ClasseAreaImovel getClasseAreaImovel() {
//        return ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_RESERVA_LEGAL_EM_CONDOMINIO;
        return null;
    }

    @Override
    public void deleteContas(Map<ClasseAreaImovel, AreaImovel> feicoes) throws Exception {
        this.car = feicoes.get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL).getCAR();

        List<ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoRepository.findByCARAndTipoCompensacao(car, EnumSet.of(getTipoAlternativaCompensacaoCar()));

        AreaImovel areaComdominio = feicoes.get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);

        for (ContaCorrenteCompensacao contaCorrenteCompensacao: contas) {
            if (areaComdominio == null || movimentacaoCompensacaoRepository.findAllByContaCorrente(contaCorrenteCompensacao).isEmpty()) {
                dao.delete(contaCorrenteCompensacao);
                dao.flush();
            }
        }

    }

    @Override
    protected List<MovimentacaoCompensacao> getMovimentacoes(ContaCorrenteCompensacao conta) {
        return movimentacaoCompensacaoRepository
                .findAllMovimentacoesDoacao(
                        conta.getCar(),
                        getTipoAlternativaCompensacaoCar());
    }


    private ContaCorrenteCompensacao criaContaCorrente(Double saldo, CAR car){
        if(saldo == null) saldo = 0.0;
        return preencheContaCorrenteCompensacao(getContaCorrente(this.car),null, saldo, car);
    }

    public void processarTransacaoCondominio(CarConcluido carConcluido) {
        List<CAR> carsDoacao = movimentacaoCompensacaoRepository.getCARsDestinoByCAROrigem(carConcluido.getModel());

        List<CAR> carsPedido = movimentacaoCompensacaoRepository.getCARsOrigemByCARDestino(carConcluido.getModel());

        if(carsPedido != null) {
            if (carsPedido.size() > 0) {
                processaTransacaoCarDestino(carConcluido);
            } else if (carsDoacao.size() > 0) {
                processaTransacaoCarOrigem(carConcluido);
            }
        }
    }

    private void processaTransacaoCarDestino(CarConcluido carConcluido) {
        Iterator<AlternativaCompensacaoCar> iterator = carConcluido.getAlternativasCompensacaoCar().iterator();

        while(iterator.hasNext()){

            AlternativaCompensacaoCar alternativaCompensacaoCar = iterator.next();

            if(alternativaCompensacaoCar.getCarCompensacao() == null){
                continue;
            }
            MovimentacaoCompensacao movimentacaoPedido  = movimentacaoCompensacaoRepository.
                    findMovimentacoesByAlternativaCompensacao(alternativaCompensacaoCar);


            if(movimentacaoPedido == null){
                movimentacaoPedido = criaMovimentacaoPedidoByAlternativaCompensacao(alternativaCompensacaoCar);
            }

            MovimentacaoCompensacao movimentacaoCompensacaoDoacao =
                    movimentacaoCompensacaoRepository.findMovimentacaoPedidoPendenteByCarOrigemAndCarDestinoAndTipo(
                            alternativaCompensacaoCar.getCarCompensacao(),
                            alternativaCompensacaoCar.getCAR(),
                            alternativaCompensacaoCar.getBioma(),
                            TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO);


            if (SituacaoMovimentoCompensacao.PENDENTE.equals(movimentacaoPedido.getSituacaoMovimentoCompensacao())
                    && movimentacaoCompensacaoDoacao == null){
                  if(!possuiPendenciaTCRLCAberta(movimentacaoPedido)) {
                      criaPendencia(movimentacaoPedido, movimentacaoPedido.getCarDestino(), "");
                  }
            }

            if(movimentacaoCompensacaoDoacao == null ){
                continue;
            }

            if(alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar().equals(TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO)){
                processaAprovacaoCondominio(carConcluido.getModel(), alternativaCompensacaoCar, movimentacaoPedido,
                        movimentacaoCompensacaoDoacao);
            }
        }
    }

    private boolean possuiPendenciaTCRLCAberta(MovimentacaoCompensacao movimentacao) {
        if (CollectionUtils.isNotEmpty(movimentacao.getCarDestino().getProcessoAdministrativoPendencias())
                && RazaoCompensacao.PEDIDO.equals(movimentacao.getRazaoCompensacao())) {
            for (ProcessoAdministrativoPendencia pendencia : movimentacao.getCarDestino().getProcessoAdministrativoPendencias()) {
                if(TipoPendenciaProcessoAdministrativo.TRANSACAO_TCRLC.equals(pendencia.getTipo())){
                    return SituacaoPendencia.ABERTA.equals(pendencia.getSituacao());
                }
            }
        } else if (CollectionUtils.isNotEmpty(movimentacao.getCarOrigem().getProcessoAdministrativoPendencias())
                && RazaoCompensacao.DOACAO.equals(movimentacao.getRazaoCompensacao())) {
            for (ProcessoAdministrativoPendencia pendencia : movimentacao.getCarOrigem().getProcessoAdministrativoPendencias()) {
                if(TipoPendenciaProcessoAdministrativo.TRANSACAO_TCRLC.equals(pendencia.getTipo())){
                    return SituacaoPendencia.ABERTA.equals(pendencia.getSituacao());
                }
            }
        }
        return false;
    }


    private void processaTransacaoCarOrigem(CarConcluido carConcluido) {
        List<MovimentacaoCompensacao> movimentacaoCompensacaoList =
                new MovimentacaoCompensacaoRepository().findAllMovimentacoesDoacao(carConcluido.getModel(), TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO);
        for(MovimentacaoCompensacao movimentacaoCompensacao : movimentacaoCompensacaoList){
            if(SituacaoMovimentoCompensacao.PENDENTE.equals(movimentacaoCompensacao.getSituacaoMovimentoCompensacao())){
                if(!possuiPendenciaTCRLCAberta(movimentacaoCompensacao)) {
                    criaPendencia(movimentacaoCompensacao, carConcluido.getModel(), "");
                }

            }
        }
    }


    private void criaPendencia(MovimentacaoCompensacao movimentacaoCompensacao, CAR carPendente, String detalhesDescricaoPendencia ) {
        ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();

        List<ProcessoAdministrativoPendencia> pendenciaExistente = new ArrayList<>();
        pendenciaExistente = processoAdministrativoPendenciaRepository.getPendenciaByProcessoAdministrativoAndTipo(carPendente,  movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getTipoPendencia());

        List<MovimentacaoCompensacao> carsDoacaoPendente = new ArrayList<>();
        carsDoacaoPendente = movimentacaoCompensacaoRepository.getMovimentacoesByCarAndSituacao(carPendente, EnumSet.of(SituacaoMovimentoCompensacao.PENDENTE));

        List<MovimentacaoCompensacao> carsPedidoPendente = new ArrayList<>();
        carsPedidoPendente = movimentacaoCompensacaoRepository.getMovimentacoesByCarAndSituacao(carPendente, EnumSet.of(SituacaoMovimentoCompensacao.PENDENTE));

        if (carsDoacaoPendente.size() >= pendenciaExistente.size() || carsPedidoPendente.size() >= pendenciaExistente.size()){
            pendencia.setDescricao("<p>"+movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getDescricaoPendencia()+"</p>"+detalhesDescricaoPendencia);
            pendencia.setProcessoAdministrativo(carPendente);
            pendencia.setSituacao(SituacaoPendencia.ABERTA);
            pendencia.setTipo(movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getTipoPendencia());
            pendencia.setTitulo(movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getTituloPendencia());
            processoAdministrativoPendenciaBO.save(pendencia);
        }
    }

    @Override
    public Double calculaSaldoAtual(ContaCorrenteCompensacao conta) {
        Double saldoAlocado = 0.0d;

        saldoAlocado += getSaldoMovimentacoesCondominio(conta, saldoAlocado);

        return ValorSaldoUtil.ajustaValorCom5CasasDecimais(conta.getSaldo() - saldoAlocado);
    }

    private Double getSaldoMovimentacoesCondominio(ContaCorrenteCompensacao conta, Double saldoAlocado) {
        List<MovimentacaoCompensacao> movimentacoes = getMovimentacaoCondominio(conta);
        for (MovimentacaoCompensacao movimentacao : movimentacoes) {
            saldoAlocado += movimentacao.getValor();
        }
        return saldoAlocado;
    }
}

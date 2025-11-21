
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoCar;
import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoTcrae;
import br.gov.ms.imasul.siriema.domain.SituacaoTcraeCar;
import br.gov.ms.imasul.siriema.entity.Boleto;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoBoleto;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.repository.ProcessoAdministrativoBoletoRepository;
import br.gov.ms.imasul.siriema.repository.ProcessoReservaLegalAndamentoCarRepository;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.LoggerUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.collections.CollectionUtils;
import org.joda.time.LocalDate;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.text.ParseException;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;

@Default
@Stateless
@LocalBean
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class GeradorCobrancaTcraeCarBO extends BaseBO<TcraeCar> {

    @EJB
    IProcessoAdministrativoBO processoAdministrativoBO;

    @EJB
    ICarBO carBO;

    @EJB
    GeradorBoletoBO geradorBoletoBO;

    @EJB
    ITcraeCarBO tcraeCarBO;

    @Inject
    LoggerUtil loggerUtil;

    @Inject
    ProcessoReservaLegalAndamentoCarRepository processoReservaLegalRepository;

    private static final String NEWLINE = System.getProperty("line.separator");

    @Inject
    ProcessoAdministrativoBoletoRepository processoAdministrativoBoletoRepository;

    @EJB
    private PendenciaFinanceiraTcraeCarBO pendenciaFinanceiraTcraeCarBO;

    public void gerarCobrancaBoletoTcrae(TcraeCar model) {
        try {
            if(SituacaoPagamentoCar.ISENTO.equals(model.getCar().getSituacaoPagamento())){
                model.setSituacaoPagamentoTcrae(SituacaoPagamentoTcrae.ISENTO);
                pendenciaFinanceiraTcraeCarBO.resolvePendenciaFinanceiraTcrae(model.getCar());
            } else {
                if (!model.isAnteriorCobrancaSeparada()) { //tcraes antigos a cobranca separada do car não devem entrar nesse método
                    if (model.getSituacaoPagamentoTcrae() == null) {
                        model.setSituacaoPagamentoTcrae(SituacaoPagamentoTcrae.PENDENTE);
                    }

                    //Valor Total do CAR em UFERMS
                    Double valorUferms = getUFERMSTcraeCar(model);

                    //Procura boletos pagos e emitidos e soma o total dos valores em Uferms
                    Double totalPagoEmitido = somaTotalBoletosByCARAndSituacoes(model, EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.EMITIDO, SituacaoBoleto.DUPLICADO));

                    //Procura boletos pagos e soma o total dos valores em Uferms
                    Double totalPago = somaTotalBoletosByCARAndSituacoes(model, EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.DUPLICADO));


                    verificaSeDeveGeraBoletoAtualizado(valorUferms, totalPagoEmitido, totalPago, model);
                } else {
                    // alterar para pago casos antigos de tcraes que já foram pagos junto do boleto do car
                    model.setSituacaoPagamentoTcrae(SituacaoPagamentoTcrae.PAGO);
                }
            }
            pendenciaFinanceiraTcraeCarBO.processar(model);

        } catch (Exception e) {
            loggerUtil.printErrorLog(e);
        }
    }

    private void verificaSeDeveGeraBoletoAtualizado(Double valorEmUfermsTotalCobrado, Double totalDosPagoEEmitidos, Double totalPago, TcraeCar tcraeCar) {
        String observacaoBoleto = "Guia de recolhimento referente ao TCRAE"
                + converteNumeroRelatorio(tcraeCar.getNumeroRelatorio()) + ". " + NEWLINE
                + "Não receber após vencimento.";

        if(!EnumSet.of(SituacaoTcraeCar.CANCELADO,
                       SituacaoTcraeCar.EXCLUIDO,
                       SituacaoTcraeCar.VENCIDO,
                       SituacaoTcraeCar.RECUSADO).contains(tcraeCar.getSituacaoTcraeCar())) {

            if (valorEmUfermsTotalCobrado > totalDosPagoEEmitidos) {

                Boleto ultimoBoletoEmitido = getUltimoBoletoEmitido(tcraeCar);

                Date dataVencimento;
                Double valorBoleto;

                if (ultimoBoletoEmitido != null) {
                    // Se existir boleto emitido usa as datas de
                    // vencimento e emissão do mesmo pra emitir o
                    // boleto com a diferença de valor
                    dataVencimento = ultimoBoletoEmitido.getDataVencimento();
                    valorBoleto = valorEmUfermsTotalCobrado - totalDosPagoEEmitidos;
                }else{
                    // Se não existir usa as datas de hoje e 90 dias
                    // para vencimento
                    dataVencimento = LocalDate.now().plusDays(90).toDate();
                    valorBoleto = valorEmUfermsTotalCobrado - totalPago;
                }

                geradorBoletoBO.novoBoleto(tcraeCar.getCar(), valorBoleto,
                        dataVencimento,
                        false,
                        tcraeCar.getCar().getPessoaCadastrante(), observacaoBoleto, tcraeCar);


                tcraeCar.setSituacaoPagamentoTcrae(SituacaoPagamentoTcrae.PENDENTE);
            } else if (valorEmUfermsTotalCobrado <= totalPago) {
                tcraeCar.setSituacaoPagamentoTcrae(SituacaoPagamentoTcrae.PAGO);
                pendenciaFinanceiraTcraeCarBO.resolvePendenciaFinanceiraTcrae(tcraeCar.getCar());
            }
        }
    }

    public String converteNumeroRelatorio(Integer numero) {
        if(!ObjectUtil.allNotNull(numero) ) {
            return "";
        }
        return String.format("%07d", Integer.valueOf(numero));
    }

    public Double getUFERMSTcraeCar(TcraeCar model) throws SGIException {
        return model.getCar().getConfiguracaoCobrancaCAR()
                .getCustoEmissaoTCRAE();
    }

    private Double somaTotalBoletosByCARAndSituacoes(TcraeCar model,
                                                     EnumSet<SituacaoBoleto> situacoes) {
        List<ProcessoAdministrativoBoleto> tcraeCarBoletoList = processoAdministrativoBoletoRepository.findBoletosByTcraeCarAndSituacoes(model, situacoes);

        Double totalPago = 0d;
        for (ProcessoAdministrativoBoleto pab : tcraeCarBoletoList) {
            try {
                if (SituacaoBoleto.EMITIDO.equals(pab.getBoleto().getSituacaoBoleto())) {//Se boleto EMITIDO
                    if (pab.getBoleto().getDataVencimento().after(DateUtil.today())) {//Verifica se o boleto não está vencido
                        totalPago += pab.getBoleto().getValorUferms();
                    }
                } else {
                    totalPago += pab.getBoleto().getValorUferms();
                }
            } catch (ParseException e) {
                logger.error(e);
            }
        }
        return totalPago;
    }

    public Boleto getUltimoBoletoEmitido(TcraeCar tcraeCar) throws SGIException {
        try {
            ProcessoAdministrativoBoleto processoBoleto = processoAdministrativoBO
                    .getUltimoProcessoAdministrativoBoletoEmitidoByTcraeCar(tcraeCar);
            if (processoBoleto != null) {
                return processoBoleto.getBoleto();
            } else {
                return null;
            }
        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException("Não foi possível recuperar boleto.");
        }
    }

    public CAR gerarCobrancaBoletoTcraePorCar(CAR car) throws SGIException {
        List<TcraeCar> tcraes = tcraeCarBO.findAllByCARAndDiferenteDeSituacoes(car,
                EnumSet.of(SituacaoTcraeCar.EXCLUIDO, SituacaoTcraeCar.RECUSADO,
                        SituacaoTcraeCar.CANCELADO, SituacaoTcraeCar.VENCIDO));

        if(CollectionUtils.isNotEmpty(tcraes)){
            for (TcraeCar tcrae : tcraes) {
                gerarCobrancaBoletoTcrae(tcrae);
            }
        }

        return car;
    }

    public void atualizarRequerenteBoletoTcrae(Boleto boleto, Pessoa pessoa) {
        boleto.setPessoa(pessoa);

        try {
            geradorBoletoBO.atualizarBoleto(boleto);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            throw new SGIException("Ocorreu um erro ao atualizar o boleto");
        }
    }
}

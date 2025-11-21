
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.ProcessoAdministrativoBoletoRepository;
import br.gov.ms.imasul.siriema.repository.ProcessoReservaLegalAndamentoCarRepository;
import br.gov.ms.imasul.siriema.repository.TcraeCarRepository;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.EmailCarUtil;
import br.gov.ms.imasul.siriema.util.LoggerUtil;
import br.gov.ms.imasul.siriema.util.MudaSituacaoCarUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;

/**
 *
 */
@Startup
@Default
@Stateless(name = "GeradorCobrancaCarBO")
@Local(IGeradorCobrancaCarBO.class)
@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
public class GeradorCobrancaCarBO extends BaseBO<CAR> implements IGeradorCobrancaCarBO {

    @EJB
    IProcessoAdministrativoBO processoAdministrativoBO;

    @EJB
    IConfiguracaoCobrancaCARBO configuracaoCobrancaCARBO;

    @EJB
    IAreaImovelBO areaImovelBO;

    @EJB
    ICarBO carBO;

    @Inject
    EmailCarUtil emailCarUtil;

    @EJB
    GeradorBoletoBO geradorBoletoBO;

    @Inject
    LoggerUtil loggerUtil;

    @Inject
    private TcraeCarRepository tcraeCarRepository;

    @Inject
    ProcessoReservaLegalAndamentoCarRepository processoReservaLegalRepository;

    private static final String NEWLINE = System.getProperty("line.separator");

    @Inject
    ProcessoAdministrativoBoletoRepository processoAdministrativoBoletoRepository;

    @Override
    public CAR gerarCobrancaBoletoCar(CAR model) {
        try {

            inscreverCAR(model);
            /* Processo de RL em andamento nÓRGÃO AMBIENTAL */
            if (validaDipuAndDipri(model)) {
                model.setSituacaoPagamento(SituacaoPagamentoCar.ISENTO);

            } else if (!getProcessosReservaLegalAndamentoCAR(model).isEmpty()) {
                model.setSituacaoPagamento(SituacaoPagamentoCar.ISENTO);

				/* Isenção para assentamentos de reforma agrária */
            } else if (model.getImovel().getLoteReformaAgraria()) {
                model.setSituacaoPagamento(SituacaoPagamentoCar.ISENTO);

            } else {
                model = preencheConfiguracaoCobrancaCarmodel(model);

                if (model.getConfiguracaoCobrancaCAR() != null) {

                    boolean isentoCustoAnalise = false, isentoCustoAdesaoPRA = false, isentoCustoEmissaoTCRAE = false;

                    isentoCustoAnalise = model.getConfiguracaoCobrancaCAR()
                            .getIsentoCustoAnalise();

                    isentoCustoAdesaoPRA = verificaIsencaoCustoAdesao(model);

                    isentoCustoEmissaoTCRAE = verificaIsencaoCustoEmissaoTcrae(model);

                    // Valor Total do CAR em UFERMS
                    Double valorUferms = getUFERMSCar(model);
                    if (isentoCustoAnalise && isentoCustoAdesaoPRA
                            && isentoCustoEmissaoTCRAE) {
                        // Resolve as Pendencias Financeiras
                        carBO.resolvePendencias(model);
                        model.setSituacaoPagamento(SituacaoPagamentoCar.ISENTO);

                    } // Edição ou novo car
                    else {
                        // Procura boletos pagos e emitidos e soma o total dos valores em Uferms
                        Double totalPagoEmitido = somaTotalBoletosByCARAndSituacoes(model, EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.EMITIDO, SituacaoBoleto.DUPLICADO));
                        // Procura boletos pagos  e soma o total dos valores em Uferms
                        Double totalPago = somaTotalBoletosByCARAndSituacoes(model, EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.DUPLICADO));
                        // Caso o valor do CAR calculado seja maior do que o valor da soma dos Boletos com situação igual a Pago
                        verificaSeDeveGeraBoletoAtualizado(valorUferms, totalPagoEmitido, totalPago, model);
                    }
                } else {
                    model = MudaSituacaoCarUtil.setSituacaoParaEdicao(model);
                    emailCarUtil.enviaEmailParticipesCAR(
                            model.getProcessoAdministrativoParticipes(), model,
                            "car/templates/falhaconfiguracaocobranca.html");
                }
            }

            if (SituacaoCar.INSCRITO.equals(model.getSituacaoCar())
                    && model.isEmRetificacao()) {
                carBO.concluirCarRetificado(model,
                        processoAdministrativoBO
                                .getProcessoAdministrativoParticipes(model));
                model.setEmRetificacao(false);
            }
            return model;
        } catch (Exception e) {
            loggerUtil.printErrorLog(e);
            return null;
        }
    }

    private void verificaSeDeveGeraBoletoAtualizado(Double valorUferms, Double totalPagoEmitido, Double totalPago, CAR model) {
        String observacaoBoleto = "Guia de recolhimento referente ao "
                + model.getNumero() + ". " + NEWLINE
                + "Não receber após vencimento.";

        if (valorUferms > totalPagoEmitido) {
            Boleto ultimoEmitido = getUltimoBoletoEmitido(model);
            if (ultimoEmitido != null) {
                // Se existir boleto emitido usa as datas de
                // vencimento e emissao do mesmo pra emitir o
                // boleto com a diferença de valor
                geradorBoletoBO.novoBoleto(model, valorUferms
                                - totalPagoEmitido,
                        ultimoEmitido.getDataVencimento(),
                        false,
                        model.getPessoaCadastrante(), observacaoBoleto, null);
            } else {
                // Se não existir usa as datas de hoje e 90 dias
                // para vencimento
                Calendar dataVencimento = Calendar
                        .getInstance();
                dataVencimento.setTime(new Date());
                dataVencimento.add(Calendar.DAY_OF_MONTH, 90);
                geradorBoletoBO.novoBoleto(model, valorUferms - totalPago,
                        dataVencimento.getTime(), false,
                        model.getPessoaCadastrante(), observacaoBoleto, null);
            }
            model.setSituacaoPagamento(SituacaoPagamentoCar.PENDENTE);
        } else if (valorUferms <= totalPago) {
            model.setSituacaoPagamento(SituacaoPagamentoCar.PAGO);
            carBO.resolvePendencias(model);
        }
    }

    private boolean verificaIsencaoCustoEmissaoTcrae(CAR model) {
        if ((model.getConfiguracaoCobrancaCAR()
                .getIsentoCustoEmissaoTCRAE())
                || !possuiAreaConstituicaoCrae(model)) {
            return true;
        }
        return false;
    }

    private boolean possuiAreaConstituicaoCrae(CAR model) {
//        return this.areaImovelBO.findByCarEClasse(model,
//                EnumSet.of(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE))
//                .isEmpty();
        return false;
    }

    private CAR preencheConfiguracaoCobrancaCarmodel(CAR model) {
        model.setConfiguracaoCobrancaCAR(configuracaoCobrancaCARBO
                .findByModulosFiscaisCAR(model.getImovel()
                        .getQuantidadeModuloFiscal()));
        return model;
    }

    private boolean verificaIsencaoCustoAdesao(CAR model) {
        if (isIsentoCustoAdesaoPRA(model)) {
            return true;
        }
        if (!isAderirPrograma(model)){
            return true;
        }
        if ((model.getAderirPrograma() == null)){
            return true;
        }
        return false;
    }

    private boolean isAderirPrograma(CAR model) {
        return model.getAderirPrograma() != null && model
        .getAderirPrograma();
    }

    private Boolean isIsentoCustoAdesaoPRA(CAR model) {
        return model.getConfiguracaoCobrancaCAR()
                .getIsentoCustoAdesaoPRA();
    }

    @Override
    public CAR inscreverCAR(CAR model) {
        model.setSituacaoCar(SituacaoCar.INSCRITO);
        return model;
    }

    /*
     * valida se existem participes PessoaJuridica de Direito Publico e de
	 * Direito Privado com fins nao economicos.
	 */
    private boolean validaDipuAndDipri(CAR model) {
        List<ProcessoAdministrativoParticipe> participes = processoAdministrativoBO
                .getProcessoAdministrativoParticipes(model);
        for (ProcessoAdministrativoParticipe participe : participes) {
            if (participe.getPessoa() instanceof PessoaJuridica
                    && participe.getPapel().getCodigo().equals("requerente")) {
                PessoaJuridica pj = (PessoaJuridica) participe.getPessoa();
                if (pj.getNaturezaJuridica().getSigla().equals("DIPU")
                        || pj.getNaturezaJuridica().getSigla().equals("DIPRN")) {
                    return true;
                }
            }
        }
        return false;
    }

    private List<ProcessoReservaLegalAndamentoCAR> getProcessosReservaLegalAndamentoCAR(CAR model) {
        return processoReservaLegalRepository.getProcessosReservaLegalAndamentoCAR(model);
    }

    @Override
    public Double getUFERMSCar(CAR model) throws SGIException {
        return buildValorTotalUferms(model,false);
    }

    @Override
    public Double getUFERMSCar(CAR model, boolean reativacao) throws SGIException {
        return buildValorTotalUferms(model,reativacao);
    }

    public Double buildValorTotalUferms(CAR model, boolean reativacao) {
        Double valor = 0.0d;

        if (model.getConfiguracaoCobrancaCAR() != null) {
            valor += calculaCustoCobrancaAnalise(model);
            valor += calculaCustoCobrancaAdesaoPRA(model);
            valor += calculaCustoCobrancaTcrae(model, reativacao);

        } else {
            logger.error("Não foi possível calcular valor UFERMS");
            throw new SGIErrorException("Não foi possível calcular valor UFERMS");
        }
        return valor;
    }

    private Double calculaCustoCobrancaAnalise(CAR model) {
        Double valor = 0.0;
        if (!model.getConfiguracaoCobrancaCAR().getIsentoCustoAnalise()) {
            valor += model.getConfiguracaoCobrancaCAR().getCustoAnalise();
        }
        return valor;
    }

    private Double calculaCustoCobrancaAdesaoPRA(CAR model) {
        Double valor = 0.0;
        if (!isIsentoCustoAdesaoPRA(model)) {
            if (model.getAceitoTermoAdesaoPRA() != null
                    && model.getAceitoTermoAdesaoPRA()) {
                valor += model.getConfiguracaoCobrancaCAR()
                        .getCustoAdesaoPRA();
            }
        }
        return valor;
    }

    private Double calculaCustoCobrancaTcrae(CAR model, boolean reativacao) {
        Double valor = 0.0;

        if (!model.getConfiguracaoCobrancaCAR()
                .getIsentoCustoEmissaoTCRAE()) {
                if(reativacao){
                    List<TcraeCar> tcraes = tcraeCarRepository.findAllTcraeCarAndSituacao(model,
                            EnumSet.of(
                                    SituacaoTcraeCar.PENDENTE,
                                    SituacaoTcraeCar.REGULAR,
                                    SituacaoTcraeCar.AGUARDANDODOCUMENTACAO,
                                    SituacaoTcraeCar.DOCUMENTACAORESPONDIDA)
                            );
                    if(CollectionUtils.isNotEmpty(tcraes)) {
                        valor += model.getConfiguracaoCobrancaCAR()
                                .getCustoEmissaoTCRAE() * tcraes.size();
                    }
                }
        }
        return valor;
    }

    private Double somaTotalBoletosByCARAndSituacoes(CAR model,
                                                     EnumSet<SituacaoBoleto> situacoes) {
        List<ProcessoAdministrativoBoleto> processoAdministrativoBoletoList = processoAdministrativoBoletoRepository.findBoletosByCARAndSituacoes(model, situacoes);

        Double totalPago = 0d;
        for (ProcessoAdministrativoBoleto pab : processoAdministrativoBoletoList) {
            try {
                if (pab.getBoleto().getSituacaoBoleto().equals(SituacaoBoleto.EMITIDO)) {//Se boleto EMITIDO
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

    @Override
    public Boleto getUltimoBoletoEmitido(CAR model) throws SGIException {
        try {
            ProcessoAdministrativoBoleto processoBoleto = processoAdministrativoBO
                    .getUltimoProcessoAdministrativoBoletoEmitido(model);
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


}

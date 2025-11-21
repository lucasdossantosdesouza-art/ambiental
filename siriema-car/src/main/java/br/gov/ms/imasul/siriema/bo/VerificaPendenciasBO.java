package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.exception.RetornoProcessamentoCarException;
import br.gov.ms.imasul.siriema.util.LoggerUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.jms.JMSException;
import javax.jms.ObjectMessage;
import java.util.ArrayList;
import java.util.List;

@Default
@Stateless(name = "VerificaPendenciasBO")
@Local(IVerificaPendenciasBO.class)
public class VerificaPendenciasBO extends BaseBO<CAR> implements IVerificaPendenciasBO {

    @EJB
    ICarBO carBO;

    @EJB
    IGeradorCobrancaCarBO geradorCobrancaCarBO;

    @EJB
    GeradorCobrancaTcraeCarBO geradorCobrancaTcraeCarBO;

    @EJB
    IPendenciaCarBO pendenciaCarBO;

    @Inject
    LoggerUtil loggerUtil;

    private CAR carCache;

    private int qtdeCARsProcessadosSucesso;
    private int qtdeCARsProcessadosErro;
    private List<Integer> idsCARsProcessadosSucesso;
    private List<Integer> idsCARsProcessadosErro;

    public VerificaPendenciasBO() {
        super();
        limparIndicadoresProcessamentoCARs();
    }

    @Override
    public void verificaPendencias(Integer idCar) {
        //Integer idCar = null;
        CAR carParam = null;
        CAR car = null;
        try {
            dao.getEntityManager().getEntityManagerFactory().getCache().evictAll();
            carParam = carBO.findById(CAR.class, idCar);
            saveCacheCar(carParam);
            car = carBO.setupNewCar(carParam);
            car = geradorCobrancaCarBO.gerarCobrancaBoletoCar(carParam);
            car = geradorCobrancaTcraeCarBO.gerarCobrancaBoletoTcraePorCar(carParam);
            car = pendenciaCarBO.criaPendenciaCasoNecessario(carParam);

            carBO.atualizaAreaImovelByCAR(carParam);
            car = pendenciaCarBO.resolvePendenciasDeTransacao(carParam);
            car = carBO.verificaSeCarPendente(carParam);
            car = save(carParam);
            carBO.enviaEmailPosAnaliseAutomatica(carParam);
            atualizarIndicadorProcessamentoCARSucesso(idCar);
        } catch (Throwable ignored) {
            loggerUtil.printErrorLog(new Exception("Erro ao processar o CAR ID : " + idCar + " - " + ignored.getMessage()));
            rollbackUpdateCar(idCar);
        }

    }

    private void saveCacheCar(CAR car) {
        carCache = car;
    }

    private void rollbackUpdateCar(Integer idCar) {
        atualizarIndicadorProcessamentoCARErro(idCar);
        carCache.setSituacaoCar(SituacaoCar.INSCRITO);
        save(carCache);
    }

    public void verificaCarNull(Integer id, CAR car, ObjectMessage msg) throws RetornoProcessamentoCarException {
        if (car == null)
            throw new RetornoProcessamentoCarException(id, msg);
        return;
    }

    private void printStackTraceLogError(Exception e, CAR car, Integer idCar) {
        String msg = "";
        boolean geraLog = true;
        if (!idsCARsProcessadosErro.contains(idCar)) {
            atualizarIndicadorProcessamentoCARErro(idCar);
        } else {
            geraLog = false;
        }
        if (e instanceof EJBException) {
            if (!geraLog) {
                return;
            }
            msg = "CAR NUMERO = "
                    + car.getNumero() + " ID = "
                    + idCar + "\n"
                    + " #!# CARS PROCESSADOS COM SUCESSO : " + qtdeCARsProcessadosSucesso + "\n"
                    + " #!# CARS PROCESSADOS COM ERRO : " + qtdeCARsProcessadosErro;
        } else if (car != null) {
            msg = "ERRO AO PROCESSAR RETORNO DO CAR NUMERO = "
                    + car.getNumero() + "ID = "
                    + idCar + "\n";
        } else {
            msg = "ERRO AO PROCESSAR RETORNO DO CAR ID - "
                    + idCar + "\n";
        }
        loggerUtil.printErrorLog(e, msg);
    }

    private void limparIndicadoresProcessamentoCARs() {
        qtdeCARsProcessadosSucesso = 0;
        qtdeCARsProcessadosErro = 0;
        idsCARsProcessadosSucesso = new ArrayList<>();
        idsCARsProcessadosErro = new ArrayList<>();
    }

    private void atualizarIndicadorProcessamentoCARSucesso(Integer idCar) {
        if (!idsCARsProcessadosSucesso.contains(idCar)) {
            qtdeCARsProcessadosSucesso ++;
            idsCARsProcessadosSucesso.add(idCar);
        }
    }

    private void atualizarIndicadorProcessamentoCARErro(Integer idCar) {
        if (!idsCARsProcessadosErro.contains(idCar)) {
            qtdeCARsProcessadosErro ++;
            idsCARsProcessadosErro.add(idCar);
        }
    }
}

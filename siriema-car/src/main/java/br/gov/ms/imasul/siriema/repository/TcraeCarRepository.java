package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.RazaoCompensacao;
import br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao;
import br.gov.ms.imasul.siriema.domain.SituacaoTcraeCar;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.MovimentacaoCompensacao;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import org.apache.commons.collections.CollectionUtils;

import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Query;
import java.util.EnumSet;
import java.util.List;

public class TcraeCarRepository extends BaseNonEjbBO<TcraeCar> {

    private static final long serialVersionUID = 1L;

    public Integer getNumeroRelatorio(){
        Query query = dao.createNamedQuery("TcraeCar.buscarProximoNumeroSequence");
        Integer numeroRelatorio = null;
        try {
            numeroRelatorio = (Integer) query.getSingleResult();
        } catch (NoResultException e) {
            e.printStackTrace();
        }
        return numeroRelatorio;
    }

    public boolean reiniciaSequenceNumeroRelatorio(){
        Query query = dao.createNamedQuery("TcraeCar.restartarValorSequence");
        try {
            query.executeUpdate();
            return true;
        } catch (NoResultException e) {
            e.printStackTrace();
            return false;
        }
    }

    public TcraeCar buscaTcraeCarByCar(CAR car){
        try {
            Query query = dao.createNamedQuery("TcraeCar.buscaTcraeCar")
                    .setParameter("car", car)
                    .setFirstResult(0)
                    .setMaxResults(1);
           List<TcraeCar> tcraeCarList = query.getResultList();
           if(!CollectionUtils.isEmpty(tcraeCarList)){
               return tcraeCarList.get(0);
           }
           return null;

        } catch (NoResultException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<TcraeCar> buscaListTcraeCarByCar(CAR car){
        try {
            Query query = dao.createNamedQuery("TcraeCar.buscaTcraeCar")
                    .setParameter("car", car);

           List<TcraeCar> tcraeCarList = query.getResultList();
           if(!CollectionUtils.isEmpty(tcraeCarList)){
               return tcraeCarList;
           }
           return null;

        } catch (NoResultException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean findTcraeCarAndSituacao(CAR model, SituacaoTcraeCar situacaoesTcraeCar) {
        try {
            return CollectionUtils.isNotEmpty(findAllTcraeCarAndSituacao(model, EnumSet.of(situacaoesTcraeCar)));
        } catch (NoResultException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<TcraeCar> findAllTcraeCarAndSituacao(CAR model, EnumSet<SituacaoTcraeCar> situacaoesTcraeCar) {
        try {
            Query query = dao.createNamedQuery("TcraeCar.findTcraeCarAndSituacao")
                    .setParameter("model", model)
                    .setParameter("situacaoesTcraeCar", situacaoesTcraeCar);

            List<TcraeCar> tcraes = query.getResultList();
            if(!CollectionUtils.isEmpty(tcraes)){
                return tcraes;
            }
        } catch (NoResultException o) {
            return null;
        } catch (Exception e) {
            throw e;
        }
        return null;
    }

    public boolean possuiTermoTcraeAnexado(CAR car) {
        Query query = dao.createNamedQuery(
                "TcraeCar.findByCarAndTipoCompensacaoAtivoQuePossuiTermoAnexado")
                .setParameter("car", car)
                .setParameter("tipos", EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE))
                .setFirstResult(0)
                .setMaxResults(1);

        try {
            return query.getSingleResult() != null;
        } catch (NoResultException e) {
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public List<MovimentacaoCompensacao> getMovimentacoesByCarAndTcraeSituacao(CAR model, EnumSet<SituacaoMovimentoCompensacao> movimentacoes) {
        try {
            Query query = dao.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesByCarAndTcraeSituacao");
            query.setParameter("car", model);
            query.setParameter("situacao", movimentacoes);
            return query.getResultList();
        } catch (Exception e) {
            logger.error("Ocorreu um erro de persistência.", e);
            throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
        }
    }

    public TcraeCar findTcraeCarByNumeroRelatorio(String numeroTituloCotas) {
        TcraeCar tcraeCar;
        Query query = null;
        try {
            query = dao.createNamedQuery("TcraeCar.findTcraeCarByNumeroRelatorio")
                    .setParameter("numeroRelatorio", Integer.valueOf(numeroTituloCotas));
            tcraeCar = (TcraeCar) query.getSingleResult();
        } catch (NoResultException | NumberFormatException e) {
            tcraeCar = null;
        } catch (NonUniqueResultException e) {
            tcraeCar = (TcraeCar) query.getResultList().get(0);
        } catch (Exception e) {
            throw e;
        }
        return tcraeCar;
    }

    public Integer findNumeroTermoTcraeCarByCAR(CAR car) {
        Query query = null;
        try {
            query = dao.createNamedQuery("TcraeCar.findNumeroTermoTcraeCarByCAR")
                    .setParameter("car", car);
            return (Integer) query.getSingleResult();
        } catch (NoResultException | NumberFormatException e) {
            return null;
        } catch (Exception e) {
            throw e;
        }
    }

    public Integer findNumeroTermoByTcraeCar(TcraeCar tcraeCar) {
        Query query = null;
        try {
            query = dao.createNamedQuery("TcraeCar.findNumeroTermoByTcraeCar")
                    .setParameter("tcraeCar", tcraeCar);
            return (Integer) query.getSingleResult();
        } catch (NoResultException | NumberFormatException e) {
            return null;
        } catch (Exception e) {
            throw e;
        }
    }

    public Integer findNumeroTermoTcraeCarByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        Query query = null;
        try {
            query = dao.createNamedQuery("TcraeCar.findNumeroTermoByTransacaoMovimentacaoCompensacao")
                    .setParameter("transacaoMovimentacaoCompensacao", transacaoMovimentacaoCompensacao);
            return (Integer) query.getSingleResult();
        } catch (NoResultException | NumberFormatException e) {
            return null;
        } catch (Exception e) {
            throw e;
        }
    }

    public List<TcraeCar> findAllByCAR(CAR car) {
        try {
            Query query = dao.createNamedQuery("TcraeCar.findAllByCAR")
                    .setParameter("car", car);
            return query.getResultList();
        } catch (Exception e) {
            throw e;
        }
    }

    public List<TcraeCar> findAllByCARAndDiferenteDeSituacoes(CAR car, EnumSet<SituacaoTcraeCar> situacoes) {
        try {
            Query query = dao.createNamedQuery("TcraeCar.findAllByCARAndDiferenteDeSituacoes")
                    .setParameter("car", car)
                    .setParameter("situacoes", situacoes);
            return query.getResultList();
        } catch (Exception e) {
            throw e;
        }
    }

    public List<TcraeCar> findAllTcraeSituacao(TcraeCar tcraeCar) {
        try {
            Query query = dao.createNamedQuery("TcraeCar.findAllTcraeSituacao")
                    .setParameter("car", tcraeCar.getCar())
                    .setParameter("situacaoTcraeCar", SituacaoTcraeCar.AGUARDANDODOCUMENTACAO)
                    .setParameter("tcraeCar",tcraeCar);
            return query.getResultList();
        } catch (Exception e) {
            throw e;
        }
    }

    public List<TcraeCar> findByContaAndMovimentacao(TcraeCar tcraeCar) {
        try {
            Query query = dao.createNamedQuery("TcraeCar.findAllTcraeSituacao")
                    .setParameter("car", tcraeCar.getCar())
                    .setParameter("situacaoTcraeCar", SituacaoTcraeCar.AGUARDANDODOCUMENTACAO)
                    .setParameter("tcraeCar",tcraeCar);
            return query.getResultList();
        } catch (Exception e) {
            throw e;
        }
    }

    public TcraeCar findTcraeCarByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        TcraeCar tcraeCar;
        Query query = null;
        try {
            query = dao.createNamedQuery("TcraeCar.findTcraeCarByTransacaoMovimentacaoCompensacao")
                    .setParameter("transacaoMovimentacaoCompensacao", transacaoMovimentacaoCompensacao);
            tcraeCar = (TcraeCar) query.getSingleResult();
        } catch (NoResultException | NumberFormatException e) {
            tcraeCar = null;
        } catch (NonUniqueResultException e) {
            tcraeCar = (TcraeCar) query.getResultList().get(0);
        } catch (Exception e) {
            throw e;
        }
        return tcraeCar;
    }


    public TcraeCar findTcraeCarByCarOrigemAndCarDestino(CAR carOrigem, CAR carDestino) {
        TcraeCar tcraeCar;
        Query query = null;
        try {
            query = dao.createNamedQuery("TcraeCar.findTcraeCarByCarOrigemAndCarDestino")
                    .setParameter("carOrigem", carOrigem)
                    .setParameter("carDestino", carDestino);
            tcraeCar = (TcraeCar) query.getSingleResult();
        } catch (NoResultException | NumberFormatException e) {
            tcraeCar = null;
        } catch (NonUniqueResultException e) {
            tcraeCar = (TcraeCar) query.getResultList().get(0);
        } catch (Exception e) {
            throw e;
        }
        return tcraeCar;
    }

    public List<TcraeCar> findAllTcraeCARByCARBeneficiarioAndNotSituacoes(CAR model, EnumSet<SituacaoTcraeCar> situacoes) {
        try {
            Query query = dao.createNamedQuery("TcraeCar.findAllTcraeCARByCARBeneficiarioAndNotSituacoes")
                    .setParameter("situacoes",situacoes)
                    .setParameter("carDestino",model);
            return query.getResultList();
        } catch (Exception e) {
            throw e;
        }
    }
}

package br.gov.ms.imasul.siriema.bo.rule;


import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.validation.ConstraintViolationException;
import java.util.Date;
import java.util.List;

@Default
@Stateless
@LocalBean
public class TransacaoMovimentacaoCompensacaoBO extends BaseBO<TransacaoMovimentacaoCompensacao> {

    public Integer getNumeroRelatorio(){
        Query query = dao.createNamedQuery("TransacaoMovimentacaoCompensacao.buscarProximoNumeroSequence");
        Integer numeroRelatorio = null;
        try {
            numeroRelatorio = (Integer) query.getSingleResult();
        } catch (NoResultException e) {
            e.printStackTrace();
        }
        return numeroRelatorio;
    }

    public boolean reiniciaSequenceNumeroRelatorio(){
        Query query = dao.createNamedQuery("TransacaoMovimentacaoCompensacao.restartarValorSequence");
        try {
            query.executeUpdate();
            return true;
        } catch (NoResultException e) {
            e.printStackTrace();
            return false;
        }
    }

    public TransacaoMovimentacaoCompensacao getListTransacoesByMovimentacao(Integer id){
        Query query = dao.createNamedQuery("TransacaoMovimentacaoCompensacao.findByTransacaoMovimentacaoCompensacaoId")
                .setParameter("id", id);
        try {
            return (TransacaoMovimentacaoCompensacao) query.getSingleResult();
        } catch (NoResultException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<TransacaoMovimentacaoCompensacao> findByMovimentacaoCompensacao(CAR car){
        try {
            Query query = dao.createNamedQuery("TransacaoMovimentacaoCompensacao.findByMovimentacaoCompensacao")
                    .setParameter("car", car);
            return query.getResultList();
        } catch (NoResultException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<TransacaoMovimentacaoCompensacao> findAtivaByCAR(CAR car){
        try {
            Query query = dao.createNamedQuery("TransacaoMovimentacaoCompensacao.findAtivaByCAR")
                    .setParameter("car", car);
            return query.getResultList();
        } catch (NoResultException e) {
            e.printStackTrace();
            return null;
        }
    }

    public TransacaoMovimentacaoCompensacao findByMovimentacaoCompensacaoPedido(CAR car){
        try {
            Query query = dao.createNamedQuery("TransacaoMovimentacaoCompensacao.findByMovimentacaoCompensacao")
                    .setParameter("car", car);
            return (TransacaoMovimentacaoCompensacao) query.getSingleResult();
        } catch (NoResultException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<TransacaoMovimentacaoCompensacao> findTransacoesByTcraeCar(TcraeCar tcraeCar){
        try {
            Query query = dao.createNamedQuery("TransacaoMovimentacaoCompensacao.findTransacoesByTcraeCar")
                    .setParameter("tcraeCar", tcraeCar);
            return query.getResultList();
        } catch (NoResultException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public TransacaoMovimentacaoCompensacao save(TransacaoMovimentacaoCompensacao model) throws SGIException, ConstraintViolationException {
        TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao = super.save(model);
        dao.flush();
        return transacaoMovimentacaoCompensacao;
    }

    public TransacaoMovimentacaoCompensacao buscarTransacaoMovimentacaoCompensacaoPorID(TransacaoMovimentacaoCompensacao tmc){
        try{
            return dao.findById(TransacaoMovimentacaoCompensacao.class, tmc.getId());
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}

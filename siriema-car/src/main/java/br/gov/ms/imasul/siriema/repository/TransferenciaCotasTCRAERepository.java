package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.SituacaoTransferencia;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;

import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Query;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class TransferenciaCotasTCRAERepository extends BaseNonEjbBO<TransferenciaCotasTCRAE> {

    private static final long serialVersionUID = 1L;

    public List<TransferenciaCotasTCRAE> findAllByPessoaLogada(Pessoa pessoa, QueryPaging paging) {
        Query query = dao.createNamedQuery(
                "TransferenciaCotasTCRAE.findAllByPessoaLogada")
                .setParameter("pessoa", pessoa)
                .setFirstResult(paging.getFirstResult())
                .setMaxResults(paging.getMaxResults());

        try {
            return query.getResultList();
        } catch (NoResultException e) {
            return new ArrayList<TransferenciaCotasTCRAE>();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String countByPessoa(Pessoa pessoa) {
        String query = dao.createNamedQuery("TransferenciaCotasTCRAE.countByPessoaLogada")
                .setParameter("pessoa", pessoa)
                .getResultList().get(0).toString();

        try {
            return query;
        } catch (NoResultException e) {
            return new String();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public TransferenciaCotasTCRAE findNumeroTermoByContaCorrentePessoaOrigem(ContaCorrentePessoa contaCorrentePessoaOrigem) {
        Query query = dao
                .createNamedQuery("TransferenciaCotasTCRAE.findNumeroTermoByContaCorrenteCarOrigem")
                .setParameter("contaCorrentePessoaOrigem", contaCorrentePessoaOrigem);

        try {
            return (TransferenciaCotasTCRAE) query.getSingleResult();
        } catch (NoResultException e) {
            return new TransferenciaCotasTCRAE();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public TransferenciaCotasTCRAE findByNumeroTermo(String numeroTermo) {
        TransferenciaCotasTCRAE transferenciaCotasTCRAE = null;
        String numeroTermoSemZerosAEsquerda = Integer.toString(Integer.parseInt(numeroTermo.trim()));

        Query query = dao.createNamedQuery("TransferenciaCotasTCRAE.findByNumeroTermo")
                .setParameter("numeroTermo", numeroTermoSemZerosAEsquerda);
        try {
            transferenciaCotasTCRAE = (TransferenciaCotasTCRAE) query.getSingleResult();
        } catch (NonUniqueResultException e) {
            transferenciaCotasTCRAE = (TransferenciaCotasTCRAE) query.getResultList().get(0);
        } catch (NoResultException e) {
            transferenciaCotasTCRAE = null;
        } catch (Exception e) {
            throw e;
        }
        return transferenciaCotasTCRAE;
    }

    public List<TransferenciaCotasTCRAE> findTransferenciaCotasTCRAEByContaCorrenteCAROrigemAndSituacoes(ContaCorrenteCompensacao contaCorrenteCompensacaoOrigem,
                                                                                             EnumSet<SituacaoTransferencia> situacoes) {
        Query query = dao.createNamedQuery("TransferenciaCotasTCRAE.findTransferenciaCotasTCRAEByContaCorrenteCAROrigemAndSituacoes")
                .setParameter("contaCorrenteCarOrigem", contaCorrenteCompensacaoOrigem)
                .setParameter("situacoes", situacoes);
        try {
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<TransferenciaCotasTCRAE> findTransferenciaCotasTCRAEByContaCorrentePessoaOrigemAndSituacoes(ContaCorrentePessoa contaCorrentePessoaDestino,
                                                                                                            EnumSet<SituacaoTransferencia> situacoes) {
        Query query = dao.createNamedQuery("TransferenciaCotasTCRAE.findTransferenciaCotasTCRAEByContaCorrentePessoaDestinoAndSituacoes")
                .setParameter("contaCorrentePessoaDestino", contaCorrentePessoaDestino)
                .setParameter("situacoes", situacoes);
        try {
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<TransferenciaCotasTCRAE> findTransacoesByContaCorrentePessoaOrigem(TransferenciaCotasTCRAE model) {
        Query query = dao.createNamedQuery("TransferenciaCotasTCRAE.findTransacoesByContaCorrentePessoaOrigem")
                .setParameter("model", model);
        try {
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<TransferenciaCotasTCRAE> findAllTransferenciasByTCRAEAndNotInSituacoes(TcraeCar tcraeCar, EnumSet<SituacaoTransferencia> situacoes) {
        Query query = dao.createNamedQuery("TransferenciaCotasTCRAE.findAllTransferenciasByTCRAEAndNotInSituacoes")
                .setParameter("tcraeCar", tcraeCar)
                .setParameter("situacoes", situacoes);
        try {
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Integer geraNumeroSequence(){
        Query query = dao.createNamedQuery("TransferenciaCotasTCRAE.buscarProximoNumeroSequence");
        Integer numeroSequence = null;
        try {
            numeroSequence = (Integer) query.getSingleResult();
        } catch (NoResultException e) {
            e.printStackTrace();
        }
        return numeroSequence;
    }

    public boolean reiniciaSequenceTransferenciaCotas(){
        Query query = dao.createNamedQuery("TransferenciaCotasTCRAE.restartarValorSequence");
        try {
            query.executeUpdate();
            return true;
        } catch (NoResultException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<TransferenciaCotasTCRAE> findAllTransferenciaCotasTCRAEBySituacaoAndCAROrigemNotNull(EnumSet<SituacaoTransferencia> situacoes) {
        Query query = dao.createNamedQuery("TransferenciaCotasTCRAE.findAllTransferenciaCotasTCRAEBySituacaoAndCAROrigemNotNull")
                .setParameter("situacoes", situacoes);
        try {
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<TransferenciaCotasTCRAE> findAllTransferenciaCotasTCRAEByContaAndTcrae(TcraeCar tcrae) {
        Query query = dao.createNamedQuery("TransferenciaCotasTCRAE.findAllTransferenciaCotasTCRAEByContaAndTcrae")
                .setParameter("tcrae", tcrae);
        try {
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String findNumeroTransferenciaByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        Query query = null;
        try {
            query = dao.createNamedQuery("TransferenciaCotasTCRAE.findNumeroTransferenciaByTransacaoMovimentacaoCompensacao")
                    .setParameter("transacaoMovimentacaoCompensacao", transacaoMovimentacaoCompensacao);
            return (String) query.getSingleResult();
        } catch (NoResultException | NumberFormatException e) {
            return null;
        } catch (Exception e) {
            throw e;
        }
    }

    public TransferenciaCotasTCRAE findTransferenciaByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        Query query = null;
        try {
            query = dao.createNamedQuery("TransferenciaCotasTCRAE.findTransferenciaByTransacaoMovimentacaoCompensacao")
                    .setParameter("transacaoMovimentacaoCompensacao", transacaoMovimentacaoCompensacao);
            return (TransferenciaCotasTCRAE) query.getSingleResult();
        } catch (NoResultException | NumberFormatException e) {
            return null;
        } catch (Exception e) {
            throw e;
        }
    }

    public TransferenciaCotasTCRAE findTransferenciaByAntecessora(ContaCorrentePessoa contaCorrentePessoaDestino) {
        TransferenciaCotasTCRAE transferenciaCotasTCRAE = null;

        Query query = dao.createNamedQuery("TransferenciaCotasTCRAE.findTransferenciaByAntecessora")
                .setParameter("contaCorrentePessoaDestino", contaCorrentePessoaDestino);
        try {
            transferenciaCotasTCRAE = (TransferenciaCotasTCRAE) query.getSingleResult();
        } catch (NonUniqueResultException e) {
            transferenciaCotasTCRAE = (TransferenciaCotasTCRAE) query.getResultList().get(0);
        } catch (NoResultException e) {
            transferenciaCotasTCRAE = null;
        } catch (Exception e) {
            throw e;
        }
        return transferenciaCotasTCRAE;
    }

}

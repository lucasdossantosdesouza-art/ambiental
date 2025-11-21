package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoTcrae;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoBoleto;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.util.EnumSet;
import java.util.List;

public class ProcessoAdministrativoBoletoRepository extends BaseNonEjbBO<ProcessoAdministrativoBoleto> {

    public List<ProcessoAdministrativoBoleto> findBoletosByCARAndSituacoes(
            CAR model, EnumSet<SituacaoBoleto> situacoes) {
        List<ProcessoAdministrativoBoleto> list = dao.<ProcessoAdministrativoBoleto>runNamedQuery(
                "ProcessoAdministrativoBoleto.findAllByProcessoAdministrativoAndSituacoesBoleto")
                .setParam("processoAdministrativo", model)
                .setParam("situacoesBoleto", situacoes).getResultList();
        return list;
    }

    public List<ProcessoAdministrativoBoleto> findBoletosByTcraeCarAndSituacoes(
            TcraeCar tcraeCar, EnumSet<SituacaoBoleto> situacoes) {
        List<ProcessoAdministrativoBoleto> list = dao.<ProcessoAdministrativoBoleto>runNamedQuery(
                "ProcessoAdministrativoBoleto.findBoletosByTcraeCarAndSituacoes")
                .setParam("tcraeCar", tcraeCar)
                .setParam("situacoesBoleto", situacoes).getResultList();
        return list;
    }

    public List<ProcessoAdministrativoBoleto> findAllBySituacaoUltimoBoletoByTcraeCar(EnumSet<SituacaoBoleto> situacaoBoleto,
                                                                                  TcraeCar tcraeCar) throws SGIException {
        try {
            return dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findAllBySituacaoUltimoBoletoByTcraeCar")
                    .setParam("situacaoBoleto", situacaoBoleto)
                    .setParam("tcraeCar", tcraeCar)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    public List<ProcessoAdministrativoBoleto> findAllBySituacaoUltimoBoletoByCar(EnumSet<SituacaoBoleto> situacaoBoleto, CAR car) {
        try {
            return dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findAllBySituacaoUltimoBoletoByCar")
                    .setParam("situacaoBoleto", situacaoBoleto)
                    .setParam("car", car)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }
}

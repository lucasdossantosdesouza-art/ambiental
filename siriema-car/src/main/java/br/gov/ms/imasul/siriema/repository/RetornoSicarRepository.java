package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.RetornoSicar;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.persistence.NoResultException;

public class RetornoSicarRepository extends BaseNonEjbBO<RetornoSicar> {

    public RetornoSicar getCodigoMascaraImovel (CAR model) throws SGIException {
        try {
            return (RetornoSicar) dao.createNamedQuery("RetornoSicar.findCodigoImovelComMascaraByCar")
                    .setParameter("cAR_id", model.getId())
                    .getSingleResult();
        }catch (NoResultException e) {
            logger.error(e.getMessage());
        }
        return null;
    }
    public RetornoSicar findAllByCAR (CAR model) throws SGIException {
        return  (RetornoSicar) dao.createNamedQuery("RetornoSicar.findAllByCAR")
                .setParameter("cAR", model)
                .getSingleResult();
    }

    public RetornoSicar getRetornoSicar(CAR model) throws SGIException {
        try {
            return (RetornoSicar) dao.createNamedQuery("RetornoSicar.findAllByCAR")
                    .setParameter("cAR", model)
                    .getSingleResult();
        } catch (NoResultException e){
            logger.error(e.getMessage());
        } catch (Exception e) {
            String message  = e.getMessage();
            logger.error(message);
            throw new SGIErrorException(message);
        }
        return null;
    }
}

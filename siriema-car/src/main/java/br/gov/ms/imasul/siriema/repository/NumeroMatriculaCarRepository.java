package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.NumeroMatriculaCar;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;

import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Query;
import java.util.List;

public class NumeroMatriculaCarRepository extends BaseNonEjbBO<NumeroMatriculaCar> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public List<NumeroMatriculaCar> findNumeroMatriculasByCarId(CAR car) {
		
		Query query = dao.createNamedQuery("NumeroMatriculaCar.findNumeroMatriculasByCarId")
				.setParameter("car", car);
		
		
		return query.getResultList();
	}

    public NumeroMatriculaCar findNumeroMatriculasByNumero(String numeroMatricula, CAR car) {
		NumeroMatriculaCar numeroMatriculaCar;
		Query query = dao.createNamedQuery("NumeroMatriculaCar.findNumeroMatriculasByNumero")
				.setParameter("numeroMatricula", numeroMatricula)
				.setParameter("car", car);
		try {
			numeroMatriculaCar = (NumeroMatriculaCar) query.getSingleResult();
		} catch (NoResultException e) {
			numeroMatriculaCar = null;
		} catch (NonUniqueResultException e) {
			numeroMatriculaCar = (NumeroMatriculaCar) query.getResultList().get(0);
		} catch (Exception e) {
			throw e;
		}
		return numeroMatriculaCar;
    }

	public List<NumeroMatriculaCar> findNumeroMatriculasByTCRAECar(TcraeCar tcraeCar) {

		Query query = dao.createNamedQuery("NumeroMatriculaCar.findNumeroMatriculasByTCRAECar")
				.setParameter("tcraeCar", tcraeCar);

		return query.getResultList();
	}
}

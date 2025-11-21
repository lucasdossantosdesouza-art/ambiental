package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.NumeroMatriculaCar;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.imasul.siriema.repository.NumeroMatriculaCarRepository;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.util.List;

@Default
@Stateless
@LocalBean
public class NumeroMatriculaCarBO extends BaseBO<NumeroMatriculaCar> {

	@EJB
	ValidaNumeroMatriculaTcraeBO validaNumeroMatriculaTcraeBO;

	@Inject
	protected NumeroMatriculaCarRepository numeroMatriculaCarRepository;

	public NumeroMatriculaCarBO(){}
	
	public void saveNumeroMatriculaCar(String numeroMatricula, CAR car, String geometry) throws SGIException{
		NumeroMatriculaCar numeroMatriculaCar = new NumeroMatriculaCar(numeroMatricula, car, geometry);
		save(numeroMatriculaCar);
	}

	public List<NumeroMatriculaCar> findNumeroMatriculasByCarId(CAR car) {
		return numeroMatriculaCarRepository.findNumeroMatriculasByCarId(car);
	}

	public List<NumeroMatriculaCar> findNumeroMatriculasByTCRAECar(TcraeCar tcraeCar) {
		return numeroMatriculaCarRepository.findNumeroMatriculasByTCRAECar(tcraeCar);
	}

	public void removeByCar(CAR car) {
		List<NumeroMatriculaCar> matriculasOld = findNumeroMatriculasByCarId(car);
		for (NumeroMatriculaCar matricula : matriculasOld) {
			delete(matricula);
		}
	}

	public void updateNumeroMatriculasCar(List<NumeroMatriculaCar> matriculas, CAR car){
		validaNumeroMatriculaTcraeBO.insertNumeroMatriculaCar(matriculas, car);
	}

	public NumeroMatriculaCar findNumeroMatriculaCarByNumero(String numeroMatricula, CAR car) {
		return numeroMatriculaCarRepository.findNumeroMatriculasByNumero(numeroMatricula, car);
	}

	public void removeMatriculas(List<NumeroMatriculaCar> removeMatriculas) {
		if(CollectionUtils.isNotEmpty(removeMatriculas)) {
			dao.deleteFromList(removeMatriculas);
		}
	}
}

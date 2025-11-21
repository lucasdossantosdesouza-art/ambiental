package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Aquicultura;
import br.gov.ms.imasul.siriema.entity.AquiculturaCultura;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAquiculturaBO extends IBaseBO<Aquicultura> {

	List<AquiculturaCultura> getCulturas(Aquicultura model) throws SGIException;

	void deleteCulturas(Aquicultura model) throws SGIException;
	
	void insertCulturas(Aquicultura model, List<AquiculturaCultura> list) throws SGIException;
}
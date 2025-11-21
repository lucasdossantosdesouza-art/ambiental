package br.gov.ms.imasul.siriema.bo;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.ManejoAnimal;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IManejoAnimalBO extends IBaseBO<ManejoAnimal> {

	ManejoAnimal save(ManejoAnimal manejo);

	ManejoAnimal save(ManejoAnimal manejo, List<Animal> animais) throws IllegalAccessException, InstantiationException, InvocationTargetException, NoSuchMethodException;

	List<ManejoAnimal> findAll();

	public List<PessoaFisica> autoCompleteByNomeAndCentroInformacaoIsCRAS(String nome) throws SGIException, Exception;
	
	
}
			
package br.gov.ms.imasul.siriema.bo;

import java.sql.Connection;
import java.util.List;

import javax.ejb.Local;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;
import br.gov.ms.imasul.siriema.entity.AdmissaoAnimal;
import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.model.AnimalDataModel;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAdmissaoAnimalBO extends IBaseBO<AdmissaoAnimal> {
	
	List<Animal> getAnimais(AdmissaoAnimal model) throws SGIException;
		
	AdmissaoAnimal save(AdmissaoAnimal model,
		List<AnimalDataModel> animais) throws SGIException;

	JasperPrint imprimirTermoAdmissao(String caminhoRelatorio,
			AdmissaoAnimal model, Connection conn) throws SGIException,
			JRException;
	
}
			
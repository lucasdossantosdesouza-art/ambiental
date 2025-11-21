package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.AbastecimentoPublico;
import br.gov.ms.imasul.siriema.entity.AbastecimentoPublicoMunicipio;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAbastecimentoPublicoBO extends IBaseBO<AbastecimentoPublico> {

	List<AbastecimentoPublicoMunicipio> getMunicipios(AbastecimentoPublico model) throws SGIException;

	AbastecimentoPublico save(AbastecimentoPublico model, List<AbastecimentoPublicoMunicipio> list) throws SGIException;

	void deleteMunicipios(AbastecimentoPublico model) throws SGIException;

	
}
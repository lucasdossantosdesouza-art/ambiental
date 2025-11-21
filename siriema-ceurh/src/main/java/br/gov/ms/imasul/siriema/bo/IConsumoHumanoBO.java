package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.ConsumoHumano;
import br.gov.ms.imasul.siriema.entity.PopulacaoAtendida;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IConsumoHumanoBO extends IBaseBO<ConsumoHumano> {

	List<PopulacaoAtendida> getPopulacaoAtendidas(ConsumoHumano model) throws SGIException;

	ConsumoHumano save(ConsumoHumano model) throws SGIException;

	void insertPopulacaoAtendidas(ConsumoHumano model, List<PopulacaoAtendida> list) throws SGIException;

	void deletePopulacaoAtendidas(ConsumoHumano model) throws SGIException ;
}
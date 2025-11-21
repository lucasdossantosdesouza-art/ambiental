package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.TipoCorpoDagua;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.util.List;

/**
 *
 */
@Local
public interface ITipoCorpoDaguaBO extends IBaseBO<TipoCorpoDagua> {

	TipoCorpoDagua findBySlug(String slug) throws SGIException;

	List<TipoCorpoDagua> findTiposCorposDaguaBySlugs(List<String> slugs) throws SGIException;

}

package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.CondicionanteGeralOutorga;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ICondicionanteGeralOutorgaBO extends IBaseBO<CondicionanteGeralOutorga> {

	public List<CondicionanteGeralOutorga> findAllBySituacaoAtiva(QuerySorting sorting, QueryPaging paging) throws SGIException;
	
}
			
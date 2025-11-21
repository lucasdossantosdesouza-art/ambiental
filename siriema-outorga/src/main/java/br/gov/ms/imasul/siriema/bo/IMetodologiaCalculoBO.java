
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.SituacaoMetodologiaCalculo;
import br.gov.ms.imasul.siriema.entity.MetodologiaCalculo;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IMetodologiaCalculoBO extends IBaseBO<MetodologiaCalculo> {

	public List<MetodologiaCalculo> findAllBySituacaoAtiva(QuerySorting sorting, QueryPaging paging) throws SGIException;

	public List<MetodologiaCalculo> findAllBySituacao(SituacaoMetodologiaCalculo situacao);
	
}
			
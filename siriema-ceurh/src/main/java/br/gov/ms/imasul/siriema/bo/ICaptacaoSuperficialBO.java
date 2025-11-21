package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.CaptacaoSuperficial;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ICaptacaoSuperficialBO extends IBaseBO<CaptacaoSuperficial> {

	CaptacaoSuperficial save(CaptacaoSuperficial model) throws SGIException;
}
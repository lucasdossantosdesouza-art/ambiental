package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.CaptacaoSubterranea;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ICaptacaoSubterraneaBO extends IBaseBO<CaptacaoSubterranea> {
	
	public CaptacaoSubterranea save(CaptacaoSubterranea model) throws SGIException;
	
	public CorpoDagua findCorpoDAguaByPonto(CaptacaoSubterranea model) throws SGIException;
}
package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.CaptacaoSuperficial;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(ICaptacaoSuperficialBO.class)
@Stateless(name = "CaptacaoSuperficialBO")
public class CaptacaoSuperficialBO extends BaseBO<CaptacaoSuperficial> implements ICaptacaoSuperficialBO {

	/*
	 *
	 */
	@Override
	@Audited
	public CaptacaoSuperficial save(CaptacaoSuperficial model) throws SGIException {
		try {
			model = super.save(model);
			return model;
		} catch (Exception e) {
			throw new SGIException("Erro ao inserir dados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
}
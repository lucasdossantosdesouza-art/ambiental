package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.Lancamento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(ILancamentoBO.class)
@Stateless(name = "LancamentoBO")
public class LancamentoBO extends BaseBO<Lancamento> implements ILancamentoBO {

	/*
	 *
	 */
	@Override
	@Audited
	public Lancamento save(Lancamento model) throws SGIException {
		try {
			model = super.save(model);
			return model;
		} catch (Exception e) {
			throw new SGIException("Erro ao inserir dados lançamento : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
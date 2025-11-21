package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.Industria;
import br.gov.ms.imasul.siriema.entity.IndustriaProdutoUnidade;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IIndustriaBO extends IBaseBO<Industria> {

	List<IndustriaProdutoUnidade> getIndustriaProdutoUnidades(Industria model) throws SGIException;

	Industria save(Industria model, List<IndustriaProdutoUnidade> list, DeclaracaoUso declaracao) throws SGIException;

	void deleteIndustriaProdutoUnidades(Industria model) throws SGIException;
}
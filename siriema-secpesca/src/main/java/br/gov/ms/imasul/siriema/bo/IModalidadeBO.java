package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Modalidade;
import br.gov.ms.imasul.siriema.entity.ModalidadePeriodo;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local
public interface IModalidadeBO extends IBaseBO<Modalidade> {
	
	List<ModalidadePeriodo> getModalidadePeriodos(Modalidade model) throws SGIException;

	Modalidade save(Modalidade model, List<ModalidadePeriodo> list, Pessoa pessoa) throws SGIException;

	ModalidadePeriodo validateModalidadePeriodo(List<ModalidadePeriodo> listModalidadePeriodo, ModalidadePeriodo modalidadePeriodo) throws SGIException;
	
	void validateDeleteModalidadePeriodo(ModalidadePeriodo modalidadePeriodo) throws SGIException;
	
	void deleteModalidadePeriodo(ModalidadePeriodo modalidadePeriodo) throws SGIException;

	void updateModalidade(Modalidade model) throws SGIException;
}

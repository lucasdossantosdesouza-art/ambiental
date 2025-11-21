package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.InteressadoDeclaracaoUso;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.util.List;

@Local
public interface IInteressadoDeclaracaoUsoBO extends IBaseBO<InteressadoDeclaracaoUso> {

	InteressadoDeclaracaoUso findByDeclaracaoUsoAndInteressado(Integer declaracaoUsoId, Integer interessadoId) throws SGIException;

	List<InteressadoDeclaracaoUso> findByDeclaracaoUso(Integer declaracaoUsoId) throws SGIException;

}

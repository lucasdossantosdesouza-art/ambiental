package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local
public interface IRetificacaoCEURHBO extends IBaseBO<DeclaracaoUso> {

	void snapshot(DeclaracaoUso model, Pessoa pessoaLogada) throws SGIException;

	DeclaracaoUso snapshotTransferencia(DeclaracaoUso model, Pessoa novoRequerente) throws SGIException;

	DeclaracaoUso snapshotDireitoUso(DeclaracaoUso model) throws SGIException;

}

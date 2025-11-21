package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.util.List;

@Local
public interface IRetificacaoOutorgaBO extends IBaseBO<Outorga> {

	void snapshot(Outorga outorga, Pessoa pessoaLogada) throws SGIException;

	void snapshotTransferenciaProcessoTransferido(Outorga outorgaTransferencia, Outorga outorgaTransferida, Pessoa pessoaLoggedIn) throws SGIException;
	void snapshotTransferenciaProcessoRenovado(Outorga model, Pessoa pessoaLoggedIn) throws SGIException;

	void setEtapaAtualInSnapshot(Outorga model)  throws SGIException;
	
}

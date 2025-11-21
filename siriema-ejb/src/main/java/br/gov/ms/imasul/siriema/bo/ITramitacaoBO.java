package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.Tramitacao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.validation.ConstraintViolationException;
import java.util.List;

@Local
public interface ITramitacaoBO extends IBaseBO<Tramitacao>{

	<E extends IBaseEntity> E saveAndCommit(E model) throws SGIException, ConstraintViolationException;

	void salvarEncaminhamento(List<Tramitacao> listTramitacaoEncaminhamento,
			PessoaFisica tecnicoLogado) throws SGIErrorException;

	void cancelarEncaminhamento(
			List<Tramitacao> listTramitacaoParaCancelarEncaminhamento)
			throws SGIErrorException;

	void salvarAceiteRecusaProcesso(
			List<Tramitacao> listTramitacaoParaAceiteRecusa,
			PessoaFisica tecnicoLogado) throws SGIErrorException;
	
	void reterProcesso(Tramitacao model,
			ProcessoAdministrativo processoAdministrativo, PessoaFisica tecnicoLogado)
			throws SGIErrorException;

	Tramitacao inicializaTramitacao(
			ProcessoAdministrativo processoAdministrativo, PessoaFisica tecnico)
			throws SGIException;
	
}

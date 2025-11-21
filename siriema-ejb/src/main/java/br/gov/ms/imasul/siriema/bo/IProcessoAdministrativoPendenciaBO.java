
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.OficioPendencia;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.util.List;

/**
 *
 */
@Local
public interface IProcessoAdministrativoPendenciaBO extends IBaseBO<ProcessoAdministrativoPendencia> {

	public List<ProcessoAdministrativoPendencia> findProcessoAdministrativoPendenciaByOficioPendencia(
			OficioPendencia oficioPendencia);

	public List<ProcessoAdministrativoPendencia> findProcessoAdministrativoPendenciaByTecnico(
			PessoaFisica tecnico, SituacaoPendencia situacaoPendencia);

	public ProcessoAdministrativoPendencia registrarPendenciaAnaliseTecnica(
			ProcessoAdministrativoPendencia pendencia,
			ProcessoAdministrativo processoAdministrativo, PessoaFisica responsavelCriacao) throws SGIException;

	public List<ProcessoAdministrativoPendencia> findAllByProcessoAdministrativoAndSituacao(
			ProcessoAdministrativo processoAdministrativo,
			SituacaoPendencia situacaoPendencia);

	public List<ProcessoAdministrativoPendencia> findAllByProcessoAndSituacaoAndTipo(ProcessoAdministrativo processoAdministrativo,SituacaoPendencia situacaoPendencia, TipoPendenciaProcessoAdministrativo tipoPendencia);


    ProcessoAdministrativoPendencia findPendenciaDocumentalTCRAEByProcessoAdministrativo
            (ProcessoAdministrativo processoAdministrativo, TipoPendenciaProcessoAdministrativo tipoPendencia);

	List<ProcessoAdministrativoPendencia> findAllByProcessoAdministrativoAndSituacaoAndIsNotDocumentalTcrae(ProcessoAdministrativo processoAdministrativo,
																												   SituacaoPendencia situacaoPendencia,
																							TipoPendenciaProcessoAdministrativo tipo);

	List<ProcessoAdministrativoPendencia> findPendenciaDocumentalTCRAEByProcessoAdministrativoList
			(ProcessoAdministrativo processoAdministrativo, TipoPendenciaProcessoAdministrativo tipoPendencia);
}
			
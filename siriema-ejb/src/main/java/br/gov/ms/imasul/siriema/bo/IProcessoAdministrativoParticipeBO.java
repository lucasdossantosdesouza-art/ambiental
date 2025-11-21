
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IProcessoAdministrativoParticipeBO extends IBaseBO<ProcessoAdministrativoParticipe> {
	
	public List<ProcessoAdministrativoParticipe> save(
			List<ProcessoAdministrativoParticipe> model) throws SGIException;

	public void deleteProcessoAdministrativoParticipes(List<ProcessoAdministrativoParticipe> model) throws SGIException;

	public List<ProcessoAdministrativoParticipe> getParticipesDocumentacaoPendenteByProcessoAdministrativo(
			List<ProcessoAdministrativoParticipe> participes,
			Pessoa pessoaCadastrante);

	public void atualizaProcuradoresPj(ProcessoAdministrativo processoAdministrativo,
			List<Pessoa> representantes, List<Pessoa> antigosRepresentantes, Pessoa pessoaJuridica);

	public List<Pessoa> getPessoasByListProcessoAdministrativoParticipe(
			List<ProcessoAdministrativoParticipe> listPap);

	public String getPapeisOfPessoaFromProcesso(Pessoa participe,
			ProcessoAdministrativo processoAdministrativo);

	ProcessoAdministrativoParticipe findAllByProcessoAdmnistrativoAndPessoa(ProcessoAdministrativoParticipe pap);

}
			
package br.gov.ms.imasul.siriema.bo;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Papel;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;
import br.gov.ms.imasul.siriema.entity.RelacaoPessoa;
import br.gov.ms.imasul.siriema.repository.ParticipeCarRepository;

public class ParticipeCarBO {
	
	private ParticipeCarRepository repository;
	
	public ParticipeCarBO(ParticipeCarRepository repository){
		this.repository = repository;
	}
	
	public void trocarProcurador(CAR model, Pessoa novoProcurador, Pessoa procuradorParaRemover, List<ProcessoAdministrativoParticipe> listParticipantes){
		apagarProgurador(model, procuradorParaRemover, listParticipantes);
		ProcessoAdministrativoParticipe participe = criarProcurador(model, novoProcurador);
		salvarProcurador(listParticipantes, participe);
		if(!pessoaCadastranteEhRequerente(model, listParticipantes)){
			trocarPessoaCadastrante(model, novoProcurador);
		}
	}

	private boolean pessoaCadastranteEhRequerente(CAR model,
			List<ProcessoAdministrativoParticipe> listParticipantes) {
		
		for(ProcessoAdministrativoParticipe pap: listParticipantes){
			if(model.getPessoaCadastrante().equals(pap.getPessoa()) && pap.getPapel().getCodigo().equalsIgnoreCase("requerente")){
				return true;
			}
		}
		return false;	
	}

	private void trocarPessoaCadastrante(CAR model, Pessoa novoProcurador) {
		model.setPessoaCadastrante(novoProcurador);
		repository.update(model);
	}

	private ProcessoAdministrativoParticipe criarProcurador(CAR model,
			Pessoa novoProcurador) {
		ProcessoAdministrativoParticipe participe = new ProcessoAdministrativoParticipe(model, novoProcurador, getPapel("procurador"));
		return participe;
	}

	private void salvarProcurador(
			List<ProcessoAdministrativoParticipe> listParticipantes,
			ProcessoAdministrativoParticipe participe) {
		repository.insert(participe);
		listParticipantes.add(participe);
	}

	private void apagarProgurador(CAR model, Pessoa procuradorParaRemover,
			List<ProcessoAdministrativoParticipe> listParticipantes) {
		repository.deleteProcurador(model, procuradorParaRemover);
		removeProcurador(listParticipantes, procuradorParaRemover);
	}

	public void removeProcurador(List<ProcessoAdministrativoParticipe> listParticipantes, Pessoa procurador) {
		Iterator<ProcessoAdministrativoParticipe> iterator = listParticipantes.iterator();
		while(iterator.hasNext()){
			ProcessoAdministrativoParticipe participe = iterator.next();
			if(participe.getPessoa().equals(procurador) && participe.getPapel().getCodigo().equalsIgnoreCase("procurador")){
				iterator.remove();
			}
		}
	}

	private Papel getPapel(String papel) {
		Map<String, Object> filters = new HashMap<>();
		filters.put("codigo", papel);
		return repository.findOneByFilter(Papel.class, filters);
	}
	
	public boolean ehProcuradorDeEmpresaDireitoPublico(Pessoa pessoa){
		for(RelacaoPessoa rp : pessoa.getRelacaoPessoas()){
			if(rp.getRepresentado().isJuridica()){
				PessoaJuridica pessoaJuridica = (PessoaJuridica) rp.getRepresentado();
				if(pessoaJuridica != null && pessoaJuridica.getNaturezaJuridica() != null
						&& pessoaJuridica.getNaturezaJuridica().getSigla().equalsIgnoreCase("DIPU")){
					return true;
				}
			}
		}
		
		return false;
	}
}

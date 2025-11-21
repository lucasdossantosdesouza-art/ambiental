
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoRelacaoPessoa;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.util.*;

/**
 *
 */
@Default
@Stateless(name = "ProcessoAdministrativoParticipeBO")
@Local(IProcessoAdministrativoParticipeBO.class)
public class ProcessoAdministrativoParticipeBO extends BaseBO<ProcessoAdministrativoParticipe> implements IProcessoAdministrativoParticipeBO {

	@EJB IProcessoAdministrativoBO processoAdministrativoBO;
	@EJB IPessoaDocumentoBO pessoaDocumentoBO;
	@EJB IDocumentoBO documentoBO;
	@Inject PapelBO papelBO;

	/**
	 * 
	 */
	@Audited
	@Override
	public void deleteProcessoAdministrativoParticipes(List<ProcessoAdministrativoParticipe> model) throws SGIException {
		try {
			ProcessoAdministrativoParticipe pap;
			
			for(ProcessoAdministrativoParticipe obj : model) {
				pap = new ProcessoAdministrativoParticipe();
				pap = findAllByProcessoAdmnistrativoAndPessoaAndPapel(obj);
				if(pap != null) {
					delete(pap);
				}
			}
			
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Audited
	@Override
	public List<ProcessoAdministrativoParticipe> save(List<ProcessoAdministrativoParticipe> list){
		List<ProcessoAdministrativoParticipe> listProcessoAdministrativoParticipe = new ArrayList<ProcessoAdministrativoParticipe>();
		try {
			for(ProcessoAdministrativoParticipe obj : list){
				listProcessoAdministrativoParticipe.add(super.save(obj));
			}

			return listProcessoAdministrativoParticipe;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public void atualizaProcuradoresPj(ProcessoAdministrativo processoAdministrativo, List<Pessoa> representantes,  List<Pessoa> antigosRepresentantes, Pessoa pessoaJuridica){
		List<ProcessoAdministrativoParticipe> listProcessoProcuradores = processoAdministrativoBO.getProcessoAdministrativoParticipesByPapel(processoAdministrativo, papelBO.getProcurador());
		List<Pessoa> listRequerentes = getPessoasByListProcessoAdministrativoParticipe(
				processoAdministrativoBO.getProcessoAdministrativoParticipesByPapel(processoAdministrativo, papelBO.getRequerente()));
		listRequerentes.remove(pessoaJuridica);
		
		if(antigosRepresentantes != null && !antigosRepresentantes.isEmpty()){
			Iterator<ProcessoAdministrativoParticipe> iterator = listProcessoProcuradores.iterator();
			while (iterator.hasNext()) {
				ProcessoAdministrativoParticipe pap = iterator.next();
				if(representantes.contains(pap.getPessoa())){
					representantes.remove(pap.getPessoa());
					continue;
				}
				if(antigosRepresentantes.contains(pap.getPessoa())){
					this.delete(pap);
				}
			}
			
			ProcessoAdministrativoParticipe pap;
			for(Pessoa p : representantes) {
				pap =  new ProcessoAdministrativoParticipe();
				pap.setProcessoAdministrativo(processoAdministrativo);
				pap.setPapel(papelBO.getProcurador());
				pap.setPessoa(p);
				this.save(pap);
			}
		}
	}
	
	@Override
	public List<ProcessoAdministrativoParticipe> getParticipesDocumentacaoPendenteByProcessoAdministrativo(
			List<ProcessoAdministrativoParticipe> participes,
			Pessoa pessoaCadastrante) {
		/**
		 * metodo que cria a pendencia documental
		 */
	 	List<ProcessoAdministrativoParticipe> participesRemover = new ArrayList<ProcessoAdministrativoParticipe>();
		List<Documento> documentosRequeridosPF = documentoBO.getDocumentosRequeridosPF();
		List<Documento> documentosRequeridosPJ = documentoBO.getDocumentosRequeridosPJ();
		List<Documento> documentosRequeridos = new ArrayList<Documento>();
		List<Documento> documentosParticipe = new ArrayList<Documento>();
		List<ProcessoAdministrativoParticipe> participesPendentes = new ArrayList<ProcessoAdministrativoParticipe>(); 
		participes = new ArrayList<ProcessoAdministrativoParticipe>(participes);
		
		for (ProcessoAdministrativoParticipe participe : participes) {
			if (Papel.PROCURADOR.equals(participe.getPapel().getCodigo())
					&& !participe.getPessoa().equals(pessoaCadastrante)) {
				participesRemover.add(participe);
			}
		}
		
		participes.removeAll(participesRemover);

		for(ProcessoAdministrativoParticipe participe : participes){
			documentosParticipe.clear();
			documentosRequeridos.clear();
			documentosParticipe = pessoaDocumentoBO.findDocumentosAtuaisPreenchidosByPessoa(participe.getPessoa());

            if(Arrays.asList(TipoPessoa.FISICA,TipoPessoa.TECNICO).contains(participe.getPessoa().getTipo())){
                documentosRequeridos.addAll(documentosRequeridosPF);
            }
			
			if(TipoPessoa.JURIDICA.equals(participe.getPessoa().getTipo())){
				documentosRequeridos.addAll(documentosRequeridosPJ);
			}

			documentosRequeridos.removeAll(documentosParticipe);
			
			if(documentosRequeridos.size() > 0){
				participesPendentes.add(participe);
			}
		}
		
		return participesPendentes;
	}
	
	@Override
	public List<Pessoa> getPessoasByListProcessoAdministrativoParticipe(List<ProcessoAdministrativoParticipe> listPap){
		List<Pessoa> pessoas = new ArrayList<Pessoa>();
		
		for(ProcessoAdministrativoParticipe pap : listPap){
			pessoas.add(pap.getPessoa());
		}
		
		return pessoas;
	}
	
	public List<Pessoa> findProcuradoresOrRepresentantesLegaisByPessoa(Pessoa pessoa) throws SGIException {
		try {
			List<RelacaoPessoa> listRelacaoPessoa = dao.<RelacaoPessoa> runNamedQuery("RelacaoPessoa.findAllByPessoaAndTipoRelacao")
					.setParam("tipoRelacaoPessoa", EnumSet.of(TipoRelacaoPessoa.PROCURADOR, TipoRelacaoPessoa.REPRESENTANTE_LEGAL))
					.setParam("pessoa", pessoa)
					.getResultList();
			
			List<Pessoa> procuradoresOrRepresentantesLegais = new ArrayList<Pessoa>();
			
			for(RelacaoPessoa rp : listRelacaoPessoa){
				if(!procuradoresOrRepresentantesLegais.contains(rp.getRepresentante())){
					procuradoresOrRepresentantesLegais.add(rp.getRepresentante());
				}
			}
			
			return procuradoresOrRepresentantesLegais;
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	public List<Pessoa> getProcuradoresByListRequerentes(List<Pessoa> requerentes){
		List<Pessoa> procuradores = new ArrayList<Pessoa>();
		
		for(Pessoa requerente : requerentes){
			for(Pessoa procurador : findProcuradoresOrRepresentantesLegaisByPessoa(requerente)){
				if(!procuradores.contains(procurador)){
					procuradores.add(procurador);
				}
			}
		}
		
		return procuradores;
	}
	
	private ProcessoAdministrativoParticipe findAllByProcessoAdmnistrativoAndPessoaAndPapel(ProcessoAdministrativoParticipe pap) {
		try {
			
			return dao.<ProcessoAdministrativoParticipe> runNamedQuery("ProcessoAdministrativoParticipe.findAllByProcessoAdministrativoAndPessoaAndPapel")
					.setParam("processoAdministrativo", pap.getProcessoAdministrativo())
					.setParam("papel", pap.getPapel())
					.setParam("pessoa", pap.getPessoa())
					.getSingleResult();
			
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public ProcessoAdministrativoParticipe findAllByProcessoAdmnistrativoAndPessoa(ProcessoAdministrativoParticipe pap) {
		try {
			List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes =dao.<ProcessoAdministrativoParticipe> runNamedQuery("ProcessoAdministrativoParticipe.findAllByProcessoAdministrativoAndPessoa")
					.setParam("processoAdministrativo", pap.getProcessoAdministrativo())
					.setParam("pessoa", pap.getPessoa())
					.getResultList();
			for(ProcessoAdministrativoParticipe processoAdministrativoParticipe : processoAdministrativoParticipes){
				if(!processoAdministrativoParticipe.getPapel().getNome().equals("RESPONSÁVEL TÉCNICO")){
					return processoAdministrativoParticipe;
				}
			}

			return null;

		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public String getPapeisOfPessoaFromProcesso(Pessoa participe, ProcessoAdministrativo processoAdministrativo){
		StringBuilder builder = new StringBuilder();
		for(ProcessoAdministrativoParticipe pap: processoAdministrativoBO.getProcessoAdministrativoParticipes(processoAdministrativo)){
			if(pap.getPessoa().equals(participe)){
				boolean contains = builder.toString().contains(pap.getPapel().getNome());
				if(builder.length() > 0 && !contains){
					builder.append(", ");
				}
				if(!contains){
					builder.append(pap.getPapel().getNome());
				}
			}
		}
		return builder.toString();
	}
}
			
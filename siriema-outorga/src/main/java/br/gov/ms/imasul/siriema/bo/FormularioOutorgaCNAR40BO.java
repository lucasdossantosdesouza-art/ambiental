package br.gov.ms.imasul.siriema.bo;

import java.util.HashMap;
import java.util.Map;

import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.FormularioOutorgaCNAR40;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoCaptacaoSubterranea;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.repository.FormularioOutorgaCNAR40Repository;

public class FormularioOutorgaCNAR40BO{
	
	private FormularioOutorgaCNAR40Repository repository;
	
	public FormularioOutorgaCNAR40BO() {
		
	}
	
	public FormularioOutorgaCNAR40BO(FormularioOutorgaCNAR40Repository repository) {
		this.repository = repository;
	}
	
	public FormularioOutorgaCNAR40 inicializa(Outorga outorga, DeclaracaoUso declaracaoUso, MemoriaCalculoCaptacaoSubterranea memoriaCalculo){
		FormularioOutorgaCNAR40 formulario = findFormularioByOutorgaAndDeclaracaoUso(outorga, declaracaoUso);
		
		if(formulario == null){
			formulario = new FormularioOutorgaCNAR40(outorga, declaracaoUso);
		}
		
		if(memoriaCalculo != null){
			formulario.setAquiferoExplotado(memoriaCalculo.getAquifero());
			formulario.setTipoOcorrencia(memoriaCalculo.getTipoOcorrenciaAquifero());
		}
		
		return formulario;
	}

	private FormularioOutorgaCNAR40 findFormularioByOutorgaAndDeclaracaoUso(Outorga outorga, DeclaracaoUso declaracaoUso) {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("outorga", outorga);
		filters.put("declaracaoUso", declaracaoUso);
		FormularioOutorgaCNAR40 formulario = repository.findOneByFilter(FormularioOutorgaCNAR40.class, filters);
		return formulario;
	}
	
	public FormularioOutorgaCNAR40 save(FormularioOutorgaCNAR40 model){
		return repository.save(model);
	}
}

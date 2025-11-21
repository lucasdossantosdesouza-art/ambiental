package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import br.gov.ms.imasul.siriema.entity.DemonstrativoCadastroCAR;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.repository.DemonstrativoRepository;

public class DemonstrativoCarBO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	DemonstrativoRepository repository;
	
	public DemonstrativoCarBO(DemonstrativoRepository repository){
		this.repository = repository;
	}
	
	public List<DemonstrativoCadastroCAR> findDemonstrativosCARByRepresentado(Map<String, Object> filtersPesquisa, Pessoa reprensentado) throws Exception {
		
		List<DemonstrativoCadastroCAR> demonstrativoCadastroCARs = repository.findDemonstrativosByPessoaJuridica(reprensentado.getNumeroIdentificacao(), ((PessoaJuridica)reprensentado).getNaturezaJuridica(), filtersPesquisa);
		
		for (DemonstrativoCadastroCAR dcc : demonstrativoCadastroCARs) {
			dcc.getCarsCadastrados().addAll(repository.getCars(filtersPesquisa, dcc));
		}
		
		return demonstrativoCadastroCARs;
	}
}

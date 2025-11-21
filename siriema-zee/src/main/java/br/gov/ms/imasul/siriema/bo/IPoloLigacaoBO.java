
package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PoloLigacao;
import br.gov.ms.imasul.siriema.entity.PoloMunicipioInfluencia;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IPoloLigacaoBO extends IBaseBO<PoloLigacao> {
	
	List<PoloMunicipioInfluencia> getPoloMunicipioInfluencias(PoloLigacao model) throws SGIException;
		
	PoloLigacao save(PoloLigacao model,
		List<PoloMunicipioInfluencia> poloMunicipioInfluencias) throws SGIException;

	List<PoloLigacao> findAll();

	List<PoloLigacao> findAllByNomeAndAproximacao(String nome,
			Aproximacao aproximacao) throws SGIException;

	List<Municipio> getMunicipios(PoloLigacao model);

	PoloLigacao saveAll(PoloLigacao model, List<Municipio> municipios)
			throws SGIException;

	List<PoloLigacao> findFiltered(PoloLigacao model,
			Map<String, Object> filters);
	
}
			
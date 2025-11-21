
package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorBiodiversidade;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorMunicipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorZona;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IPotencialCorredorBiodiversidadeBO extends IBaseBO<PotencialCorredorBiodiversidade> {
	
	public List<PotencialCorredorBiodiversidade> findAllByAproximacao(Aproximacao aproximacao) throws SGIException;
	
	List<PotencialCorredorZona> getPotencialCorredorZonas(PotencialCorredorBiodiversidade model) throws SGIException;
		
	List<PotencialCorredorMunicipio> getPotencialCorredorMunicipios(PotencialCorredorBiodiversidade model) throws SGIException;
	
	PotencialCorredorBiodiversidade save(PotencialCorredorBiodiversidade model,
		List<PotencialCorredorZona> potencialCorredorZonas,
		List<PotencialCorredorMunicipio> potencialCorredorMunicipios) throws SGIException;

	List<ZonaEcologicaEconomica> getZonaEcologicaEconomicas(
			PotencialCorredorBiodiversidade model);

	List<Municipio> getMunicipios(PotencialCorredorBiodiversidade model);

	PotencialCorredorBiodiversidade saveAll(
			PotencialCorredorBiodiversidade model,
			List<ZonaEcologicaEconomica> zonaEcologicas,
			List<Municipio> municipios) throws SGIException;

	List<PotencialCorredorBiodiversidade> findAllByNomeAndAproximacao(
			String nome, Aproximacao aproximacao) throws SGIException;

	List<PotencialCorredorBiodiversidade> findFiltered(
			PotencialCorredorBiodiversidade model, Map<String, Object> filters);

	List<PotencialCorredorBiodiversidade> findAll();
	
}
			
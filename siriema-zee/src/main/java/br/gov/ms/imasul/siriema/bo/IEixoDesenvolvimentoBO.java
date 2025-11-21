
package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.ArcoExpansao;
import br.gov.ms.imasul.siriema.entity.EixoArco;
import br.gov.ms.imasul.siriema.entity.EixoDesenvolvimento;
import br.gov.ms.imasul.siriema.entity.EixoMunicipio;
import br.gov.ms.imasul.siriema.entity.EixoPotencialCorredor;
import br.gov.ms.imasul.siriema.entity.EixoZona;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorBiodiversidade;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IEixoDesenvolvimentoBO extends IBaseBO<EixoDesenvolvimento> {
	
	List<EixoZona> getEixoZonas(EixoDesenvolvimento model) throws SGIException;
		
	List<EixoMunicipio> getEixoMunicipios(EixoDesenvolvimento model) throws SGIException;
	
	List<EixoPotencialCorredor> getEixoPotencialCorredors(EixoDesenvolvimento model) throws SGIException;
	
	List<EixoArco> getEixoArcos(EixoDesenvolvimento model) throws SGIException;
	
	EixoDesenvolvimento save(EixoDesenvolvimento model,
		List<EixoZona> eixoZonas,
		List<EixoMunicipio> eixoMunicipios,
		List<EixoPotencialCorredor> eixoPotencialCorredors,
		List<EixoArco> eixoArcos) throws SGIException;

	List<EixoDesenvolvimento> findAll();

	List<PotencialCorredorBiodiversidade> getPotencialCorredorBiodiversidades(
			EixoDesenvolvimento model);

	List<ArcoExpansao> getArcoExpansoes(EixoDesenvolvimento model);

	List<ZonaEcologicaEconomica> getZonaEcologicaEconomicas(
			EixoDesenvolvimento model);

	List<Municipio> getMunicipios(EixoDesenvolvimento model);

	EixoDesenvolvimento saveAll(EixoDesenvolvimento model,
			List<ZonaEcologicaEconomica> zonas, List<Municipio> municipios,
			List<PotencialCorredorBiodiversidade> potenciais,
			List<ArcoExpansao> arcos);

	List<EixoDesenvolvimento> findAllByNomeAndAproximacao(String nome,
			Aproximacao aproximacao) throws SGIException;

	List<EixoDesenvolvimento> findFiltered(EixoDesenvolvimento model,
			Map<String, Object> filters);
	
}
			
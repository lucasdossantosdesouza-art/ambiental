package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.ZonaDiretrizEspecifica;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.imasul.siriema.entity.ZonaMunicipio;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
/**
 *
 */
@Local
public interface IZonaEcologicaEconomicaBO extends IBaseBO<ZonaEcologicaEconomica> {
	
	public List<ZonaEcologicaEconomica> findFiltered(Class<ZonaEcologicaEconomica> clazz, Map<String, Object> filters);
	
	public List<ZonaEcologicaEconomica> getOrderedList() throws SGIException;
	
	public List<ZonaEcologicaEconomica> findAllByNomeAndAproximacao(String nome, Aproximacao aproximacao) throws SGIException;
	
	List<ZonaDiretrizEspecifica> getZonaDiretrizEspecificas(ZonaEcologicaEconomica model) throws SGIException;
		
	List<ZonaMunicipio> getZonaMunicipios(ZonaEcologicaEconomica model) throws SGIException;
	
	public void validateAddZonaMunicipios(ZonaMunicipio variavel, List<ZonaMunicipio> list) throws SGIException;
		
	ZonaEcologicaEconomica save(ZonaEcologicaEconomica model,
		List<ZonaDiretrizEspecifica> zonaDiretrizEspecificas,
		List<ZonaMunicipio> zonaMunicipios) throws SGIException;

	List<ZonaEcologicaEconomica> findAllByAproximacao(Aproximacao aproximacao)
			throws SGIException;	
}
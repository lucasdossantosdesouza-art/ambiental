package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.ArcoAcaoGovernamental;
import br.gov.ms.imasul.siriema.entity.ArcoExpansao;
import br.gov.ms.imasul.siriema.entity.ArcoMunicipio;
import br.gov.ms.imasul.siriema.entity.ArcoPotencialCorredor;
import br.gov.ms.imasul.siriema.entity.ArcoRamoAtividade;
import br.gov.ms.imasul.siriema.entity.ArcoZona;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorBiodiversidade;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IArcoExpansaoBO extends IBaseBO<ArcoExpansao> {
	
	List<ArcoExpansao> getOrderedList() throws SGIException;
	
	List<ArcoExpansao> findAllByNomeAndAproximacao(String nome, Aproximacao aproximacao) throws SGIException;
	
	List<ArcoAcaoGovernamental> getArcoAcaoGovernamentais(ArcoExpansao model) throws SGIException;
		
	List<ArcoPotencialCorredor> getArcoPotencialCorredors(ArcoExpansao model) throws SGIException;
	
	List<PotencialCorredorBiodiversidade> getPotenciaisCorredoresBiodiversidade(ArcoExpansao model) throws SGIException;
	
	List<ArcoMunicipio> getArcoMunicipios(ArcoExpansao model) throws SGIException;
	
	List<Municipio> getMunicipios(ArcoExpansao model) throws SGIException;
	
	List<ArcoZona> getArcoZonas(ArcoExpansao model) throws SGIException;
	
	List<ZonaEcologicaEconomica> getZonas(ArcoExpansao model) throws SGIException;
	
	List<ArcoRamoAtividade> getArcoRamoAtividades(ArcoExpansao model) throws SGIException;
	
	ArcoExpansao saveAllLists(ArcoExpansao model,
			List<ArcoAcaoGovernamental> arcoAcaoGovernamentais,
			List<PotencialCorredorBiodiversidade> potencialCorredors,
			List<Municipio> municipios,
			List<ZonaEcologicaEconomica> zonas,
			List<ArcoRamoAtividade> arcoRamoAtividades)
			throws SGIException;
	
	ArcoExpansao save(ArcoExpansao model,
		List<ArcoAcaoGovernamental> arcoAcaoGovernamentais,
		List<ArcoPotencialCorredor> arcoPotencialCorredors,
		List<ArcoMunicipio> arcoMunicipios,
		List<ArcoZona> arcoZonas,
		List<ArcoRamoAtividade> arcoRamoAtividades) throws SGIException;

	List<ArcoExpansao> findAllByAproximacao(Aproximacao aproximacao)
			throws SGIException;

	List<ArcoPotencialCorredor> getArcoPotencialCorredors(ArcoExpansao model,
			List<PotencialCorredorBiodiversidade> corredores)
			throws SGIException;

	List<ArcoMunicipio> getArcoMunicipios(ArcoExpansao model,
			List<Municipio> municipios) throws SGIException;
	
}
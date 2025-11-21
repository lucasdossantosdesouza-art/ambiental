package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.CorpoDaguaMunicipio;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.TipoCorpoDagua;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ICorpoDaguaBO extends IBaseBO<CorpoDagua> {

	List<CorpoDaguaMunicipio> getMunicipios(CorpoDagua model) throws SGIException;
	
	void insertMunicipios(CorpoDagua model, List<CorpoDaguaMunicipio> list) throws SGIException;

	void deleteMunicipios(CorpoDagua model) throws SGIException;

	CorpoDagua save(CorpoDagua model, List<CorpoDaguaMunicipio> corpoDaguaMunicipios) throws SGIException;
	
	List<CorpoDagua> getRootNodes() throws SGIException;
	
	List<CorpoDagua> getNodes(Integer id) throws SGIException;

	List<CorpoDagua> findAllAquiferos() throws SGIException;

	List<CorpoDagua> findAllAutoComplete(String corpoDaguaAuto) throws SGIException;
	
	List<CorpoDagua> findByIds(List<Integer> ids) throws SGIException;
	
	List<CorpoDagua> findNotBaciaSubBaciaByIds(List<Integer> ids) throws SGIException;
	
	public List<CorpoDagua> findSubBaciaById(List<Integer> ids) throws SGIException;

	public CorpoDagua findBaciaById(List<Integer> ids) throws SGIException;

	Integer getNodesCount(Integer id) throws SGIException;
	
	public List<CorpoDagua> findAllSubBacias() throws SGIException;
	
	public CorpoDagua findCorpoDAguaById(Integer id) throws SGIException;
	
	public CorpoDaguaMunicipio findCorpoDaguaMunicipio(CorpoDagua selecaoAquifero, Municipio municipioPonto) throws Exception;

	public CorpoDagua findByGeometryId(Integer geometryId) throws SGIException;

	public List<CorpoDagua> buscaCorposDAguaByTiposCorposDAgua(List<String> tiposCorposDagua) throws SGIException;
}
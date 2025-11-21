
package br.gov.ms.imasul.siriema.bo;

import java.util.EnumSet;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.client.sisla.ParameterValue;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAreaImovelBO extends IBaseBO<AreaImovel> {
	
	public List<AreaImovel> findByCarEClasse(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException;
	
	public Double getSomaAreaByCarEClasse(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException;

	public AreaImovel save(AreaImovel model) throws SGIException;
	
	public Integer insertAreaImovelFromFeature(String wkt, Integer car, Integer areaReferencia, Integer classe, String projecao, Integer grupo) throws SGIException;
	
	public void deleteAreaImovelFromGISByAreaReferencia(Integer areaReferencia) throws SGIException;
	
	public void deleteFromShapeByCAR(CAR car) throws SGIException;
	
	public boolean deleteAreaImovelByCar(Integer idCar) throws SGIException;

	Double getSomaAreaByCarEGrupo(CAR car, EnumSet<GrupoAreaImovel> setOfGrupo)
			throws SGIException;
	
	public AreaImovel saveAreaImovelReservaLegalAprovada(CAR car, List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovadas) throws SGIException;
	
	public Integer insertAreaImovelFromFeature(List<ParameterValue> parameter) throws SGIException;
	
	public AreaImovel findAreaOrigemDocumentoByCar(CAR car) throws SGIException;
	
	public void deleteAreaImovelOrigemDocumentoByCAR(CAR car) throws SGIException;

	public List<AreaImovel> save(List<AreaImovel> list);

	public AreaImovel getById(Integer id);

	public List<AreaImovel> findByCarEGrupo(CAR car,
			EnumSet<GrupoAreaImovel> setOfClasse) throws SGIException;

	public List<AreaImovel> getAreasImoveis(CAR car) throws SGIException;

	public AreaImovel getAreaImovelWithGeometryByCarAndClasse(CAR car,
			ClasseAreaImovel classe) throws SGIException;

	public double getValorDaAreaDoImovel(ClasseAreaImovel classe, Map<ClasseAreaImovel, Double> areasImovel, CAR model);

	public double descontarAreaDoBiomaMataAtlanticaNoBiomaPantanal(Map<ClasseAreaImovel, Double> areasImovel, CAR model, Bioma mataAtlantica);

	public AreaImovel findByCarAndClasse(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException;

	List<AreaImovel> findByCarAndClasses(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException;

	Double getAreaByCar (CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException;

    Double obterAreaPropostaReservaLegalPeloCAR(CAR car);
}

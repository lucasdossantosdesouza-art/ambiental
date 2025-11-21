
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;
import br.gov.ms.imasul.siriema.entity.AreaImovel;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

/**
 *
 */
@Local
public interface IEmpreendimentoAreaImovelBO extends IBaseBO<AreaImovel> {

	public List<AreaImovel> findByCarEClasse(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException;

	public Double getSomaAreaByCarEClasse(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException;

	public AreaImovel save(AreaImovel model) throws SGIException;

	Double getSomaAreaByCarEGrupo(CAR car, EnumSet<GrupoAreaImovel> setOfGrupo)
			throws SGIException;

	public double getValorDaAreaDoImovel(ClasseAreaImovel classe, Map<ClasseAreaImovel, Double> areasImovel, CAR model);

	public double getAreaBiomaMataAtlantica(ClasseAreaImovel classe, CAR model, Bioma mataAtlantica);

	public double descontarAreaDoBiomaMataAtlanticaNoBiomaPantanal(Map<ClasseAreaImovel, Double> areasImovel, CAR model, Bioma mataAtlantica);

}
			
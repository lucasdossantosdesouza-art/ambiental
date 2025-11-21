
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;
import br.gov.ms.imasul.siriema.entity.AreaImovel;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.util.GeoFeatureUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.codehaus.jettison.json.JSONException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Default
@Stateless(name = "EmpreendimentoAreaImovelBO")
@Local(IEmpreendimentoAreaImovelBO.class)
public class EmpreendimentoAreaImovelBO extends BaseBO<AreaImovel> implements IEmpreendimentoAreaImovelBO {
	
	@Inject GeoFeatureUtil geoFeatureUtil;

	
	@Override
	public Double getSomaAreaByCarEClasse(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException {
		try {
			Double soma = (Double) dao.getEntityManager()
									.createNamedQuery("AreaImovel.SomaAreaByCarEClasse")
										.setParameter("car", car)
										.setParameter("classes", setOfClasse)
											.getSingleResult();
			
			return (soma != null) ? soma : 0.0;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Double getSomaAreaByCarEGrupo(CAR car, EnumSet<GrupoAreaImovel> setOfGrupo) throws SGIException {
		try {
			Double soma = (Double) dao.getEntityManager()
					.createNamedQuery("AreaImovel.SomaAreaByCarEGrupo")
					.setParameter("car", car)
					.setParameter("grupo", setOfGrupo)
					.getSingleResult();

			return (soma != null) ? soma : 0.0;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public double getAreaBiomaMataAtlantica(ClasseAreaImovel classe, CAR model, Bioma mataAtlantica) {
		try {
			List<AreaImovel> areasImovel = findByCarEClasse(model,EnumSet.of(classe));
			AreaImovel areaImovel = null;
			for(AreaImovel areaImovel1 : areasImovel){
				if(areaImovel1.getClasse().equals(classe)){
					areaImovel = areaImovel1;
				}
			}
			if(areaImovel == null) return 0.0;
			Map<Bioma, Double> biomas = AreaBioma.calculaAreaPorBiomas(areaImovel);

			Double area = biomas.get(mataAtlantica);

			if(areaImovel != null && area != null) {

				BigDecimal areaDeUsoRestrita = new BigDecimal(area);
				BigDecimal areaDoImovel = new BigDecimal(areaImovel.getArea());

				//A área de uso restrito da mata atlântica é a área em que
				// o pantanal sobrepõe a mata atlântica
				//Esse "if" serve para corrigir problemas nessa validação
				// uma vez em que não há até o momento uma classe Mata Atlântica de área restrita
//				REMOVIDO de acordo com as regras de RONDONIA
//				if (getDoubleFormatado(areaDeUsoRestrita) >= getDoubleFormatado(areaDoImovel)) {
//					Map<ClasseAreaImovel, Double> areasImovel_ = new HashMap<>();
//					areasImovel_.put(classe, model.getAreaTotalApp());
//					area = getValorDaAreaDoImovel(ClasseAreaImovel.AREA_DE_USO_RESTRITO_DE_PANTANAL_OU_PLANICIE_PANTANEIRA, areasImovel_, model);
//				}

			}
			return area == null? 0.0 : area;
		} catch (JSONException e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		} catch (IOException e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0.0 ;
	}

	private double getDoubleFormatado(BigDecimal value){
		if(value == null) return 0.0;
		return formataDecimal(value).doubleValue();
	}

	public BigDecimal formataDecimal(BigDecimal value){
		BigDecimal numFormatado  = value.setScale(2, BigDecimal.ROUND_UP);
		return numFormatado;
	}

	@Override
	public double getValorDaAreaDoImovel(ClasseAreaImovel classe, Map<ClasseAreaImovel, Double> areasImovel, CAR model){
		if (classe != null) {
			if (!areasImovel.containsKey(classe)) {
				Double area = getSomaAreaByCarEClasse(model, EnumSet.of(classe));
				if (area != null && area > 0.0d) {
					areasImovel.put(classe, area);
				} else {
					return 0.0d;
				}
			}
			return areasImovel.get(classe);
		} else {
			return 0.0d;
		}
	}

	@Override
	public List<AreaImovel> findByCarEClasse(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException {
		try {
			return dao.<AreaImovel> runNamedQuery("AreaImovel.findAllByCarEClasse")
					.setParam("car", car)
					.setParam("classes", setOfClasse).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public double descontarAreaDoBiomaMataAtlanticaNoBiomaPantanal(Map<ClasseAreaImovel, Double> areasImovel, CAR model, Bioma mataAtlantica){
//		REMOVIDO de acordo com as regras de RONDONIA
//		return getValorDaAreaDoImovel(ClasseAreaImovel.AREA_DE_USO_RESTRITO_DE_PANTANAL_OU_PLANICIE_PANTANEIRA,areasImovel,model) - getAreaBiomaMataAtlantica(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL,model, mataAtlantica);
		return 0.0;
	}


}
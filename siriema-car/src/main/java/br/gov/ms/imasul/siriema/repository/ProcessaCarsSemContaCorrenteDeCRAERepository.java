package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;

import javax.persistence.Query;
import java.util.List;

public class ProcessaCarsSemContaCorrenteDeCRAERepository extends BaseNonEjbBO<CAR> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	

	@SuppressWarnings("unchecked")
	public List<CAR> getAllCarsComCRAESemContaCorrente(){
		Query query = dao.createQuery("Select c "
						+ "	From CAR c Where c.situacaoCar In :situacoes "
						+ "		 And Exists(Select ai From AreaImovel ai Where ai.cAR = c And ai.classe = :crae) "
							+ "	And Not Exists(Select conta From ContaCorrenteCompensacao conta Where conta.car = c)");
//		query.setParameter("crae", ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE);
		query.setParameter("situacoes", SituacaoCar.getCarAtivos());
		return query.getResultList();	
	}
}

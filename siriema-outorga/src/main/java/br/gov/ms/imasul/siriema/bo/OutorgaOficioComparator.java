package br.gov.ms.imasul.siriema.bo;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;

import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.entity.OficioPendencia;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.sgi.crud.dao.IBaseDAO;

public class OutorgaOficioComparator implements Comparator<Outorga> {
	
	IBaseDAO dao;
	
	public OutorgaOficioComparator(IBaseDAO dao) {
		this.dao =dao;
	}

	@Override
	public int compare(Outorga o1, Outorga o2) {
		System.out.println("OutorgaOficioComparator.compare()");
			List<OficioPendencia> listOP = dao.<OficioPendencia> runNamedQuery("OficioPendencia.findAllByProcessoAdministrativoAndManySituacao")
			.setParam("processoAdministrativo", o1)
			.setParam("situacao", EnumSet.of(SituacaoOficioPendencia.RESPONDIDO)).getResultList();
			if(listOP.size()>0){
				return 1;
			}
			return -1;
	}
}

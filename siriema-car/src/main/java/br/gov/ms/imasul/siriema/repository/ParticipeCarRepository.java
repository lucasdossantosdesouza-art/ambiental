package br.gov.ms.imasul.siriema.repository;

import javax.persistence.EntityManager;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.repository.BaseRepository;

public class ParticipeCarRepository extends BaseRepository{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ParticipeCarRepository(EntityManager em) {
		super(em);
	}
	
	public void deleteProcurador(CAR car, Pessoa pessoa){
		em.createQuery("Delete From ProcessoAdministrativoParticipe pap "
						+ "	Where pap.processoAdministrativo = :car "
						+ "	And pap.pessoa = :pessoa "
						+ "	      And pap.papel.codigo = 'procurador'")
						.setParameter("car", car)
						.setParameter("pessoa", pessoa)
						.executeUpdate();
	}
}

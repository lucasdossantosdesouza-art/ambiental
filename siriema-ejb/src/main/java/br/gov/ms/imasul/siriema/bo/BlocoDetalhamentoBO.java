package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Set;

import javax.persistence.PersistenceException;
import javax.persistence.metamodel.EntityType;

import br.gov.ms.imasul.siriema.entity.BlocoDetalhamento;
import br.gov.ms.imasul.siriema.entity.IBlocoDetalhamento;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;

/**
 *
 */

public class BlocoDetalhamentoBO extends BaseNonEjbBO<BlocoDetalhamento>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public BlocoDetalhamentoBO() {
		
	}
	
	public Class<?> getClassPorNome(String nome) {
		Class<?> classe = null;
		Set<EntityType<?>> entities = dao.getEntityManager().getMetamodel().getEntities();
			for (EntityType<?> entityType : entities) {
				if(entityType.getJavaType().getSimpleName().equals(nome))
					classe = entityType.getJavaType();
			}
		return classe;
	}
	
	@SuppressWarnings("unchecked")
	public List<IBlocoDetalhamento> findBlocoDetalhamentoByModel(String model, Processo processo){
		try {
			return dao.getEntityManager()
					.createQuery("Select obj from "+model+" obj Where obj.processo = :processo")
						.setParameter("processo", processo)
							.getResultList();
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
	}

}
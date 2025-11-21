package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.entity.AtividadeIsentas;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

@Local(IAtividadeIsentaBO.class)
@Stateless(name="AtividadeIsentaBO")
public class AtividadeIsentaBO  extends BaseBO<AtividadeIsentas> implements IAtividadeIsentaBO{
	
	@EJB ISequenciaBO sequenciaBO;
	
	@Override
	public List<AtividadeIsentas> getNodes(Integer id, Boolean tipoFilho) throws SGIException {
    	return dao.<AtividadeIsentas>runNamedQuery("AtividadeIsenta.findAllByAtividadeIsentaId").setParam("id", id).setParam("ativo", tipoFilho).getResultList(); 
	}

	@Override
	public Integer getNodesCount(Integer id) throws SGIException {
		Query query= dao.getEntityManager().createQuery("SELECT COUNT(a) from AtividadeIsentas a Where a.atividadesIsentas.id = :id And a.id != a.atividadesIsentas.id");
		query.setParameter("id", id);
		Integer count = ((Number) query.getSingleResult()).intValue();
		return count;
	}

	@Override
	public List<AtividadeIsentas> getRootNodes() throws SGIException {
		List<AtividadeIsentas> atividades = dao.<AtividadeIsentas>runNamedQuery("AtividadeIsenta.findRootNodes").getResultList();
		return atividades;
	}
	
	@Override
	public void toggle(AtividadeIsentas model) {
		model.setAtivo(
				!model.getAtivo());
		
		dao.update(model);
	}
}

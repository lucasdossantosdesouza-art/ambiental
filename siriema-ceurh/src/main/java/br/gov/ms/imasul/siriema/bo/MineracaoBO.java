package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.Mineracao;
import br.gov.ms.imasul.siriema.entity.MineracaoSubstanciaMineral;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import java.util.List;

/**
 *
 */
@Local(IMineracaoBO.class)
@Stateless(name = "MineracaoBO")
public class MineracaoBO extends BaseBO<Mineracao> implements IMineracaoBO {

	/**
	 *
	 */
	@Override
	public List<MineracaoSubstanciaMineral> getSubstanciaMinerais(Mineracao model) throws SGIException {
		try {
			return dao.<MineracaoSubstanciaMineral> runNamedQuery("MineracaoSubstanciaMineral.findAllByMineracao")
						.setParam("mineracao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public void deleteSubstanciaMinerais(Mineracao model) throws SGIException {
		try {
			dao.deleteCollection(model, MineracaoSubstanciaMineral.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}		
	}

	/**
	 *
	 */
	private void insertSubstanciaMinerais(Mineracao model, List<MineracaoSubstanciaMineral> list) throws SGIException {
		

		for (MineracaoSubstanciaMineral item : list) {
			item.setMineracao(model);
			item.setId(null); // Utilizado para reinserção de objetos removidos pelo delete mas mantidos na lista
	        dao.insert(item);
		}
		if (list.isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	/**
	 *
	 */
	@Override
	@Audited
	public Mineracao save(Mineracao model, List<MineracaoSubstanciaMineral> list) throws SGIException {
		try {
			model = super.save(model);
			
			insertSubstanciaMinerais(model, list);
			
			return model;
		} catch (Exception e) {
			throw new SGIException("Erro ao inserir dados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
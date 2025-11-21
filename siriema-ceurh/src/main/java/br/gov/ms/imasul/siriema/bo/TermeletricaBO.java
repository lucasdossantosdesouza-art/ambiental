package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.PrevisaoGeracaoTermeletrica;
import br.gov.ms.imasul.siriema.entity.Termeletrica;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(ITermeletricaBO.class)
@Stateless(name = "TermeletricaBO")
public class TermeletricaBO extends BaseBO<Termeletrica> implements ITermeletricaBO {

	/**
	 *
	 */
	@Override
	public List<PrevisaoGeracaoTermeletrica> getMesesAnos(Termeletrica model) throws SGIException {
		try {
			return dao.<PrevisaoGeracaoTermeletrica> runNamedQuery("PrevisaoGeracaoTermeletrica.findAllByTermeletrica")
						.setParam("termeletrica", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteMesesAnos(Termeletrica model) throws SGIException {
		try {
			dao.deleteCollection(model, PrevisaoGeracaoTermeletrica.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
		model.getMesesAnos().clear();
	}

	/**
	 *
	 */
	private void insertMesesAnos(Termeletrica model, List<PrevisaoGeracaoTermeletrica> list) throws SGIException {
		deleteMesesAnos(model);

		for (PrevisaoGeracaoTermeletrica item : list) {
			item.setTermeletrica(model);
			item.setId(null); // Utilizado para reinserção de objetos removidos pelo delete mas mantidos na lista
	        if (!model.getMesesAnos().contains(item)) {
	        	model.getMesesAnos().add(item);
	        }
		}
		if (model.getMesesAnos().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	/**
	 *
	 */
	@Override
	@Audited
	public Termeletrica save(Termeletrica model, List<PrevisaoGeracaoTermeletrica> list) throws SGIException {
		try {
			model = super.save(model);
			insertMesesAnos(model, list);
			return model;
		} catch (Exception e) {
			throw new SGIException("Erro ao inserir dados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
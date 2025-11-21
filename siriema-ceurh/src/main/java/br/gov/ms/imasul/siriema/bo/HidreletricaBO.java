package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.Hidreletrica;
import br.gov.ms.imasul.siriema.entity.PrevisaoGeracaoHidreletrica;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IHidreletricaBO.class)
@Stateless(name = "HidreletricaBO")
public class HidreletricaBO extends BaseBO<Hidreletrica> implements IHidreletricaBO {

	/**
	 *
	 */
	@Override
	public List<PrevisaoGeracaoHidreletrica> getMesesAnos(Hidreletrica model) throws SGIException {
		try {
			return dao.<PrevisaoGeracaoHidreletrica> runNamedQuery("PrevisaoGeracaoHidreletrica.findAllByHidreletrica")
						.setParam("hidreletrica", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void insertMesesAnos(Hidreletrica model, List<PrevisaoGeracaoHidreletrica> list) throws SGIException {
		model.getMesesAnos().clear();

		for (PrevisaoGeracaoHidreletrica item : list) {
			item.setHidreletrica(model);
			if (!item.isPersistent()){
				item = dao.insert(item);
			}else{
				item = dao.update(item);
			}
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
	public Hidreletrica save(Hidreletrica model, List<PrevisaoGeracaoHidreletrica> list) throws SGIException {
		try {
			model = super.save(model);
			insertMesesAnos(model, list);
			return model;
		} catch (Exception e) {
			throw new SGIException("Erro ao inserir dados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
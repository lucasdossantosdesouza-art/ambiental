
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.GrupoPontoOutorga;
import br.gov.ms.imasul.siriema.entity.ItemPontoOutorga;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "GrupoPontoOutorgaBO")
@Local(IGrupoPontoOutorgaBO.class)
public class GrupoPontoOutorgaBO extends BaseBO<GrupoPontoOutorga> implements IGrupoPontoOutorgaBO {
	
	/**
	 * 
	 */
	@Override
	public List<ItemPontoOutorga> getItemPontoOutorgas(GrupoPontoOutorga model) throws SGIException {
		try {
			return dao.<ItemPontoOutorga> runNamedQuery("ItemPontoOutorga.findAllByGrupoPontoOutorga")
						.setParam("grupoPontoOutorga", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<TipoPontoInterferencia> getTipoPontoInterferencias(GrupoPontoOutorga model) throws SGIException {
		try {
			List<TipoPontoInterferencia> pairs = new ArrayList<TipoPontoInterferencia>();
			for (ItemPontoOutorga item : getItemPontoOutorgas(model)) {
				pairs.add(item.getTipoPontoInterferencia());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteItemPontoOutorgas(GrupoPontoOutorga model) throws SGIException {
		try {
			dao.deleteCollection(model, ItemPontoOutorga.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getItemPontoOutorgas().clear();
	}

	/**
	 * 
	 */
	private void insertItemPontoOutorgas(GrupoPontoOutorga model, List<ItemPontoOutorga> list) throws SGIException {
		deleteItemPontoOutorgas(model);

		for (ItemPontoOutorga item : list) {
			item.setGrupoPontoOutorga(model);
	        if (!model.getItemPontoOutorgas().contains(item)) {
	        	model.getItemPontoOutorgas().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public GrupoPontoOutorga save(GrupoPontoOutorga model, 
		List<ItemPontoOutorga> itemPontoOutorgas) throws SGIException {
		try {
			model = super.save(model);
			
			insertItemPontoOutorgas(model, itemPontoOutorgas);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
}
			
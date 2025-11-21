
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.entity.Cultura;
import br.gov.ms.imasul.siriema.entity.Irrigacao;
import br.gov.ms.imasul.siriema.entity.IrrigacaoCultura;
import br.gov.ms.imasul.siriema.entity.IrrigacaoSistemasIrrigacao;
import br.gov.ms.imasul.siriema.entity.SistemaIrrigacao;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "SistemaIrrigacaoBO")
@Local(ISistemaIrrigacaoBO.class)
public class SistemaIrrigacaoBO extends BaseBO<SistemaIrrigacao> implements ISistemaIrrigacaoBO {
	
	@EJB 
	IIrrigacaoBO irrigacaoBO; 
	
	/**
	 * 
	 */
	@Override
	public List<IrrigacaoCultura> getIrrigacaoCulturas(SistemaIrrigacao model) throws SGIException {
		try {
			return dao.<IrrigacaoCultura> runNamedQuery("IrrigacaoCultura.findAllBySistemaIrrigacao")
						.setParam("sistemaIrrigacao", model).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Cultura> getCulturas(SistemaIrrigacao model) throws SGIException {
		try {
			List<Cultura> pairs = new ArrayList<Cultura>();
			for (IrrigacaoCultura item : getIrrigacaoCulturas(model)) {
				pairs.add(item.getCultura());
			}
			return pairs;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	private void deleteIrrigacaoCulturas(SistemaIrrigacao model) throws SGIException {
		try {
			dao.deleteCollection(model, IrrigacaoCultura.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
		model.getIrrigacaoCulturas().clear();
	}

	/**
	 * 
	 */
	private void insertIrrigacaoCulturas(SistemaIrrigacao model, List<IrrigacaoCultura> list) throws SGIException {
		deleteIrrigacaoCulturas(model);

		for (IrrigacaoCultura item : list) {
			item.setSistemaIrrigacao(model);
	        if (!model.getIrrigacaoCulturas().contains(item)) {
	        	model.getIrrigacaoCulturas().add(item);
	        }
		}
		if (model.getIrrigacaoCulturas().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public SistemaIrrigacao save(SistemaIrrigacao model, 
		List<IrrigacaoCultura> irrigacaoCulturas) throws SGIException {
		try {
			
			model = super.save(model);
			
			insertIrrigacaoCulturas(model, irrigacaoCulturas);
			
			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public void delete(SistemaIrrigacao model) throws SGIException {
		deleteIrrigacaoCulturas(model);
		super.delete(model);
	}
	
	@Override
	public void delete(SistemaIrrigacao model, Irrigacao irrigacao) throws SGIException {
		deleteIrrigacaoCulturas(model);
		super.delete(model);
	}
	
	/**
	 * 
	 */
	@Override
	public void deleteIrrigacaoSistemasIrrigacoes(SistemaIrrigacao model) throws SGIException {
		try {
			dao.deleteCollection(model, IrrigacaoSistemasIrrigacao.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
}
			
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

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
@Local(IIrrigacaoBO.class)
@Stateless(name = "IrrigacaoBO")
public class IrrigacaoBO extends BaseBO<Irrigacao> implements IIrrigacaoBO {
	
	@EJB private ISistemaIrrigacaoBO sistemaIrrigacaoBO;
	
	/**
	 * 
	 */
	@Override
	public List<IrrigacaoSistemasIrrigacao> getIrrigacaoSistemasIrrigacoes(Irrigacao model) throws SGIException {
		try {
			return dao.<IrrigacaoSistemasIrrigacao> runNamedQuery("IrrigacaoSistemasIrrigacao.findAllByIrrigacao")
						.setParam("irrigacao", model).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * 
	 */
	@Override
	public List<SistemaIrrigacao> getSistemaIrrigacoes(Irrigacao model) throws SGIException {
		try {
			List<SistemaIrrigacao> pairs = new ArrayList<SistemaIrrigacao>();
			for (IrrigacaoSistemasIrrigacao item : getIrrigacaoSistemasIrrigacoes(model)) {
				pairs.add(item.getSistemaIrrigacao());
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
	@Override
	public Irrigacao deleteIrrigacaoSistemasIrrigacoes(Irrigacao model) throws SGIException {
		try {
			dao.deleteCollection(model, IrrigacaoSistemasIrrigacao.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
		model.getIrrigacaoSistemasIrrigacoes().clear();
		return model;
	}

	/**
	 * 
	 */
	private Irrigacao insertIrrigacaoSistemasIrrigacoes(Irrigacao model, List<IrrigacaoSistemasIrrigacao> list) throws SGIException {
		model = deleteIrrigacaoSistemasIrrigacoes(model);

		for (IrrigacaoSistemasIrrigacao item : list) {
			item.setIrrigacao(model);
	        if (!model.getIrrigacaoSistemasIrrigacoes().contains(item)) {
	        	model.getIrrigacaoSistemasIrrigacoes().add(item);
	        }
		}
		if (model.getIrrigacaoSistemasIrrigacoes().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
		return model;
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public Irrigacao save(Irrigacao model, 
		List<IrrigacaoSistemasIrrigacao> irrigacaoSistemasIrrigacoes) throws SGIException {
		try {
			insertIrrigacaoSistemasIrrigacoes(model, irrigacaoSistemasIrrigacoes);
			model = super.save(model);


			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public List<IrrigacaoSistemasIrrigacao> setupSave(Irrigacao model,Map<SistemaIrrigacao, List<IrrigacaoCultura>> map) throws SGIException{
		
		List<IrrigacaoSistemasIrrigacao> listIrrigacaoSistemasIrrigacao = new ArrayList<>();
		for(SistemaIrrigacao sistema : map.keySet()){
			sistema = sistemaIrrigacaoBO.save(sistema, map.get(sistema));
			IrrigacaoSistemasIrrigacao iri = new IrrigacaoSistemasIrrigacao();
			iri.setIrrigacao(model);
			iri.setSistemaIrrigacao(sistema);
			listIrrigacaoSistemasIrrigacao.add(iri);
		}
		return listIrrigacaoSistemasIrrigacao;
	}
	
}
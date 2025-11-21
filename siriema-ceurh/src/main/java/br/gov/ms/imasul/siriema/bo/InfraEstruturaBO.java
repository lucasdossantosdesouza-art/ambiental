package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.InfraEstrutura;
import br.gov.ms.imasul.siriema.entity.InfraEstruturaTipoIntervencao;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IInfraEstruturaBO.class)
@Stateless(name = "InfraEstruturaBO")
public class InfraEstruturaBO extends BaseBO<InfraEstrutura> implements IInfraEstruturaBO {

	/**
	 *
	 */
	@Override
	public List<InfraEstruturaTipoIntervencao> getTipoIntervencoes(InfraEstrutura model) throws SGIException {
		try {
			return dao.<InfraEstruturaTipoIntervencao> runNamedQuery("InfraEstruturaTipoIntervencao.findAllByInfraEstrutura")
						.setParam("infraEstrutura", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteTipoIntervencoes(InfraEstrutura model) throws SGIException {
		try {
			dao.deleteCollection(model, InfraEstruturaTipoIntervencao.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
		model.getTipoIntervencoes().clear();
	}

	/**
	 *
	 */
	private void insertTipoIntervencoes(InfraEstrutura model, List<InfraEstruturaTipoIntervencao> list) throws SGIException {
		deleteTipoIntervencoes(model);

		for (InfraEstruturaTipoIntervencao item : list) {
			item.setInfraEstrutura(model);
			item.setId(null); // Utilizado para reinserção de objetos removidos pelo delete mas mantidos na lista
	        if (!model.getTipoIntervencoes().contains(item)) {
	        	model.getTipoIntervencoes().add(item);
	        }
		}
		if (model.getTipoIntervencoes().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	/**
	 *
	 */
	@Override
	@Audited
	public InfraEstrutura save(InfraEstrutura model, List<InfraEstruturaTipoIntervencao> list) throws SGIException {
		try {
			model = super.save(model);
			insertTipoIntervencoes(model, list);
			return model;
		} catch (Exception e) {
			throw new SGIException("Erro ao inserir dados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
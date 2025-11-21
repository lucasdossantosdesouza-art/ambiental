package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.AbastecimentoPublico;
import br.gov.ms.imasul.siriema.entity.AbastecimentoPublicoMunicipio;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IAbastecimentoPublicoBO.class)
@Stateless(name = "AbastecimentoPublicoBO")
public class AbastecimentoPublicoBO extends BaseBO<AbastecimentoPublico> implements IAbastecimentoPublicoBO {

	/**
	 *
	 */
	@Override
	public List<AbastecimentoPublicoMunicipio> getMunicipios(AbastecimentoPublico model) throws SGIException {
		try {
			return dao.<AbastecimentoPublicoMunicipio> runNamedQuery("AbastecimentoPublicoMunicipio.findAllByAbastecimentoPublico")
						.setParam("abastecimentoPublico", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public void deleteMunicipios(AbastecimentoPublico model) throws SGIException {
		try {
			dao.deleteCollection(model, AbastecimentoPublicoMunicipio.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void insertMunicipios(AbastecimentoPublico model, List<AbastecimentoPublicoMunicipio> list) throws SGIException {

		for (AbastecimentoPublicoMunicipio item : list) {
			item.setAbastecimentoPublico(model);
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
	public AbastecimentoPublico save(AbastecimentoPublico model, List<AbastecimentoPublicoMunicipio> list) throws SGIException {
		try {
			model = super.save(model);
			
			insertMunicipios(model, list);
			
			return model;
		} catch (Exception e) {
			throw new SGIException("Erro ao inserir dados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
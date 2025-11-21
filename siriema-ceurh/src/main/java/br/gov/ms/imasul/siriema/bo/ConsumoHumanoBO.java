package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.ConsumoHumano;
import br.gov.ms.imasul.siriema.entity.PopulacaoAtendida;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IConsumoHumanoBO.class)
@Stateless(name = "ConsumoHumanoBO")
public class ConsumoHumanoBO extends BaseBO<ConsumoHumano> implements IConsumoHumanoBO {

	/**
	 *
	 */
	@Override
	public List<PopulacaoAtendida> getPopulacaoAtendidas(ConsumoHumano model) throws SGIException {
		try {
			return dao.<PopulacaoAtendida> runNamedQuery("PopulacaoAtendida.findAllByConsumoHumano")
						.setParam("consumoHumano", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	public void deletePopulacaoAtendidas(ConsumoHumano model) throws SGIException {
		try {
			dao.deleteCollection(model, PopulacaoAtendida.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
		model.getPopulacaoAtendidas().clear();
	}

	/**
	 *
	 */
	@Override
	public void insertPopulacaoAtendidas(ConsumoHumano model, List<PopulacaoAtendida> list) throws SGIException {
		for (PopulacaoAtendida item : list) {
			item.setConsumoHumano(model);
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
	public ConsumoHumano save(ConsumoHumano model) throws SGIException {
		try {
			if(model.getMunicipio() == null){
				throw new SGIErrorException("Município - Preenchimento Obrigatório.");
			}
			return super.save(model);
		} catch (Exception e) {
			throw new SGIException("Erro ao inserir dados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
}
package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.Animal;
import br.gov.ms.imasul.siriema.entity.EspecieAnimal;
import br.gov.ms.imasul.siriema.entity.EspecieNomeVulgar;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 *
 */
@Local(IEspecieAnimalBO.class)
@Stateless(name = "EspecieAnimalBO")
public class EspecieAnimalBO extends BaseBO<EspecieAnimal> implements IEspecieAnimalBO {
	
	/**
	 * 
	 */
	@Override
	public List<EspecieNomeVulgar> getEspecieNomeVulgares(EspecieAnimal model) throws SGIException {
		try {
			return dao.<EspecieNomeVulgar> runNamedQuery("EspecieNomeVulgar.findAllByEspecieAnimal")
						.setParam("especieAnimal", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<EspecieNomeVulgar> deleteEspecieNomeVulgares(EspecieAnimal model, List<EspecieNomeVulgar> list) throws SGIException {
		try {
			List<EspecieNomeVulgar> remove = getEspecieNomeVulgares(model);
			remove.removeAll(list);
			list.removeAll(remove);
			
			if (!remove.isEmpty()) {
				dao.deleteFromList(remove);
			}
			
			model.getEspecieNomeVulgares().clear();
			
			return list;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	private void insertEspecieNomeVulgares(EspecieAnimal model, List<EspecieNomeVulgar> list) throws SGIException {
		list = deleteEspecieNomeVulgares(model, list);
		model.getEspecieNomeVulgares().addAll(getEspecieNomeVulgares(model));
		
		for (EspecieNomeVulgar item : list) {
			item.setEspecieAnimal(model);
	        if (!model.getEspecieNomeVulgares().contains(item)) {
	        	model.getEspecieNomeVulgares().add(item);
	        }
		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public EspecieAnimal save(EspecieAnimal model, 
		List<EspecieNomeVulgar> especieNomeVulgares) throws SGIException {
		try {
			if (especieNomeVulgares.isEmpty()) {
				throw new SGIErrorException("É necessário associar no mínimo um Nome Vulgar.");
			}
			
			model = super.save(model);
			
			insertEspecieNomeVulgares(model, especieNomeVulgares);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * Valida a adição de um nome vulgar na lista.
	 * @param nomeVulgar Nome Vulgar a ser verificado.
	 * @param list Lista que receberá o nome vulgar.
	 * @throws SGIException
	 */
	@Override
	public void validateAddEspecieNomesVulgares(EspecieNomeVulgar nomeVulgar, List<EspecieNomeVulgar> list) throws SGIException{
		//Verificando se já existe o nome vulgar na lista.
		boolean achou = false;
		int i = 0;
		while(achou == false && i < list.size()){
			if(list.get(i).getNome().equalsIgnoreCase(nomeVulgar.getNome())){
				achou = true;
			}else{
				i++;
			}
		}
		if(achou == true){
			throw new SGIErrorException("Este nome vulgar já está associado a está espécie.");
		}
	}
	
	@Override
	public List<EspecieAnimal> findFiltered(Class<EspecieAnimal> clazz, Map<String, Object> filters) throws SGIException {
		String sql = "SELECT obj FROM " + clazz.getSimpleName() + " obj Where 1=1 ";

		try {

			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "") {
					
					if (filter.getKey().toString().equals("nomeCientifico")) {
						sql += " AND obj." + filter.getKey().toString() + " like :" + filter.getKey().toString().replace(".", "");
					} else if (filter.getKey().toString().equals("nome")) {
						sql += " AND EXISTS (Select a1.especieAnimal From EspecieNomeVulgar a1 Where obj.id = a1.especieAnimal.id AND a1." + filter.getKey().toString() + " like :" + filter.getKey().toString().replace(".", "") +")";
					} else{
						sql += " AND obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
					}
				}
			}
			
			sql += " ORDER BY obj.nomeCientifico ASC";

			BaseQuery<EspecieAnimal> query = dao.<EspecieAnimal> runQuery(sql);

			/**
			 *  Itera o HashMap para a definição dos parâmetros.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null) {
					if (filter.getKey().toString().equals("nomeCientifico")	|| filter.getKey().toString().equals("nome")) {
						query.setParam(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
					} else {
						query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
					}
				}
			}

			return query.getResultList();

		} catch (SGIException e) {
			e.printStackTrace();
		}

		return null;
	}
	
	@Override
	public List<EspecieNomeVulgar> autoCompleteByNomeVulgar(String nome) throws SGIException, Exception {
		if (nome != null && nome.length() > 0 && !nome.equals("")) {
			String sql = "Select a from EspecieNomeVulgar a, EspecieAnimal b WHERE a.especieAnimal.id = b.id AND a.nome LIKE :nome";
			
			BaseQuery<EspecieNomeVulgar> query = dao.<EspecieNomeVulgar> runQuery(sql);
			query.setParam("nome", "%"+nome+"%");				
			return query.getResultList();

		} else {
			throw new SGIException("Espécie não encontrada.", Level.WARNING);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Animal> checkThisNomeVulgarAnimal(EspecieNomeVulgar model) throws SGIException {
		try {
			return dao.<Animal> runNamedQuery("Animal.findAllByEspecieAnimal")
						.setParam("especieAnimal", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
}
			
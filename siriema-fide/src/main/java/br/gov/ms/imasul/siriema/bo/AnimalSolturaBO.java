package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.AnimalSoltura;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 *
 */
@Default
@Stateless(name = "AnimalSolturaBO")
@Local(IAnimalSolturaBO.class)
public class AnimalSolturaBO extends BaseBO<AnimalSoltura> implements IAnimalSolturaBO {

	@EJB
	IAnimalSolturaBO animalSolturaBO;
	
	/**
	 * 
	 */
	@Override
	public List<AnimalSoltura> findAll() throws SGIException {
		try {
			return dao.<AnimalSoltura> runNamedQuery("AnimalSoltura.findAll").getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */

	@Audited
	public AnimalSoltura save(AnimalSoltura model,
							  List<AnimalSoltura> animalSolturas) throws SGIException {
		try {
			model = super.save(model);

			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private void deleteAnimalSoltura(AnimalSoltura model) throws SGIException {
		try {
			dao.deleteCollection(model, AnimalSoltura.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */

	@Override
	public List<AnimalSoltura> findFiltered(Class<AnimalSoltura> clazz, Map<String, Object> filters) throws SGIException {
		String sql = "SELECT obj FROM " + clazz.getSimpleName() + " obj Where 1=1 ";

		try {

			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "") {
					
					if (filter.getKey().toString().equals("termoApreensaoParalisacao.numero")) {
						sql += " AND obj." + filter.getKey().toString() + " Like :" + filter.getKey().toString().replace(".", "");
					} else if (filter.getKey().toString().equals("dataEmissaoInicio")) {
						sql += " AND obj.termoApreensaoParalisacao.dataHoraEmissao >= :dataEmissaoInicio";
					} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
						sql += " AND obj.termoApreensaoParalisacao.dataHoraEmissao <= :dataEmissaoFim";
					} else {
						sql += " AND obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
					}
				}
			}
			
			sql += " ORDER BY obj.id DESC";

			BaseQuery<AnimalSoltura> query = dao.<AnimalSoltura> runQuery(sql);

			/**
			 *  Itera o HashMap para a definição dos parâmetros.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null) {
					if (filter.getKey().toString().equals("id")) {
						query.setParam(filter.getKey().toString().replace(".", ""), Integer.parseInt((String)filter.getValue()));
					} else if (filter.getKey().toString().equals("termoApreensaoParalisacao.numero")) {
						query.setParam(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
					} else if (filter.getKey().toString().equals("dataEmissaoInicio")) {
						Calendar calendarInicio = Calendar.getInstance();  
						calendarInicio.setTime((Date)filter.getValue()); //colocando o objeto Date no Calendar  
						calendarInicio.set(Calendar.HOUR_OF_DAY, 0); //zerando as horas, minuots e segundos..  
						calendarInicio.set(Calendar.MINUTE, 0);  
						calendarInicio.set(Calendar.SECOND, 0);
					    query.setParam(filter.getKey().toString().replace(".", ""), calendarInicio.getTime());
					} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
						Calendar calendarFim = Calendar.getInstance();  
						calendarFim.setTime((Date)filter.getValue()); //colocando o objeto Date no Calendar  
						calendarFim.set(Calendar.HOUR_OF_DAY, 23); //zerando as horas, minuots e segundos..  
						calendarFim.set(Calendar.MINUTE, 59);  
						calendarFim.set(Calendar.SECOND, 59);
					    query.setParam(filter.getKey().toString().replace(".", ""), calendarFim.getTime());
					} else {
						query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
					}
				}
			}

			return query.getResultList();

		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<AnimalSoltura> validateDelete(AnimalSoltura model, List<AnimalSoltura> animalSolturas) throws SGIErrorException {

		animalSolturas.remove(model);
		return animalSolturas;
	}

	@Override
	public boolean validateSave(AnimalSoltura model) {
		if (model == null || model.getDescricao().isEmpty()) {
			return false;
		}
		return true;
	}
	
}
			
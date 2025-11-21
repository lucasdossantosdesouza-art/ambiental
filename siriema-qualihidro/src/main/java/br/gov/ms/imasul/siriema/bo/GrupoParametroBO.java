package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.GrupoParametro;
import br.gov.ms.imasul.siriema.entity.GrupoParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IGrupoParametroBO.class)
@Stateless(name = "GrupoParametroBO")
public class GrupoParametroBO extends BaseBO<GrupoParametro> implements
		IGrupoParametroBO {

	/**
	 *
	 */
	@Override
	public List<GrupoParametroMonitoramento> getGrupoParametroMonitoramentos(GrupoParametro model) throws SGIException {
		try {
			return dao.<GrupoParametroMonitoramento> runNamedQuery(
							"GrupoParametroMonitoramento.findAllByGrupoParametro")
					.setParam("grupoParametro", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : "
					+ e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteParametroMonitoramentos(GrupoParametro model)
			throws SGIException {
		try {
			dao.deleteCollection(model, GrupoParametroMonitoramento.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : "
					+ e.getMessage(), SGIException.Level.ERROR);
		}
		model.getParametroMonitoramentos().clear();
	}

	/**
	 *
	 */
	private void insertParametroMonitoramentos(GrupoParametro model,
			List<ParametroMonitoramento> list) throws SGIException {
		deleteParametroMonitoramentos(model);

		for (ParametroMonitoramento item : list) {
			GrupoParametroMonitoramento obj = new GrupoParametroMonitoramento();
			obj.setGrupoParametro(model);
			obj.setParametroMonitoramento(item);
			if (!model.getParametroMonitoramentos().contains(obj)) {
				model.getParametroMonitoramentos().add(obj);
			}
		}
		if (model.getParametroMonitoramentos().isEmpty()) {
			throw new SGIErrorException(
					"É necessário no mínimo um item para esta associação.");
		}
	}

	/**
	 *
	 */
	@Override
	@Audited
	public GrupoParametro save(GrupoParametro model,
			List<ParametroMonitoramento> list) throws SGIException {
		try {
			List<GrupoParametro> grupoParametros = new ArrayList<GrupoParametro>(); 
			grupoParametros = dao.<GrupoParametro> runNamedQuery("GrupoParametro.findAllByNomeAndMatriz")
								.setParam("nome", model.getNome())
								.setParam("matriz", model.getMatriz())
								.getResultList();
			grupoParametros.remove(model);
			if (!grupoParametros.isEmpty()) {
				throw new SGIErrorException("Já existe um grupo de parâmetros cadastrado com esse nome.");
			}
			model = super.save(model);
			insertParametroMonitoramentos(model, list);
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(),
					SGIException.Level.ERROR);
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<GrupoParametro> findFiltered(Class<GrupoParametro> clazz,
			Map<String, Object> filters) {
		String sql = "Select obj from " + clazz.getSimpleName() + " obj ";
		String subSql;
		boolean auxWhere = false;

		try {

			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "" ) {
					if (auxWhere == false) {
						sql += " where ";
						auxWhere = true;
					} else {
						sql += " and ";
					}

					if (filter.getKey().toString().equals("nome")) {
						sql += " obj." + filter.getKey().toString() + " like :" + filter.getKey().toString().replace(".", "");
					} else if(filter.getKey().toString().equals("parametroMonitoramento")) {
						List<ParametroMonitoramento> parametroMonitoramentos = (List<ParametroMonitoramento>) filter.getValue();
						for(int i = 0; i < parametroMonitoramentos.size(); i++){
							if(i != 0){
								sql += " and ";
							}
							subSql = "exists (select gpm"+ i +".grupoParametro.id from GrupoParametroMonitoramento gpm"+ i +" where " + "gpm"+ i +".grupoParametro.id = obj.id and " +
									"gpm"+ i +".parametroMonitoramento = :";
							sql += subSql + filter.getKey().toString() + i + ")";
						}
					} else {
						sql += " obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
					}
				}

			}
			sql += " ORDER BY obj.nome ASC";

			BaseQuery<GrupoParametro> query = dao.<GrupoParametro> runQuery(sql);

			/**
			 *  Itera o HashMap para a definição dos parâmetros.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "" ) {
					if (filter.getKey().toString().equals("nome")) {
						query.setParam(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
					} else if(filter.getKey().toString().equals("parametroMonitoramento")) {
						List<ParametroMonitoramento> parametroMonitoramentos = (List<ParametroMonitoramento>) filter.getValue();
						for(int i = 0; i < parametroMonitoramentos.size(); i++){
							query.setParam(filter.getKey().toString().replace(".", "") + i, parametroMonitoramentos.get(i));
						}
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
	
	/**
	 * 
	 */
	@Override
	public List<ParametroMonitoramento> getParametroMonitoramentos(GrupoParametro model) throws SGIException {
		try {
			List<ParametroMonitoramento> pairs = new ArrayList<ParametroMonitoramento>();
			for (GrupoParametroMonitoramento item : getGrupoParametroMonitoramentos(model)) {
				pairs.add(item.getParametroMonitoramento());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}


}

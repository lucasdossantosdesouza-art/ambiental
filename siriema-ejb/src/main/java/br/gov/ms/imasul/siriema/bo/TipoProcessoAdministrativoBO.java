
package br.gov.ms.imasul.siriema.bo;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.TipoProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.TipoProcessoAdministrativoDocumento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

/**
 *
 */
@Default
@Stateless(name = "TipoProcessoAdministrativoBO")
@Local(ITipoProcessoAdministrativoBO.class)
public class TipoProcessoAdministrativoBO extends BaseBO<TipoProcessoAdministrativo> implements ITipoProcessoAdministrativoBO {

	/**
	 * 
	 */
	@Override
	public List<TipoProcessoAdministrativoDocumento> getTipoProcessoAdministrativoDocumentos(TipoProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<TipoProcessoAdministrativoDocumento> runNamedQuery("TipoProcessoAdministrativoDocumento.findAllByTipoProcessoAdministrativo")
						.setParam("tipoProcessoAdministrativo", model).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * 
	 */
	@Override
	public void deleteTipoProcessoAdministrativoDocumentos(TipoProcessoAdministrativo model) throws SGIException {
		try {
			dao.deleteCollection(model, TipoProcessoAdministrativoDocumento.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
		model.getTipoProcessoAdministrativoDocumentos().clear();
	}

	/**
	 * 
	 */
	private void insertTipoProcessoAdministrativoDocumentos(TipoProcessoAdministrativo model, List<TipoProcessoAdministrativoDocumento> list) throws SGIException {
		deleteTipoProcessoAdministrativoDocumentos(model);

		for (TipoProcessoAdministrativoDocumento item : list) {
			item.setTipoProcessoAdministrativo(model);
	        if (!model.getTipoProcessoAdministrativoDocumentos().contains(item)) {
	        	model.getTipoProcessoAdministrativoDocumentos().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public TipoProcessoAdministrativo save(TipoProcessoAdministrativo model, 
		List<TipoProcessoAdministrativoDocumento> tipoProcessoAdministrativoDocumentos) throws SGIException {
		try {
			model = super.save(model);
			
			insertTipoProcessoAdministrativoDocumentos(model, tipoProcessoAdministrativoDocumentos);
    	
			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public List<TipoProcessoAdministrativo> findByCategoria(EnumSet<CategoriaProcessoAdministrativo> categorias) {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("categoria", categorias);
			
			return dao.findAllByFilter(TipoProcessoAdministrativo.class, filters, new DefaultSorting(), new DefaultPaging());
		} catch (SGIException e) {
			e.printStackTrace();
			throw new SGIErrorException("Não foi possível buscar Tipos de Processos Administrativos.");
		}
	}
	
	@Override
	public void isValidLimiteOficio(TipoProcessoAdministrativo model)throws SGIWarnException{
		if(model.getLimiteOficio() == null){
			throw new SGIWarnException("O número de limite de Ofício de Pendência não foi definido para esse Tipo de Processo.");
		}
	}

	public TipoProcessoAdministrativo findTipoProcessoBySigla(String sigla) throws SGIException {
		try {
			return dao.<TipoProcessoAdministrativo> runNamedQuery("TipoProcessoAdministrativo.findBySigla")
					.setParam("sigla", sigla)
					.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
}

package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.Persistence;

import br.gov.ms.imasul.siriema.dao.TipoProcessoDAO;
import br.gov.ms.imasul.siriema.domain.CategoriaTipoProcesso;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.ReferenciaLegal;
import br.gov.ms.imasul.siriema.entity.Relatorio;
import br.gov.ms.imasul.siriema.entity.TipoEmpreendimento;
import br.gov.ms.imasul.siriema.entity.TipoProcesso;
import br.gov.ms.imasul.siriema.entity.TipoProcessoDocumento;
import br.gov.ms.imasul.siriema.entity.TipoProcessoReferenciaLegal;
import br.gov.ms.imasul.siriema.entity.TipoProcessoReport;
import br.gov.ms.imasul.siriema.entity.TipoProcessoTipoEmpreendimento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "TipoProcessoBO")
@Local(ITipoProcessoBO.class)
public class TipoProcessoBO extends BaseBO<TipoProcesso> implements ITipoProcessoBO {

	@EJB TipoProcessoDAO tipoProcessoDAO;
	
	/**
	 * 
	 */
	@Override
	public List<TipoProcessoDocumento> getTipoProcessoDocumentos(TipoProcesso model) throws SGIException {
		try {
			return dao.<TipoProcessoDocumento> runNamedQuery("TipoProcessoDocumento.findAllByTipoProcesso")
						.setParam("tipoProcesso", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Documento> getDocumentos(TipoProcesso model) throws SGIException {
		try {
			List<Documento> pairs = new ArrayList<Documento>();
			for (TipoProcessoDocumento item : getTipoProcessoDocumentos(model)) {
				pairs.add(item.getDocumento());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteTipoProcessoDocumentos(TipoProcesso model) throws SGIException {
		try {
			dao.deleteCollection(model, TipoProcessoDocumento.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getTipoProcessoDocumentos().clear();
	}

	/**
	 * 
	 */
	private void insertTipoProcessoDocumentos(TipoProcesso model, List<TipoProcessoDocumento> list) throws SGIException {
		deleteTipoProcessoDocumentos(model);

		for (TipoProcessoDocumento item : list) {
			item.setTipoProcesso(model);
	        if (!model.getTipoProcessoDocumentos().contains(item)) {
	        	model.getTipoProcessoDocumentos().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<TipoProcessoReport> getTipoProcessoReports(TipoProcesso model) throws SGIException {
		try {
			return dao.<TipoProcessoReport> runNamedQuery("TipoProcessoReport.findAllByTipoProcesso")
						.setParam("tipoProcesso", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Relatorio> getReports(TipoProcesso model) throws SGIException {
		try {
			List<Relatorio> pairs = new ArrayList<Relatorio>();
			for (TipoProcessoReport item : getTipoProcessoReports(model)) {
				pairs.add(item.getReport());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteTipoProcessoReports(TipoProcesso model) throws SGIException {
		try {
			dao.deleteCollection(model, TipoProcessoReport.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getTipoProcessoReports().clear();
	}

	/**
	 * 
	 */
	private void insertTipoProcessoReports(TipoProcesso model, List<TipoProcessoReport> list) throws SGIException {
		deleteTipoProcessoReports(model);

		for (TipoProcessoReport item : list) {
			item.setTipoProcesso(model);
	        if (!model.getTipoProcessoReports().contains(item)) {
	        	model.getTipoProcessoReports().add(item);
	        }
		}
		if (model.getTipoProcessoReports().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<TipoProcessoReferenciaLegal> getTipoProcessoReferenciaLegais(TipoProcesso model) throws SGIException {
		try {
			return dao.<TipoProcessoReferenciaLegal> runNamedQuery("TipoProcessoReferenciaLegal.findAllByTipoProcesso")
						.setParam("tipoProcesso", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<ReferenciaLegal> getReferenciaLegais(TipoProcesso model) throws SGIException {
		try {
			List<ReferenciaLegal> pairs = new ArrayList<ReferenciaLegal>();
			for (TipoProcessoReferenciaLegal item : getTipoProcessoReferenciaLegais(model)) {
				pairs.add(item.getReferenciaLegal());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteTipoProcessoReferenciaLegais(TipoProcesso model) throws SGIException {
		try {
			dao.deleteCollection(model, TipoProcessoReferenciaLegal.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getTipoProcessoReferenciaLegais().clear();
	}

	/**
	 * 
	 */
	private void insertTipoProcessoReferenciaLegais(TipoProcesso model, List<TipoProcessoReferenciaLegal> list) throws SGIException {
		deleteTipoProcessoReferenciaLegais(model);

		for (TipoProcessoReferenciaLegal item : list) {
			item.setTipoProcesso(model);
	        if (!model.getTipoProcessoReferenciaLegais().contains(item)) {
	        	model.getTipoProcessoReferenciaLegais().add(item);
	        }
		}
		if (model.getTipoProcessoReferenciaLegais().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<TipoProcessoTipoEmpreendimento> getTipoProcessoTipoEmpreendimentos(TipoProcesso model) throws SGIException {
		try {
			return dao.<TipoProcessoTipoEmpreendimento> runNamedQuery("TipoProcessoTipoEmpreendimento.findAllByTipoProcesso")
						.setParam("tipoProcesso", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<TipoEmpreendimento> getTipoEmpreendimentos(TipoProcesso model) throws SGIException {
		try {
			List<TipoEmpreendimento> pairs = new ArrayList<TipoEmpreendimento>();
			for (TipoProcessoTipoEmpreendimento item : getTipoProcessoTipoEmpreendimentos(model)) {
				pairs.add(item.getTipoEmpreendimento());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteTipoProcessoTipoEmpreendimentos(TipoProcesso model) throws SGIException {
		try {
			dao.deleteCollection(model, TipoProcessoTipoEmpreendimento.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getTipoProcessoTipoEmpreendimentos().clear();
	}

	/**
	 * 
	 */
	private void insertTipoProcessoTipoEmpreendimentos(TipoProcesso model, List<TipoProcessoTipoEmpreendimento> list) throws SGIException {
		deleteTipoProcessoTipoEmpreendientoCondicionanteGerais(model);
		deleteTipoProcessoTipoEmpreendientoDocumentos(model);
		deleteProcessoEmpreendimentoDetalhamento(model);
		deleteTipoProcessoTipoEmpreendimentos(model);

		for (TipoProcessoTipoEmpreendimento item : list) {
			item.setTipoProcesso(model);
	        if (!model.getTipoProcessoTipoEmpreendimentos().contains(item)) {
	        	model.getTipoProcessoTipoEmpreendimentos().add(item);
	        }
		}
	}
	
	private void deleteTipoProcessoTipoEmpreendientoCondicionanteGerais(TipoProcesso model) throws SGIException {
		try {
			tipoProcessoDAO.deleteTipoProcessoTipoEmpreendimentoCondicionanteGerais(model);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	private void deleteTipoProcessoTipoEmpreendientoDocumentos(TipoProcesso model) throws SGIException {
		try {
			tipoProcessoDAO.deleteTipoProcessoTipoEmpreendimentoDocumentos(model);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	private void deleteProcessoEmpreendimentoDetalhamento(TipoProcesso model) throws SGIException {
		try {
			tipoProcessoDAO.deleteProcessoEmpreendimentosDetalhamento(model);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	public void evictTipoProcessoCache(TipoProcesso model) {
		dao.getEntityManager().getEntityManagerFactory().getCache().evict(TipoProcesso.class);
		Persistence.createEntityManagerFactory("xfweb").getCache().evict(br.com.nexen.florestal.model.TipoProcesso.class);
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public TipoProcesso save(
			TipoProcesso model,
			List<TipoProcessoReport> tipoProcessoReports,
			List<TipoProcessoReferenciaLegal> tipoProcessoReferenciaLegais,
			List<TipoProcessoDocumento> tipoProcessoDocumentos,
			List<TipoProcessoTipoEmpreendimento> tipoProcessoTipoEmpreendimentos)
			throws SGIException {
		try {
			model.setCategoria(CategoriaTipoProcesso.LICENCIAMENTO_AMBIENTAL);
			
			model = super.save(model);
			
			insertTipoProcessoReports(model, tipoProcessoReports);
    	
			insertTipoProcessoReferenciaLegais(model, tipoProcessoReferenciaLegais);
    	
			insertTipoProcessoDocumentos(model, tipoProcessoDocumentos);
			
			insertTipoProcessoTipoEmpreendimentos(model, tipoProcessoTipoEmpreendimentos);
			
			evictTipoProcessoCache(model);
			
			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public TipoProcesso save(
			TipoProcesso model,
			List<TipoProcessoDocumento> tipoProcessoDocumentos) throws SGIException {
		try {
			model = super.save(model);
			
			insertTipoProcessoDocumentos(model, tipoProcessoDocumentos);
			
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
			
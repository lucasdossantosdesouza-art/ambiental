
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "TipoProcessoOutorgaBO")
@Local(ITipoProcessoOutorgaBO.class)
public class TipoProcessoOutorgaBO extends BaseBO<TipoProcessoOutorga> implements ITipoProcessoOutorgaBO {
	
	@EJB IConfiguracaoOutorgaPontoBO configuracaoOutorgaPontoBO;
	
	@EJB IConfiguracaoPontoFinalidadeBO configuracaoPontoFinalidadeBO;
	
	/**
	 * 
	 */
	@Override
	public List<ConfiguracaoUsoOutorga> getConfiguracaoUsoOutorgas(TipoProcessoOutorga model) throws SGIException {
		try {
			return dao.<ConfiguracaoUsoOutorga> runNamedQuery("ConfiguracaoUsoOutorga.findAllByTipoProcessoOutorga")
						.setParam("tipoProcessoOutorga", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	private void insertConfiguracaoUsoOutorgas(TipoProcessoOutorga model, List<ConfiguracaoUsoOutorga> list) throws SGIException {
		dao.deleteCollection(model, ConfiguracaoUsoOutorga.class);
		model.getConfiguracaoUsoOutorgas().clear();
		for (ConfiguracaoUsoOutorga item : list) {
			item.setId(null);
			item.setTipoProcessoOutorga(model);
	        if (!model.getConfiguracaoUsoOutorgas().contains(item)) {
	        	model.getConfiguracaoUsoOutorgas().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	private void insertDependeciasTipoProcessoOutorga(TipoProcessoOutorga model, List<DependenciaTipoProcessoOutorga> list) throws SGIException {
		dao.deleteCollection(model, DependenciaTipoProcessoOutorga.class);
		model.getDependenciaTipoProcessoOutorgas().clear();
		
		if(!list.isEmpty()){
			for (DependenciaTipoProcessoOutorga item : list) {
				item.setId(null);
				item.setTipoProcessoOutorga(model);
		        if (!model.getDependenciaTipoProcessoOutorgas().contains(item)) {
		        	model.getDependenciaTipoProcessoOutorgas().add(item);
		        }
			}
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<GrupoPontoOutorga> getGrupoPontoOutorgas(TipoProcessoOutorga model) throws SGIException {
		try {
			return dao.<GrupoPontoOutorga> runNamedQuery("GrupoPontoOutorga.findAllByTipoProcessoOutorga")
						.setParam("tipoProcessoOutorga", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<DependenciaTipoProcessoOutorga> getDependenciasTipoProcessoOutorga(TipoProcessoOutorga model) throws SGIException {
		try {
			return dao.<DependenciaTipoProcessoOutorga> runNamedQuery("DependenciaTipoProcessoOutorga.findAllByTipoProcessoOutorga")
						.setParam("tipoProcessoOutorga", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	private void insertGrupoPontoOutorgas(TipoProcessoOutorga model, List<GrupoPontoOutorga> list) throws SGIException {
		deleteGrupoPontoOutorgas(model);
		model.getGrupoPontoOutorgas().clear();
		
		for (GrupoPontoOutorga item : list) {
			item.setId(null);
			item.setTipoProcessoOutorga(model);
	        if (!model.getGrupoPontoOutorgas().contains(item)) {
	        	model.getGrupoPontoOutorgas().add(item);
	        }
		}
	}
	
	private void deleteGrupoPontoOutorgas(TipoProcessoOutorga model) {
		for (GrupoPontoOutorga grupo : getGrupoPontoOutorgas(model)) {
			dao.deleteCollection(grupo, ItemPontoOutorga.class);
			grupo.getItemPontoOutorgas().clear();
		}
		dao.deleteCollection(model, GrupoPontoOutorga.class);
		model.getGrupoPontoOutorgas().clear();
	}

	/**
	 * 
	 */
	@Override
	public List<TipoProcessoOutorgaDocumento> getTipoProcessoOutorgaDocumentos(TipoProcessoOutorga model) throws SGIException {
		try {
			return dao.<TipoProcessoOutorgaDocumento> runNamedQuery("TipoProcessoOutorgaDocumento.findAllByTipoProcessoOutorga")
						.setParam("tipoProcessoOutorga", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Documento> getDocumentos(TipoProcessoOutorga model) throws SGIException {
		try {
			List<Documento> pairs = new ArrayList<Documento>();
			for (TipoProcessoOutorgaDocumento item : getTipoProcessoOutorgaDocumentos(model)) {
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
	private void insertTipoProcessoOutorgaDocumentos(TipoProcessoOutorga model, List<TipoProcessoOutorgaDocumento> list) throws SGIException {
		dao.deleteCollection(model, TipoProcessoOutorgaDocumento.class);
		model.getTipoProcessoOutorgaDocumentos().clear();
		for (TipoProcessoOutorgaDocumento item : list) {
			item.setId(null);
			item.setTipoProcessoOutorga(model);
	        if (!model.getTipoProcessoOutorgaDocumentos().contains(item)) {
	        	model.getTipoProcessoOutorgaDocumentos().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<ConfiguracaoOutorgaPonto> getConfiguracaoOutorgaPontos(TipoProcessoOutorga model) throws SGIException {
		try {
			return dao.<ConfiguracaoOutorgaPonto> runNamedQuery("ConfiguracaoOutorgaPonto.findAllByTipoProcessoOutorga")
						.setParam("tipoProcessoOutorga", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<TipoProcessoCondicionanteGeralOutorga> getTipoProcessoCondicionanteGeralOutorgas(TipoProcessoOutorga model) throws SGIException {
		try {
			return dao.<TipoProcessoCondicionanteGeralOutorga> runNamedQuery("TipoProcessoCondicionanteGeralOutorga.findAllByTipoProcessoOutorga")
						.setParam("tipoProcessoOutorga", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<TipoPontoInterferencia> getTipoPontoInterferencias(TipoProcessoOutorga model) throws SGIException {
		try {
			List<TipoPontoInterferencia> pairs = new ArrayList<TipoPontoInterferencia>();
			for (ConfiguracaoOutorgaPonto item : getConfiguracaoOutorgaPontos(model)) {
				pairs.add(item.getTipoPontoInterferencia());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void insertTipoProcessoCondicionanteGeralOutorgas(TipoProcessoOutorga model, List<TipoProcessoCondicionanteGeralOutorga> list) throws SGIException {
		dao.deleteCollection(model, TipoProcessoCondicionanteGeralOutorga.class);
		model.getTipoProcessoCondicionanteGeralOutorgas().clear();
		for (TipoProcessoCondicionanteGeralOutorga item : list) {
			item.setId(null);
			item.setTipoProcessoOutorga(model);
	        if (!model.getTipoProcessoCondicionanteGeralOutorgas().contains(item)) {
	        	model.getTipoProcessoCondicionanteGeralOutorgas().add(item);
	        }
		}
	}

	/**
	 * 
	 */
	private void insertConfiguracaoOutorgaPontos(TipoProcessoOutorga model, List<ConfiguracaoOutorgaPonto> list) throws SGIException {
		deleteConfiguracaoOutorgaPontos(model);
		model.getConfiguracaoOutorgaPontos().clear();
		for (ConfiguracaoOutorgaPonto item : list) {
			item.setId(null);
			item.setTipoProcessoOutorga(model);
	        if (!model.getConfiguracaoOutorgaPontos().contains(item)) {
	        	model.getConfiguracaoOutorgaPontos().add(item);
	        }
		}
		if (model.getConfiguracaoOutorgaPontos().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	private void deleteConfiguracaoOutorgaPontos(TipoProcessoOutorga model) {
		for (ConfiguracaoOutorgaPonto configuracaoOutorgaPonto : getConfiguracaoOutorgaPontos(model)) {

			for (ConfiguracaoPontoFinalidade configuracaoPontoFinalidade : configuracaoOutorgaPonto.getConfiguracaoPontoFinalidades()) {
				dao.deleteCollection(configuracaoPontoFinalidade, PontoFinalidadeDocumento.class);
				configuracaoPontoFinalidade.getPontoFinalidadeDocumentos().clear();
			}
			
			dao.deleteCollection(configuracaoOutorgaPonto, ConfiguracaoPontoFinalidade.class);
			configuracaoOutorgaPonto.getConfiguracaoPontoFinalidades().clear();
			
			dao.deleteCollection(configuracaoOutorgaPonto, OutorgaPontoDocumento.class);
			configuracaoOutorgaPonto.getOutorgaPontoDocumentos().clear();
		}

		dao.deleteCollection(model, ConfiguracaoOutorgaPonto.class);
		model.getConfiguracaoOutorgaPontos().clear();

	}

	/**
	 * 
	 */
	@Audited
	@Override
	public TipoProcessoOutorga save(TipoProcessoOutorga model, 
		List<ConfiguracaoUsoOutorga> configuracaoUsoOutorgas,
		List<GrupoPontoOutorga> grupoPontoOutorgas,
		List<TipoProcessoOutorgaDocumento> tipoProcessoOutorgaDocumentos,
		List<ConfiguracaoOutorgaPonto> configuracaoOutorgaPontos,
		List<DependenciaTipoProcessoOutorga> dependenciasTipoProcessoOutorga,
		List<TipoProcessoCondicionanteGeralOutorga> listTipoProcessoCondicionanteGeralOutorga) throws SGIException {
		try {
			
			model.setCategoria(CategoriaProcessoAdministrativo.OUTORGA);
			
			model = super.save(model);
			
			insertConfiguracaoOutorgaPontos(model, configuracaoOutorgaPontos);
			
			insertGrupoPontoOutorgas(model, grupoPontoOutorgas);
	    	
			insertTipoProcessoOutorgaDocumentos(model, tipoProcessoOutorgaDocumentos);
    	
			insertConfiguracaoUsoOutorgas(model, configuracaoUsoOutorgas);
			
			insertDependeciasTipoProcessoOutorga(model, dependenciasTipoProcessoOutorga);
			
			insertTipoProcessoCondicionanteGeralOutorgas(model, listTipoProcessoCondicionanteGeralOutorga);
			
			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public boolean tipoProcessoPossuiDependencia(TipoProcessoAdministrativo tipoProcesso){
		TipoProcessoOutorga tipoProcessoOutorga = (TipoProcessoOutorga) tipoProcesso;

		return tipoProcessoOutorga.getDependenciaTipoProcessoOutorgas() != null
				&& !tipoProcessoOutorga.getDependenciaTipoProcessoOutorgas().isEmpty();
	}

	@Override
	public TipoProcessoOutorga findTipoProcessoBySigla(String sigla) throws SGIException {
		try {
			return dao.<TipoProcessoOutorga> runNamedQuery("TipoProcessoOutorga.findBySigla")
					.setParam("sigla", sigla)
					.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public TipoProcessoOutorga findTipoProcessoTransferenciaOutorga() throws SGIException {
		return findTipoProcessoBySigla("TRANSF");
	}

}

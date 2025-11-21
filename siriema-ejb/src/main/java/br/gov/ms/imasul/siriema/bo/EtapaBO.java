
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.collections.CollectionUtils;

/**
 *
 */
@Default
@Stateless(name = "EtapaBO")
@Local(IEtapaBO.class)
public class EtapaBO extends BaseBO<Etapa> implements IEtapaBO {
	
	/**
	 * 
	 */
	@Override
	public List<Transicao> getTransicoes(Etapa model) throws SGIException {
		try {
			return dao.<Transicao> runNamedQuery("Transicao.findAllByEtapa")
						.setParam("etapa", model).getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	/**
	 * 
	 */
	@Override
	public List<Etapa> getProximaEtapa(Etapa model) throws SGIException {
		try {
			return dao.<Etapa> runNamedQuery("Etapa.findNextEtapa")
					.setParam("etapa", model).getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Etapa> getEtapas(Etapa model) throws SGIException {
		try {
			List<Etapa> pairs = new ArrayList<Etapa>();
			for (Transicao item : getTransicoes(model)) {
				pairs.add(item.getProximaEtapa());
			}
			return pairs;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	private void deleteTransicoes(Etapa model) throws SGIException {
		try {
			dao.deleteCollection(model, Transicao.class);
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
		model.getTransicoes().clear();
	}

	/**
	 * 
	 */
	private void insertTransicoes(Etapa model, List<Transicao> list) throws SGIException {
		deleteTransicoes(model);

		for (Transicao item : list) {
			item.setEtapaAnterior(model);
	        if (!model.getTransicoes().contains(item)) {
	        	model.getTransicoes().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<EtapaEvento> getEtapaEventos(Etapa model) throws SGIException {
		try {
			return dao.<EtapaEvento> runNamedQuery("EtapaEvento.findAllByEtapa")
						.setParam("etapa", model).getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Evento> getEventos(Etapa model) throws SGIException {
		try {
			List<Evento> pairs = new ArrayList<Evento>();
			for (EtapaEvento item : getEtapaEventos(model)) {
				pairs.add(item.getEvento());
			}
			return pairs;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	private void deleteEtapaEventos(Etapa model) throws SGIException {
		try {
			dao.deleteCollection(model, EtapaEvento.class);
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
		model.getEtapaEventos().clear();
	}

	/**
	 * 
	 */
	private void insertEtapaEventos(Etapa model, List<EtapaEvento> list) throws SGIException {
		deleteEtapaEventos(model);

		for (EtapaEvento item : list) {
			item.setEtapa(model);
	        if (!model.getEtapaEventos().contains(item)) {
	        	model.getEtapaEventos().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<EtapaCentroInformacao> getEtapaCentroInformacoes(Etapa model) throws SGIException {
		try {
			return dao.<EtapaCentroInformacao> runNamedQuery("EtapaCentroInformacao.findAllByEtapa")
						.setParam("etapa", model).getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * 
	 */
	@Override
	public List<CentroInformacao> getCentroInformacoes(Etapa model) throws SGIException {
		try {
			List<CentroInformacao> pairs = new ArrayList<CentroInformacao>();
			for (EtapaCentroInformacao item : getEtapaCentroInformacoes(model)) {
				pairs.add(item.getCentroInformacao());
			}
			return pairs;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	private void deleteEtapaCentroInformacoes(Etapa model) throws SGIException {
		try {
			dao.deleteCollection(model, EtapaCentroInformacao.class);
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
		model.getEtapaCentroInformacoes().clear();
	}

	/**
	 * 
	 */
	private void insertEtapaCentroInformacoes(Etapa model, List<EtapaCentroInformacao> list) throws SGIException {
		deleteEtapaCentroInformacoes(model);

		for (EtapaCentroInformacao item : list) {
			item.setEtapa(model);
	        if (!model.getEtapaCentroInformacoes().contains(item)) {
	        	model.getEtapaCentroInformacoes().add(item);
	        }
		}
		if (model.getEtapaCentroInformacoes().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public Etapa save(Etapa model, 
		List<Transicao> transicoes,
		List<EtapaEvento> etapaEventos,
		List<EtapaCentroInformacao> etapaCentroInformacoes) throws SGIException {
		try {
			model = super.save(model);
			
			insertTransicoes(model, transicoes);
    	
			insertEtapaEventos(model, etapaEventos);
    	
			insertEtapaCentroInformacoes(model, etapaCentroInformacoes);
    	
			return model;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	public List<Transicao> findAllEtapasByEtapaAndFluxo(Etapa model, Fluxo fluxo)
			throws SGIException {
		try {
			return dao.<Transicao> runNamedQuery("Transicao.findAllEtapasByEtapaAndFluxo")
						.setParam("etapa", model)
						.setParam("fluxo", fluxo)
						.getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public List<Etapa> getEtapasParaEncaminhamento(Etapa model, Fluxo fluxo)
			throws SGIException {
		try {
			List<Etapa> etapas = new ArrayList<Etapa>();
			for(Transicao transicao: findAllEtapasByEtapaAndFluxo(model, fluxo)){
				Etapa etapa = transicao.getProximaEtapa();
				if(etapa.getFluxo().equals(fluxo)){
					etapas.add(etapa);
				}
			}
			return etapas;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public List<Etapa> findEtapasByFluxos(List<Fluxo> fluxos) throws SGIException{
		List<Etapa> listEtapas = new ArrayList<Etapa>();
		Map<String, Object> filters = new HashMap<String, Object>();
		
		for(Fluxo f : fluxos) {
			filters.clear();
			filters.put("fluxo", f);
			
			listEtapas.addAll(dao.findAllByFilter(Etapa.class, filters, new DefaultSorting(), new DefaultPaging()));
		}
		
		return listEtapas;
	}
	
	@Override
	public void deleteEtapa(Etapa etapa){
		try{
		
			dao.createQuery("Delete From Transicao tr Where tr.etapaAnterior = :etapaAnterior").setParameter("etapaAnterior", etapa).executeUpdate();
			
			dao.createQuery("Delete From Transicao tr Where tr.proximaEtapa = :proximaEtapa").setParameter("proximaEtapa", etapa).executeUpdate();
			
			//dao.createQuery("Delete From ValorParametro vp Where vp.etapa = :etapa").setParameter("etapa", etapa).executeUpdate();
			
			dao.createQuery("Delete From EtapaEvento ev Where ev.etapa = :etapa").setParameter("etapa", etapa).executeUpdate();
			
			dao.createQuery("Delete From EtapaCentroInformacao ec Where ec.etapa = :etapa ").setParameter("etapa", etapa).executeUpdate();
			
			dao.delete(etapa);
		} catch (SGIException e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		} 
	}
	
	@Override
	public List<Etapa> findAllByTipoProcesso(TipoProcessoAdministrativo tipoProcessoAdministrativo) throws SGIException {
		try {
			return dao.<Etapa> runNamedQuery("Etapa.findAllByTipoProcesso")
						.setParam("tipoProcesso", tipoProcessoAdministrativo).getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public Etapa findEtapaAnaliseTecnica() throws SGIException {
		try {
			return dao.<Etapa>runNamedQuery("Etapa.findEtapaAnaliseTecnica")
					.setFirstResult(0)
					.setMaxResults(1)
					.getSingleResult();
		} catch (Exception e){
			throw new SGIErrorException(e.getMessage());
		}

	}



	@Override
	public EtapaCentroInformacao findEtapaCentroInformacaoByEtapaValidGerAndFluxoOutorga() throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("nome", "Validação Gerencial");
			filters.put("fluxo.nome", "Analise de Processo de Outorga");
			List<Etapa> etapas = findFiltered(Etapa.class, filters);
			if (!etapas.isEmpty()) {
				Etapa etapaValidacaoGerencial = etapas.get(0);
				if (etapaValidacaoGerencial != null) {
					return dao.<EtapaCentroInformacao> runNamedQuery("EtapaCentroInformacao.findByEtapaAndFluxo")
							.setParam("etapa", etapaValidacaoGerencial)
							.setParam("fluxo", etapaValidacaoGerencial.getFluxo())
							.getSingleResult();
				}
			}
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
		return null;
	}

	public List<Etapa> findEtapasByNome(String nome) throws SGIException {
		try {
			return dao.<Etapa>runNamedQuery("Etapa.findEtapasByNome")
					.setParam("nome", nome)
					.getResultList();
		} catch (Exception e){
			throw new SGIErrorException(e.getMessage());
		}
	}

	public Etapa findEtapaByNomeAndFluxo(String nome, Integer idFluxo) throws SGIException {
		try {
			List<Etapa> etapas = dao.<Etapa>runNamedQuery("Etapa.findEtapasByNomeAndFluxo")
					.setParam("nome", nome)
					.setParam("idFluxo", idFluxo)
					.getResultList();
			if(CollectionUtils.isNotEmpty(etapas)){
				return etapas.get(0);
			}
			return null;
		} catch (Exception e){
			throw new SGIErrorException(e.getMessage());
		}
	}
}
			
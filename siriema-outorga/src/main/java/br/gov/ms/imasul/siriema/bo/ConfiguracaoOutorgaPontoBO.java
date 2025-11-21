
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoOutorgaPonto;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoPontoFinalidade;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.OutorgaPontoDocumento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "ConfiguracaoOutorgaPontoBO")
@Local(IConfiguracaoOutorgaPontoBO.class)
public class ConfiguracaoOutorgaPontoBO extends BaseBO<ConfiguracaoOutorgaPonto> implements IConfiguracaoOutorgaPontoBO {
	
	/**
	 * 
	 */
	@Override
	public List<OutorgaPontoDocumento> getOutorgaPontoDocumentos(ConfiguracaoOutorgaPonto model) throws SGIException {
		try {
			return dao.<OutorgaPontoDocumento> runNamedQuery("OutorgaPontoDocumento.findAllByConfiguracaoOutorgaPonto")
						.setParam("configuracaoOutorgaPonto", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Documento> getDocumentos(ConfiguracaoOutorgaPonto model) throws SGIException {
		try {
			List<Documento> pairs = new ArrayList<Documento>();
			for (OutorgaPontoDocumento item : getOutorgaPontoDocumentos(model)) {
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
	private void deleteOutorgaPontoDocumentos(ConfiguracaoOutorgaPonto model) throws SGIException {
		try {
			dao.deleteCollection(model, OutorgaPontoDocumento.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getOutorgaPontoDocumentos().clear();
	}

	/**
	 * 
	 */
	private void insertOutorgaPontoDocumentos(ConfiguracaoOutorgaPonto model, List<OutorgaPontoDocumento> list) throws SGIException {
		deleteOutorgaPontoDocumentos(model);

		for (OutorgaPontoDocumento item : list) {
			item.setConfiguracaoOutorgaPonto(model);
	        if (!model.getOutorgaPontoDocumentos().contains(item)) {
	        	model.getOutorgaPontoDocumentos().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<ConfiguracaoPontoFinalidade> getConfiguracaoPontoFinalidades(ConfiguracaoOutorgaPonto model) throws SGIException {
		try {
			return dao.<ConfiguracaoPontoFinalidade> runNamedQuery("ConfiguracaoPontoFinalidade.findAllByConfiguracaoOutorgaPonto")
						.setParam("configuracaoOutorgaPonto", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<TipoFinalidadeUso> getTipoFinalidadeUsos(ConfiguracaoOutorgaPonto model) throws SGIException {
		try {
			List<TipoFinalidadeUso> pairs = new ArrayList<TipoFinalidadeUso>();
			for (ConfiguracaoPontoFinalidade item : getConfiguracaoPontoFinalidades(model)) {
				pairs.add(item.getTipoFinalidadeUso());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteConfiguracaoPontoFinalidades(ConfiguracaoOutorgaPonto model) throws SGIException {
		try {
			dao.deleteCollection(model, ConfiguracaoPontoFinalidade.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getConfiguracaoPontoFinalidades().clear();
	}

	/**
	 * 
	 */
	private void insertConfiguracaoPontoFinalidades(ConfiguracaoOutorgaPonto model, List<ConfiguracaoPontoFinalidade> list) throws SGIException {
		deleteConfiguracaoPontoFinalidades(model);

		for (ConfiguracaoPontoFinalidade item : list) {
			item.setConfiguracaoOutorgaPonto(model);
	        if (!model.getConfiguracaoPontoFinalidades().contains(item)) {
	        	model.getConfiguracaoPontoFinalidades().add(item);
	        }
		}
		if (model.getConfiguracaoPontoFinalidades().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public ConfiguracaoOutorgaPonto save(ConfiguracaoOutorgaPonto model,
		List<ConfiguracaoPontoFinalidade> configuracaoPontoFinalidades) throws SGIException {
		try {
			model = super.save(model);
		
			insertConfiguracaoPontoFinalidades(model, configuracaoPontoFinalidades);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	
	@Audited
	@Override
	public ConfiguracaoOutorgaPonto save(ConfiguracaoOutorgaPonto model, 
		List<OutorgaPontoDocumento> outorgaPontoDocumentos,
		List<ConfiguracaoPontoFinalidade> configuracaoPontoFinalidades) throws SGIException {
		try {
			model = super.save(model);
			
			insertOutorgaPontoDocumentos(model, outorgaPontoDocumentos);
    	
			insertConfiguracaoPontoFinalidades(model, configuracaoPontoFinalidades);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	@Override
	public void addTipoFinalidadeUsoInListConfiguracaoPontoFinalidade(ConfiguracaoOutorgaPonto model, List<TipoFinalidadeUso> tipoFinalidadeUsoDualList, List<ConfiguracaoPontoFinalidade> listConfiguracaoPontoFinalidade) {
		model.getConfiguracaoPontoFinalidades().clear();
		Iterator<ConfiguracaoPontoFinalidade> iterator = listConfiguracaoPontoFinalidade.iterator();
		while (iterator.hasNext()) {
			ConfiguracaoPontoFinalidade cpf = iterator.next();
			if(cpf.getConfiguracaoOutorgaPonto().equals(model) && !tipoFinalidadeUsoDualList.contains(cpf.getTipoFinalidadeUso())){
				iterator.remove();
			}
		}
		
		for(TipoFinalidadeUso tipoFinalidadeUso: tipoFinalidadeUsoDualList){ 
			boolean temFinalidade = false; 
			for(ConfiguracaoPontoFinalidade configuracaoPontoFinalidade: listConfiguracaoPontoFinalidade){ 
				if(configuracaoPontoFinalidade.getConfiguracaoOutorgaPonto().equals(model) && tipoFinalidadeUso.equals(configuracaoPontoFinalidade.getTipoFinalidadeUso())){ 
					temFinalidade = true; 
					break; 
				} 
			} 
			if (!temFinalidade) { 
				ConfiguracaoPontoFinalidade configuracaoPontoFinalidade = new ConfiguracaoPontoFinalidade(); 

				configuracaoPontoFinalidade.setConfiguracaoOutorgaPonto(model); 
				configuracaoPontoFinalidade.setTipoFinalidadeUso(tipoFinalidadeUso); 
				listConfiguracaoPontoFinalidade.add(configuracaoPontoFinalidade); 
				configuracaoPontoFinalidade = new ConfiguracaoPontoFinalidade(); 
			} 
		}
		
		for (ConfiguracaoPontoFinalidade configuracaoPontoFinalidade : listConfiguracaoPontoFinalidade) {
			if(configuracaoPontoFinalidade.getConfiguracaoOutorgaPonto().equals(model)){
				model.getConfiguracaoPontoFinalidades().add(configuracaoPontoFinalidade);
			}
		}
	}
	
	@Override
	public List<TipoFinalidadeUso> copyListTipoFinalidadeUsoFromConfiguracaoOutorgaPonto(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto, List<ConfiguracaoPontoFinalidade> listConfiguracaoPontoFinalidade) {
		List<TipoFinalidadeUso> listTempFinalidadeUso = new ArrayList<>();

		List<ConfiguracaoPontoFinalidade> configuracaoOutorgaPontos = configuracaoOutorgaPonto.getConfiguracaoPontoFinalidades();
		for (ConfiguracaoPontoFinalidade cpf : configuracaoOutorgaPontos) {
			listTempFinalidadeUso.add(cpf.getTipoFinalidadeUso());
		}

		return listTempFinalidadeUso;
	}
	
}
			
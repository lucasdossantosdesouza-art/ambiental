
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.entity.ConfiguracaoPontoFinalidade;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.PontoFinalidadeDocumento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "ConfiguracaoPontoFinalidadeBO")
@Local(IConfiguracaoPontoFinalidadeBO.class)
public class ConfiguracaoPontoFinalidadeBO extends BaseBO<ConfiguracaoPontoFinalidade> implements IConfiguracaoPontoFinalidadeBO {
	
	/**
	 * 
	 */
	@Override
	public List<PontoFinalidadeDocumento> getPontoFinalidadeDocumentos(ConfiguracaoPontoFinalidade model) throws SGIException {
		try {
			return dao.<PontoFinalidadeDocumento> runNamedQuery("PontoFinalidadeDocumento.findAllByConfiguracaoPontoFinalidade")
						.setParam("configuracaoPontoFinalidade", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Documento> getDocumentos(ConfiguracaoPontoFinalidade model) throws SGIException {
		try {
			List<Documento> pairs = new ArrayList<Documento>();
			for (PontoFinalidadeDocumento item : getPontoFinalidadeDocumentos(model)) {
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
	private void deletePontoFinalidadeDocumentos(ConfiguracaoPontoFinalidade model) throws SGIException {
		try {
			dao.deleteCollection(model, PontoFinalidadeDocumento.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getPontoFinalidadeDocumentos().clear();
	}

	/**
	 * 
	 */
	private void insertPontoFinalidadeDocumentos(ConfiguracaoPontoFinalidade model, List<PontoFinalidadeDocumento> list) throws SGIException {
		deletePontoFinalidadeDocumentos(model);

		for (PontoFinalidadeDocumento item : list) {
			item.setConfiguracaoPontoFinalidade(model);
	        if (!model.getPontoFinalidadeDocumentos().contains(item)) {
	        	model.getPontoFinalidadeDocumentos().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public ConfiguracaoPontoFinalidade save(ConfiguracaoPontoFinalidade model, 
		List<PontoFinalidadeDocumento> pontoFinalidadeDocumentos) throws SGIException {
		try {
			model = super.save(model);
			
			insertPontoFinalidadeDocumentos(model, pontoFinalidadeDocumentos);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
}
			
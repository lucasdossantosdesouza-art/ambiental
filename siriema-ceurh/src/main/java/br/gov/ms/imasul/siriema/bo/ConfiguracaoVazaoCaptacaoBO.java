
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoVazaoCaptacao;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoVazaoCaptacaoMesesAno;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "ConfiguracaoVazaoCaptacaoBO")
@Local(IConfiguracaoVazaoCaptacaoBO.class)
public class ConfiguracaoVazaoCaptacaoBO extends BaseBO<ConfiguracaoVazaoCaptacao> implements IConfiguracaoVazaoCaptacaoBO {

	
	/**
	 * 
	 */
	@Override
	public List<ConfiguracaoVazaoCaptacaoMesesAno> getConfiguracaoVazaoCaptacaoMesesAnos(ConfiguracaoVazaoCaptacao model) throws SGIException {
		try {
			return dao.<ConfiguracaoVazaoCaptacaoMesesAno> runNamedQuery("ConfiguracaoVazaoCaptacaoMesesAno.findAllByConfiguracaoVazaoCaptacao")
						.setParam("configuracaoVazaoCaptacao", model).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * 
	 */
	@Override
	public void deleteConfiguracaoVazaoCaptacaoMesesAnos(ConfiguracaoVazaoCaptacao model) throws SGIException {
		try {
			dao.deleteCollection(model, ConfiguracaoVazaoCaptacaoMesesAno.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
		model.getConfiguracaoVazaoCaptacaoMesesAnos().clear();
	}
	
	/**
	 * 
	 */
	@Override
	public List<ConfiguracaoVazaoCaptacao> deleteConfiguracaoVazaoCaptacaoMesesAnos(List<ConfiguracaoVazaoCaptacao> list) throws SGIException {
		try {
			for(ConfiguracaoVazaoCaptacao cvc : list){
				cvc.getConfiguracaoVazaoCaptacaoMesesAnos().clear();
				dao.deleteCollection(cvc, ConfiguracaoVazaoCaptacaoMesesAno.class);
			}
			
			return list;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Audited
	@Override
	public List<ConfiguracaoVazaoCaptacao> save(List<ConfiguracaoVazaoCaptacao> list){
		List<ConfiguracaoVazaoCaptacao> listConfiguracaoVazaoCaptacao = new ArrayList<ConfiguracaoVazaoCaptacao>();
		try {
			for(ConfiguracaoVazaoCaptacao obj : list){
				listConfiguracaoVazaoCaptacao.add(super.save(obj));
			}

			return listConfiguracaoVazaoCaptacao;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<MesesAno> getMesesAno(ConfiguracaoVazaoCaptacao model){
		try {
			List<MesesAno> mesesAnos = new ArrayList<MesesAno>();
			for (ConfiguracaoVazaoCaptacaoMesesAno captacaoMesesAno : getConfiguracaoVazaoCaptacaoMesesAnos(model)) {
				mesesAnos.add(captacaoMesesAno.getMesesAno());
			}
			return mesesAnos;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
}
			
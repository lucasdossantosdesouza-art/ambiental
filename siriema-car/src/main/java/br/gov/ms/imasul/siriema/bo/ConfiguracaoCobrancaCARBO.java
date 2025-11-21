
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoCobrancaCAR;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.enterprise.inject.Default;
import javax.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;

/**
 *
 */
@Default
@Stateless(name = "ConfiguracaoCobrancaCARBO")
@Local(IConfiguracaoCobrancaCARBO.class)
public class ConfiguracaoCobrancaCARBO extends BaseBO<ConfiguracaoCobrancaCAR> implements IConfiguracaoCobrancaCARBO {

	@Override
	public ConfiguracaoCobrancaCAR findByModulosFiscaisCAR(Double modulosFiscais) throws SGIException {
		try {
			return dao.<ConfiguracaoCobrancaCAR> runNamedQuery("ConfiguracaoCobrancaCAR.findByIntervalo")
						.setParam("modulosFiscais", modulosFiscais).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public ConfiguracaoCobrancaCAR save(ConfiguracaoCobrancaCAR model) throws SGIException {
		try {
			validaSaveConfiguracaoCobrancaCAR(model);
			model = super.save(model);
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	private void validaSaveConfiguracaoCobrancaCAR(ConfiguracaoCobrancaCAR model) throws SGIException{
		try {
			if(findAllPorFaixaDeModulosFiscais(model).size() > 0){
				throw new SGIErrorException("A faixa de valores para módulos fiscais informada já está cadastrada," +
						" favor informar uma nova faixa de valores.");
			}
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	public List<ConfiguracaoCobrancaCAR> findAllPorFaixaDeModulosFiscais(ConfiguracaoCobrancaCAR model){
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT c FROM ConfiguracaoCobrancaCAR c WHERE");
		
		List<String> criteria = new ArrayList<>();
		if(model.getQuantidadeMinModulosFiscais() != null && model.getQuantidadeMaxModulosFiscais() == null){
			criteria.add(" ((c.quantidadeMaxModulosFiscais is null)");
			criteria.add(" OR (:quantidadeMinModulosFiscais between c.quantidadeMinModulosFiscais and c.quantidadeMaxModulosFiscais)");
			criteria.add(" OR (c.quantidadeMinModulosFiscais >= :quantidadeMinModulosFiscais))");
		} else if(model.getQuantidadeMaxModulosFiscais() != null && model.getQuantidadeMinModulosFiscais() == null){
			criteria.add(" ((c.quantidadeMinModulosFiscais is null)");
			criteria.add(" OR (:quantidadeMaxModulosFiscais between c.quantidadeMinModulosFiscais and c.quantidadeMaxModulosFiscais)");
			criteria.add(" OR (c.quantidadeMaxModulosFiscais <= :quantidadeMaxModulosFiscais))");
		} else {
			criteria.add(" ((c.quantidadeMinModulosFiscais <= :quantidadeMinModulosFiscais");
			criteria.add(" AND c.quantidadeMaxModulosFiscais >= :quantidadeMinModulosFiscais)");
			criteria.add("  OR (c.quantidadeMinModulosFiscais <= :quantidadeMaxModulosFiscais");
			criteria.add(" AND c.quantidadeMaxModulosFiscais >= :quantidadeMaxModulosFiscais)");
			
			criteria.add(" OR (c.quantidadeMaxModulosFiscais is null");
			criteria.add(" AND c.quantidadeMinModulosFiscais <= :quantidadeMaxModulosFiscais)");
			criteria.add(" OR (c.quantidadeMinModulosFiscais is null");
			criteria.add(" AND c.quantidadeMaxModulosFiscais >= :quantidadeMinModulosFiscais))");
		}
		
		if(model.isPersistent()){
			criteria.add(" AND c.id <> " + model.getId());
		}
		
		for(String linha : criteria){
			sql.append(linha);
		}
		
		TypedQuery<ConfiguracaoCobrancaCAR> query = dao.createQuery(sql.toString(), ConfiguracaoCobrancaCAR.class, new DefaultPaging());
		if(model.getQuantidadeMinModulosFiscais() != null)
			query.setParameter("quantidadeMinModulosFiscais", model.getQuantidadeMinModulosFiscais());
		if(model.getQuantidadeMaxModulosFiscais() != null)
			query.setParameter("quantidadeMaxModulosFiscais", model.getQuantidadeMaxModulosFiscais());
		
		return query.getResultList();
		
	}
}
			
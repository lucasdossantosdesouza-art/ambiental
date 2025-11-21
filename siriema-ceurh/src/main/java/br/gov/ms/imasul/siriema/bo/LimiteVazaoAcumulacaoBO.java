/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import br.gov.ms.imasul.siriema.domain.FonteCaptacaoSubterranea;
import br.gov.ms.imasul.siriema.domain.FormaCaptacao;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.LimiteVazaoAcumulacao;
import br.gov.ms.imasul.siriema.entity.LimiteVazaoAcumulacaoFormaCaptacao;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 * @author helton
 *
 */
@Local(ILimiteVazaoAcumulacaoBO.class)
@Stateless(name="LimiteVazaoAcumulacaoBO")
public class LimiteVazaoAcumulacaoBO extends BaseBO<LimiteVazaoAcumulacao> implements ILimiteVazaoAcumulacaoBO {
	
	@Override
	public void validacaoTipoCaptacaoSubterranea(LimiteVazaoAcumulacao model) throws SGIException{
		
		if (model.getFonteCaptacao() == null) {
			throw new SGIErrorException(
					"Fonte de Captacão - Preenchimento obrigatório.");
		}
		if (model.getLimiteVazao() == null) {
			throw new SGIErrorException(
					"Limite de Vazão - Preenchimento obrigatório.");
		}
		if (model.getUnidadeMedidaLimiteVazao() == null) {
			throw new SGIErrorException(
					"Unidade de medida do limite de vazão - Preenchimento obrigatório.");
		}
		if (model.getRegimeBombeamento() == null) {
				throw new SGIErrorException(
						"Regime de Bombeamento - Preenchimento obrigatório.");
		}
	}
	
	@Override
	public void validacaoTipoCaptacaoSuperficial(LimiteVazaoAcumulacao model) throws SGIException{
		
		if (model.getLimiteVazao() == null) {
			throw new SGIErrorException(
					"Limite de Vazão - Preenchimento obrigatório.");
		}
		if (model.getUnidadeMedidaLimiteVazao() == null) {
			throw new SGIErrorException(
					"Unidade de medida do limite de vazão - Preenchimento obrigatório.");
		}
		if (model.getRegimeBombeamento() == null) {
			throw new SGIErrorException(
					"Regime de Bombeamento - Preenchimento obrigatório.");
		}
	}
	
	@Override
	public void validacaoTipoLancamento(LimiteVazaoAcumulacao model) throws SGIException{
		if (model.getLimiteVazao() == null) {
			throw new SGIErrorException(
					"Limite de Vazão - Preenchimento obrigatório.");
		}
		if (model.getUnidadeMedidaLimiteVazao() == null) {
			throw new SGIErrorException(
					"Unidade de medida do limite de vazão - Preenchimento obrigatório.");
		}
		if (model.getRegimeBombeamento() == null) {
			throw new SGIErrorException(
					"Regime de Bombeamento - Preenchimento obrigatório.");
		}
	}
	
	@Override
	public void validacaoTipoBarramento(LimiteVazaoAcumulacao model) throws SGIException{
		if (model.getLimiteAcumulacao() == null) {
			throw new SGIErrorException(
					"Limite de Acumulação - Preenchimento obrigatório.");
		}
	}
	
	public boolean existeDuplicidade(LimiteVazaoAcumulacao model,List<LimiteVazaoAcumulacaoFormaCaptacao> lisAcumulacaoFormaCaptacaos) throws SGIException{
		try{
			String sql = "Select o From LimiteVazaoAcumulacao o Where o.tipoPontoInterferencia = :tipoPontoInterferencia And o.corpoDagua = :corpoDagua";

			//instanciar a lista da associacao
			List<LimiteVazaoAcumulacaoFormaCaptacao> limiteVazaoFormaCaptacoes = lisAcumulacaoFormaCaptacaos;
			
			EnumSet<FormaCaptacao> formasCaptacao = null;
			if (model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.CAPTACAOSUPERFICIAL)) {
				sql += " And EXISTS(Select l From LimiteVazaoAcumulacaoFormaCaptacao l Where l.limiteVazaoAcumulacao = o and l.formaCaptacao IN :formasCaptacao)";
				// iterar na lista
				for (int j = 0; j < limiteVazaoFormaCaptacoes.size(); j++) {
					if(j == 0){
						formasCaptacao = EnumSet.of(limiteVazaoFormaCaptacoes.get(j).getFormaCaptacao());
					} else {
						formasCaptacao.add(limiteVazaoFormaCaptacoes.get(j).getFormaCaptacao());
					}
					
				}
			}
			if (model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)) {
				sql += " And o.fonteCaptacao = :fonteCaptacao ";
				
				if(model.getFonteCaptacao().equals(FonteCaptacaoSubterranea.NASCENTE)){
					sql += " And EXISTS (Select l From LimiteVazaoAcumulacaoFormaCaptacao l Where l.limiteVazaoAcumulacao = o and l.formaCaptacao IN :formasCaptacao)";
				
					for (int j = 0; j < limiteVazaoFormaCaptacoes.size(); j++) {
						if(j == 0){
							formasCaptacao = EnumSet.of(limiteVazaoFormaCaptacoes.get(j).getFormaCaptacao());
						} else {
							formasCaptacao.add(limiteVazaoFormaCaptacoes.get(j).getFormaCaptacao());
						}
						
					}
				}
			}
			if (model.isPersistent()) {
				sql += " And o.id <> " + model.getId();
			}
		
			BaseQuery<LimiteVazaoAcumulacao> query = dao.<LimiteVazaoAcumulacao> runQuery(sql);
			query.setParam("tipoPontoInterferencia", model.getTipoPontoInterferencia());
			query.setParam("corpoDagua", model.getCorpoDagua());

			if (model.getTipoPontoInterferencia().equals(
					TipoPontoInterferencia.CAPTACAOSUPERFICIAL)) {
				query.setParam("formasCaptacao", formasCaptacao);
			}
			if (model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.CAPTACAOSUBTERRANEA)) {
				query.setParam("fonteCaptacao", model.getFonteCaptacao());
				if(model.getFonteCaptacao().equals(FonteCaptacaoSubterranea.NASCENTE))
					query.setParam("formasCaptacao", formasCaptacao);
			}
			
			List<LimiteVazaoAcumulacao> list = query.getResultList();

			return !list.isEmpty();
			
		} catch(Exception e){
			e.printStackTrace();
			throw new SGIException(
					"Não foi possível consultar Limites Vazão/Acumulação", Level.INFO);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<LimiteVazaoAcumulacaoFormaCaptacao> getLimiteVazaoAcumulacaoFormaCaptacoes(LimiteVazaoAcumulacao model) throws SGIException {
		try {
			return dao.<LimiteVazaoAcumulacaoFormaCaptacao> runNamedQuery("LimiteVazaoAcumulacaoFormaCaptacao.findAllByLimiteVazaoAcumulacao")
						.setParam("limiteVazaoAcumulacao", model).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<FormaCaptacao> getFormaCaptacoes(LimiteVazaoAcumulacao model) throws SGIException {
		try {
			List<FormaCaptacao> formas = new ArrayList<FormaCaptacao>();
			for (LimiteVazaoAcumulacaoFormaCaptacao item : getLimiteVazaoAcumulacaoFormaCaptacoes(model)) {
				formas.add(item.getFormaCaptacao());
			}
			return formas;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	private void deleteLimiteVazaoAcumulacaoFormaCaptacoes(LimiteVazaoAcumulacao model) throws SGIException {
		try {
			dao.deleteCollection(model, LimiteVazaoAcumulacaoFormaCaptacao.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
		model.getLimiteVazaoAcumulacaoFormaCaptacoes().clear();
	}

	/**
	 * 
	 */
	private void insertLimiteVazaoAcumulacaoFormaCaptacoes(LimiteVazaoAcumulacao model, List<LimiteVazaoAcumulacaoFormaCaptacao> list) throws SGIException {
		deleteLimiteVazaoAcumulacaoFormaCaptacoes(model);
		model.getLimiteVazaoAcumulacaoFormaCaptacoes().clear();
		
		for (LimiteVazaoAcumulacaoFormaCaptacao item : list) {
			item.setLimiteVazaoAcumulacao(model);
		}
		
		model.getLimiteVazaoAcumulacaoFormaCaptacoes().addAll(list);
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public LimiteVazaoAcumulacao save(LimiteVazaoAcumulacao model, List<LimiteVazaoAcumulacaoFormaCaptacao> limiteVazaoAcumulacaoFormaCaptacoes) throws SGIException {
		try {
			if (existeDuplicidade(model, limiteVazaoAcumulacaoFormaCaptacoes)) {
				throw new SGIErrorException("Já existe um Limite de Vazão/Acumulação cadastrado com as mesmas configurações.");
			} else {
				model = super.save(model);

				if (model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.CAPTACAOSUPERFICIAL)) {
					insertLimiteVazaoAcumulacaoFormaCaptacoes(model,
							limiteVazaoAcumulacaoFormaCaptacoes);
				}
				if (model.getTipoPontoInterferencia().equals(TipoPontoInterferencia.CAPTACAOSUBTERRANEA) 
						&& model.getFonteCaptacao().equals(FonteCaptacaoSubterranea.NASCENTE)) {
					insertLimiteVazaoAcumulacaoFormaCaptacoes(model,
							limiteVazaoAcumulacaoFormaCaptacoes);
				}
			}
			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public List<LimiteVazaoAcumulacao> findFiltered(Class<LimiteVazaoAcumulacao> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {	
		try {
			String sql = "SELECT obj FROM LimiteVazaoAcumulacao obj WHERE 1=1";
			
			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			
			sql += getSqlFiltered(filters);
			
			sql += " ORDER BY obj.corpoDagua.nome DESC";

			TypedQuery<LimiteVazaoAcumulacao> query = dao.createQuery(sql, LimiteVazaoAcumulacao.class, new DefaultPaging(startingAt, maxPerPage));

			setParameterFiltered(filters, query);

			return query.getResultList();
		} catch (SGIException e) {
			logger.error(e);
		}
		return null;
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters, Class<LimiteVazaoAcumulacao> clazz) throws ClassNotFoundException {

		try {
			String sql = "SELECT count(obj) FROM LimiteVazaoAcumulacao obj WHERE 1=1";
			
			sql += getSqlFiltered(filters);
			
			Query query = dao.createQuery(sql);
			
			setParameterFiltered(filters, query);
			
			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.debug(e);
		}
		return null;
	}
	
	private String getSqlFiltered(Map<String, Object> filters) {
		String sql = "";
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				
				String attName = filter.getKey();
				String paramName = ":"+attName.replace(".", "");
				
				if (attName.equals("formaCaptacao")) {
					sql += " AND EXISTS (SELECT lc FROM LimiteVazaoAcumulacaoFormaCaptacao lc WHERE lc.limiteVazaoAcumulacao = obj AND lc."+attName+" = "+paramName+")";
				} else {
					sql += " AND obj."+attName+" = "+paramName;
				}
			}
		}
		return sql;
	}
	
	private void setParameterFiltered(Map<String, Object> filters, Query query) {	
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				
				String attName = filter.getKey();
				String paramName = attName.replace(".", "");
				Object value = filter.getValue();

				query.setParameter(paramName, value);
			}
		}
	}
}
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.DeterminacaoParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramentoRecipiente;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramentoTipoPreservacao;
import br.gov.ms.imasul.siriema.entity.RecipienteAmostra;
import br.gov.ms.imasul.siriema.entity.TipoPreservacaoAmostra;
import br.gov.ms.imasul.siriema.entity.ValorReferenciaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.VariavelAnaliseParametroMonitoramento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 *
 */
@Local(IParametroMonitoramentoBO.class)
@Stateless(name = "ParametroMonitoramentoBO")
public class ParametroMonitoramentoBO extends BaseBO<ParametroMonitoramento> implements IParametroMonitoramentoBO {

	@Override
	public List<ParametroMonitoramento> findByNomeDeterminacao(String nome, DeterminacaoParametroMonitoramento determinacao) throws SGIException {
		try {
			return dao.<ParametroMonitoramento> runNamedQuery("ParametroMonitoramento.findByNomeDeterminacao")
						.setParam("nome", nome)
						.setParam("determinacao", determinacao)
						.getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao buscar parâmetro de monitoramento : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ParametroMonitoramento> findFiltered(Class<ParametroMonitoramento> clazz, Map<String, Object> filters) throws SGIException {
		String sql = "SELECT obj FROM " + clazz.getSimpleName() + " obj  ";
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "" ) {
				if(filter.getKey().toString().equals("tipoPreservacaoAmostra")){
					sql += ", ParametroMonitoramentoTipoPreservacao t2";
				}
				else if (filter.getKey().toString().equals("recipienteAmostra")) {
					sql += ", ParametroMonitoramentoRecipiente pmr";
				}
			}
		}
		
		boolean auxWhere = false;
		try {

			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "" ) {
					if (auxWhere == false) {
						sql += " WHERE ";
						auxWhere = true;
					} else {
						sql += " AND ";
					}

					if(filter.getKey().toString().equals("tipoPreservacaoAmostra")){
						List<TipoPreservacaoAmostra> tipoPreservacaoAmostras = (List<TipoPreservacaoAmostra>) filter.getValue();
						sql += "(";
						for(int i = 0; i < tipoPreservacaoAmostras.size(); i++){
							if(i != 0){
								sql += " OR ";
							}
							sql += "( obj = t2.parametroMonitoramento AND t2." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "") + i + ")";
						}
						sql += ")";
					}else if (filter.getKey().toString().equals("recipienteAmostra")) {
						sql += "( obj = pmr.parametroMonitoramento AND pmr." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "") + ")";
					}else if(filter.getKey().toString().equals("nome")){
						sql += " obj." + filter.getKey().toString() + " LIKE :" + filter.getKey().toString().replace(".", "");
					}else{
						sql += " obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
					}
				}

			}
			sql += " ORDER BY obj.nome ASC";

			BaseQuery<ParametroMonitoramento> query = dao.<ParametroMonitoramento> runQuery(sql);

			/**
			 *  Itera o HashMap para a definição dos parâmetros.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null) {
					if(filter.getKey().toString().equals("tipoPreservacaoAmostra")){
						List<TipoPreservacaoAmostra> tipoPreservacaoAmostras = (List<TipoPreservacaoAmostra>) filter.getValue();
						for(int i = 0; i < tipoPreservacaoAmostras.size(); i++){
							query.setParam(filter.getKey().toString().replace(".", "") + i, tipoPreservacaoAmostras.get(i));
						}
					}else if(filter.getKey().toString().equals("nome")){
						query.setParam(filter.getKey().toString().replace(".", ""), "%" + filter.getValue() + "%");
					}else{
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
	public List<VariavelAnaliseParametroMonitoramento> getVariavelAnaliseParametroMonitoramentos(ParametroMonitoramento model) throws SGIException {
		try {
			return dao.<VariavelAnaliseParametroMonitoramento> runNamedQuery("VariavelAnaliseParametroMonitoramento.findAllByParametroMonitoramentoOrderByNome")
						.setParam("parametroMonitoramento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<VariavelAnaliseParametroMonitoramento> getVariavelAnaliseParametroMonitoramentosOrderByOrdem(ParametroMonitoramento model) throws SGIException {
		try {
			return dao.<VariavelAnaliseParametroMonitoramento> runNamedQuery("VariavelAnaliseParametroMonitoramento.findAllByParametroMonitoramento")
						.setParam("parametroMonitoramento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	

	/**
	 *
	 */
	private void deleteVariavelAnaliseParametroMonitoramentos(ParametroMonitoramento model) throws SGIException {
		try {
			dao.deleteCollection(model, VariavelAnaliseParametroMonitoramento.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
		model.getVariavelAnaliseParametroMonitoramentos().clear();
	}

	/**
	 *
	 */
	private void insertVariavelAnaliseParametroMonitoramentos(ParametroMonitoramento model, List<VariavelAnaliseParametroMonitoramento> list) throws SGIException {
		deleteVariavelAnaliseParametroMonitoramentos(model);

		for (VariavelAnaliseParametroMonitoramento item : list) {
			validateAddVariavelAnaliseParametroMonitoramentos(item, model.getVariavelAnaliseParametroMonitoramentos());
			item.setId(null);
			item.setParametroMonitoramento(model);
	        if (!model.getVariavelAnaliseParametroMonitoramentos().contains(item)) {
	        	model.getVariavelAnaliseParametroMonitoramentos().add(item);
	        }
		}
		/*if (model.getVariavelAnaliseParametroMonitoramentos().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}*/
	}

	
	@Override
	public List<ValorReferenciaParametroMonitoramento> getValorReferenciaParametroMonitoramentos(ParametroMonitoramento model) throws SGIException {
		try {
			return dao.<ValorReferenciaParametroMonitoramento> runNamedQuery("ValorReferenciaParametroMonitoramento.findAllByParametroMonitoramento")
						.setParam("parametroMonitoramento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}


	private void deleteValorReferenciaParametroMonitoramentos(ParametroMonitoramento model) throws SGIException {
		try {
			dao.deleteCollection(model, ValorReferenciaParametroMonitoramento.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
		model.getValorReferenciaParametroMonitoramentos().clear();
	}


	private void insertValorReferenciaParametroMonitoramentos(ParametroMonitoramento model, List<ValorReferenciaParametroMonitoramento> list) throws SGIException {
		deleteValorReferenciaParametroMonitoramentos(model);

		for (ValorReferenciaParametroMonitoramento item : list) {
			validateAddValorReferenciaParametroMonitoramentos(item, model.getValorReferenciaParametroMonitoramentos());
			item.setId(null);
			item.setParametroMonitoramento(model);
	        if (!model.getValorReferenciaParametroMonitoramentos().contains(item)) {
	        	model.getValorReferenciaParametroMonitoramentos().add(item);
	        }
		}
		/*if (model.getValorReferenciaParametroMonitoramentos().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}*/
	}


	@Override
	public List<ParametroMonitoramentoTipoPreservacao> getParametroMonitoramentoTipoPreservacoes(ParametroMonitoramento model) throws SGIException {
		try {
			return dao.<ParametroMonitoramentoTipoPreservacao> runNamedQuery("ParametroMonitoramentoTipoPreservacao.findAllByParametroMonitoramento")
						.setParam("parametroMonitoramento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<TipoPreservacaoAmostra> getTipoPreservacaoAmostras(ParametroMonitoramento model) throws SGIException {
		try {
			List<TipoPreservacaoAmostra> pairs = new ArrayList<TipoPreservacaoAmostra>();
			for (ParametroMonitoramentoTipoPreservacao item : getParametroMonitoramentoTipoPreservacoes(model)) {
				pairs.add(item.getTipoPreservacaoAmostra());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 *
	 */
	private void deleteTipoPreservacaoAmostras(ParametroMonitoramento model) throws SGIException {
		try {
			dao.deleteCollection(model, ParametroMonitoramentoTipoPreservacao.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
		model.getTipoPreservacaoAmostras().clear();
	}

	/**
	 *
	 */
	private void insertTipoPreservacaoAmostras(ParametroMonitoramento model, List<TipoPreservacaoAmostra> list) throws SGIException {
		deleteTipoPreservacaoAmostras(model);

		for (TipoPreservacaoAmostra item : list) {
			ParametroMonitoramentoTipoPreservacao obj = new ParametroMonitoramentoTipoPreservacao();
			obj.setParametroMonitoramento(model);
			obj.setTipoPreservacaoAmostra(item);
	        if (!model.getTipoPreservacaoAmostras().contains(obj)) {
	        	model.getTipoPreservacaoAmostras().add(obj);
	        }
		}
		if (model.getTipoPreservacaoAmostras().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	/**
	 *
	 */
	@Override
	public List<ParametroMonitoramentoRecipiente> getParametroMonitoramentoRecipientes(ParametroMonitoramento model) throws SGIException {
		try {
			return dao.<ParametroMonitoramentoRecipiente> runNamedQuery("ParametroMonitoramentoRecipiente.findAllByParametroMonitoramento")
						.setParam("parametroMonitoramento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<RecipienteAmostra> getRecipienteAmostras(ParametroMonitoramento model) throws SGIException {
		try {
			List<RecipienteAmostra> pairs = new ArrayList<RecipienteAmostra>();
			for (ParametroMonitoramentoRecipiente item : getParametroMonitoramentoRecipientes(model)) {
				pairs.add(item.getRecipienteAmostra());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 *
	 */
	private void deleteRecipienteAmostras(ParametroMonitoramento model) throws SGIException {
		try {
			dao.deleteCollection(model, ParametroMonitoramentoRecipiente.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
		model.getRecipienteAmostras().clear();
	}

	/**
	 *
	 */
	private void insertRecipienteAmostras(ParametroMonitoramento model, List<RecipienteAmostra> list) throws SGIException {
		deleteRecipienteAmostras(model);

		for (RecipienteAmostra item : list) {
			ParametroMonitoramentoRecipiente obj = new ParametroMonitoramentoRecipiente();
			obj.setParametroMonitoramento(model);
			obj.setRecipienteAmostra(item);
	        if (!model.getRecipienteAmostras().contains(obj)) {
	        	model.getRecipienteAmostras().add(obj);
	        }
		}
		if (model.getRecipienteAmostras().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	/**
	 *
	 */
	@Override
	@Audited
	public ParametroMonitoramento save(ParametroMonitoramento model,
			List<VariavelAnaliseParametroMonitoramento> variavelAnaliseParametroMonitoramentos,
			List<ValorReferenciaParametroMonitoramento> valorReferenciaParametroMonitoramentos,
			List<TipoPreservacaoAmostra> tipoPreservacaoAmostras,
			List<RecipienteAmostra> recipienteAmostras) throws SGIException {
		try {
			//Remover dos atributos expresso como e abreviatura (span div br p codigo html invalidos para este atributo)
			String regex =  "<(span.*?|/span|div|/div|br|p|/p|\n)*?>|(&nbsp;)";
			//String regex =  "(<(.|\n)*?>)(<?!(sub|sup|/sub|sup)>)";
			if (model.getExpressoComo() != null) {
				model.setExpressoComo(model.getExpressoComo().trim().replaceAll(regex, ""));
			}
			if (model.getAbreviatura() != null) {
				model.setAbreviatura(model.getAbreviatura().trim().replaceAll(regex, ""));
			}
			
			//Verificando se já existe Parâmetro com o mesmo nome e determinação
			List<ParametroMonitoramento> lista = findByNomeDeterminacao(model.getNome(), model.getDeterminacaoValor());
			if(lista != null && lista.size() > 0  && lista.get(0).getId() != model.getId()) {
				throw new SGIException("Já existe um Parâmetro de Monitoramento com este Nome e esta Determinação.", SGIException.Level.ERROR);
			}
			//Verificando se o Parâmetro de determinação Laboratório.....
			if(model.getDeterminacaoValor().equals(DeterminacaoParametroMonitoramento.LABORATORIO)){
				//possui pelo menos um tipo de preservação
				if(tipoPreservacaoAmostras == null || tipoPreservacaoAmostras.size() == 0){
					throw new SGIException("O Parâmetro de Monitoramento de determinação Laboratório deve estar associado a pelo menos um Tipo de Preservação.", SGIException.Level.ERROR);
				}
				//possui pelo menos um recipiente
				if(recipienteAmostras == null || recipienteAmostras.size() == 0){
					throw new SGIException("O Parâmetro de Monitoramento de determinação Laboratório deve estar associado a pelo menos um Recipiente.", SGIException.Level.ERROR);
				}
			}

			//Salvando
			model = super.save(model);
			insertVariavelAnaliseParametroMonitoramentos(model, variavelAnaliseParametroMonitoramentos);
			insertValorReferenciaParametroMonitoramentos(model, valorReferenciaParametroMonitoramentos);

			if(model.getDeterminacaoValor().equals(DeterminacaoParametroMonitoramento.LABORATORIO)){
				insertTipoPreservacaoAmostras(model, tipoPreservacaoAmostras);
				insertRecipienteAmostras(model, recipienteAmostras);
			}
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ParametroMonitoramento> findAllFilter(
			Map<String, Object> filters) throws SGIException {

		List<ParametroMonitoramento> listParametroMonitoramentos = new ArrayList<ParametroMonitoramento>();
		try {
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "" ) {
					if (filter.getKey().toString().equals("nome")) {
						listParametroMonitoramentos =
								dao.<ParametroMonitoramento> runNamedQuery("ParametroMonitoramento.findAllByFilter")
								.setParam(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%").getResultList();
					}
				}
			}

			return listParametroMonitoramentos;
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public List<ParametroMonitoramento> findAll() throws SGIException {
		return dao.<ParametroMonitoramento>runNamedQuery("ParametroMonitoramento.findAll").getResultList();
	}

	/**
	 * Valida a adição (não adiciona) de uma nova variável na lista
	 * @param variavel Variável a ser verificada
	 * @param listaVariaveis Lista que receberá a variável
	 * @throws SGIException
	 */
	public void validateAddVariavelAnaliseParametroMonitoramentos(VariavelAnaliseParametroMonitoramento variavelAnalise, List<VariavelAnaliseParametroMonitoramento> listaVariaveis) throws SGIException{
		for (VariavelAnaliseParametroMonitoramento variavel : listaVariaveis) {
			if(variavel.getNomeFormatado().equalsIgnoreCase(variavelAnalise.getNomeFormatado())) {
				throw new SGIErrorException("Nome da Variável já existe.");
			}
		}
	}

	/**
	 * Valida a adição (não adiciona) de uma nova variável na lista
	 * @param variavel Variável a ser verificada
	 * @param list Lista que receberá a variável
	 * @throws SGIException
	 */
	public void validateAddValorReferenciaParametroMonitoramentos(ValorReferenciaParametroMonitoramento valorReferencia, List<ValorReferenciaParametroMonitoramento> listaDeValores) throws SGIException{
		for (ValorReferenciaParametroMonitoramento valor : listaDeValores) {
			if(valor.getPadraoQualidade().equals(valorReferencia.getPadraoQualidade())) {
				throw new SGIErrorException("Um Padrão de Qualidade não pode ter mais de um Valor de Referência.");
			}
		}
	}
	
	@Override
	public List<ParametroMonitoramento> autoCompleteByNome(String nome) {
		if (nome != null && nome.length() > 0 && !nome.equals("")) {
			return this.dao.<ParametroMonitoramento>runNamedQuery("ParametroMonitoramento.findAutoComplete").setParam("nome", "%" + nome + "%").getResultList();
		} else {
			throw new SGIException("Parâmetro não encontrado!", Level.WARNING);
		}
	}

}
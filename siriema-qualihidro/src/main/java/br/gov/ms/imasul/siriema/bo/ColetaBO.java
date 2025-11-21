package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.dao.ColetaDAO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Local(IColetaBO.class)
@Stateless(name = "ColetaBO")
public class ColetaBO extends BaseBO<Coleta> implements IColetaBO {

	@EJB ColetaDAO coletaDAO;
	
	@EJB IAnaliseBO analiseBO;
	
	@EJB IPontoMonitoramentoPadraoQualidadeBO pontoMonitoramentoPadraoQualidadeBO;
	
	@EJB IPontoMonitoramentoBO pontoMonitoramentoBO;
	
	@EJB IValorReferenciaParametroMonitoramentoBO valorReferenciaParametroMonitoramentoBO;
	
	@EJB IAmostraBO amostraBO;
	
	@EJB IColetaParametroMonitoramentoBO coletaParametroMonitoramentoBO;

	@EJB
	IColetaParametroMonitoramentoContestacaoBO coletaParametroMonitoramentoContestacaoBO;
	
	@Inject @PessoaLoggedIn IPessoa pessoa;

	@Override
	public List<Amostra> getAmostras(Coleta model) throws SGIException {
		try {
			return dao.<Amostra> runNamedQuery("Amostra.findAllByColeta")
						.setParam("coleta", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public void deleteAmostras(Coleta model) throws SGIException {
		try {
			removeLinkAmostra(model);
			coletaDAO.deleteAmostras(model);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAmostras().clear();
	}

	@Override
	public void insertAmostras(Coleta model, List<Amostra> list) throws SGIException {
		deleteAmostras(model);

		for (Amostra item : list) {
			item.setColeta(model);
	        if (!model.getAmostras().contains(item)) {
	        	model.getAmostras().add(item);
	        }
		}
		if (model.getAmostras().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	@Override
	public List<ColetaParametroMonitoramento> getColetaParametroMonitoramentos(Coleta model) throws SGIException {
		try {
			return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColeta")
						.setParam("coleta", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ColetaParametroMonitoramento> getColetaParametroMonitoramentosCampo(Coleta model) throws SGIException {
		try {
			return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColetaParametroCampo")
						.setParam("determinacaoValor", DeterminacaoParametroMonitoramento.CAMPO)
						.setParam("coleta", model).getResultList();
			
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ColetaParametroMonitoramento> getColetaParametroMonitoramentosBySituacao(Coleta model, SituacaoParametroMonitoramento situacaoParametroMonitoramento) throws SGIException {
		try {
			return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllColetaParametroMonitoramentosBySituacao")
					.setParam("situacaoParametroMonitoramento", situacaoParametroMonitoramento)
					.setParam("coleta", model).getResultList();

		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ColetaParametroMonitoramento> findAllColetaParametroMonitoramentosByColeta(Coleta model) throws SGIException {
		try {
			return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColetaParametroEdit")
						.setParam("coleta", model).getResultList();
			
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	

	@Override
	public List<ColetaParametroMonitoramento> getColetaParametroMonitoramentosHasAmostra(Coleta model) throws SGIException {
		try {
			return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColetaHasAmostra")
						.setParam("coleta", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public void deleteColetaImagem(Coleta model, ColetaImagem coletaImagem) throws SGIException {
		try {
			coletaDAO.deleteColetaImagem(coletaImagem);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		if(model.getColetaImagems().contains(coletaImagem)){
			model.getColetaImagems().remove(coletaImagem);
		}
	}

	@Override
	public void deleteColetaImagems(Coleta model) throws SGIException {
		try {
			coletaDAO.deleteColetaImagems(model);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getColetaImagems().clear();
	}

	@Override
	public void deleteColetaParametroMonitoramentos(Coleta model) throws SGIException {
		try {
			coletaDAO.deleteColetaParametroMonitoramentos(model);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getColetaParametroMonitoramentos().clear();
	}

	@Override
	public void insertColetaParametroMonitoramentos(Coleta model, List<ColetaParametroMonitoramento> list) throws SGIException {
		deleteColetaParametroMonitoramentos(model);

		for (ColetaParametroMonitoramento item : list) {
			item.setColeta(model);
	        if (!model.getColetaParametroMonitoramentos().contains(item)) {
	        	model.getColetaParametroMonitoramentos().add(item);
	        }
		}
		if (model.getColetaParametroMonitoramentos().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	@Override
	public List<ColetaDemanda> getColetaDemandas(Coleta model) throws SGIException {
		try {
			return dao.<ColetaDemanda> runNamedQuery("ColetaDemanda.findAllByColeta")
						.setParam("coleta", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	

	@Override
	public void deleteColetaDemandas(Coleta model) throws SGIException {
		try {
			coletaDAO.deleteColetaDemandas(model);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getColetaDemandas().clear();
	}

	@Override
	public void insertColetaDemandas(Coleta model, List<ColetaDemanda> list) throws SGIException {
		deleteColetaDemandas(model);

		for (ColetaDemanda item : list) {
			item.setColeta(model);
	        if (!model.getColetaDemandas().contains(item)) {
	        	model.getColetaDemandas().add(item);
	        }
		}
		if (model.getColetaDemandas().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	

	@Override
	public void insertColetaTecnicos(Coleta model, List<ColetaTecnico> list) throws SGIException {
		deleteColetaTecnicos(model);

		for (ColetaTecnico item : list) {
			item.setColeta(model);
	        if (!model.getColetaTecnicos().contains(item)) {
	        	model.getColetaTecnicos().add(item);
	        }
		}
		if (model.getColetaTecnicos().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	@Override
	public void deleteColetaTecnicos(Coleta model) throws SGIException {
		try {
			coletaDAO.deleteColetaTecnicos(model);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getColetaTecnicos().clear();
	}

	@Override
	public List<Coleta> findFiltered(Class<Coleta> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {
		try {
			
			String sql = "SELECT obj FROM Coleta obj WHERE obj.planoMonitoramento.situacao = :situacaoAutorizado";
			
			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			List<PontoMonitoramento> listPontosGeorreferenciados = new ArrayList<PontoMonitoramento>();
			
			sql += getSqlFiltered(filters, listPontosGeorreferenciados);
			
			sql += " ORDER BY obj.numero DESC";

			TypedQuery<Coleta> query = dao.createQuery(sql, Coleta.class, new DefaultPaging(startingAt, maxPerPage));

			setParameterFiltered(filters, listPontosGeorreferenciados, query);
			return query.getResultList();

		} catch (SGIException e) {
			e.printStackTrace();
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	private void setParameterFiltered(Map<String, Object> filters,
			List<PontoMonitoramento> listPontosGeorreferenciados,
			Query query) {
		/**
		 *  Itera o HashMap para a definição dos parâmetros.
		 */
		query.setParameter("situacaoAutorizado",SituacaoPlanoMonitoramento.AUTORIZADO);
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if(filter.getKey().toString().equals("pontoMonitoramento")){
				//PESQUISA POR PONTOS DE MONITORAMENTO
					List<PontoMonitoramento> pontoMonitoramentos = (List<PontoMonitoramento>) filter.getValue();
					for(int i = 0; i < pontoMonitoramentos.size(); i++){
						query.setParameter("pontoMonitoramento" + i, pontoMonitoramentos.get(i));
					}
				}else if (filter.getKey().toString().equals("numero")){
				//PESQUISA POR NÚMERO DA COLETA
					query.setParameter(filter.getKey().toString().replace(".", ""), "%" + filter.getValue() + "%");
				} else if(filter.getKey().toString().equals("corpoDagua")){
					for(int i = 0; i < listPontosGeorreferenciados.size(); i++){
						query.setParameter("pontoMonitoramentoGeo" + i, listPontosGeorreferenciados.get(i));
					}
				} else if (filter.getKey().toString().equals("situacaoContestacaoColeta")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), SituacaoContestacaoColeta.valueOf(filter.getValue().toString()));
				} else{
					//OUTRAS CONSULTAS
					query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
	}
	
	@SuppressWarnings("unchecked")
	private String getSqlFiltered(Map<String, Object> filters, List<PontoMonitoramento> listPontosGeorreferenciados){
		String sql = "";
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("pontoMonitoramento")) {
					//PESQUISA POR PONTOS DE MONITORAMENTO
					sql += " AND (";
					List<PontoMonitoramento> pontoMonitoramentos = (List<PontoMonitoramento>) filter.getValue();
					for(int i = 0; i < pontoMonitoramentos.size(); i++){
						if(i > 0 ){
							sql += " OR ";
						}
						sql += " obj." + filter.getKey().toString() + " = :pontoMonitoramento" + i;
					}
					sql += ")";
				} else if(filter.getKey().toString().equals("tecnicoResponsavel")){
				//PESQUISA POR TÉCNICO
					sql += " AND EXISTS (SELECT ct.coleta.id FROM ColetaTecnico ct WHERE ct.coleta = obj AND ct.tecnico = :tecnicoResponsavel)";
				} else if(filter.getKey().toString().equals("numero")){
				//PESQUISA POR NÚMERO DA COLETA
					sql += " AND obj." + filter.getKey().toString() + " LIKE :" + filter.getKey().toString().replace(".", "");
				} else if (filter.getKey().toString().equals("dataInicio1") && filters.get("dataInicio2") != null) {
				//PESQUISA POR DATA
					sql += " AND (obj.dataHoraRealizacao BETWEEN :dataInicio1 AND :dataInicio2)";
				} else if (filter.getKey().toString().equals("dataInicio1") && filters.get("dataInicio2") == null) {
					sql += " AND obj.dataHoraRealizacao >= :dataInicio1";
				} else if (filter.getKey().toString().equals("dataInicio2") && filters.get("dataInicio1") == null) {
					sql += " AND obj.dataHoraRealizacao <= :dataInicio2";
				} else if(filter.getKey().toString().equals("municipio")){
				//PESQUISA POR MUNICÍPIO
					sql += " AND obj.pontoMonitoramento.municipioLocalizacaoPonto = :" + filter.getKey().toString().replace(".", "");
				} else if(!filter.getKey().toString().equals("dataInicio1") && !filter.getKey().toString().equals("dataInicio2") && !filter.getKey().toString().equals("tecnicoResponsavel") && !filter.getKey().toString().equals("situacaoContestacaoColeta")){
				//OUTRAS CONSULTAS
					sql += " AND obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
				} else if (filter.getKey().toString().equals("corpoDagua")) {
					listPontosGeorreferenciados = pontoMonitoramentoBO.findAllByCorpoDaguaGeometry((CorpoDagua)filter.getValue());
					for (int i = 0; i < listPontosGeorreferenciados.size(); i++) {
						if (i == 0) {
							sql += " AND (";
						} else {
							sql += " OR ";
						}
						sql += " obj.pontoMonitoramento = :pontoMonitoramentoGeo" + i;
						if (i == listPontosGeorreferenciados.size()) {
							sql += ") ";
						}
					}
				} else if(filter.getKey().toString().equals("situacaoContestacaoColeta")) {
					//PESQUISA POR SITUACAO DA CONTESTACAO
					sql += " AND EXISTS (SELECT cpmc FROM ColetaParametroMonitoramentoContestacao cpmc JOIN cpmc.coletaParametroMonitoramento cpm WHERE cpm.coleta = obj AND cpmc.situacaoContestacaoColeta = :situacaoContestacaoColeta)";
				}
			}
		}
		return sql;
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
			Class<Coleta> clazz) throws ClassNotFoundException {
		
		try {
			String sql = "Select count(obj) from Coleta obj Where obj.planoMonitoramento.situacao = :situacaoAutorizado";
			
			List<PontoMonitoramento> listPontosGeorreferenciados = new ArrayList<PontoMonitoramento>();
			
			sql += getSqlFiltered(filters, listPontosGeorreferenciados);
			
			Query query = dao.createQuery(sql);
			
			setParameterFiltered(filters, listPontosGeorreferenciados, query);
			
			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.debug(e);
		}
		return null;
	}
	
	@Override
	public List<Coleta> findAllByPlanoAutorizado() throws SGIException {
		try {
			List<Coleta> listaColetas = new ArrayList<Coleta>();
			
			listaColetas.addAll(coletaDAO.<Coleta> runNamedQuery("Coleta.findAllByPlanoAutorizado").setParam("situacaoAutorizado", SituacaoPlanoMonitoramento.AUTORIZADO).getResultList());
			
			return listaColetas;
		} catch (Exception e) {
			throw new SGIErrorException("Não foi possível efetuar a consulta de autorizações por requerente.");
		}
	}
	
	@Override
	public List<Coleta> findAllBySituacao(SituacaoPlanoMonitoramento situacao, Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException{
		return coletaDAO.findAllBySituacao(situacao, startingAt, maxPerPage, order, sort);
	}
	
	@Override
	public Long getRowCountFindAllBySituacao(SituacaoPlanoMonitoramento situacao) throws SGIException{
		return coletaDAO.getRowCountFindAllBySituacao(situacao);
	}
	
	/**
	 * Método responsável pela inicialização das variáveis e configuração,
	 * assegurando que elas tenham os valores corretos para a chamada do save
	 *
	 * @param model
	 */
	private void setupSave(Coleta model){
		//Validações de Amostra
		for (Amostra amostra :model.getAmostras()) {
			if(amostra.getSituacao().equals(SituacaoAmostra.JUSTIFICADA) && !amostra.getDisable()){
				//Setando a situação de suas análises para Cancelada
				List<Analise> analises = analiseBO.findAllByAmostra(amostra);
				for(Analise analise : analises){
					if(!analise.getSituacao().equals(SituacaoAnalise.REALIZADA) && !analise.getSituacao().equals(SituacaoAnalise.JUSTIFICADA)){
						analise.setSituacao(SituacaoAnalise.CANCELADA);
					}						
				}
			}else{
				amostra.setJustificativa(null);
				if (amostra.getSituacao().equals(SituacaoAmostra.RECEBIDA) && !amostra.getDisable()) {
					//Setando a situação de suas análises para Prevista
					List<Analise> analises = analiseBO.findAllByAmostra(amostra);
					for(Analise analise : analises){
						if(!analise.getSituacao().equals(SituacaoAnalise.REALIZADA) && !analise.getSituacao().equals(SituacaoAnalise.JUSTIFICADA)){
							analise.setSituacao(SituacaoAnalise.PREVISTA);							
						}
					}
				}
			}
			if(!amostra.getSituacao().equals(SituacaoAmostra.RECEBIDA)){
				amostra.setQuantidadeReplicasRecebidas(null);
			}else if(amostra.getQuantidadeReplicas() == null || amostra.getQuantidadeReplicas() < 1){
				amostra.setQuantidadeReplicasRecebidas(null);
			}
		}
	}
	
	/**
	 * Validando método justificar, assegurando que os valores preenchidos sigam as regras de negócio
	 *
	 * @param model
	 * @throws SGIException
	 */
	private void validateJustificar(Coleta model){
		//Só justificar coletas com situação pendente
		if (model.getSituacao() == null || !model.getSituacao().equals(SituacaoColeta.PENDENTE)) {
			if (!model.getSituacao().equals(SituacaoColeta.JUSTIFICADA)) {
				throw new SGIErrorException("Só é permitido justificar coletas com situação Pendente.");
			}
		}
	}
	
	/**
	 * Método responsável pela inicialização das variáveis e configuração,
	 * assegurando que elas tenham os valores corretos para a chamada do save
	 *
	 * @param model
	 */
	private void setupJustificar(Coleta model, PessoaFisica pessoaLogada){
		if (model.getDataHoraRegistro() == null) {
			model.setDataHoraRegistro(new Date());
		}
		model.setTecnicoRegistro(pessoaLogada);
		model.setSituacao(SituacaoColeta.JUSTIFICADA);
	}
	
	@Override
	public Coleta justificar(Coleta coleta, PessoaFisica pessoaLogada) {
		//Inicializando / manipulando variáveis
		setupJustificar(coleta, pessoaLogada);
		//Validações
		validateJustificar(coleta);
		
//		setar situações das amostras e analise como cancelada para coleta justificada.
		coleta = setCancelarAmostraAnalise(coleta);
		
		return coleta;
	}
	
	/**
	 * Método para cancelar as amostras e analise de uma coleta com a situação justificada.
	 * @param coleta
	 * @return Coleta
	 * @throws SGIException
	 */
	public Coleta setCancelarAmostraAnalise(Coleta coleta) throws SGIException {
		if (coleta != null && coleta.getSituacao() != null && coleta.getSituacao().equals(SituacaoColeta.JUSTIFICADA)) {
			for (Amostra amostra : coleta.getAmostras()) {
				amostra.setSituacao(SituacaoAmostra.CANCELADA);
				//Setando a situação de suas análises para Cancelada
				List<Analise> analises = analiseBO.findAllByAmostra(amostra);
				for(Analise analise : analises){
					analise.setSituacao(SituacaoAnalise.CANCELADA);
				}
			}
			return coleta;
		} else {
			throw new SGIErrorException("Coleta obrigatória e situação justificada.");
		}
	}
	
	@Audited
	@Override
	public Coleta save(Coleta model, PessoaFisica pessoaLogada) throws SGIException {
		try {
			//Inicializando / manipulando variáveis
			setupSave(model);

//			Carregando coleção de amostras
//			model.setAmostras(getAmostras(model));
			
//			Validação da coleta se todos os itens atendidos seta coleta para realizada
			model = validarRealizacaoColeta(model, pessoaLogada);
			
//			save model
			model = super.save(model);
			
//			Método para associar a demanda ao ponto de monitoramento
			this.linkDemandaPontoMonitoramento(model);
    	
			return model;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public Coleta saveColetaPlano(Coleta model) throws SGIException {
		try {
//			save model
			model = super.save(model);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public Coleta save(Coleta model, List<ColetaParametroMonitoramento> listParametroMonitoramento) throws SGIException {
		try {
			model = super.save(model);
			
			insertColetaParametroMonitoramentos(model, listParametroMonitoramento);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public Coleta validarRealizacaoColeta(Coleta coleta, PessoaFisica pessoaLogada) throws SGIException {
		Boolean validateColeta = false;
		Boolean validateParametro = true;
		Boolean validateAmostra = true;
		Boolean validateFichaColetaDigitalizada = false;
		
		try {
			if (coleta != null) {
//				Validar Coleta condições locais (Chuva no momento da coleta, chuva nas ultimas 24h...)
				validateColeta = (coleta.getChuvaMomento() != null && coleta.getChuva24h() != null 
						&& coleta.getCondicaoMargemDireita() != null && coleta.getCondicaoMargemEsquerda() != null
						&& coleta.getVolumeAgua() != null);
				
//				Validação para Parametro de Monitoramento se todos estão com valor ou jutificado
				if (!coleta.getColetaParametroMonitoramentos().isEmpty()) {
					for (ColetaParametroMonitoramento coletaParametroMonitoramento :coleta.getColetaParametroMonitoramentos()) {
						
						if (coletaParametroMonitoramento.getParametroMonitoramento().getDeterminacaoValor().equals(DeterminacaoParametroMonitoramento.CAMPO)
								&& coletaParametroMonitoramento.getValor() == null 
								&& (coletaParametroMonitoramento.getJustificativa() == null || coletaParametroMonitoramento.getJustificativa().equals(""))) {
							validateParametro = false; 
						}
					}
				}
				
//				Validação para Amostras se todas estão recebidas ou justificadas
				if (!coleta.getAmostras().isEmpty()) {
					for (Amostra amostra : coleta.getAmostras()) {
						if (!amostra.getSituacao().equals(SituacaoAmostra.RECEBIDA) && !amostra.getSituacao().equals(SituacaoAmostra.JUSTIFICADA)) {
							validateAmostra = false; 
						}
					}
				}
				
//				Validação para a digitalização da ficha de coleta
				if (coleta.getFichaDigitalizada() != null) 
					validateFichaColetaDigitalizada = !coleta.getFichaDigitalizada().equals("");
				
//				Set para realizada a coleta caso todos os itens sejam atendidos	
				if (validateColeta && validateParametro && validateAmostra && validateFichaColetaDigitalizada) {
					if (coleta.getSituacao() != null && coleta.getSituacao().equals(SituacaoColeta.PENDENTE))  {
						coleta.setSituacao(SituacaoColeta.REALIZADA);
					}
					
					if (coleta.getDataHoraRegistro() == null) {
						coleta.setDataHoraRegistro(new Date());
					}
					
					try {
						if (pessoaLogada != null) {
							coleta.setTecnicoRegistro(pessoaLogada);
						} else {
							throw new SGIErrorException("Não foi possível recuperar o tecnico objeto nulo.");
						}
					} catch (Exception e) {
						throw new SGIErrorException("Não foi possível consultar usuario ou técnico para realização de coleta.");
					}
					
				} else {
					coleta.setSituacao(SituacaoColeta.PENDENTE);
				}
			}
			return coleta;

		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException("Não foi possível validar realização da coleta. ", Level.ERROR);
		}
	}

	@Override
	public Coleta validarColeta(Coleta coleta) throws SGIException {
		Boolean validateColetaParametroMonitoramento = true;
		Boolean validateAnalise = true;
		try {
			if (coleta != null) {
//				Validação de validação de coleta parametro de monitoramento se todas estao validas ou justificadas
				if (!coleta.getColetaParametroMonitoramentos().isEmpty()) {
					for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
						if (coletaParametroMonitoramento.getSituacao() == null) {
							validateColetaParametroMonitoramento = false;
						}
					}
				}
				
				if (validateColetaParametroMonitoramento && validateAnalise) {
					coleta.setSituacao(SituacaoColeta.VALIDADA);
				}
			}
			return coleta;
		} catch (Exception e) {
			throw new SGIException("Não foi possível validar coleta. "+e.getMessage(), Level.ERROR);
		}
	}

	@Override
	public Coleta aprovarColeta(Coleta coleta) throws SGIException {
		Boolean validateColetaParametroMonitoramento = true;
		Boolean validateAnalise = true;
		try {
			if (coleta != null) {
//				Validação de validação de coleta parametro de monitoramento se todas estao validas ou justificadas
				if (!coleta.getColetaParametroMonitoramentos().isEmpty()) {
					for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
						if(coletaParametroMonitoramento.getSituacao() != null) {
							if (SituacaoParametroMonitoramento.VALIDADO.equals(coletaParametroMonitoramento.getSituacao())) {
								validateColetaParametroMonitoramento = false;
							}
						}
					}
				}
//				Validação de analise das amostra de coleta parametro de monitoramento se não existe nenhuma prevista
				if (!coleta.getAmostras().isEmpty() && validateColetaParametroMonitoramento) {
					for (Amostra amostra : coleta.getAmostras()) {
//						Recupera a lista de analise da amostra e verifica se existe alguma analise prevista
						List<Analise> analises = analiseBO.findAllByAmostra(amostra);
						for(Analise analise : analises){
							if (analise.getSituacao().equals(SituacaoAnalise.PREVISTA)) {
								validateAnalise = false;
							}
						}
					}
				}
				
				if (validateColetaParametroMonitoramento && validateAnalise) {
					coleta.setSituacao(SituacaoColeta.APROVADA);
				}
			}
			return coleta;
		} catch (Exception e) {
			throw new SGIException("Não foi possível aprovar coleta. "+e.getMessage(), Level.ERROR);
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IColetaBO#calcularResultadoColetaParametroMonitoramento(br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento)
	 */
	@Override
	public Coleta calcularResultadoColetaParametroMonitoramento(Coleta coleta)
			throws SGIException {
		
		if (coleta != null && !coleta.getColetaParametroMonitoramentos().isEmpty() && coleta.getPontoMonitoramento() != null) {
			for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
				if (coletaParametroMonitoramento.getSituacao() == null) {
					calcularResultadoColetaParametroMonitoramento(coletaParametroMonitoramento);
				}
				coletaParametroMonitoramento.setColetaParametroMonitoramentoContestacoes(coletaParametroMonitoramentoContestacaoBO.findAllByColetaParametroMonitoramento(coletaParametroMonitoramento));
			}
			return coleta;
		} else {
			throw new SGIErrorException("Falha objeto coleta nulo.");
		}
	}

	@Override
	public ColetaParametroMonitoramento calcularResultadoColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) {
		try {
			// Parâmetros com valor
			if (coletaParametroMonitoramento.getValor() != null && !coletaParametroMonitoramento.getValor().equals("")) {
//							Objeto PontoMonitoramentoPadraoQualidade por ponto de monitoramento e matriz
				PontoMonitoramentoPadraoQualidade pontoMonitoramentoPadraoQualidade = 
						pontoMonitoramentoPadraoQualidadeBO.findByPontoMonitoramentoMatriz(coletaParametroMonitoramento.getColeta().getPontoMonitoramento(), coletaParametroMonitoramento.getMatriz());
				if (pontoMonitoramentoPadraoQualidade != null) {
					ValorReferenciaParametroMonitoramento valorReferenciaParametroMonitoramento = 
							valorReferenciaParametroMonitoramentoBO.findByParametroMonitoramentoMatriz(coletaParametroMonitoramento.getParametroMonitoramento(), pontoMonitoramentoPadraoQualidade.getPadraoQualidade());
					
					if (valorReferenciaParametroMonitoramento != null) {
						// Redefine o valorReferencia
						coletaParametroMonitoramento
								.setValorReferencia(valorReferenciaParametroMonitoramento.getValor());
						// Redefine o resultado
						coletaParametroMonitoramento
								.setResultado(validateValorColetaParametroMonitoramento(coletaParametroMonitoramento, valorReferenciaParametroMonitoramento));
					} else {
						coletaParametroMonitoramento.setResultado(ResultadoParametroMonitoramento.SEM_REFERENCIA);
						coletaParametroMonitoramento.setValorReferencia(null);
					}
				} else {
					coletaParametroMonitoramento.setResultado(ResultadoParametroMonitoramento.SEM_REFERENCIA);
					coletaParametroMonitoramento.setValorReferencia(null);
				}
			} else {
				coletaParametroMonitoramento.setResultado(null);
				coletaParametroMonitoramento.setValorReferencia(null);
			}
		} catch (SGIException e) {
			logger.error(e.getMessage(), e);
			throw new SGIErrorException(e.getMessage());
		} catch (Exception e) {
			logger.error("Não foi possível calcular o resultado dos valores da coleta.", e);
			throw new SGIErrorException("Não foi possível calcular o resultado dos valores da coleta.");
		}
		return coletaParametroMonitoramento;
	}
	
	public ResultadoParametroMonitoramento validateValorColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento, 
			ValorReferenciaParametroMonitoramento valorReferenciaParametroMonitoramento) throws SGIException {
		
		if (coletaParametroMonitoramento != null && coletaParametroMonitoramento.getValor() != null && valorReferenciaParametroMonitoramento != null) {
			try {
				Double valorColetaParametroMonitoramento = new Double(0);
				String valor = coletaParametroMonitoramento.getValor().replaceAll(",", ".");
				valorColetaParametroMonitoramento = Double.valueOf(valor);
				
				switch (valorReferenciaParametroMonitoramento.getOperador()) {
				case ENTRE:
					if (valorColetaParametroMonitoramento >= valorReferenciaParametroMonitoramento.getValorReferenciaMinimo()
							&& valorColetaParametroMonitoramento <= valorReferenciaParametroMonitoramento.getValorReferenciaMaximo()) {
						return ResultadoParametroMonitoramento.EM_CONFORMIDADE;
					} else {
						return ResultadoParametroMonitoramento.NAO_CONFORME;
					}
				case IGUAL_A:
					if (valorColetaParametroMonitoramento.equals(valorReferenciaParametroMonitoramento.getValorReferencia())) {
						return ResultadoParametroMonitoramento.EM_CONFORMIDADE;
					} else {
						return ResultadoParametroMonitoramento.NAO_CONFORME;
					}
				case MAIOR_OU_IGUAL_A:
					if (valorColetaParametroMonitoramento >= valorReferenciaParametroMonitoramento.getValorReferencia()) {
						return ResultadoParametroMonitoramento.EM_CONFORMIDADE;
					} else {
						return ResultadoParametroMonitoramento.NAO_CONFORME;
					}
				case MENOR_OU_IGUAL_A:
					if (valorColetaParametroMonitoramento <= valorReferenciaParametroMonitoramento.getValorReferencia()) {
						return ResultadoParametroMonitoramento.EM_CONFORMIDADE;
					} else {
						return ResultadoParametroMonitoramento.NAO_CONFORME;
					}
				default: return ResultadoParametroMonitoramento.SEM_REFERENCIA;
				}
			} catch (NumberFormatException e) {
//				logger.error("Não foi possível converter o valor de resultado ["+coletaParametroMonitoramento.getValor()+"] da coleta.", e);
//				throw new SGIErrorException("Não foi possível converter o valor de resultado ["+coletaParametroMonitoramento.getValor()+"] da coleta.");
			} catch (SGIException e) {
				logger.error("Não foi possível validar . "+e.getMessage(), e);
				throw new SGIErrorException("Não foi possível validar . "+e.getMessage());
			}
		}
		return ResultadoParametroMonitoramento.SEM_REFERENCIA;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IColetaBO#validarColetaParametroMonitoramento(br.gov.ms.imasul.siriema.entity.Coleta)
	 */
	@Override
	public Coleta validarColetaParametroMonitoramento(Coleta coleta) throws SGIException {
		boolean notValid = false;
		try {
			if (coleta != null && coleta.getColetaParametroMonitoramentos() != null && !coleta.getColetaParametroMonitoramentos().isEmpty()) {
				List<ColetaParametroMonitoramento> parametrosMonitoramentoComContestacao = new ArrayList<>();
				parametrosMonitoramentoComContestacao = coletaParametroMonitoramentoBO.findAllByColetaComParametroContestadoAndSituacaoContestacao(coleta, SituacaoContestacaoColeta.PENDENTE);
				for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
					if (coletaParametroMonitoramento.getSituacao() == null) {
						if (coletaParametroMonitoramento.getValidarResultado()) {
							if (parametrosMonitoramentoComContestacao.contains(coletaParametroMonitoramento)) {
								notValid = true;
								continue;
							}
							if (coletaParametroMonitoramento.getResultado() != null && coletaParametroMonitoramento.getValor() != null && coletaParametroMonitoramento.getAmostra() == null) {
								coletaParametroMonitoramento.setSituacao(SituacaoParametroMonitoramento.VALIDADO);
							} else {
								if (coletaParametroMonitoramento.getAmostra() == null) {
									if (coletaParametroMonitoramento.getResultado() == null && coletaParametroMonitoramento.getValor() == null) {
										
										if (coletaParametroMonitoramento.getJustificativa() != null && !coletaParametroMonitoramento.getJustificativa().equals("")) {
											coletaParametroMonitoramento.setSituacao(SituacaoParametroMonitoramento.VALIDADO);
										} else {
											throw new SGIErrorException("Favor informar as justificativas dos Parâmetro de Monitoramento selecionados para validação.");
										}
									}  else {
										if (coletaParametroMonitoramento.getResultado() == null && coletaParametroMonitoramento.getValor() != null) {
											throw new SGIErrorException("Favor informar os resultados dos Parâmetros de Monitoramento selecionados para validação.");
										} else {
											if (coletaParametroMonitoramento.getResultado() != null && (coletaParametroMonitoramento.getValor() == null && coletaParametroMonitoramento.getJustificativa() != null)) {
												throw new SGIErrorException("Favor informar os valores dos Parâmetros de Monitoramento selecionados para validação.");
											} else {
												throw new SGIErrorException("Favor informar os valores e resultados dos Parâmetros de Monitoramento selecionados para validação.");
											}
										}
									}
									
								} else {
									
									if (coletaParametroMonitoramento.getAmostra().getSituacao().equals(SituacaoAmostra.JUSTIFICADA)
											&& coletaParametroMonitoramento.getAmostra().getJustificativa() != null
											&& !coletaParametroMonitoramento.getAmostra().getJustificativa().equals("")) {
										coletaParametroMonitoramento.setSituacao(SituacaoParametroMonitoramento.VALIDADO);
									} else {
										if (coletaParametroMonitoramento.getValor() != null && coletaParametroMonitoramento.getResultado() != null) {
											List<Analise> listaAnalisesPrevista = analiseBO.findAllByAmostraParametroSituacao(coletaParametroMonitoramento.getAmostra(), coletaParametroMonitoramento.getParametroMonitoramento(),  SituacaoAnalise.PREVISTA);
											if (listaAnalisesPrevista != null && !listaAnalisesPrevista.isEmpty()) {
												throw new SGIErrorException("Não é possível validar Parâmetros de Monitoramento que ainda possuam Análises previstas.");
											} else {
												coletaParametroMonitoramento.setSituacao(SituacaoParametroMonitoramento.VALIDADO);
											}
										} else {
											if (coletaParametroMonitoramento.getValor() == null && coletaParametroMonitoramento.getResultado() == null) {
												List<Analise> listaAnalisesPrevista = analiseBO.findAllByAmostraParametroSituacao(coletaParametroMonitoramento.getAmostra(), coletaParametroMonitoramento.getParametroMonitoramento(),  SituacaoAnalise.PREVISTA);
												if (listaAnalisesPrevista != null && !listaAnalisesPrevista.isEmpty()) {
													throw new SGIErrorException("Não é possível validar Parâmetros de Monitoramento que ainda possuam Análises previstas.");
												} else {
													coletaParametroMonitoramento.setSituacao(SituacaoParametroMonitoramento.VALIDADO);
												}
											} else {
												if (coletaParametroMonitoramento.getValor() != null && coletaParametroMonitoramento.getResultado() == null) {
													throw new SGIErrorException("Favor informar os resultados dos Parâmetros de Monitoramento selecionados para validação.");
												} 
											}
										}
									}
								}
							}
						} else {
							coletaParametroMonitoramento.setValidarResultado(false);
							coletaParametroMonitoramento.setResultado(null);
							coletaParametroMonitoramento.setSituacao(null);
						}
					} else {
						if (coletaParametroMonitoramento.getAmostra() == null) {
							if (coletaParametroMonitoramento.getJustificativa() == null &&
									coletaParametroMonitoramento.getResultado() == null) {
								throw new SGIErrorException("Favor informar um resultado para o parâmetro de Monitoramento já validado.");
							}
						} else {
							
							if (coletaParametroMonitoramento.getValor() != null && coletaParametroMonitoramento.getResultado() == null) {
								throw new SGIErrorException("Favor informar um resultado para o parâmetro de Monitoramento já validado.");
							}
						}
					}
				}
			} else {
				throw new SGIException("Objeto nulo.", Level.ERROR);
			}

//			 Método para validar a coleta se todos os itens de coletaParametroMonitoramento estão validos ou justificados e 
//			 se nenhuma analise possuir situação de prevista.  
			coleta = validarColeta(coleta);
			return coleta;
		} catch (Exception e) {
			 if(coleta != null && coleta.getColetaParametroMonitoramentos() != null) {
				 for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
					 SituacaoParametroMonitoramento situacao = dao.<ColetaParametroMonitoramento>findById(ColetaParametroMonitoramento.class, coletaParametroMonitoramento.getId()).getSituacao();
					 if (situacao == null) {
						 coletaParametroMonitoramento.setSituacao(null);
					 }
				 }

			 }
			throw new SGIException(e.getMessage(), Level.ERROR);
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IColetaBO#validarColetaParametroMonitoramento(br.gov.ms.imasul.siriema.entity.Coleta)
	 */
	@Override
	public Coleta aprovarColetaParametroMonitoramento(Coleta coleta) throws SGIException {
		try {
			if (coleta != null && coleta.getColetaParametroMonitoramentos() != null && !coleta.getColetaParametroMonitoramentos().isEmpty()) {
				List<ColetaParametroMonitoramento> parametrosMonitoramentoComContestacao = new ArrayList<>();
				parametrosMonitoramentoComContestacao = coletaParametroMonitoramentoBO.findAllByColetaComParametroContestadoAndSituacaoContestacao(coleta, SituacaoContestacaoColeta.PENDENTE);
				for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
					if(coletaParametroMonitoramento.getSituacao() != null) {
						if (SituacaoParametroMonitoramento.VALIDADO.equals(coletaParametroMonitoramento.getSituacao())) {
							if (coletaParametroMonitoramento.getValidarResultado()) {
								// Testa se o resultado e o valor são diferentes de nulo ou se o resultado e o valor são iguais a nulo. Ambas situações onde se pode
								// 		validar um Parâmetro de Monitoramento.
								if ((coletaParametroMonitoramento.getResultado() != null && coletaParametroMonitoramento.getValor() != null) ||
										(coletaParametroMonitoramento.getResultado() == null && coletaParametroMonitoramento.getValor() == null)) {
									if (parametrosMonitoramentoComContestacao.contains(coletaParametroMonitoramento)) {
										continue;
									}

									if (coletaParametroMonitoramento.getAmostra() != null) {
										List<Analise> listaAnalisesPrevista = analiseBO.findAllByAmostraParametroSituacao(coletaParametroMonitoramento.getAmostra(), coletaParametroMonitoramento.getParametroMonitoramento(), SituacaoAnalise.PREVISTA);
										if (listaAnalisesPrevista != null && !listaAnalisesPrevista.isEmpty()) {
											throw new SGIErrorException("Não é possível aprovar Parâmetros de Monitoramento que ainda possuam Análises previstas.");
										} else {
											coletaParametroMonitoramento.setSituacao(SituacaoParametroMonitoramento.APROVADO);
										}
									} else {
										coletaParametroMonitoramento.setSituacao(SituacaoParametroMonitoramento.APROVADO);
									}
									// Caso o valor seja diferente de nulo e o resultado igual a nulo o resultado não pode ser validado.
								} else if (coletaParametroMonitoramento.getResultado() == null && coletaParametroMonitoramento.getValor() != null) {
									throw new SGIErrorException("Favor informar os resultados dos Parâmetros de Monitoramento selecionados para aprovação.");
								}
							}
						} else {
							if (SituacaoParametroMonitoramento.APROVADO.equals(coletaParametroMonitoramento.getSituacao()) &&  coletaParametroMonitoramento.getResultado() == null) {
								throw new SGIErrorException("Favor informar os resultados dos Parâmetros de Monitoramento selecionados para aprovação.");
							}
						}
					}
				}
			} else {
				throw new SGIException("Objeto nulo.", Level.ERROR);
			}

//			 Método para validar a coleta se todos os itens de coletaParametroMonitoramento estão validos ou justificados e 
//			 se nenhuma analise possuir situação de prevista.  
			coleta = aprovarColeta(coleta);
			return coleta;
		} catch (Exception e) {

			if(coleta != null && coleta.getColetaParametroMonitoramentos() != null) {
				for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
					SituacaoParametroMonitoramento situacao = dao.<ColetaParametroMonitoramento>findById(ColetaParametroMonitoramento.class, coletaParametroMonitoramento.getId()).getSituacao();
					if(situacao != null) {
						if (situacao.equals(SituacaoParametroMonitoramento.VALIDADO)) {
							coletaParametroMonitoramento.setSituacao(SituacaoParametroMonitoramento.VALIDADO);
						}
					}
				}
			}

			throw new SGIException(e.getMessage(), Level.ERROR);
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IColetaBO#setDisableAmostra()
	 */
	@Override
	public List<Amostra> setDisableAmostra(Coleta coleta) throws SGIException {
		try {
			if (coleta != null && coleta.getAmostras() != null && !coleta.getAmostras().isEmpty()) {
				for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
					List<Analise> listaAnalises = analiseBO.getAnalisesByColetaParametroMonitoramento(coletaParametroMonitoramento);
					if (listaAnalises != null && !listaAnalises.isEmpty() ) {
						for (Analise analise : listaAnalises) {
							if (!analise.getSituacao().equals(SituacaoAnalise.PREVISTA)) {
								if (!analise.getSituacao().equals(SituacaoAnalise.CANCELADA)) {
									coletaParametroMonitoramento.getAmostra().setDisable(true);
								}
							}
						}
					}
				}
			}
		} catch (Exception e) {
			throw new SGIErrorException("Não foi possível efetuar verifição de analises prevista em amostra.");
		}
		
		return coleta.getAmostras();
	}
	
	@Override
	public List<ColetaParametroMonitoramento> atualizarValoresParametroColeta(Coleta coleta) throws SGIException {
		if (coleta != null && coleta.getColetaParametroMonitoramentos() != null 
				&& !coleta.getColetaParametroMonitoramentos().isEmpty()) {
			try {
				for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
					if (coletaParametroMonitoramento.getVisibleJustificativa()) {
						coletaParametroMonitoramento.setValor(null);
						if (coletaParametroMonitoramento.getVariavelColetaParametros() != null 
								&& !coletaParametroMonitoramento.getVariavelColetaParametros().isEmpty()) {
							for (VariavelColetaParametro variavelColetaParametro : coletaParametroMonitoramento.getVariavelColetaParametros()) {
								variavelColetaParametro.setValorVariavel(null);
							}
						}
					} else {
						coletaParametroMonitoramento.setJustificativa(null);
					}
				}
				return coleta.getColetaParametroMonitoramentos();
			} catch (Exception e) {
				throw new SGIErrorException("Não foi possível atualizar os valores de parâmetros da coleta e suas variáveis.");
			}
		} else {
			throw new SGIWarnException("Coleta obrigatória.");
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IColetaBO#findDemandaPontoMonitoramentoByColeta(br.gov.ms.imasul.siriema.entity.Coleta)
	 */
	@Override
	public List<DemandaPontoMonitoramento> findDemandaPontoMonitoramentoByColeta(Coleta coleta) throws SGIException {
		if (coleta != null && coleta.getPontoMonitoramento() != null) {
			try {
				return dao.<DemandaPontoMonitoramento> runNamedQuery("DemandaPontoMonitoramento.findAllByPontoMonitoramento").
				setParam("pontoMonitoramento", coleta.getPontoMonitoramento()).getResultList();
 			} catch (Exception e) {
				throw new SGIErrorException("Não foi possível efetuar ao consulta de Demanda do Ponto de Monitoramento.");
			}
		} else {
			return null;
		}
	}
	
	/**
	 * Método para associar o ponto de monitoramento relacionado na coleta a demanda caso não exista 
	 * @param coleta
	 * @throws SGIException
	 */
	public void linkDemandaPontoMonitoramento(Coleta coleta) throws SGIException {
		
		Boolean insertDemandaPonto = false;
		if (coleta != null && coleta.getColetaDemandas() != null && !coleta.getColetaDemandas().isEmpty()) {
//			get Lista de Demandas do Ponto de Monitoramento
			List<DemandaPontoMonitoramento> listaDemandaPontoMonitoramento = this.findDemandaPontoMonitoramentoByColeta(coleta);
			
//			Verifica se a coleta está associada a somente uma demanda
			if (coleta.getColetaDemandas().size() == 1) {
				ColetaDemanda coletaDemanda = coleta.getColetaDemandas().get(0);

//				Verifica se existe a demana associada ao ponto de monitoramento selecionado para a coleta
				for (DemandaPontoMonitoramento demandaPontoMonitoramento : listaDemandaPontoMonitoramento) {
					if (demandaPontoMonitoramento.getDemanda().equals(coletaDemanda.getDemanda())) {
						insertDemandaPonto = true;
					}
				}
				
				if (!insertDemandaPonto) {
					try {
//						Inserir a demana ao ponto de monitoramento
						DemandaPontoMonitoramento demandaPontoMonitoramento = new DemandaPontoMonitoramento();
						demandaPontoMonitoramento.setId(null);
						demandaPontoMonitoramento.setAtiva(true);
						demandaPontoMonitoramento.setDataInicio(new Date());
						demandaPontoMonitoramento.setDemandaPrincipal(true);
						demandaPontoMonitoramento.setDemanda(coletaDemanda.getDemanda());
						demandaPontoMonitoramento.setPontoMonitoramento(coleta.getPontoMonitoramento());
						dao.insert(demandaPontoMonitoramento);
					} catch (Exception e) {
						throw new SGIErrorException("Não foi possível incluir demanda para o ponto de monitoramento desta coleta.");
					}
				}
			} 
		} else {
			throw new SGIErrorException("Falha coleta e demandas obrigatória.");
		}
	}
	
	public void refreshModel(Coleta coleta) {
		coleta = coletaDAO.getEntityManager().find(Coleta.class, coleta.getId()) ;
		coleta.setSituacao(SituacaoColeta.REALIZADA);
		for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
			coletaParametroMonitoramento.setSituacao(null);
			coletaParametroMonitoramento.setResultado(null);
			coletaParametroMonitoramento.setValorReferencia(null);
		}
		
		coletaDAO.getEntityManager().persist(coleta);
	}
	
	/**
	 * Método para atualizar o Valor Referência e Resultado dos Parâmetros de uma Coleta. 
	 * @param coletaParametroMonitoramento
	 * @throws SGIException
	 */
	public ColetaParametroMonitoramento atualizarColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) {
		
		if (coletaParametroMonitoramento.getSituacao() != null) {
				calcularResultadoColetaParametroMonitoramento(coletaParametroMonitoramento); //recupera novos valorReferencia e resultado
		}
		return coletaParametroMonitoramento;
	}
	
	public List<VariavelAnalise> getVariaveisAnalise(ColetaParametroMonitoramento coletaParametroMonitoramento) throws SGIException {
		if (coletaParametroMonitoramento != null) {
			Analise analise = analiseBO.findByColetaParametroMonitoramentoSituacao(coletaParametroMonitoramento, SituacaoAnalise.REALIZADA);
			if (analise != null) {
				return dao.<VariavelAnalise>runNamedQuery("VariavelAnalise.findAllByAnalise").setParam("analise", analise).getResultList();
			}
		} 
		return null;
	}
	
	public Analise getAnaliseByColetaParametroMonitoramentoSituacao(ColetaParametroMonitoramento coletaParametroMonitoramento, SituacaoAnalise situacaoAnalise) throws SGIException {
		if (coletaParametroMonitoramento != null) {
			return analiseBO.findByColetaParametroMonitoramentoSituacao(coletaParametroMonitoramento, situacaoAnalise);
		} 
		return null;
	}
	
	@Override
	public void deleteAmostraAndColetaParametroMonitoramento(Coleta coleta, DeterminacaoParametroMonitoramento determinacaoParametroMonitoramento) {
		amostraBO.deleteAmostrasByColeta(coleta);
		coletaParametroMonitoramentoBO.deleteColetaParametroMonitoramentoByColetaAndTipoParametroMonitoramento(coleta, determinacaoParametroMonitoramento);
	}
	
	private void removeLinkAmostra(Coleta model) throws SGIException {
		try {
			if (model != null && !model.getColetaParametroMonitoramentos().isEmpty()) {
				for (ColetaParametroMonitoramento cpm : model.getColetaParametroMonitoramentos()) {
					cpm.setAmostra(null);
					dao.update(cpm);
				}
				dao.flush();
			}
		} catch (Exception e) {
			throw new SGIErrorException("Erro ao excluir Amostra.");
		}
	}

	@Override
	public Coleta invalidarParametroMonitoramentoSeHouverContestacaoPendente(Coleta model) {
		for (ColetaParametroMonitoramento parametroMonitoramento : model.getColetaParametroMonitoramentos()) {
			for (ColetaParametroMonitoramentoContestacao contestacao : parametroMonitoramento.getColetaParametroMonitoramentoContestacoes()) {
				if (SituacaoContestacaoColeta.PENDENTE.equals(contestacao.getSituacaoContestacaoColeta())) {
					parametroMonitoramento.setValidarResultado(false);
				}
			}
		}
		return model;
	}
}
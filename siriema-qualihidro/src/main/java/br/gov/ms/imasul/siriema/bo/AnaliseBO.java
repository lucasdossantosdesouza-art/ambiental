package br.gov.ms.imasul.siriema.bo;

import java.util.*;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import br.gov.ms.imasul.siriema.dao.AnaliseDAO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 *
 */
@Local(IAnaliseBO.class)
@Stateless(name = "AnaliseBO")
public class AnaliseBO extends BaseBO<Analise> implements IAnaliseBO {

	@EJB AnaliseDAO analiseDAO;
	
	@EJB IColetaBO coletaBO;
	
	@EJB IColetaParametroMonitoramentoBO coletaParametroMonitoramentoBO;

	/**
	 * 
	 */
	@Override
	public List<VariavelAnalise> getVariavelAnalises(Analise model) throws SGIException {
		try {
			return dao.<VariavelAnalise> runNamedQuery("VariavelAnalise.findAllByAnalise")
						.setParam("analise", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<Analise> getAnalisesByColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) throws SGIException {
		try {
			return dao.<Analise> runNamedQuery("Analise.findAllByColetaParametroMonitoramento")
						.setParam("coletaParametroMonitoramento", coletaParametroMonitoramento).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<Analise> findAllByAmostra(Amostra amostra) throws SGIException {
		try {
			return dao.<Analise> runNamedQuery("Analise.findAllByAmostra").setParam("amostra", amostra).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<Analise> findAllByAmostraParametroSituacao(Amostra amostra, ParametroMonitoramento parametroMonitoramento, SituacaoAnalise situacaoAnalise) throws SGIException {
		try {
			return dao.<Analise> runNamedQuery("Analise.findAllByAmostraParametroSituacao").setParam("amostra", amostra).
					setParam("situacao", situacaoAnalise).setParam("parametroMonitoramento", parametroMonitoramento).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}	
	
	/**
	 * 
	 */
	@Override
	public void deleteVariavelAnalises(Analise model) throws SGIException {
		try {
			analiseDAO.deleteVariavelAnalises(model);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getVariavelAnalises().clear();
	}

	/**
	 * 
	 */
	@Override
	public void insertVariavelAnalises(Analise model, List<VariavelAnalise> list) throws SGIException {
		deleteVariavelAnalises(model);

		for (VariavelAnalise item : list) {
			item.setAnalise(model);
			item.setId(null);
	        if (!model.getVariavelAnalises().contains(item)) {
	        	model.getVariavelAnalises().add(item);
	        }
		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public Analise save(Analise analise) throws SGIException {
		try {
			defaultValidation(analise);
			return super.save(analise);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private void defaultValidation(Analise analise) {
		validatedSaveOrUpdate(analise);
		updateValueColetaParametroMonitoramento(analise);
	}

	private void corrigirParametroMonitoramentoSeHouverContestacaoPendente(Analise model) {
		for (ColetaParametroMonitoramentoContestacao contestacao : model.getColetaParametroMonitoramento().getColetaParametroMonitoramentoContestacoes()) {
			if (SituacaoContestacaoColeta.PENDENTE.equals(contestacao.getSituacaoContestacaoColeta()) && DeterminacaoParametroMonitoramento.LABORATORIO.equals(contestacao.getColetaParametroMonitoramento().getParametroMonitoramento().getDeterminacaoValor())) {
				contestacao.setSituacaoContestacaoColeta(SituacaoContestacaoColeta.CORRIGIDA);
			}
		}
	}

	private void updateValueColetaParametroMonitoramento(Analise analise) {
		// Atualizando o valor do Parâmetro de Monitoramento na coleta com o resultado desta Análise
		ColetaParametroMonitoramento coletaParametroMonitoramento = analise.getColetaParametroMonitoramento();
		coletaParametroMonitoramento.setValor(analise.getValor());
		corrigirParametroMonitoramentoSeHouverContestacaoPendente(analise);
		// Atualizar Valor de Referência e o Resultado para Parametros já Validados e Aprovados
		coletaParametroMonitoramento = coletaBO.atualizarColetaParametroMonitoramento(coletaParametroMonitoramento);
		coletaParametroMonitoramentoBO.save(coletaParametroMonitoramento);
	}

	private void validatedSaveOrUpdate(Analise analise) {
		for(VariavelAnalise variavelAnalise : analise.getVariavelAnalises()){
			if(variavelAnalise.getOrdemVariavel() == null)
				throw new SGIException("Existe(m) variáveis de análises que não possuem uma ordem. Favor informar a equipe técnica.", SGIException.Level.ERROR);
		}
		//Verifica se Há diferentes análises com o mesmo ColetaParametroMonitoramento
		thereAreDifferentAnalyzesWithTheSameColetaParametroMonitoramento(analise, analise.getColetaParametroMonitoramento());
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public Analise saveEdit(Analise analise) throws SGIException {
		try {
			defaultValidation(analise);
			return super.save(analise);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	private void validateJustificar(Analise model){
		//Só justificar analises com situação prevista
		if (model.getSituacao() == null || !model.getSituacao().equals(SituacaoAnalise.PREVISTA)) {
			throw new SGIErrorException("Só é permitido justificar análises com situação Prevista.");
		}
		//Impedindo justificar Análises de Amostras com situação Pendente
		if(model.getColetaParametroMonitoramento() != null && model.getColetaParametroMonitoramento().getAmostra() != null && model.getColetaParametroMonitoramento().getAmostra().getSituacao().equals(SituacaoAmostra.PENDENTE)){
			throw new SGIErrorException("Não é permitido justificar Análises de Amostras com situação Pendente.");
		}
	}
	
	@Override
	public Analise justificar(Analise model, PessoaFisica tecnicoLogado) throws SGIException {
		
		validateJustificar(model);

		model.setDataHoraTermino(new Date());
		model.setTecnicoResponsavel(tecnicoLogado);
		model.setSituacao(SituacaoAnalise.JUSTIFICADA);
		model.getColetaParametroMonitoramento().setJustificativa(model.getJustificativa());
		coletaParametroMonitoramentoBO.save(model.getColetaParametroMonitoramento());
		
		save(model);
		return model;
	}
	
	private void validateRepetir(Analise model){
		if (model.getSituacao() == null || !model.getSituacao().equals(SituacaoAnalise.REALIZADA)) {
			throw new SGIErrorException("Só é permitido repetir análises com situação Realizada.");
		}
		//Análises que já possuam seus resultados aprovados não podem ser repetidas
		if (model != null && model.getColetaParametroMonitoramento().getSituacao() != null && model.getColetaParametroMonitoramento().getSituacao().equals(SituacaoParametroMonitoramento.APROVADO)) {
			throw new SGIErrorException("Não é possível repetir uma Análise que possua seu resultado aprovado.");
		}
	}

	@Override
	public Analise repetir(Analise model) throws SGIException {
		validateRepetir(model);
		
		// copiar a analise para a replicada
		Analise analise = new Analise();
		analise.setColetaParametroMonitoramento(model.getColetaParametroMonitoramento());
		analise.setDataHoraInicio(null);
		analise.setDataHoraTermino(null);
		analise.setObservacoes(null);
		analise.setResiduos(null);
		analise.setDescritivoResiduos(null);
		analise.getColetaParametroMonitoramento().setResultado(null);
		analise.getColetaParametroMonitoramento().setValor(null);
		analise.getColetaParametroMonitoramento().setValorReferencia(null);
		analise.setArquivoCalculo(null);
		analise.setTecnicoResponsavel(null);
		analise.setSituacao(SituacaoAnalise.PREVISTA);
		analise.setDataPrevista(model.getDataPrevista());
		coletaParametroMonitoramentoBO.save(analise.getColetaParametroMonitoramento());
		dao.update(analise);//É necessário usar update para chamada do merge no DAO, já que o persist do insert criaria um novo objeto ColetaParametroMonitoramento
		dao.flush();
		
		model.setSituacao(SituacaoAnalise.REPETIDA);
		dao.update(model);
		
		return analise;
	}

	public void validateRealizar(Analise analise){
		if (analise.getSituacao() == null || !analise.getSituacao().equals(SituacaoAnalise.PREVISTA)) {
			throw new SGIErrorException("Só é permitido realizar análises com situação Prevista.");
		}
		//Impedindo realizar Análises de Amostras com situação Pendente
		if(analise.getColetaParametroMonitoramento() != null && analise.getColetaParametroMonitoramento().getAmostra() != null
				&& analise.getColetaParametroMonitoramento().getAmostra().getSituacao().equals(SituacaoAmostra.PENDENTE)){
			throw new SGIErrorException("Não é permitido realizar Análises de Amostras com situação Pendente.");
		}
	}
	
	@Override
	public Analise realizar(Analise analise,PessoaFisica tecnicoLogado) throws SGIException {
		validateRealizar(analise);		
		
		analise.setSituacao(SituacaoAnalise.REALIZADA);
		analise.setTecnicoResponsavel(tecnicoLogado);
		save(analise);	
		
		return analise;
	}
	
	
	public void validateDesprezar(Analise model){
		if (model.getSituacao() == null || !model.getSituacao().equals(SituacaoAnalise.REALIZADA)) {
			throw new SGIErrorException("Somente é permitido desprezar Análises que já tenham sido realizadas.");
		}
		//Análises que já possuam seus resultados aprovados não podem ser desprezadas
		if (model != null && model.getColetaParametroMonitoramento().getSituacao() != null && model.getColetaParametroMonitoramento().getSituacao().equals(SituacaoParametroMonitoramento.APROVADO)) {
			throw new SGIErrorException("Não é possível desprezar uma Análise que possua seu resultado aprovado.");
		}
	}
	
	
	@Override
	public Analise desprezar(Analise model) throws SGIException {
		validateDesprezar(model);
		model.setSituacao(SituacaoAnalise.DESPREZADA);
		model.getColetaParametroMonitoramento().setValor(null);
		coletaParametroMonitoramentoBO.save(model.getColetaParametroMonitoramento());
		dao.update(model);
		return model;
	}

	@Override
	public List<Analise> findFiltered(Class<Analise> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {

		String sql = "Select obj from Analise obj Where 1=1 ";
		
		sql += getSqlFiltered(filters);
		
		sql += " ORDER BY obj.coletaParametroMonitoramento.amostra.numero DESC, obj.coletaParametroMonitoramento.parametroMonitoramento.nome ASC";
		
		TypedQuery<Analise> query = dao.createQuery(sql, Analise.class, new DefaultPaging(startingAt, maxPerPage));

		setParameterFiltered(filters, query);
		
		return query.getResultList();
	}

	private void setParameterFiltered(Map<String, Object> filters,
			Query query) {
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("numeroAmostra")) {
					query.setParameter("numeroAmostra", "%"+filter.getValue()+"%");
				} else if (filter.getKey().toString().equals("nomePlanoMonitoramento")) {
					query.setParameter("nomePlanoMonitoramento", "%"+filter.getValue()+"%");
				} else if (filter.getKey().toString().equals("situacaoContestacaoColeta")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), SituacaoContestacaoColeta.valueOf(filter.getValue().toString()));
				} else {
					query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			} else if (filter.getKey().toString().equals("situacao")) {
				EnumSet<SituacaoAnalise> situacoesNaoCanceladas = EnumSet.allOf(SituacaoAnalise.class);
				situacoesNaoCanceladas.remove(SituacaoAnalise.CANCELADA);
				query.setParameter("situacoesNaoCanceladas", situacoesNaoCanceladas);
			}
		}
	}

	private String getSqlFiltered(Map<String, Object> filters) {
		String sql = "";
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("numeroAmostra")) {
					sql += " AND EXISTS (SELECT cpm.amostra.id FROM ColetaParametroMonitoramento cpm, Amostra a WHERE cpm.id = obj.coletaParametroMonitoramento.id AND a.id = cpm.amostra.id AND a.numero LIKE :numeroAmostra)";
				} else if (filter.getKey().toString().equals("dataPrevista1") && filters.get("dataPrevista2") != null) {
					sql += " AND obj.dataPrevista BETWEEN :dataPrevista1 AND :dataPrevista2";
				} else if (filter.getKey().toString().equals("dataPrevista1") && filters.get("dataPrevista2") == null) {
					sql += " AND obj.dataPrevista >= :dataPrevista1";
				} else if (filter.getKey().toString().equals("dataInicioPrevista2") && filters.get("dataPrevista1") == null) {
					sql += " AND obj.dataPrevista <= :dataPrevista2";
				} else if (filter.getKey().toString().equals("dataInicio1") && filters.get("dataInicio2") != null) {
					sql += " AND obj.dataHoraInicio BETWEEN :dataInicio1 AND :dataInicio2";
				} else if (filter.getKey().toString().equals("dataInicio1") && filters.get("dataInicio2") == null) {
					sql += " AND obj.dataHoraInicio >= :dataInicio1";
				} else if (filter.getKey().toString().equals("dataInicio2") && filters.get("dataInicio1") == null) {
					sql += " AND obj.dataHoraInicio <= :dataInicio2";
				} else if (filter.getKey().toString().equals("dataTermino1") && filters.get("dataTermino2") != null) {
					sql += " AND obj.dataHoraTermino BETWEEN :dataTermino1 AND :dataTermino2";
				} else if (filter.getKey().toString().equals("dataTermino1") && filters.get("dataTermino2") == null) {
					sql += " AND obj.dataHoraTermino >= :dataTermino1";
				} else if (filter.getKey().toString().equals("dataTermino2") && filters.get("dataTermino1") == null) {
					sql += " AND obj.dataHoraTermino <= :dataTermino2";
				} else if (filter.getKey().toString().equals("tecnicoResponsavel")){
					sql += " AND obj.tecnicoResponsavel = :tecnicoResponsavel";
				} else if (filter.getKey().toString().equals("situacao")){
					sql += " AND obj.situacao = :situacao";
				} else if(filter.getKey().toString().equals("situacaoContestacaoColeta")) {
					//PESQUISA POR SITUACAO DA CONTESTACAO
					sql += " AND EXISTS (SELECT cpmc FROM ColetaParametroMonitoramentoContestacao cpmc JOIN cpmc.coletaParametroMonitoramento cpm WHERE cpm = obj.coletaParametroMonitoramento AND cpmc.situacaoContestacaoColeta = :situacaoContestacaoColeta AND cpm.parametroMonitoramento.determinacaoValor = br.gov.ms.imasul.siriema.domain.DeterminacaoParametroMonitoramento.LABORATORIO)";
				} else if (filter.getKey().toString().equals("parametroMonitoramento")){
					sql += " AND obj.coletaParametroMonitoramento.parametroMonitoramento = :parametroMonitoramento";
				} else if (filter.getKey().toString().equals("nomePlanoMonitoramento")){
					sql += " AND obj.coletaParametroMonitoramento.amostra.coleta.planoMonitoramento.nome LIKE :nomePlanoMonitoramento";
				} else if (filter.getKey().toString().equals("matriz")){
					sql += " AND obj.coletaParametroMonitoramento.matriz = :matriz";
				}
			} else if (filter.getKey().toString().equals("situacao")) {
				sql += " AND obj.situacao IN :situacoesNaoCanceladas ";
			}
		}
		return sql;
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
			Class<Analise> clazz) throws ClassNotFoundException {
		try {
			String sql = "Select count(obj) from Analise obj Where 1=1 ";
			
			sql += getSqlFiltered(filters);
			
			Query query = dao.createQuery(sql);
			
			setParameterFiltered(filters, query);
			
			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.debug(e);
		}
		return null;
	}
	
	@Override
	public List<Analise> findAll() {
		return analiseDAO.<Analise> runNamedQuery("Analise.findAll").getResultList();
	}
	
	@Override
	public List<Analise> findAll(Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException{
		return analiseDAO.findAll(startingAt, maxPerPage, order, sort);
	}
	
	@Override
	public Analise findByColetaParametroMonitoramentoSituacao(ColetaParametroMonitoramento coletaParametroMonitoramento, SituacaoAnalise situacaoAnalise) throws SGIException {
		try {
			if (coletaParametroMonitoramento != null && situacaoAnalise != null) {
				return dao.<Analise>runNamedQuery("Analise.findByColetaParametroMonitoramentoSituacao")
						.setParam("coletaParametroMonitoramento", coletaParametroMonitoramento)
						.setParam("situacao", situacaoAnalise).getSingleResult();
			} else {
				throw new SGIException("Coleta Parametro de Monitoramento e Situação - Obrigatórios para consulta.", Level.ERROR);
			}
		} catch (Exception e) {
			throw new SGIException("Não foi possível recuperar Análise por coleta parametro de monitoramento e situação.", Level.ERROR);
		}
	}
	
	@Override
	public List<Analise> findAllBySituacao(EnumSet<SituacaoAnalise> situacoes) {
		return findAllBySituacao(situacoes, 0, Integer.MAX_VALUE, null, null);
	}
	
	@Override
	public List<Analise>findAllBySituacao(EnumSet<SituacaoAnalise> situacoes, int startingAt, int maxPerPage, String sortField, String sortOrder) {
		return analiseDAO.findAllBySituacao(situacoes, startingAt, maxPerPage, sortField, sortOrder);
	}
	
	@Override
	public List<Analise> findAllNaoCanceladas() {
		return findAllNaoCanceladas(0, Integer.MAX_VALUE, null, null);
	}
	
	@Override
	public List<Analise> findAllNaoCanceladas(int startingAt, int maxPerPage, String sortField, String sortOrder) {
		EnumSet<SituacaoAnalise> situacoesNaoCanceladas = EnumSet.allOf(SituacaoAnalise.class);
		situacoesNaoCanceladas.remove(SituacaoAnalise.CANCELADA);
		return findAllBySituacao(situacoesNaoCanceladas, startingAt, maxPerPage, sortField, sortOrder);
	}
	
	@Override
	public Long findAllBySituacaoCount(EnumSet<SituacaoAnalise> situacoes) {
		return analiseDAO.findAllBySituacaoCount(situacoes);
	}
	
	
	@Override
	public Long findAllNaoCanceladasCount() {
		EnumSet<SituacaoAnalise> situacoesNaoCanceladas = EnumSet.allOf(SituacaoAnalise.class);
		situacoesNaoCanceladas.remove(SituacaoAnalise.CANCELADA);
		return findAllBySituacaoCount(situacoesNaoCanceladas);
	}
	
	@Override
	public List<Analise> findAllByParametroMonitoramentoAndPlanoMonitoramento(ParametroMonitoramento parametroMonitoramento, PlanoMonitoramento planoMonitoramento){
		return dao.<Analise> runNamedQuery("Analise.findAllByParametroMonitoramentoAndPlanoMonitoramento")
				.setParam("parametroMonitoramento", parametroMonitoramento)
				.setParam("planoMonitoramento", planoMonitoramento).getResultList();
				
	}

	@Override
	public void saveVariaveisAnalise(Analise model, List<VariavelAnalise> variaveisAnalise){
		super.save(model);
		insertVariavelAnalises(model, variaveisAnalise);
	}

	@Override
	public List<Analise> findByColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) {
		return dao.<Analise> runNamedQuery("Analise.findByColetaParametroMonitoramento")
				.setParam("coletaParametroMonitoramento", coletaParametroMonitoramento).getResultList();
	}
	
	public void thereAreDifferentAnalyzesWithTheSameColetaParametroMonitoramento(Analise analise, ColetaParametroMonitoramento coletaParametroMonitoramento){
		List<Analise> analises = findByColetaParametroMonitoramento(coletaParametroMonitoramento);
		if (analises != null) {
			if (analises.size() > 1) {
				throw new SGIException("Favor informar à equipe de suporte sobre a duplicidade desta Análise.", SGIException.Level.ERROR);
			} else {
				if (analise.getId() != null && !analises.get(0).getId().equals(analise.getId())) {
					throw new SGIException("Foi identificado uma tentativa de duplicidade desta Análise. Favor informar a equipe de suporte.", SGIException.Level.ERROR);
				}
			}
		}
	}

}
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.imasul.siriema.model.CoordenadaDMS;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.sql.Connection;
import java.util.*;

/**
 *
 */
@Default
@Local(IPontoMonitoramentoBO.class)
@Stateless(name = "PontoMonitoramentoBO")
public class PontoMonitoramentoBO extends BaseBO<PontoMonitoramento> implements IPontoMonitoramentoBO {

	@EJB IBaseBO<DemandaPontoMonitoramento> demandaPontoMonitoramentoBO;
	
	@EJB ICorpoDaguaBO corpoDaguaBO;
	
	@EJB ITipoCorpoDaguaBO tipoCorpoDaguaBO;

	@EJB ISequenciaBO sequenciaBO;

	@Inject GeoUtil geoUtil;

	@Override
	@Audited
	public void delete(PontoMonitoramento model) throws SGIException {
		Integer geometry = model.getGeometry();
		super.delete(model);
		if(geometry != null && geometry != 0){
			try {
				geoUtil.removerPontoMonitoramento(geometry);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	/**
	 *
	 */
	@Override
	public List<PontoMonitoramento> findAll() throws SGIException {
		return dao.<PontoMonitoramento> runNamedQuery("PontoMonitoramento.findAll").getResultList();
	}

	/**
	 *
	 */
	@Override
	public List<PontoMonitoramento> findFiltered(Class<PontoMonitoramento> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {
		
		List<Integer> pontosCoordenada = new ArrayList<Integer>();
		
		String sql = "SELECT obj FROM " + clazz.getSimpleName() + " obj ";

		try {

			sql += getSqlFiltered(filters, pontosCoordenada);
			

			sql += " ORDER BY obj.numero DESC";			

			
			TypedQuery<PontoMonitoramento> query = dao.createQuery(sql, PontoMonitoramento.class, new DefaultPaging(startingAt, maxPerPage));

			setParameterFiltered(query, filters, pontosCoordenada);

			return query.getResultList();

		} catch (SGIException e) {
			e.printStackTrace();
		}

		return null;
	}
	
	@Override
	public Long getRowCountFiltered(Map<String, Object> filters, Class<PontoMonitoramento> clazz) throws ClassNotFoundException {
		try {
			
			List<Integer> pontosCoordenada = new ArrayList<Integer>();

			String sql = "Select count(obj) from PontoMonitoramento obj ";
			sql += getSqlFiltered(filters, pontosCoordenada);
			
			Query query = dao.createQuery(sql);
			
			setParameterFiltered(query, filters, pontosCoordenada);
			
			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.error(e);
		}
		return null;
	}
	

	private String getSqlFiltered(Map<String, Object> filters, List<Integer> pontosCoordenada) {
		boolean auxWhere = false;
		String sql = "";
				
		
		/**
		 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
		 */
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "" && (!filter.getKey().toString().equals("tipoPessoa"))) {
				if (auxWhere == false) {
					sql += " WHERE ";
					auxWhere = true;
				} else {
					sql += " AND ";
				}
				
				if (filter.getKey().toString().equals("numero") || filter.getKey().toString().equals("codigoIMASUL") || filter.getKey().toString().equals("codigoANA")) {
					sql += " obj." + filter.getKey().toString() + " like :" + filter.getKey().toString().replace(".", "");
				} else if (filter.getKey().toString().equals("demanda")) {
					sql += " EXISTS (SELECT dpm FROM DemandaPontoMonitoramento dpm WHERE (obj.id = dpm.pontoMonitoramento.id AND dpm.demanda = :demanda) AND dpm.ativa = 1)";
				}else if(filter.getKey().toString().equals("identificacaoCliente")){
				//PESQUISA POR CPF / CNPJ / PASSAPORTE DO CLIENTE
					if(filters.containsKey("tipoPessoa")){
						if(filters.get("tipoPessoa").toString().equals("CPF")){
							sql += " EXISTS (SELECT tdc.demanda.id FROM DemandaPontoMonitoramento dpm, DemandaCliente tdc, PessoaFisica pessoa WHERE obj.id = dpm.pontoMonitoramento.id AND dpm.demanda.id = tdc.demanda.id AND pessoa.id = tdc.pessoa.id AND pessoa.cpf = :identificacaoCliente)";
						}else if(filters.get("tipoPessoa").toString().equals("PASSAPORTE")){
							sql += " EXISTS (SELECT tdc.demanda.id FROM DemandaPontoMonitoramento dpm, DemandaCliente tdc, PessoaFisica pessoa WHERE obj.id = dpm.pontoMonitoramento.id AND dpm.demanda.id = tdc.demanda.id AND pessoa.id = tdc.pessoa.id AND pessoa.passaporte = :identificacaoCliente)";
						}else if(filters.get("tipoPessoa").toString().equals("CNPJ")){
							sql += " EXISTS (SELECT tdc.demanda.id FROM DemandaPontoMonitoramento dpm, DemandaCliente tdc, PessoaJuridica pessoa WHERE obj.id = dpm.pontoMonitoramento.id AND dpm.demanda.id = tdc.demanda.id AND pessoa.id = tdc.pessoa.id AND pessoa.cnpj = :identificacaoCliente)";
						}
					}
				}else if(filter.getKey().toString().equals("nomeCliente")){
				//PESQUISA POR NOME DO CLIENTE
					sql += " (" +
							"EXISTS (SELECT tdc1.demanda.id FROM DemandaPontoMonitoramento dpm1, DemandaCliente tdc1, PessoaFisica tpessoa1 WHERE obj.id = dpm1.pontoMonitoramento.id AND dpm1.demanda.id = tdc1.demanda.id AND tpessoa1.id = tdc1.pessoa.id AND tpessoa1.nome LIKE :nomeCliente) " +
							"OR EXISTS (SELECT tdc2.demanda.id FROM DemandaPontoMonitoramento dpm2, DemandaCliente tdc2, PessoaJuridica tpessoa2 WHERE obj.id = dpm2.pontoMonitoramento.id AND dpm2.demanda.id = tdc2.demanda.id AND tpessoa2.id = tdc2.pessoa.id AND tpessoa2.razaoSocial LIKE :nomeCliente)" +
							")";
				}else if (filter.getKey().equals("coordenadaPonto")) {
					pontosCoordenada.addAll( Arrays.asList(geoUtil.pesquisaPontosPorCoordenadaMonitoramento((CoordenadaDMS) filter.getValue())) );
					if (pontosCoordenada.size() > 0) {
						sql += " obj.geometry IN :coordenadaPonto";							
					} else {
						sql += " obj.geometry = :coordenadaPonto";
					}
				}else{
				//OUTRAS CONSULTAS
					sql += " obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
				}
			}
		}
		
		
		return sql;
	}
	

	private void setParameterFiltered(Query query, Map<String, Object> filters, List<Integer> pontosCoordenada) {
		
		/**
		 *  Itera o HashMap para a definição dos parâmetros.
		 */
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("numero")	|| filter.getKey().toString().equals("codigoIMASUL") || filter.getKey().toString().equals("codigoANA")
						|| filter.getKey().toString().equals("nomeCliente")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
				}else if (filter.getKey().equals("coordenadaPonto")) {
					if (pontosCoordenada.size() > 0) {
						query.setParameter("coordenadaPonto", pontosCoordenada);							
					} else {
						query.setParameter("coordenadaPonto", 0);
					}
					
				}else if (!filter.getKey().toString().equals("tipoPessoa")){
					query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
		
	}

	@Override
	public PontoMonitoramento findByNumero(String numero) throws SGIException{
		return (PontoMonitoramento) dao.<PontoMonitoramento> runNamedQuery("PontoMonitoramento.findByNumero")
				.setParam("numero", numero).getSingleResult();
	}
	/**
	 *
	 * @param geometries Recebe uma lista (Integer) de geometries
	 * @return retorna uma lista de Pontos de Monitoramento dos geometries recebidos
	 * @throws SGIException
	 */
	@Override
	public List<PontoMonitoramento> findByGeometries(List<Integer> geometries) throws SGIException{
		if(geometries != null && geometries.size() > 0){
			try {
				String sql = "SELECT a FROM PontoMonitoramento a WHERE a.geometry IN (";
				for(int i = 0; i < geometries.size(); i++){
					if(i != 0){
						sql += ",";
					}
					sql += geometries.get(i);
				}
				sql += ")";

				BaseQuery<PontoMonitoramento> query = dao.<PontoMonitoramento> runQuery(sql);
				return query.getResultList();
			} catch (SGIException e) {
				throw new SGIException("Falha na consulta de Pontos de Monitoramento.",Level.INFO);
			}
		}else{
			return null;
		}
	}

	/**
	 *
	 */
	@Override
	public List<DemandaPontoMonitoramento> getDemandas(PontoMonitoramento model, boolean incluirInativas, boolean isPrincipal) throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("pontoMonitoramento", model);
			filters.put("demandaPrincipal", isPrincipal);
			if (!incluirInativas) {
				filters.put("ativa", true);
			}
			return demandaPontoMonitoramentoBO.findFiltered(DemandaPontoMonitoramento.class, filters, "demanda.nome");
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public List<DemandaPontoMonitoramento> getDemandasPrincipais(PontoMonitoramento model, boolean incluirInativas) throws SGIException {
		return getDemandas(model, incluirInativas, true);
	}
	
	/**
	 *
	 */
	@Override
	public List<DemandaPontoMonitoramento> getDemandasSecundarias(PontoMonitoramento model, boolean incluirInativas) throws SGIException {
		return getDemandas(model, incluirInativas, false);
	}

	/**
	 *
	 */
	private Collection<DemandaPontoMonitoramento> buildDemandas(PontoMonitoramento model,
			List<Demanda> demandasNovas,
			List<DemandaPontoMonitoramento> colecaoAtual,
			boolean isPrincipal) throws SGIException {
		
		Map<Demanda, DemandaPontoMonitoramento> map = new HashMap<Demanda, DemandaPontoMonitoramento>();
		for (DemandaPontoMonitoramento dpm : colecaoAtual) {
			map.put(dpm.getDemanda(), dpm);
		}
		List<Demanda> demandasAtuais = new ArrayList<>(map.keySet());
		
		List<Demanda> demandasParaRemover = new ArrayList<Demanda>();
		demandasParaRemover.addAll(demandasAtuais);
		demandasParaRemover.removeAll(demandasNovas);
		
		for (Demanda dRemover : demandasParaRemover) {
			DemandaPontoMonitoramento dpmRemover = map.get(dRemover);
			dpmRemover.setDataTermino(new Date());
			dpmRemover.setAtiva(false);
		}
		
		List<Demanda> demandasParaInserir = new ArrayList<Demanda>();
		demandasParaInserir.addAll(demandasNovas);
		
		DemandaPontoMonitoramento.CollectionBuilder builder = new DemandaPontoMonitoramento.CollectionBuilder();
		List<DemandaPontoMonitoramento> colecaoParaInserir = builder.owner(model).members(demandasParaInserir).principal(isPrincipal).build();
		
		for (DemandaPontoMonitoramento dpmInserir : colecaoParaInserir) {
			map.put(dpmInserir.getDemanda(), dpmInserir);
		}
		
		return map.values();
	}
	
	/**
	 *
	 */
	private void insertDemandas(PontoMonitoramento model, List<Demanda> demandasPrincipais, List<Demanda> demandasSecundarias) throws SGIException {
		Collection<DemandaPontoMonitoramento> colecaoPrincipais = buildDemandas(model, demandasPrincipais, getDemandasPrincipais(model, false), true);
		Collection<DemandaPontoMonitoramento> colecaoSecundarias = buildDemandas(model, demandasSecundarias, getDemandasSecundarias(model, false), false);
		
		deleteDemandas(model);
		
		model.getDemandas().addAll(colecaoPrincipais);
		model.getDemandas().addAll(colecaoSecundarias);
	}
	
	/**
	 * 
	 */
	private void deleteDemandas(PontoMonitoramento model) throws SGIException {
		try {
			dao.deleteCollection(model, DemandaPontoMonitoramento.class);
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
		model.getDemandas().clear();
	}
	
	/**
	 *
	 */
	@Override
	public List<PontoMonitoramentoPadraoQualidade> getPadraoQualidades(PontoMonitoramento model) throws SGIException {
		try {
			return dao.<PontoMonitoramentoPadraoQualidade> runNamedQuery("PontoMonitoramentoPadraoQualidade.findAllByPontoMonitoramento")
						.setParam("pontoMonitoramento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deletePadraoQualidades(PontoMonitoramento model) throws SGIException {
		try {
			dao.deleteCollection(model, PontoMonitoramentoPadraoQualidade.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getPadraoQualidades().clear();
	}

	/**
	 *
	 */
	private void insertPontoMonitoramentoPadraoQualidades(PontoMonitoramento model, List<PontoMonitoramentoPadraoQualidade> list) throws SGIException {
		deletePadraoQualidades(model);

		for (PontoMonitoramentoPadraoQualidade item : list) {
			validateAddPadraoQualidade(item, model.getPadraoQualidades());
			item.setId(null);
			item.setPontoMonitoramento(model);
	        if (!model.getPadraoQualidades().contains(item)) {
	        	model.getPadraoQualidades().add(item);
	        }
		}
	}

	/**
	 * Valida a adição (não adiciona) de uma nova variável na lista
	 * @param variavel Variável a ser verificada
	 * @param list Lista que receberá a variável
	 * @throws SGIException
	 */
	public void validateAddPadraoQualidade(PontoMonitoramentoPadraoQualidade variavel, List<PontoMonitoramentoPadraoQualidade> list) throws SGIException{
		//Uma mesma Matriz não pode estar vinculada a mais de um Padrão de Qualidade para um mesmo Ponto de Monitoramento
		boolean achou = false;
		int i = 0;
		while(achou == false && i < list.size()){
			if(list.get(i).getMatriz().getId().equals(variavel.getMatriz().getId())){
				achou = true;
			}else{
				i++;
			}
		}
		if(achou == true){
			throw new SGIErrorException("Uma mesma Matriz não pode estar vinculada a mais de um Padrão de Qualidade para um mesmo Ponto de Monitoramento.");
		}
	}

	/**
	 *
	 */
	@Override
	public List<PontoMonitoramentoImagem> getPontoMonitoramentoImagems(PontoMonitoramento model) throws SGIException {
		try {
			return dao.<PontoMonitoramentoImagem> runNamedQuery("PontoMonitoramentoImagem.findAllByPontoMonitoramento")
						.setParam("pontoMonitoramento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deletePontoMonitoramentoImagems(PontoMonitoramento model) throws SGIException {
		try {
			dao.deleteCollection(model, PontoMonitoramentoImagem.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getPontoMonitoramentoImagems().clear();
	}

	/**
	 *
	 */
	@Override
	public void deletePontoMonitoramentoImagem(PontoMonitoramento model, PontoMonitoramentoImagem imagem) throws SGIException {
		try {
			if (imagem != null) {
				dao.delete(imagem);
			}
		} catch (Exception e) {
			e.getStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void insertPontoMonitoramentoImagems(PontoMonitoramento model, List<PontoMonitoramentoImagem> list) throws SGIException {
		deletePontoMonitoramentoImagems(model);

		for (PontoMonitoramentoImagem item : list) {
			item.setPontoMonitoramento(model);
			item.setId(null);
	        if (!model.getPontoMonitoramentoImagems().contains(item)) {
	        	model.getPontoMonitoramentoImagems().add(item);
	        }
		}
	}

	/**
	 *
	 */
	@Override
	public PontoMonitoramento save(PontoMonitoramento model,
				List<PontoMonitoramentoPadraoQualidade> pontoMonitoramentoPadraoQualidades,
				List<Demanda> demandasPrincipais,
				List<Demanda> demandasSecundarias,
				List<PontoMonitoramentoImagem> pontoMonitoramentoImagems) throws SGIException {
		try {
			model = save(model);
			
			insertPontoMonitoramentoImagems(model, pontoMonitoramentoImagems);
			insertPontoMonitoramentoPadraoQualidades(model, pontoMonitoramentoPadraoQualidades);
			insertDemandas(model, demandasPrincipais, demandasSecundarias);
			
			return model;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	@Audited
	public PontoMonitoramento save(PontoMonitoramento model) throws SGIException {
		try {
			
			//Gerando próximo número sequencial.
			if(model.getNumero() == null || model.getNumero().isEmpty()){
				geraNumeroPontoMonitoramento(model);
			}

			// Quando Tipo de Sistema for diferente de "Águas Superficiais" e "Águas Subterrâneas", O Corpo D'água não é setado
			if (!EnumSet.of( TipoSistema.ÁGUAS_SUPERFICIAIS,	TipoSistema.ÁGUAS_SUBTERRANEAS)
					.contains(model.getTipoSistema())) {
				model.setCorpoDagua(null);
				model.setNomeCorpoDagua(null);
			} else if (model.getTipoCorpoDagua() != null 
						&& !model.getTipoCorpoDagua().getMapeado()) {
				model.setCorpoDagua(null);
				model.setNomeCorpoDagua(null);
			}
			// Quando o Corpo D'água está setado, não setar nome do corpo d'água
			if (model.getCorpoDagua() != null) {
				model.setNomeCorpoDagua(null);
			}
			// Quando Tipo de Sistema for diferente de "Águas Superficiais", Tipo de Corpo D'água é nulo
			if (!model.getTipoSistema().equals(TipoSistema.ÁGUAS_SUPERFICIAIS)) {
				model.setTipoCorpoDagua(null);
			}
			
			return model = super.save(model);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public List<PontoMonitoramento> findAllFilter(Class<PontoMonitoramento> clazz, Map<String, Object> filters)	throws SGIException {
		String sql = "SELECT obj FROM " + clazz.getSimpleName() + " obj ";
		boolean auxWhere = false;

		try {

			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "" ) {
					if (auxWhere == false) {
						sql += " where ";
						auxWhere = true;
					} else {
						sql += " and ";
					}

					if (filter.getKey().toString().equals("numero") || filter.getKey().toString().equals("codigoIMASUL")) {
						sql += " obj." + filter.getKey().toString() + " like :" + filter.getKey().toString().replace(".", "");
					} else {
						sql += " obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
					}
				}

			}

			BaseQuery<PontoMonitoramento> query = dao.<PontoMonitoramento> runQuery(sql);

			/**
			 *  Itera o HashMap para a definição dos parâmetros.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "" ) {
					if (filter.getKey().toString().equals("numero") || filter.getKey().toString().equals("codigoIMASUL")) {
						query.setParam(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
					}  else {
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

	private synchronized void geraNumeroPontoMonitoramento(PontoMonitoramento model) throws SGIException {
		String numero = sequenciaBO.getNextValue("PontoMonitoramento.numero", '0', 5);
		model.setNumero("PM" + numero);
	}

	/**
	 *
	 */
	@Override
	public JasperPrint imprimirPontoMonitoramento(String caminhoRelatorio, PontoMonitoramento model, Connection conn)
			throws SGIException, JRException {
		Map<String,Object> params = new HashMap<String,Object>();
		if (model != null) {
			try {
				params.put("id", model.getId());
				
				return JasperFillManager.fillReport(caminhoRelatorio + "/" + "qualihidro_ImpressaoPontoMonitoramento.jasper", params, conn);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIErrorException("Não foi possível imprimir a relatório de Ponto de Monitoramento.");
			}
		} else {
			throw new SGIException("Favor selecionar um item para esta operação.", Level.ERROR); 
		}
	}
	
	/**
	 *
	 */
	@Override
	public List<PontoMonitoramento> autoComplete(String numero) throws SGIException, Exception {
		if (numero.length() > 0 && !numero.equals("")) {
			return dao.<PontoMonitoramento>runNamedQuery("PontoMonitoramento.findAllByNumeroAutoComplete").setParam("numero", "%"+numero+"%").getResultList();
		} else {
			throw new SGIException("Ponto de Monitoramento não encontrada!", Level.WARNING);
		}
	}

    @Override
    public List<PontoMonitoramento> findAllCustom() throws SGIException{
        return dao.<PontoMonitoramento>runNamedQuery("PontoMonitoramento.findAllCustom").
                getResultList();
    }
    @Override
    public PontoMonitoramento findByIdCustom(Integer id) throws SGIException{
        return dao.<PontoMonitoramento>runNamedQuery("PontoMonitoramento.findByIdCustom")
                .setParam("id", id)
                .getSingleResult();

    }
	
	@Override
	public List<PontoMonitoramento> findAllByCorpoDaguaGeometry(CorpoDagua corpoDagua) throws SGIException{
		Integer margemErro = null;
		List<PontoMonitoramento> listPontos = null;
		List<Integer> pontosInt = null;

		List<CorpoDagua> listCorposDagua = new ArrayList<CorpoDagua>();

		// Caso o Corpo D'água seja Bacia ou Sub-Bacia, devem ser consideradas
		// todos os Pontos de Monitoramento inclusos na Bacia ou Sub-Bacia, pois
		// se tratam de um Corpo D'água representado por um polígono.
		if(tipoCorpoDaguaBO.findTiposCorposDaguaBySlugs(Arrays.asList("bacia", "subbacia")).contains(corpoDagua.getTipoCorpoDagua())){
			margemErro = 0;
		} else if (!corpoDagua.getTipoCorpoDagua().equals(tipoCorpoDaguaBO.findBySlug("aquifero"))) {
			// Para os outros tipos de Corpo D'água, que são representados por
			// uma linha, devem ser consideradas os Pontos de Monitoramento
			// incluso no Corpo D'água ou em um raio de 1.000m (mil metros)
			margemErro = 1000;
			// Caso o Corpos D'água seja do tipo Rio, todos os seus Trechos de
			// Rio são retornados para a pesquisa.
			if (corpoDagua.getTipoCorpoDagua().equals(tipoCorpoDaguaBO.findBySlug("rio"))) {
				listCorposDagua = corpoDaguaBO.getNodes(Integer.parseInt(corpoDagua.getId().toString()));
			}
		}

		//Incluindo o ID do rio ou techo de rio
		listCorposDagua.add(corpoDagua);

		if (listCorposDagua != null && listCorposDagua.size() > 0) {
			// Iterando para "transformar" em uma Lista de Integers com os Ids
			// dos Corpos D'água onde a busca deve ser realizada
			List<Integer> listIdsTrechosDeRio = new ArrayList<Integer>();
			for (Integer i = 0; i < listCorposDagua.size(); i++) {
				listIdsTrechosDeRio.add(listCorposDagua.get(i).getId());
			}

			// Chamando o método para a busca
			pontosInt = geoUtil.pesquisaPontoMonitoramentoPorCorposDagua(listIdsTrechosDeRio, margemErro);
		}

		//Buscando no banco
		if(pontosInt != null && pontosInt.size() > 0){
			listPontos = findByGeometries(pontosInt);
		}

		return listPontos;
	}
	
}
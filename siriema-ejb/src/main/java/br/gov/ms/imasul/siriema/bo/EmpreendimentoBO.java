package br.gov.ms.imasul.siriema.bo;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import br.gov.ms.imasul.siriema.client.MicroServiceGeoAreaImovelLicenciamentoClient;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.Wrapper.AreaImovelLicenciamentoWrapper;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.Util;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.io.ParseException;
import org.apache.commons.collections.CollectionUtils;
import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.FilterOperator;
import br.gov.ms.sgi.crud.bo.FilterOperator.Operator;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IEmpreendimentoBO.class)
@Stateless(name = "EmpreendimentoBO")

public class EmpreendimentoBO extends BaseBO<Empreendimento> implements IEmpreendimentoBO {

	private static Logger logger = Logger.getLogger(EmpreendimentoBO.class);

	@Inject
	GeoUtil geoUtil;

	@Inject @PessoaLoggedIn IPessoa pessoaLoggedIn;

	@Inject
	private ProcessoEmpreendimentoBO processoEmpreendimentoBO;

	@Inject
	private ICruzamentoEmpreendimentoBO cruzamentoEmpreendimentoBO;

	@Inject
	private ProcessoBO processoBO;

	@Inject
	private CacheBO cacheBO;

	private static double LINEAR_TOLERANCE_BUFFER = 5.0; // 5 metros
	private static double ANGULAR_TOLERANCE_BUFFER = 0.00005; // 5 metros
	private static Integer SIRGAS_2000 = 4674;

	/**
	 *
	 */
	@Override
	public List<EmpreendimentoImovel> getEmpreendimentoImoveis(Empreendimento model) throws SGIException {
		try {
			return dao.<EmpreendimentoImovel> runNamedQuery("EmpreendimentoImovel.findAllByEmpreendimento")
					.setParam("empreendimento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteEmpreendimentoImoveis(Empreendimento model) throws SGIException {
		try {
			dao.deleteCollection(model, EmpreendimentoImovel.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getEmpreendimentoImoveis().clear();
	}

	/**
	 *
	 */
	private void insertEmpreendimentoImoveis(Empreendimento model, List<EmpreendimentoImovel> list) throws SGIException {
		deleteEmpreendimentoImoveis(model);

		for (EmpreendimentoImovel item : list) {
			item.setEmpreendimento(model);
			if (!model.getEmpreendimentoImoveis().contains(item)) {
				model.getEmpreendimentoImoveis().add(item);
			}
		}
		if (model.getEmpreendimentoImoveis().isEmpty()) {
			throw new SGIErrorException("É necessário associar no mínimo um imóvel a este empreendimento.");
		}
	}

	private void insertEmpreendimentoCAR(Empreendimento model, CAR car) throws SGIException {
		if (car == null) {
			throw new SGIErrorException("É necessário associar no mínimo um imóvel a este empreendimento.");
		}
		model.setCar(car);
	}

	/**
	 *
	 */
	@Override
	public List<EmpreendimentoBacia> getEmpreendimentoBacias(Empreendimento model) throws SGIException {
		try {
			return dao.<EmpreendimentoBacia> runNamedQuery("EmpreendimentoBacia.findAllByEmpreendimento")
					.setParam("empreendimento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteEmpreendimentoBacias(Empreendimento model) throws SGIException {
		try {
			dao.deleteCollection(model, EmpreendimentoBacia.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getEmpreendimentoBacias().clear();
	}

	/**
	 *
	 */
	private void insertEmpreendimentoBacias(Empreendimento model, List<EmpreendimentoBacia> list) throws SGIException {
		deleteEmpreendimentoBacias(model);

		for (EmpreendimentoBacia item : list) {
			item.setEmpreendimento(model);
			if (!model.getEmpreendimentoBacias().contains(item)) {
				model.getEmpreendimentoBacias().add(item);
			}
		}
		if (model.getEmpreendimentoBacias().isEmpty()) {
			throw new SGIErrorException("É necessário associar no mínimo uma bacia hidrográfica a este empreendimento.");
		}
	}
	/**
	 *
	 */
	@Override
	public List<EmpreendimentoMunicipio> getEmpreendimentoMunicipios(Empreendimento model) throws SGIException {
		try {
			return dao.<EmpreendimentoMunicipio> runNamedQuery("EmpreendimentoMunicipio.findAllByEmpreendimento")
					.setParam("empreendimento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteEmpreendimentoMunicipios(Empreendimento model) throws SGIException {
		try {
			dao.deleteCollection(model, EmpreendimentoMunicipio.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getEmpreendimentoMunicipios().clear();
	}

	/**
	 *
	 */
	private void insertEmpreendimentoMunicipios(Empreendimento model, List<EmpreendimentoMunicipio> list) throws SGIException {
		deleteEmpreendimentoMunicipios(model);
		for (EmpreendimentoMunicipio item : list) {
			item.setEmpreendimento(model);
			if (!model.getEmpreendimentoMunicipios().contains(item)) {
				model.getEmpreendimentoMunicipios().add(item);
			}
		}
		if (model.getEmpreendimentoMunicipios().isEmpty()) {
			throw new SGIErrorException("É necessário associar no mínimo um município a este empreendimento.");
		}
	}

	private void deletePessoaEmpreendimentos(Empreendimento model) throws SGIException {
		try {
			dao.deleteCollection(model, PessoaEmpreendimento.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir Pessoa(s).", SGIException.Level.ERROR);
		}
		model.getPessoaEmpreendimentos().clear();
	}

	@Override
	public List<PessoaEmpreendimento> getPessoaEmpreendimentos(Empreendimento model) throws SGIException {
		try {
			return dao.<PessoaEmpreendimento> runNamedQuery("PessoaEmpreendimento.findAllByEmpreendimento")
					.setParam("empreendimento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private void insertPessoaEmpreendimentos(Empreendimento model, List<PessoaEmpreendimento> list) throws SGIException {
		deletePessoaEmpreendimentos(model);

		for (PessoaEmpreendimento item : list) {
			item.setEmpreendimento(model);
			if (!model.getPessoaEmpreendimentos().contains(item)) {
				model.getPessoaEmpreendimentos().add(item);
			}
		}
		if (model.getPessoaEmpreendimentos().isEmpty()) {
			throw new SGIErrorException("É necessário associar no mínimo uma pessoa responsável por este empreendimento.");
		}
	}

	/**
	 * Verifica se ao menos um requerente foi adicionado na lista de responsaveis, e se o usuario logado esta nela, caso
	 * nao esteja deve ser adicionado como procurador
	 * @param pessoaEmpreendimentos
	 * @return
	 */
	private boolean validatePessoas(Empreendimento model, List<PessoaEmpreendimento> pessoaEmpreendimentos){
		boolean hasRequerente = false;
		for (Iterator<PessoaEmpreendimento> iterator = pessoaEmpreendimentos.iterator(); iterator
				.hasNext();) {
			PessoaEmpreendimento pessoaEmpreendimento = (PessoaEmpreendimento) iterator
					.next();
			if(pessoaEmpreendimento.getPapel().getCodigo().equalsIgnoreCase(Papel.REQUERENTE)){
				hasRequerente = true;
			}
		}

		return hasRequerente;
	}

	private void validateSave(Empreendimento model,
							  CAR car,
							  boolean contemCar,
							  List<EmpreendimentoBacia> empreendimentoBacias,
							  List<EmpreendimentoMunicipio> empreendimentoMunicipios, List<PessoaEmpreendimento> pessoaEmpreendimentos) throws SGIException{

		/*
		 * verificando municipios
		 */
		if(empreendimentoMunicipios.isEmpty()){
			throw new SGIErrorException("Favor informar ao menos um município para o Empreendimento.");
		}

		/*
		 *verificando pessoas
		 */
		if(!validatePessoas(model, pessoaEmpreendimentos)){
			throw new SGIErrorException("Favor informar ao menos o requerente do Empreendimento.");
		}

		/*
		 *verificando o CAR
		 */
		if (contemCar) {
			if(car == null){
				throw new SGIErrorException("Favor informar um CAR ao Empreendimento.");
			}
		}

		if (!contemCar && CollectionUtils.isEmpty(model.getEmpreendimentoImoveis())) {
			throw new SGIErrorException("Favor informar um imóvel ao Empreendimento");
		}

		/*
		 * verificando Bacias
		 */
		if(empreendimentoBacias.isEmpty()){
			throw new SGIErrorException("Favor informar ao menos uma bacia para o Empreendimento.");
		}

		/*
		 * Verificando envio dos Shape Files
		 */
		Integer countShapefiles = 0;
		if(model.getShapeFileSHP() != null && !model.getShapeFileSHP().isEmpty()){
			countShapefiles++;
		}
		if(model.getShapeFileSHX() != null && !model.getShapeFileSHX().isEmpty()){
			countShapefiles++;
		}
		if(model.getShapeFileDBF() != null && !model.getShapeFileDBF().isEmpty()){
			countShapefiles++;
		}
		if(countShapefiles > 0 && countShapefiles < 3){
			model.setShapeFileSHP(null);
			model.setShapeFileSHX(null);
			model.setShapeFileDBF(null);
			throw new SGIErrorException("Não é permitido enviar apenas " + countShapefiles + " arquivo" + (countShapefiles > 1 ? "s" : "") + " do shape. Selecione os 3 arquivos (.shp, .shx, .dbf) ou deixe os campos em branco.");
		}else if(countShapefiles == 3){

			if(model.getProjecao()==null){
				throw new SGIErrorException("Favor informar a projeção do seu ShapeFile.");
			}

			/*
			 * Verificando extensão dos Shape Files
			 */
			String msgErro = null;
			if(model.getShapeFileDBF() != null && !model.getShapeFileDBF().substring(model.getShapeFileDBF().lastIndexOf('.') + 1, model.getShapeFileDBF().length()).equalsIgnoreCase("DBF")){
				model.setShapeFileDBF(null);
				msgErro = "A extensão do Arquivo Shape DBF deve ser .dbf";
			}
			if(model.getShapeFileSHX() != null && !model.getShapeFileSHX().substring(model.getShapeFileSHX().lastIndexOf('.') + 1, model.getShapeFileSHX().length()).equalsIgnoreCase("SHX")){
				model.setShapeFileSHX(null);
				msgErro = "A extensão do Arquivo Shape SHX deve ser .shx";
			}
			if(model.getShapeFileSHP() != null && !model.getShapeFileSHP().substring(model.getShapeFileSHP().lastIndexOf('.') + 1, model.getShapeFileSHP().length()).equalsIgnoreCase("SHP")){
				model.setShapeFileSHP(null);
				msgErro = "A extensão do Arquivo Shape SHP deve ser .shp";
			}
			if (model.getProjecao() == null) {
				msgErro = "Ao informar arquivos de georeferencimento a projeção também deve ser informada";
			}
			if(msgErro != null && !msgErro.isEmpty()){
				throw new SGIErrorException(msgErro);
			}
		}
		if(countShapefiles==0 && model.getTipoEmpreendimento().getShapefile()){
			throw new SGIErrorException("Esse tipo de Empreendimento requer um ShapeFile, por favor informe o ShapeFile do Empreendimento.");
		}

		if(model.getShapeFileSHP() != null){

			String shp = model.getShapeFileSHP().substring(0, model.getShapeFileSHP().indexOf("."));
			String shx = model.getShapeFileSHX().substring(0, model.getShapeFileSHX().indexOf("."));
			String dbf = model.getShapeFileDBF().substring(0, model.getShapeFileDBF().indexOf("."));

			if(!shp.equalsIgnoreCase(shx) && !shp.equalsIgnoreCase(dbf)){

				geoUtil.treatShape(model, "shapeFileSHP", "shapeFileDBF", "shapeFileSHX");
			}
		}
	}

	@Override
	@Audited
	public Empreendimento save(Empreendimento model,
							   CAR car,
							   List<EmpreendimentoBacia> empreendimentoBacias,
							   List<EmpreendimentoMunicipio> empreendimentoMunicipios, List<PessoaEmpreendimento> pessoaEmpreendimentos,
							   List<ProcessoEmpreendimento> processosEmpreendimento, Geometry geoEmpreendimento) throws SGIException {
		return save(model, car, empreendimentoBacias, empreendimentoMunicipios, pessoaEmpreendimentos, null,null);
	}

	/**
	 *
	 */
	@Override
	@Audited
	public Empreendimento save(Empreendimento model,
							   CAR car,
							   boolean contemCar,
							   List<EmpreendimentoBacia> empreendimentoBacias,
							   List<EmpreendimentoMunicipio> empreendimentoMunicipios,
							   List<PessoaEmpreendimento> pessoaEmpreendimentos, String naoValidar,
							   List<ProcessoEmpreendimento> processosEmpreendimento,
							   Geometry geoEmpreendimento) throws SGIException {
		try {

			if (model.getId() == null) {
				model.setActive(true);
			}


			validateSave(model, car, contemCar,  empreendimentoBacias,
					empreendimentoMunicipios, pessoaEmpreendimentos);

			model = super.save(model);

			dao.flush();
			if(model.getContemObrasLineares() == null){
				model.setContemObrasLineares(!contemCar);
			}

			if (model.getShapeFileSHP() != null) {
				try {
					geoUtil.saveEmpredimento(model, contemCar, car, geoEmpreendimento);
				} catch (SGIErrorException e) {
					logger.error(e.getMessage(), e);
					throw new SGIErrorException(e.getMessage());
				}
			}

			if (contemCar) {
				insertEmpreendimentoCAR(model, car);
			}

			insertEmpreendimentoBacias(model, empreendimentoBacias);

			insertEmpreendimentoMunicipios(model, empreendimentoMunicipios);

			insertPessoaEmpreendimentos(model, pessoaEmpreendimentos);

			insertProcessoVinculado(model, processosEmpreendimento);

			evictEmpreedimentoCache(model);

			updateProcessoVinculadoEmpreendimento(model);

			gerarCruzamentos(model);
			return model;
		} catch (Exception e) {
			logger.error(e.getMessage(),e);
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private void updateProcessoVinculadoEmpreendimento(Empreendimento model) {
		verificaTipoEmpreendimentoAtualizaAreaAutorizada(model);
		cacheBO.clearCache();
	}

	@Override
	public void gerarCruzamentos(Empreendimento model)  throws Exception{
		if((model.getCar() != null && model.getCar().getId() != null)) {
			List<CruzamentoEmpreendimento> cruzamentosEmpreendimento = cruzamentoEmpreendimentoBO.
					processaCruzamentosEmpreendimentos( model.getCar().getId(),null, model.getWkt(), Integer.parseInt( model.getProjecao().getCodigo() ), model.getId() );
			cruzamentoEmpreendimentoBO.salvar( cruzamentosEmpreendimento, model.getId() );
		}else if((model.getEmpreendimentoImoveis() != null &&
				model.getEmpreendimentoImoveis().get( 0 ).getImovel().getVersao() == 1)){
			List<CruzamentoEmpreendimento> cruzamentosEmpreendimento = cruzamentoEmpreendimentoBO.
					processaCruzamentosEmpreendimentos( null,model.getEmpreendimentoImoveis().get( 0 ).getImovel().getId(), model.getWkt(), Integer.parseInt( model.getProjecao().getCodigo() ), model.getId() );
			cruzamentoEmpreendimentoBO.salvar( cruzamentosEmpreendimento, model.getId() );
		}
		evictEmpreedimentoCache(model);
	}

	@Override
	public List<CruzamentoEmpreendimento> findAllCruzamentos( Integer emp) throws SGIException {
		return cruzamentoEmpreendimentoBO.buscarCruzamentos( emp );
	}

	@Override
	public List<Empreendimento> findAllByPessoa(Pessoa pessoa) throws SGIException {
		return findAllByPessoa(pessoa, 0, Integer.MAX_VALUE);
	}

	@Override
	public List<Empreendimento> findAllByPessoa(Pessoa pessoa, Integer startingAt, Integer maxPerPage) throws SGIException{
		try {
			return dao.<Empreendimento> runNamedQuery("Empreendimento.findAllByPessoa")
					.setParam("pessoa", pessoa)
					.setFirstResult(startingAt)
					.setMaxResults(maxPerPage)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Empreendimento> findAllByRequerente(Pessoa pessoa) throws SGIException {
		try {
			return dao.<Empreendimento> runNamedQuery("Empreendimento.findAllByRequerente")
					.setParam("pessoa", pessoa)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public void evictEmpreedimentoCache(Empreendimento model) {
		Object primaryKey = model.getId();
		dao.getEntityManager().getEntityManagerFactory().getCache().evict(Empreendimento.class, primaryKey);
	}

	@Override
	public List<Empreendimento> findFiltered(Class<Empreendimento> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging) throws ClassNotFoundException {
		List<FilterOperator> filterOperators = FilterOperator.serialize(filters);

		String sql = "Select obj from " + clazz.getSimpleName() + " obj Where 1=1 ";
		try {
			sql += getSqlFiltered(filters);

			if (!sorting.isEmpty()) {
				sql += " Order By ";
				sql += sorting.orderBy("obj");
			}

			TypedQuery<Empreendimento> query = dao.createQuery(sql, clazz, paging);

			setParameterFiltered(filterOperators, query);

			return query.getResultList();
		} catch (SGIException e) {
			logger.error(e);
		}
		return null;
	}

	private void setParameterFiltered(List<FilterOperator> filterOperators,
									  Query query) {
		for (FilterOperator obj : filterOperators) {
			if (obj.getValue() != null && obj.getValue() != "" ) {
				query.setParameter(obj.getKeyParam(), obj.getValue());
			}
		}
	}

	private String getSqlFiltered(Map<String, Object> filters) {
		StringBuffer sql = new StringBuffer();
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			String attr = filter.getKey();
			String param = attr.replace(".", "");

			if (filter.getValue() != null) {
				if (("car").equals(attr)) {
					sql.append(" AND obj.car IN (SELECT e.car FROM Empreendimento e WHERE e." + attr + ".numero LIKE :" + param + ")");
				} else if (("imovel").equals(attr)) {
					sql.append(" AND EXISTS (SELECT ei.id FROM EmpreendimentoImovel ei JOIN ei.imovel imovel WHERE imovel.nome " +
							"like :" + param + " AND ei.empreendimento.id = obj.id)");
				} else if (("pessoa").equals(attr)) {
					sql.append(" AND EXISTS (SELECT pe.empreendimento.id FROM PessoaEmpreendimento pe " +
							" WHERE pe.pessoa = :" + param + " AND pe.empreendimento.id = obj.id)");
				} else {
					sql.append( " And obj." + attr + " = :" + param);
				}
			}
		}
		return sql.toString();
	}

	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
									Class<Empreendimento> clazz) throws ClassNotFoundException {
		try {
			List<FilterOperator> filterOperators = FilterOperator.serialize(filters);

			String sql = "Select count(obj) from " + clazz.getSimpleName() + " obj Where 1=1 ";

			sql += getSqlFiltered(filters);

			Query query = dao.createQuery(sql);

			setParameterFiltered(filterOperators, query);
			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			// TODO: handle exception
		}
		return null;
	}

	private void insertProcessoVinculado(Empreendimento model, List<ProcessoEmpreendimento> processosEmpreendimentos) {
		deleteProcessoVinculado(model);
		for (ProcessoEmpreendimento processoVinculado : processosEmpreendimentos) {
			processoVinculado.setEmpreendimento(model);
			processoEmpreendimentoBO.save(processoVinculado);
		}

	}

	public Double getAreaFromShape(Geometry wktValida, String textCrs) throws SGIException{
		return geoUtil.getArea(wktValida,textCrs);
	}

	public String getClasseFromShape(String shapeFile) {
		try {
			return geoUtil.getClasseFromShapeFile(shapeFile);
		} catch (IOException e) {
			String message = "Ocorreu um erro durante a fase de processamento do arquivo. É possível que o formato seja inválido ou o arquivo esteja corrompido.";
			logger.error(message);
			throw new SGIErrorException(message);
		} catch (Exception e) {
			String message = "Não foi possível carregar a feição a partir de seus arquivos shape. Certifique-se de que o formato é válido e que não esteja corrompido.";
			logger.error(message);
			throw new SGIErrorException(message);
		}

	}

	private void deleteProcessoVinculado(Empreendimento model) {
		try {
			dao.deleteCollection(model, ProcessoEmpreendimento.class);
		}catch (Exception e){
			throw new SGIErrorException("Erro ao excluir Processo(s) vínculado(os).");
		}
		model.getProcessosEmpreendimento().clear();

	}

	@Override
	public List<Empreendimento> findEmpreendimentoByCar(CAR car) throws SGIException {
		try {
			return dao.<Empreendimento> runNamedQuery("Empreendimento.findEmpreendimentoByCar")
					.setParam("car", car).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public List<Empreendimento> findEmpreendimentoVinculadosAProcessosAmbientaisByCar(CAR car) throws SGIException {
		try {
			return dao.<Empreendimento> runNamedQuery("Empreendimento.findEmpreendimentoVinculadosAProcessosAmbientaisByCar")
					.setParam("car", car.getId()).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public void validaEmpreendimentoSobreImovel(Empreendimento model, Imovel imovel) throws SGIException {
		boolean taDentroDoImovel = false;

		List<AreaImovelLicenciamentoWrapper> areasImovel = new ArrayList<>();
		try {
			areasImovel = new MicroServiceGeoAreaImovelLicenciamentoClient()
					.getAreasImovelLicenciamento(imovel.getId(), Integer.parseInt(model.getProjecao().getCodigo()));
		} catch (Exception e) {
			e.printStackTrace();
		}

		for (AreaImovelLicenciamentoWrapper areaImovelLicenciamento: areasImovel) {
			if (ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL.getCodigo().equals(areaImovelLicenciamento.getClasse())) {
				String geometriaEmpreendimento = model.getWkt();
				String geometriaImovel = areaImovelLicenciamento.getWkt();

				if (model.getProjecao().getCodigo().equals( SIRGAS_2000 )) {
					taDentroDoImovel = geoUtil.geometryCovers( geometriaImovel, geometriaEmpreendimento,
							ANGULAR_TOLERANCE_BUFFER );
				} else {
					taDentroDoImovel = geoUtil.geometryCovers( geometriaImovel, geometriaEmpreendimento,
							LINEAR_TOLERANCE_BUFFER );
				}

			}
		}
		if (!taDentroDoImovel) {
			throw new SGIErrorException("O shape do empreendimento não está localizado na " +
					ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL.getValor());
		}

	}

	@Override
	public void deleteImovelEmpreendimento(Empreendimento model) throws SGIException {
		try{
			dao.deleteCollection(model, EmpreendimentoImovel.class);
		}catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getEmpreendimentoImoveis().clear();
	}

	public Double convertValorDeficit(Double valor) {
		BigDecimal valDeficitReservaLegal = new BigDecimal(valor);
		String valorFormatado = Util.getNumber(valDeficitReservaLegal, 16, 4,
				false);
		return Double.parseDouble(valorFormatado.replace(",", "."));
	}

	private void verificaTipoEmpreendimentoAtualizaAreaAutorizada(Empreendimento model) {
		List<Processo> processos = processoBO.findProcessoByEmpreeendimento(model);
		switch (model.getTipoEmpreendimento().getItem()) {
			case "9.7.2":
				for (Processo processo: processos) {
					final AproveitamentoLenhoso aproveitamentoLenhoso = dao.<AproveitamentoLenhoso>runNamedQuery("AproveitamentoLenhoso.findByProcesso").setParam("pkProcesso", processo.getPkProcesso()).getSingleResult();
					if(aproveitamentoLenhoso != null) {
						aproveitamentoLenhoso.setAreaAutorizada( model.getAreaInformada() != null ? model.getAreaInformada() : 0.00d );
						processoBO.updateProcessoComEvictCache( processo );
					}
				}
				break;
			case "9.8.2":
				for (Processo processo: processos) {
					final ExploracaoVegetal exploracaoVegetal = dao.<ExploracaoVegetal>runNamedQuery("ExploracaoVegetal.findByProcesso").setParam("pkProcesso", processo.getPkProcesso()).getSingleResult();
					if(exploracaoVegetal != null) {
						exploracaoVegetal.setAreaAutorizada( model.getAreaInformada() != null ? model.getAreaInformada() : 0.00d );
						processoBO.updateProcessoComEvictCache( processo );
					}
				}
				break;
			case "9.10.3":
			case "9.10.4":
			case "9.10.5":
			case "9.10.6":
			case "9.10.7":
				for (Processo processo: processos) {
					final SupressaoVegetal supressaoVegetal = dao.<SupressaoVegetal>runNamedQuery("SupressaoVegetal.findByProcesso").setParam("pkProcesso", processo.getPkProcesso()).getSingleResult();
					if(supressaoVegetal != null) {
						supressaoVegetal.setAreaAutorizada( model.getAreaInformada() != null ? model.getAreaInformada() : 0.00d );
						processoBO.updateProcessoComEvictCache( processo );
					}
				}
				break;
			case "9.10.8":
				for (Processo processo: processos) {
					final SupressaoVegetalFaixaServidao supressaoVegetalFaixaServidao = dao.<SupressaoVegetalFaixaServidao>runNamedQuery("AproveitamentoLenhoso.findByProcesso").setParam("pkProcesso", processo.getPkProcesso()).getSingleResult();
					if(supressaoVegetalFaixaServidao != null) {
						supressaoVegetalFaixaServidao.setAreaAutorizada( model.getAreaInformada() != null ? model.getAreaInformada() : 0.00d );
						processoBO.updateProcessoComEvictCache( processo );
					}
				}
				break;
			case "9.11.1":
			case "9.11.2":
			case "9.11.3":
			case "9.11.4":
			case "9.11.5":
			case "9.11.6":
			case "9.11.7":
			case "9.11.8":
			case "9.11.9":
				for (Processo processo: processos) {
					final ComunicadoQueima comunicadoQueima = dao.<ComunicadoQueima>runNamedQuery("AproveitamentoLenhoso.findByProcesso").setParam("pkProcesso", processo.getPkProcesso()).getSingleResult();
					if(comunicadoQueima != null) {
						comunicadoQueima.setAreaTotalQueimaControlada( model.getAreaInformada() != null ? model.getAreaInformada() : 0.00d );
						processoBO.updateProcessoComEvictCache( processo );
					}
				}
				break;
			case "9.13.0":
				for (Processo processo: processos) {
					final Prade prade = dao.<Prade>runNamedQuery("Prade.findByProcesso").setParam("pkProcesso", processo.getPkProcesso()).getSingleResult();
					if(prade != null) {
						prade.setAreaProjeto( model.getAreaInformada() != null ? model.getAreaInformada() : 0.00d );
						processoBO.updateProcessoComEvictCache( processo );
					}
				}
				break;
			case "9.14.1":
				for (Processo processo: processos) {
					final ManejoFlorestal manejoFlorestal = dao.<ManejoFlorestal>runNamedQuery("ManejoFlorestal.findByProcesso").setParam("pkProcesso", processo.getPkProcesso()).getSingleResult();
					if(manejoFlorestal != null) {
						manejoFlorestal.setAreaAutorizada( model.getAreaInformada() != null ? model.getAreaInformada() : 0.00d );
						processoBO.updateProcessoComEvictCache( processo );
					}
				}
				break;
			case "9.9.0":
			case "9.9.1":
				for (Processo processo: processos) {
					final Reflorestamento reflorestamento = dao.<Reflorestamento>runNamedQuery("Reflorestamento.findByProcesso").setParam("pkProcesso", processo.getPkProcesso()).getSingleResult();
					if(reflorestamento != null) {
						reflorestamento.setAreaAutorizadaCorte( model.getAreaInformada() != null ? model.getAreaInformada() : 0.00d );
						processoBO.updateProcessoComEvictCache( processo );
					}
				}
				break;
			case "9.12.2":
				for (Processo processo: processos) {
					final Ccrf ccrf = dao.<Ccrf>runNamedQuery("Ccrf.findByProcesso").setParam("pkProcesso", processo.getPkProcesso()).getSingleResult();
					if(ccrf != null) {
						ccrf.setAreaProjetoReflorestamento( model.getAreaInformada() != null ? model.getAreaInformada() : 0.00d );
						processoBO.updateProcessoComEvictCache( processo );
					}
				}
				break;
			default:
				return;

		}
	}

	@Override
	public String obterZonaAmortecimentoCruzamento(Empreendimento model) {
		if (model != null) {
			List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos = findAllCruzamentos(model.getId());
			String zas = "";
			for (CruzamentoEmpreendimento cruzamentoEmpreendimento : cruzamentoEmpreendimentos) {

				if (cruzamentoEmpreendimento.getClasse() == null || (cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() != 1
						&& cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() != 3)) {
					if (cruzamentoEmpreendimento.getDescricaoArea().equals("Zonas de Amortecimento")
							&& cruzamentoEmpreendimento.getValorArea() > 0) {
						zas = zas + cruzamentoEmpreendimento.getNomeArea();
					}
				}
			}

			if (!zas.isEmpty()) {
				return "Sim";
			} else {
				return "Não";
			}
		}
		return null;
	}

	@Override
	public boolean estaEmUnidadeConservacao(Empreendimento model) {
		if (model != null) {
			List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos = findAllCruzamentos( model.getId() );
			String ucs = "";
			for (CruzamentoEmpreendimento cruzamentoEmpreendimento : cruzamentoEmpreendimentos) {

				if (cruzamentoEmpreendimento.getClasse() == null ||
						(cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() != 1
								&& cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() != 3)) {
					if (cruzamentoEmpreendimento.getDescricaoArea().equals( "Unidades de Conservação" ) &&
							cruzamentoEmpreendimento.getValorArea() > 0) {
						ucs = ucs + cruzamentoEmpreendimento.getNomeArea();
					}
				}
			}

			if (!ucs.isEmpty()) {
				return true;
			}
		}
		return false;
	}

	@Override
	public String obterRioTaquariCruzamento(Empreendimento model) {
		if (model != null) {
			List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos = findAllCruzamentos(model.getId());
			String rioTaquari = "";
			for (CruzamentoEmpreendimento cruzamentoEmpreendimento : cruzamentoEmpreendimentos) {

				if (cruzamentoEmpreendimento.getClasse() == null || (cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() != 1
						&& cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() != 3)) {
					if (cruzamentoEmpreendimento.getDescricaoArea().equals("Área do Entorno do Rio Taquari 0-3 km")
							&& cruzamentoEmpreendimento.getValorArea() > 0) {
						rioTaquari = rioTaquari + cruzamentoEmpreendimento.getDescricaoArea();
					}
				}
			}
			if (!rioTaquari.isEmpty()) {
				return "Sim";
			} else {
				return "Não";
			}
		}
		return null;
	}

	@Override
	public String obterPrataFormosoCruzamento(Empreendimento model) {
		if (model != null) {
			List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos = findAllCruzamentos(model.getId());
			String prataFormoso = "";
			for (CruzamentoEmpreendimento cruzamentoEmpreendimento: cruzamentoEmpreendimentos) {

				if(cruzamentoEmpreendimento.getClasse() == null || (cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() != 1
						&& cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() != 3)){
					if( (cruzamentoEmpreendimento.getDescricaoArea().equals("Bacia do Rio Formoso e Prata")
							|| cruzamentoEmpreendimento.getDescricaoArea().equals("Área de Uso Restrito - Decreto Normativo 15.661 de 04 de maio de 2021")
						) && cruzamentoEmpreendimento.getValorArea() > 0) {
						prataFormoso = prataFormoso + cruzamentoEmpreendimento.getDescricaoArea();
					}
				}
			}

			if (!prataFormoso.isEmpty()) {
				return "Sim";
			} else {
				return "Não";
			}
		}
		return null;
	}
}
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.MicroServiceGeoAreaImovelLicenciamentoClient;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelClient;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelTcraeClient;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.repository.ImovelRepository;
import br.gov.ms.imasul.siriema.util.FileSystemUtil;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.wrapper.RespostaConsultaWrapper;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.FilterOperator;
import br.gov.ms.sgi.crud.bo.FilterOperator.Operator;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import com.vividsolutions.jts.geom.Polygonal;
import org.apache.commons.collections.CollectionUtils;
import org.opengis.feature.Feature;
import org.opengis.feature.Property;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

/**
 *
 */
@Default
@Local(IImovelBO.class)
@Stateless(name = "ImovelBO")
public class ImovelBO extends BaseBO<Imovel> implements IImovelBO {

	@Inject GeoUtil geoUtil;

	private static final String NEWLINE = System.getProperty( "line.separator" );

	/**
	 *
	 */
	@Override
	public List<CartorioImovel> getCartorioImoveis(Imovel model) throws SGIException {
		try {
			return dao.<CartorioImovel> runNamedQuery("CartorioImovel.findAllByImovel")
					.setParam("imovel", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar Dados Cartoriais.", SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteCartorioImoveis(Imovel model) throws SGIException {
		try {
			dao.deleteCollection(model, CartorioImovel.class);
		} catch (Exception e) {
			logger.debug("Erro ao excluir Dados Cartoriais.",e);
			throw new SGIException("Erro ao excluir Dados Cartoriais.", SGIException.Level.ERROR);
		}
		model.getCartorioImoveis().clear();
	}

	/**
	 *
	 */
	private void insertCartorioImoveis(Imovel model, List<CartorioImovel> list, boolean update) throws SGIException {
		List<CartorioImovel> listDelete = new ArrayList<>(  );

		for (CartorioImovel item : list) {
            if(item.getDelete() != null && item.getDelete()){
                listDelete.add( item ) ;
            }
			item.setImovelCartorio(model);
		}
        dao.deleteFromList(listDelete);
	}

	/**
	 *
	 */
	private void deletePessoaImoveis(Imovel model) throws SGIException {
		try {
			dao.deleteCollection(model, PessoaImovel.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir Proprietário(s).", SGIException.Level.ERROR);
		}
		model.getPessoaImoveis().clear();
	}

	@Override
	public List<PessoaImovel> getPessoaImoveis(Imovel model) throws SGIException {
		try {
			return dao.<PessoaImovel> runNamedQuery("PessoaImovel.findAllByImovel")
					.setParam("imovel", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public List<Pessoa> getPessoas(Imovel model) throws SGIException {
		try {
			List<Pessoa> pairs = new ArrayList<Pessoa>();
			for (PessoaImovel item : getPessoaImoveis(model)) {
				pairs.add(item.getPessoa());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}


	@Override
	public void validateAddPessoaImovel(PessoaImovel pessoaImovel,
										List<PessoaImovel> pessoaImoveis) throws SGIException {

		for (PessoaImovel obj : pessoaImoveis) {
			if (obj.getPessoa().equals(pessoaImovel.getPessoa())) {
				throw new SGIErrorException("Esta pessoa já está associada ao imóvel.");
			}
		}
	}

	private void insertPessoaImoveis(Imovel model, List<PessoaImovel> list, boolean update) throws SGIException {
		List<PessoaImovel> listDelete = new ArrayList<>(  );

		for (PessoaImovel item : list) {
			item.setImovelPessoa(model);
            if(item.getDelete() != null && item.getDelete()){
                listDelete.add( item ) ;
            }
		}
        dao.deleteFromList(listDelete);

		if (model.getPessoaImoveis().isEmpty()) {
			throw new SGIErrorException("Informe pelo menos um proprietário do imóvel.");
		}
	}

	private void validateSave(Imovel model, List<CartorioImovel> cartorioImoveis) throws SGIException{

		if (model.getAreaReservaLegal() != null && model.getAreaReservaLegal() > model.getAreaTotal()) {
			throw new SGIErrorException("A área de Reserva Legal não pode ser maior que a área Total Levantada.");
		}
		if (model.getAreaPreservacaoPermanente() != null && model.getAreaPreservacaoPermanente() > model.getAreaTotal()) {
			throw new SGIErrorException("A área de Preservacao Permanente não pode ser maior que a área Total Levantada.");
		}

		if(model.getOutrosDadosPosse() == null && model.getCartorioImoveis().isEmpty()){
			throw new SGIErrorException("O Imóvel deve possuir um dados cartorais ou ter outros dados de posse preenchido.");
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
			throw new SGIErrorException("Impossível enviar apenas " + countShapefiles + " arquivo" + (countShapefiles > 1 ? "s" : "") + ". Selecione os 3 arquivos ou deixe os campos em branco.");
		}else if(countShapefiles == 3){


			String msgErro = null;
			if(model.getShapeFileSHP() != null && !model.getShapeFileSHP().substring(model.getShapeFileSHP().lastIndexOf('.') + 1, model.getShapeFileSHP().length()).equalsIgnoreCase("SHP")){
				model.setShapeFileSHP(null);
				msgErro = "A extensão do Arquivo Shape SHP deve ser .shp";
			}
			if(model.getShapeFileSHX() != null && !model.getShapeFileSHX().substring(model.getShapeFileSHX().lastIndexOf('.') + 1, model.getShapeFileSHX().length()).equalsIgnoreCase("SHX")){
				model.setShapeFileSHX(null);
				msgErro = "A extensão do Arquivo Shape SHX deve ser .shx";
			}
			if(model.getShapeFileDBF() != null && !model.getShapeFileDBF().substring(model.getShapeFileDBF().lastIndexOf('.') + 1, model.getShapeFileDBF().length()).equalsIgnoreCase("DBF")){
				model.setShapeFileDBF(null);
				msgErro = "A extensão do Arquivo Shape DBF deve ser .dbf";
			}
			if (model.getProjecao() == null) {
				msgErro = "Ao informar arquivos de georeferencimento a projeção também deve ser informada";
			}
			if(msgErro != null && !msgErro.isEmpty()){
				throw new SGIErrorException(msgErro);
			}
		}
	}

	private void setupSave(Imovel model){
		if(model.getVersao() == null){
			model.setVersao(1);
		}

		if(model.getTipo() != null){
			if(model.getTipo().equals(TipoImovel.URBANO)){
				model.setNirf(null);
				model.setCcirIncra(null);
				model.setCertificacaoIncra(null);
				model.setAreaReservaLegal(null);
				model.setAreaPreservacaoPermanente(null);
				model.setAsinds(null);
			}else{
				model.setInscricaoMunicipal(null);
			}
		}

		if(model.getShapeFileSHP()!=null){

			geoUtil.treatShape(model, "shapeFileSHP", "shapeFileDBF", "shapeFileSHX");
		}
	}

	/**
	 *
	 */
	@Override
	@Audited
	public Imovel save(Imovel model, List<PessoaImovel> pessoaImoveis, List<CartorioImovel> cartorioImoveis, Collection<AreaImovelLicenciamento> areaImovelLicenciamentos) throws SGIException {
		try {
			boolean update = model.isPersistent();

			setupSave(model);

			validateSave(model, cartorioImoveis);



			model.setAreaImoveisLicenciamento(  new ArrayList<AreaImovelLicenciamento>(areaImovelLicenciamentos) );

			insertPessoaImoveis(model, model.getPessoaImoveis(), update);
			insertCartorioImoveis(model, model.getCartorioImoveis(), update);
			insertAreaImoveisLicenciamento(model,  model.getAreaImoveisLicenciamento(), areaImovelLicenciamentos, update);

			if(!update) {
				model = super.save( model );
			}
 			insereAreaImovelLicenciamentoGIS(model, areaImovelLicenciamentos);

			model.setAreaTotalApp( calculaAreaTotalAPP( model.getId(), Integer.parseInt( model.getProjecaoGeorreferenciamento().getCodigo()) ) );

			model = super.save(model);

			dao.flush();
			evictCache(model);

			return model;
		} catch (RollbackException e) {
			logger.error("Ocorreu um erro na camada de banco de dados e um rollback foi executado.",e);
			throw new SGIException("Ocorreu um erro inesperado e sua solicitação não pode ser concluída.", SGIException.Level.ERROR);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro na camada de banco de dados e um rollback foi executado.",e);
			throw new SGIException("Ocorreu um erro inesperado e sua solicitação não pode ser concluída.", SGIException.Level.ERROR);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private void insereAreaImovelLicenciamentoGIS(Imovel model,Collection<AreaImovelLicenciamento> feicoesShape) throws Exception {
		if(CollectionUtils.isNotEmpty(feicoesShape)){
			new MicroServiceGeoAreaImovelLicenciamentoClient().addAreasImovelLicenciamento(model, feicoesShape);
		}

	}

	@Override
	public List<Imovel> findAllByPessoaSemCar(Pessoa pessoa, QueryPaging paging) {
		try {
			return dao.<Imovel> createNamedQuery("Imovel.findAllByPessoaSemCAR", Imovel.class, paging)
					.setParameter("pessoa", pessoa)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Imovel> findAllByPessoaSemCar(Pessoa pessoa) {
		try {
			return findAllByPessoaSemCar(pessoa, new DefaultPaging());
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Long countAllByPessoaSemCar(Pessoa pessoa) {
		try {
			return (Long) dao.createNamedQuery("Imovel.countAllByPessoaSemCAR")
					.setParameter("pessoa", pessoa)
					.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Imovel> findAllByPessoaSemCarSelecao(Pessoa pessoa) {
		try {
			return dao.<Imovel> runNamedQuery("Imovel.findAllByPessoaSemCARSelecao")
					.setParam("pessoa", pessoa)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Imovel> findAllByPessoa(Pessoa pessoa) {
		try {
			return dao.<Imovel> runNamedQuery("Imovel.findAllByPessoa")
					.setParam("pessoa", pessoa)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Imovel> findAllByEmpreendimento(Empreendimento empreendimento) {
		try {
			return dao.<Imovel> runNamedQuery("Imovel.findAllByEmpreendimento")
					.setParam("empreendimento", empreendimento)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ImovelBioma> getImovelBiomas(Imovel model) throws SGIException{
		try {
			return dao.<ImovelBioma> runNamedQuery("ImovelBioma.findAllByImovel")
					.setParam("imovel", model)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private Map<String, Object> filterdAllSemCAR() {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("possuiCAR", false);
		return filters;
	}

	@Override
	public List<Imovel> findAllSemCAR(QuerySorting sorting, QueryPaging paging){
		return dao.findAllByFilter(Imovel.class, filterdAllSemCAR(), sorting, paging);
	}

	@Override
	public List<Imovel> findAllSemCAR(){
		return findAllSemCAR(new DefaultSorting(), new DefaultPaging());
	}

	@Override
	public Long countAllSemCAR(){
		return dao.countAllByFilter(Imovel.class, filterdAllSemCAR());
	}

	@Override
	public List<Imovel> findAll(Class<Imovel> clazz, Integer startingAt, Integer maxPerPage, String order, String... sort)
			throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("possuiCAR", false);

			QuerySorting querySorting = new DefaultSorting();
			if (sort != null && sort.length > 0) {
				for (int i = 0; i < sort.length; i++) {
					if (order.equals("DESCENDING")) {
						querySorting.desc(sort[i]);
					} else {
						querySorting.asc(sort[i]);
					}
				}
			}

			return dao.findAllByFilter(Imovel.class, filters, querySorting, new DefaultPaging(startingAt, maxPerPage)) ;
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
	}

	@Override
	public Long getRowCount(Class<Imovel> clazz) throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("possuiCAR", false);

			return dao.countAllByFilter(Imovel.class, filters);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na recuperação de dados.");
		}
	}

	@Override
	public List<Imovel> findFiltered(Class<Imovel> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {
		List<FilterOperator> filterOperators = FilterOperator.serialize(filters);

		String sql = "Select obj From Imovel obj "
				+ " Where obj.possuiCAR = false ";

		try {
			sql += getSqlFiltered(filterOperators);

			if (orderBy.length > 0) {
				sql += " Order By";
				for (int i = 0; i < orderBy.length; i++) {
					if(orderBy[i] != null){
						sql += " obj." + orderBy[i];
					}
					if (i < orderBy.length-1) {
						sql += ",";
					}
				}
			}

			TypedQuery<Imovel> query = dao.createQuery(sql, Imovel.class, new DefaultPaging(startingAt, maxPerPage));

			setParameterFiltered(filterOperators, query);

			return query.getResultList();
		} catch (SGIException e) {
			e.printStackTrace();
		}
		return null;
	}

	public void setParameterFiltered(List<FilterOperator> filterOperators,
									 Query query) {
		for (FilterOperator obj : filterOperators) {
			if (obj.getValue() != null && obj.getValue() != "" ) {
				query.setParameter(obj.getKeyParam(), obj.getValue());
			}
		}
	}

	private String getSqlFiltered(List<FilterOperator> filterOperators) {

		String sql = "";

		int index = 0;
		for (FilterOperator obj : filterOperators) {
			if (obj.getValue() != null && obj.getValue() != "" ) {

				if (obj.getOperator().equals(Operator.IN)) {

					if (obj.getValue() instanceof ArrayList) {
						for(int i = 0; i < ((ArrayList<?>)obj.getValue()).size(); i++){
							sql += " And EXISTS (SELECT t" + i + "."+obj.getAssociationField1() +".id FROM "+ obj.getAssociationClass().toString() +" t" + i + " WHERE t" + i + "."+obj.getAssociationField1() +".id = obj.id AND t" + i + "."+obj.getSearchField()+" = :"+obj.getSearchFieldParam()+"" + i + ")";
						}
					} else {

						if (obj.getClassCastValue() != null) {
							sql += " And EXISTS (SELECT t"+index+"."+obj.getAssociationField1() +".id FROM "+ obj.getAssociationClass().getSimpleName() +" t"+index+", " + obj.getClassCastValue().getSimpleName() + " cc WHERE t"+index+"."+obj.getAssociationField1() +".id = obj.id AND cc.id = t"+index+"."+obj.getAssociationField2() +".id AND cc."+obj.getSearchField()+" " + obj.getOperatorAssociation().getSimbol() + " :"+obj.getSearchFieldParam()+")";
						}

						else {
							sql += " And EXISTS (SELECT t"+index+"."+obj.getAssociationField1() +".id FROM "+ obj.getAssociationClass().getSimpleName() +" t"+index+" WHERE t"+index+"."+obj.getAssociationField1() +".id = obj.id AND t"+index+"."+obj.getSearchField()+" " + obj.getOperatorAssociation().getSimbol() + " :"+obj.getSearchFieldParam()+")";
						}
					}
				} else {
					sql += " And obj." + obj.getKey() + " " + obj.getOperator().getSimbol() + " :" + obj.getKeyParam();
				}
			}
			index++;
		}
		return sql;
	}

	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
									Class<Imovel> clazz) throws ClassNotFoundException {
		try {
			List<FilterOperator> filterOperators = FilterOperator.serialize(filters);

			String sql = "Select count(obj) from " + clazz.getSimpleName() + " obj Where 1=1 ";

			sql += getSqlFiltered(filterOperators);

			Query query = dao.createQuery(sql);

			setParameterFiltered(filterOperators, query);

			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.error(e);
		}
		return null;
	}

	public void evictCache(Imovel model) {
		Object primaryKey = model.getId();
		dao.getEntityManager().getEntityManagerFactory().getCache().evict(Imovel.class, primaryKey);
		Persistence.createEntityManagerFactory("xfweb").getCache().evict(br.com.nexen.florestal.model.Imovel.class, primaryKey);
	}

	/**
	 *
	 */
	@Override
	public List<ImovelMunicipio> getImovelMunicipios(Imovel model) throws SGIException {
		try {
			return dao.<ImovelMunicipio> runNamedQuery("ImovelMunicipio.findAllByImovel")
					.setParam("imovel", model).getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 *
	 */
	@Override
	public List<Municipio> getMunicipios(Imovel model) throws SGIException {
		try {
			List<Municipio> pairs = new ArrayList<Municipio>();
			for (ImovelMunicipio item : getImovelMunicipios(model)) {
				pairs.add(item.getMunicipio());
			}
			return pairs;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 *
	 */
	private void deleteImovelMunicipios(Imovel model) throws SGIException {
		try {
			dao.deleteCollection(model, ImovelMunicipio.class);
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
		model.getImovelMunicipios().clear();
	}

	/**
	 *
	 */
	private void insertImovelMunicipios(Imovel model, List<ImovelMunicipio> list) throws SGIException {
		deleteImovelMunicipios(model);

		for (ImovelMunicipio item : list) {
			item.setImovel(model);
			if (!model.getImovelMunicipios().contains(item)) {
				model.getImovelMunicipios().add(item);
			}
		}
	}

	/**
	 *
	 */
	@Audited
	@Override
	public Imovel saveMunicipios(Imovel model, List<ImovelMunicipio> imovelMunicipios) throws SGIException {
		try {
			model = super.save(model);

			insertImovelMunicipios(model, imovelMunicipios);

			evictCache(model);

			return model;
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public List<ImovelUnidadeConservacao> findAllImovelUnidadeConservacaoByImovel(Imovel imovel){
		try {
			return dao.<ImovelUnidadeConservacao> runNamedQuery("ImovelUnidadeConservacao.findAllByImovel")
					.setParam("imovel", imovel)
					.getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public List<ImovelUnidadeConservacao> findAllImovelUnidadeConservacaoByImovelAndGrupoAndDominio(
			Imovel imovel, GrupoUnidadeConservacao grupoUnidadeConservacao, DominioUnidadeConservacao dominioUnidadeConservacao){
		try {
			return dao.<ImovelUnidadeConservacao> runNamedQuery("ImovelUnidadeConservacao.findAllByImovelAndGrupoAndDominio")
					.setParam("imovel", imovel)
					.setParam("dominioUnidadeConservacao", dominioUnidadeConservacao)
					.setParam("grupoUnidadeConservacao", grupoUnidadeConservacao)
					.getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public List<Bioma> findAllBiomaByImovel(Imovel imovel) throws SGIException{
		return new ImovelRepository(dao.getEntityManager()).findAllBiomaByImovel(imovel);
	}

	@Override
	public void preProcessamentoArquivoGeorreferenciamento(Imovel model) throws SGIException {
		List<Feature> features = getFeicoesFromArquivo( model );
		preProcessamentoGeorreferenciamento(model, features, model.getProjecaoGeorreferenciamento() );
	}


	private List<Feature> getFeicoesFromArquivo(Imovel imovel) {
		try {
			File arquivoShape = FileSystemUtil.getFileFromURL( imovel.getArquivoGeorreferenciamento() );

			Projecao projecaoShape = imovel.getProjecaoGeorreferenciamento();
			if (projecaoShape == null || projecaoShape.getWkt() == null) {
				throw new SGIErrorException( "A projeção não foi informada ou não possui uma definição associada." );
			}

			List<Feature> features = geoUtil.listFeatures( geoUtil.getZipDataStore( arquivoShape ) );
			return features;

		} catch (FileNotFoundException e) {
			String message = "N&atilde;o foi poss&iacute;vel carregar seu arquivo shape, ele pode ter sido substituído e não ter sido processado. É necessário anexá-lo novamente antes de um novo processamento.";
			logger.error( message );
			throw new SGIErrorException( message );
		} catch (IOException e) {
			String message = "Ocorreu um erro durante a fase de processamento do arquivo ZIP. É possível que o formato seja inválido ou o arquivo esteja corrompido.";
			logger.error( message );
			throw new SGIErrorException( message );
		} catch (Exception e) {
			String message = "Não foi possível carregar as feições a partir de seus arquivos shape. Certifique-se de que o formato é válido e que não esteja corrompido.";
			logger.error( message );
			throw new SGIErrorException( message );
		}
	}

	@Override
	public void preProcessamentoGeorreferenciamento(Imovel model, List<Feature> features, Projecao projecao) {
		try {
			this.validarGeometrias( model, features, projecao );
		} catch (SGIException e) {
			throw e;
		} catch (Exception e) {
			String message = "Ocorreu um erro ao processar o arquivo anexado. " +
					" " + "Caso ainda não consiga processá-lo entre em contato com o nosso suporte.";
			logger.error( message );
			throw new SGIErrorException( message );
		}
	}

	private Double calculaAreaTotalAPP(
			Integer idImovel, Integer projecao) throws Exception {
		return new MicroServiceGeoAreaImovelLicenciamentoClient().getAreaTotalApp(idImovel, projecao);
	}

	private void validarGeometrias(Imovel model, List<Feature> features, Projecao projecao) {
		List<RespostaConsultaWrapper> consultaWrappers = new ArrayList<>();
		List<AreaImovelLicenciamento> areaImoveis = new ArrayList<>();

		try {

			Integer classe101 = 0;
			for(Feature feature: features){
				Integer classe = null;
				for (Property property : feature.getProperties()) {
					if (property.getName().toString().matches("(?i)classe")) {
						classe = (property.getValue() != null && property.getValue().toString().trim().length() > 0
								? Integer.valueOf(property.getValue().toString().trim())
								: null);
						break;
					}
				}
				if (classe == 101) {
					classe101 ++;
				}
				if (classe == null) {
					throw new SGIErrorException(
							"Pelo menos uma das feies informadas no seu arquivo do projeto não possui o atributo CLASSE ou este não possui valor.");
				}
				AreaImovelLicenciamento areaImovel = new AreaImovelLicenciamento(new GeoUtil().getGeometry(feature).toText(), Integer.parseInt(model.getProjecaoGeorreferenciamento().getCodigo()), classe);
				areaImoveis.add(areaImovel);
			}
			if(classe101 > 1){
				throw new SGIErrorException(
						"É permitido apenas um único polígono correspondente à feição área Total do Imóvel.");
			}

			consultaWrappers = new MicroServiceGeoAreaImovelLicenciamentoClient().validaGeo(areaImoveis);

			if (CollectionUtils.isNotEmpty(consultaWrappers)) {

				StringBuilder erros = new StringBuilder();
				erros.append("Foi identificado que pelo menos uma feição informada em seu arquivo shape possui geometria inválida ou não pode ser utilizada na projeção selecionada."
						+ NEWLINE);
				for (RespostaConsultaWrapper consultaWrapper: consultaWrappers) {

					String erro = consultaWrapper.getErro();
					String classe = consultaWrapper.getClasse().toString();
					if (erro != null) {
						ClasseAreaImovel classeAreaImovel = ClasseAreaImovel
								.findByCodigo(Integer.valueOf(classe));
						if(classeAreaImovel != null){
							erros.append("Feição inválida: <em>")
									.append(classeAreaImovel.getDescricao())
									.append("</em>. ");
							erros.append("Erro: ").append(erro + ".")
									.append(NEWLINE);
						}
					}
				}
				if (erros.length() > 0) {
					throw new SGIErrorException(erros.toString());
				}
			}
		} catch (SGIException e) {
			throw e;
		} catch (Exception e) {
			String message = "Ocorreu um erro durante a validação de geometrias";
			logger.error(message);
			throw new SGIErrorException(message);
		}
	}

	@Override
	public Map<ClasseAreaImovel, AreaImovelLicenciamento> processaArquivoGeorreferenciamento(Imovel model) throws SGIException {
		List<Feature> features = getFeicoesFromArquivo(model);
		return processaGeorreferenciamento( model, features, model.getProjecaoGeorreferenciamento() );
	}

	@Override
	public Map<ClasseAreaImovel, AreaImovelLicenciamento> processaGeorreferenciamento(Imovel model, List<Feature> features, Projecao projecao) throws SGIException {
		try {
			Map<ClasseAreaImovel, AreaImovelLicenciamento> feicoesShape = new LinkedHashMap<>();

			processaAreasImovel(model, feicoesShape, features, projecao );

			return feicoesShape;
		} catch (SGIException e) {
			throw e;
		} catch (Exception e) {
			if (e.getCause() instanceof SGIException || e.getCause().getCause() instanceof SGIException) {
				logger.error( e.toString() );
				throw new SGIWarnException( e.getCause().getCause().getMessage() );
			} else {
				String message = "Ocorreu um erro ao processar o arquivo anexado. " +
						" " + "Caso ainda não consiga processá-lo entre em contato com o nosso suporte.";
				logger.error( message );
				throw new SGIWarnException( message );
			}
		}
	}

	private void processaAreasImovel(Imovel model, Map<ClasseAreaImovel, AreaImovelLicenciamento> feicoesShape, List<Feature> features, Projecao projecao) throws Exception {
		geraAreasImovel(model, feicoesShape, features, projecao );

		if(!validaSeContemClasseAreaImovel(feicoesShape)){
			throw new SGIWarnException("Não foi encontrada uma feição área Total do Imóvel no arquivo processado.");
		}
		if(validaSobreposicaoFeicoesSobreImovel(feicoesShape)) {
			return;
		}



		for (AreaImovelLicenciamento ai : feicoesShape.values()) {
			ai.setArea( geoUtil.getArea( ai.getGeometry(), projecao.getWkt() ) );
			if (ai.getArea() <= 0.0000d && ai.getClasse().getGeometria().equals( Polygonal.class )) {
				throw new SGIErrorException( "Foi identificado que pelo menos uma feição informada em seu arquivo shape possui geometria inválida ou não pode ser utilizada na projeção selecionada." );
			}
		}
	}

	private boolean validaSeContemClasseAreaImovel(Map<ClasseAreaImovel, AreaImovelLicenciamento> feicoesShape) {
		return feicoesShape.containsKey(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);
	}

	private boolean validaSobreposicaoFeicoesSobreImovel(Map<ClasseAreaImovel, AreaImovelLicenciamento> feicoesShape) {
		if (CollectionUtils.isNotEmpty(feicoesShape.values())) {

			String geometryImovel = feicoesShape.get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL).getGeometry();

			for (AreaImovelLicenciamento areaImovelLicenciamento : feicoesShape.values()) {
				String geometry = areaImovelLicenciamento.getGeometry();

				if (geoUtil.geometryDisjoint(geometryImovel, geometry, 0)) {
					throw new SGIWarnException("Uma feição <em>"
							+ areaImovelLicenciamento.getClasse().getDescricao()
							+ "</em> não está sobreposta à feição <em>"
							+ ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL
							.getDescricao() + "</em>.");
				}
			}

		}

		return false;
	}

	private void geraAreasImovel(Imovel model, Map<ClasseAreaImovel, AreaImovelLicenciamento> feicoesShape, List<Feature> features, Projecao projecao) throws Exception {
		StringBuilder erros = new StringBuilder();

		for (Feature feature : features) {

			ClasseAreaImovel classeAreaImovel = null;
			try {
				classeAreaImovel = this.getClasseFromFeature( feature );

				if (classeAreaImovel != null ){
					if(!classeAreaImovelEhValida(classeAreaImovel)){
						throw new SGIErrorException( "Foi identificado que a feição informada "+classeAreaImovel.getCodigo()+" em seu arquivo " +
								" shape possui geometria inválida ou não pode ser utilizada na projeção selecionada." );
					}
					String geometryWKT = geoUtil.getGeometryText(feature);

					AreaImovelLicenciamento areaImovelLicenciamento = null;
					if (feicoesShape.containsKey(classeAreaImovel)) {
						areaImovelLicenciamento = feicoesShape.get(classeAreaImovel);
						areaImovelLicenciamento.setGeometry(geoUtil.geometryUnion(areaImovelLicenciamento.getGeometry(), geometryWKT));
					} else {
						areaImovelLicenciamento = new AreaImovelLicenciamento(classeAreaImovel);
						areaImovelLicenciamento.setGeometry(geometryWKT);
					}
					feicoesShape.put( classeAreaImovel, areaImovelLicenciamento);
				}
			} catch (Exception e) {
				erros.append( e.getMessage() + NEWLINE );
				continue;
			}
		}


		if (erros.length() > 0) {
			feicoesShape.clear();
			throw new SGIErrorException( erros.toString() );
		}
	}

	private boolean classeAreaImovelEhValida(ClasseAreaImovel classeAreaImovel) {
		return ClasseAreaImovel.getLicenciamento().contains(classeAreaImovel);
	}

	private ClasseAreaImovel getClasseFromFeature(Feature feature) {
		try {
			Integer classe = geoUtil.getClasseProperty( feature );
			return ClasseAreaImovel.findByCodigo( classe );

		} catch (NumberFormatException e) {
			String message = "A classe (" + e.getMessage().replace( "For input string:", "" ) + ") é inválida.";
			logger.error( message );
			throw new IllegalArgumentException( message );
		}
	}

	private void insertAreaImoveisLicenciamento(Imovel model, List<AreaImovelLicenciamento> list,
												Collection<AreaImovelLicenciamento> listGis,  boolean update) throws SGIException {
		if(update){
			deleteAreaImoveisLicenciamento( model );
		}
		for (AreaImovelLicenciamento item : list) {
			item.setImovelLicenciamento(model);
		}
		for (AreaImovelLicenciamento item : listGis) {
			item.setImovelLicenciamento(model);
		}
	}

	private void deleteAreaImoveisLicenciamento(Imovel model) throws SGIException {
		try {
			dao.deleteCollection(model, AreaImovelLicenciamento.class);
		} catch (Exception e) {
			logger.debug("Erro ao excluir Dados Cartoriais.",e);
			throw new SGIException("Erro ao excluir Dados Cartoriais.", SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Imovel> findAllByPessoaSemCARAndVersaoAtual(Pessoa pessoa) throws SGIException {
		try{
			return dao.<Imovel> runNamedQuery("Imovel.findAllByPessoaSemCARAndVersaoAtual")
					.setParam("pessoa", pessoa)
					.getResultList();
		}catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
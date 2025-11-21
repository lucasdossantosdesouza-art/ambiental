package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;

import org.apache.commons.lang.StringUtils;

import br.gov.ms.imasul.siriema.domain.PopulacaoZonaMunicipio;
import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.ArcoZona;
import br.gov.ms.imasul.siriema.entity.EixoZona;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorZona;
import br.gov.ms.imasul.siriema.entity.ZonaDiretrizEspecifica;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.imasul.siriema.entity.ZonaMunicipio;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IZonaEcologicaEconomicaBO.class)
@Stateless(name = "ZonaEcologicaEconomicaBO")
public class ZonaEcologicaEconomicaBO extends BaseBO<ZonaEcologicaEconomica> implements IZonaEcologicaEconomicaBO {
	
	@Inject
	private GeoUtil geoUtil;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<ZonaEcologicaEconomica> findFiltered(Class<ZonaEcologicaEconomica> clazz, Map<String, Object> filters) {
		String sql = "SELECT obj FROM " + clazz.getSimpleName() + " obj ";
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

					if(filter.getKey().toString().equals("recomendacaoEspecifica")) {
						sql += "exists (SELECT zde.zonaEcologicaEconomica.id FROM ZonaDiretrizEspecifica zde WHERE zde.zonaEcologicaEconomica.id = obj.id AND " +
								"zde.recomendacao = :" + filter.getKey().toString() + ")";
					} else if(filter.getKey().toString().equals("descricaoEspecifica")) {
						sql += "exists (SELECT zde.zonaEcologicaEconomica.id FROM ZonaDiretrizEspecifica zde WHERE zde.zonaEcologicaEconomica.id = obj.id AND " +
								"zde.descricao LIKE :" + filter.getKey().toString() + ")";
					} else if(filter.getKey().toString().equals("municipios")) {
						List<Municipio> municipios = (List<Municipio>) filter.getValue();
						for(int i = 0; i < municipios.size(); i++){
							if(i != 0){
								sql += " AND ";
							}
							sql += "exists (SELECT zm"+ i +".zonaEcologicaEconomica.id FROM ZonaMunicipio zm"+ i +" WHERE " + "zm"+ i +".zonaEcologicaEconomica.id = obj.id AND " +
									"zm"+ i +".municipio = :" + filter.getKey().toString() + i + ")";
						}
					} else if (filter.getKey().toString().equals("sigla")
							|| filter.getKey().toString().equals("nome")
							|| filter.getKey().toString().equals("descricao")
							|| filter.getKey().toString().equals("caracterizacao")
							|| filter.getKey().toString().equals("diretrizesGerais")) {
						sql += " obj." + filter.getKey().toString() + " LIKE :" + filter.getKey().toString().replace(".", "");
					} else {
						sql += " obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
					}
				}

			}
			sql += " ORDER BY obj.aproximacao.numero ASC, obj.nome ASC";

			BaseQuery<ZonaEcologicaEconomica> query = dao.<ZonaEcologicaEconomica> runQuery(sql);

			/**
			 *  Itera o HashMap para a definição dos parâmetros.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "" ) {
					if(filter.getKey().toString().equals("municipios")) {
						List<Municipio> municipios = (List<Municipio>) filter.getValue();
						for(int i = 0; i < municipios.size(); i++){
							query.setParam(filter.getKey().toString().replace(".", "") + i, municipios.get(i));
						}
					} else if (filter.getKey().toString().equals("sigla")
							|| filter.getKey().toString().equals("nome")
							|| filter.getKey().toString().equals("descricao")
							|| filter.getKey().toString().equals("caracterizacao")
							|| filter.getKey().toString().equals("diretrizesGerais")
							|| filter.getKey().toString().equals("descricaoEspecifica")) {
						query.setParam(filter.getKey().toString().replace(".", ""), "%" + filter.getValue() + "%");
					} else{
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
	public List<ZonaEcologicaEconomica> getOrderedList() throws SGIException {
		try {
			return dao.<ZonaEcologicaEconomica> runNamedQuery("ZonaEcologicaEconomica.getOrderedList").getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<ZonaEcologicaEconomica> findAllByNomeAndAproximacao(String nome, Aproximacao aproximacao) throws SGIException {
		try {
			return dao.<ZonaEcologicaEconomica> runNamedQuery("ZonaEcologicaEconomica.findAllByNomeAndAproximacao")
						.setParam("nome", nome)
						.setParam("aproximacao", aproximacao)
						.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ZonaEcologicaEconomica> findAllByAproximacao(Aproximacao aproximacao) throws SGIException {
		try {
			return dao.<ZonaEcologicaEconomica> runNamedQuery("ZonaEcologicaEconomica.findAllByAproximacao")
						.setParam("aproximacao", aproximacao)
						.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
	/**
	 * 
	 */
	@Override
	public List<ZonaDiretrizEspecifica> getZonaDiretrizEspecificas(ZonaEcologicaEconomica model) throws SGIException {
		try {
			return dao.<ZonaDiretrizEspecifica> runNamedQuery("ZonaDiretrizEspecifica.findAllByZonaEcologicaEconomica")
						.setParam("zonaEcologicaEconomica", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteZonaDiretrizEspecificas(ZonaEcologicaEconomica model) throws SGIException {
		try {
			dao.deleteCollection(model, ZonaDiretrizEspecifica.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getZonaDiretrizEspecificas().clear();
	}

	/**
	 * 
	 */
	private void insertZonaDiretrizEspecificas(ZonaEcologicaEconomica model, List<ZonaDiretrizEspecifica> list) throws SGIException {
		deleteZonaDiretrizEspecificas(model);

		for (ZonaDiretrizEspecifica item : list) {
			item.setZonaEcologicaEconomica(model);
	        if (!model.getZonaDiretrizEspecificas().contains(item)) {
	        	model.getZonaDiretrizEspecificas().add(item);
	        }
		}
		if (model.getZonaDiretrizEspecificas().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<ZonaMunicipio> getZonaMunicipios(ZonaEcologicaEconomica model) throws SGIException {
		try {
			return dao.<ZonaMunicipio> runNamedQuery("ZonaMunicipio.findAllByZonaEcologicaEconomica")
						.setParam("zonaEcologicaEconomica", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteZonaMunicipios(ZonaEcologicaEconomica model) throws SGIException {
		try {
			dao.deleteCollection(model, ZonaMunicipio.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getZonaMunicipios().clear();
	}

	/**
	 * 
	 */
	private void insertZonaMunicipios(ZonaEcologicaEconomica model, List<ZonaMunicipio> list) throws SGIException {
		deleteZonaMunicipios(model);

		for (ZonaMunicipio item : list) {
			item.setZonaEcologicaEconomica(model);
	        if (!model.getZonaMunicipios().contains(item)) {
	        	model.getZonaMunicipios().add(item);
	        }
		}
		if (model.getZonaMunicipios().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	/**
	 * Renomeia e move arquivos Shape para mesma pasta
	 * @param model
	 */
	private void handleShapeFiles(ZonaEcologicaEconomica model) throws SGIException{
		Map<String, String> lista = new HashMap<String, String>();
		lista.put("shp", model.getShapeFileSHP());
		lista.put("dbf", model.getShapeFileDBF());
		lista.put("shx", model.getShapeFileSHX());
		
		lista = geoUtil.sameName(lista);
		
		model.setShapeFileSHP(lista.get("shp"));
		model.setShapeFileDBF(lista.get("dbf"));
		model.setShapeFileSHX(lista.get("shx"));
	}
	
	/**
	 * Valida a adição (não adiciona) de uma nova variável na lista
	 * @param variavel Variável a ser verificada
	 * @param list Lista que receberá a variável
	 * @throws SGIException
	 */
	@Override
	public void validateAddZonaMunicipios(ZonaMunicipio variavel, List<ZonaMunicipio> list) throws SGIException{
		//Um mesmo Município não pode estar cadastrado mais de uma vez na lista
		for (ZonaMunicipio obj : list) {
			if ((obj.getMunicipio().equals(variavel.getMunicipio()))) {
				throw new SGIErrorException("Município já associado.");
			}
			if ((obj.getRepresentatividadePopulacional().equals(PopulacaoZonaMunicipio.MAIS_POPULOSO)) && (variavel.getRepresentatividadePopulacional().equals(PopulacaoZonaMunicipio.MAIS_POPULOSO))) {
				throw new SGIErrorException("Apenas um Município com representatividade populacional Mais Populoso pode ser associado.");
			}
			if ((obj.getRepresentatividadePopulacional().equals(PopulacaoZonaMunicipio.MENOS_POPULOSO)) && (variavel.getRepresentatividadePopulacional().equals(PopulacaoZonaMunicipio.MENOS_POPULOSO))) {
				throw new SGIErrorException("Apenas um Município com representatividade populacional Menos Populoso pode ser associado.");
			}
		}
	}
	
	/**
	 * Validando o envio dos ShapeFiles
	 *
	 * @param model
	 * @throws SGIException
	 */
	private void validateShapeFiles(ZonaEcologicaEconomica model) throws SGIException{
		/*
		 * Verificando envio dos Shape Files
		 */
		if(model.getShapeFileDBF() == null || model.getShapeFileDBF().isEmpty()){
			throw new SGIErrorException("O arquivo Shape DBF deve ser enviado.");
		}
		if(model.getShapeFileSHX() == null || model.getShapeFileSHX().isEmpty()){
			throw new SGIErrorException("O arquivo Shape SHX deve ser enviado.");
		}
		if(model.getShapeFileSHP() == null || model.getShapeFileSHP().isEmpty()){
			throw new SGIErrorException("O arquivo Shape SHP deve ser enviado.");
		}
		if(model.getProjecao() == null){
			throw new SGIErrorException("A projeção dos Shapes deve ser informada.");
		}		
		/*
		 * Verificando extensão dos Shape Files
		 */
		if(model.getShapeFileDBF() != null && !model.getShapeFileDBF().substring(model.getShapeFileDBF().lastIndexOf('.') + 1, model.getShapeFileDBF().length()).equalsIgnoreCase("DBF")){
			throw new SGIErrorException("A extensão do Arquivo Shape DBF deve ser .dbf");
		}
		if(model.getShapeFileSHX() != null && !model.getShapeFileSHX().substring(model.getShapeFileSHX().lastIndexOf('.') + 1, model.getShapeFileSHX().length()).equalsIgnoreCase("SHX")){
			throw new SGIErrorException("A extensão do Arquivo Shape SHX deve ser .shx");
		}
		if(model.getShapeFileSHP() != null && !model.getShapeFileSHP().substring(model.getShapeFileSHP().lastIndexOf('.') + 1, model.getShapeFileSHP().length()).equalsIgnoreCase("SHP")){
			throw new SGIErrorException("A extensão do Arquivo Shape SHP deve ser .shp");
		}
	}

	/**
	 * Validando método save, assegurando que os valores preenchidos sigam as regras de negócio
	 *
	 * @param model
	 * @throws SGIException
	 */
	private void validateSave(ZonaEcologicaEconomica model, 
			List<ZonaDiretrizEspecifica> zonaDiretrizEspecificas,
			List<ZonaMunicipio> zonaMunicipios) throws SGIException{
		//Validando o envio dos ShapeFiles
		validateShapeFiles(model);
		//Validando a seleção de pelo menos uma Diretriz específica
		if(zonaDiretrizEspecificas == null || zonaDiretrizEspecificas.size() < 1){
			throw new SGIErrorException("A Zona Ecológica Econômica deve possuir pelo menos uma Diretriz Específica de Uso do Solo.");
		}
		//Validando seleção de pelo menos um Município
		if(zonaMunicipios == null || zonaMunicipios.size() < 1){
			throw new SGIErrorException("Adicione pelo menos um Município abrangido pela Zona Ecológica Econômica.");
		}
		//Validando cadastro de duas Zonas Ecológicas Econômicas com mesmo nome e mesma Aproximação
		List<ZonaEcologicaEconomica> resultado = this.findAllByNomeAndAproximacao(model.getNome(), model.getAproximacao());
		resultado.remove(model);
		if(resultado != null && resultado.size() > 0){
			throw new SGIErrorException("Já existe uma Zona Ecológica Econômica com o mesmo nome e mesma Aproximação.");
		}
	}
	
	private void insertSisla(ZonaEcologicaEconomica model, List<ZonaMunicipio> zonaMunicipios) throws SGIException{
		if(model.getId() != null){
			List<String> municipios = new ArrayList<String>();			
			for(ZonaMunicipio zm : zonaMunicipios) {
				municipios.add(zm.getMunicipio().getNome());
			}
			geoUtil.removerZonaEcologicaEconomica(model.getId());
			geoUtil.inserirZonaEcologicaEconomica(
					model.getShapeFileSHP(),
					model.getShapeFileSHX(),
					model.getShapeFileDBF(),
					model.getProjecao().getCodigo(),
					model.getId(),
					model.getSigla(),
					model.getNome(),
					model.getAreaTotalAproximada(),
					model.getAproximacao().getId(),
					StringUtils.join(municipios.toArray(), ", "));
		}else{
			throw new SGIErrorException("Erro ao inserir Zona Ecológica Econômica no SISLA.");
		}
	}
	
	@Override
	@Audited
	public void delete(ZonaEcologicaEconomica model) throws SGIException {
		//Verificando se há dependência com Arcos de Expansão
		List<ArcoZona> arcoZonas = dao.<ArcoZona> runNamedQuery("ArcoZona.findAllByZonaEcologicaEconomica")
				.setParam("zonaEcologicaEconomica", model).getResultList();
		if (arcoZonas != null && arcoZonas.size() > 0) {
			throw new SGIErrorException("Esta Zona Ecológica Econômica está associada a um Arco de Expansão e não pode ser excluída.");
		}
		//Verificando se há dependência com Eixos de Desenvolvimento
		List<EixoZona> eixoZonas = dao.<EixoZona> runNamedQuery("EixoZona.findAllByZonaEcologicaEconomica")
				.setParam("zonaEcologicaEconomica", model).getResultList();
		if (eixoZonas != null && eixoZonas.size() > 0) {
			throw new SGIErrorException("Esta Zona Ecológica Econômica está associada a um Eixo de Desenvolvimento e não pode ser excluída.");
		}
		//Verificando se há dependência com Potenciais Corredores de Biodiversidade
		List<PotencialCorredorZona> potencialCorredorZonas = dao.<PotencialCorredorZona> runNamedQuery("PotencialCorredorZona.findAllByZonaEcologicaEconomica")
				.setParam("zonaEcologicaEconomica", model).getResultList();
		if (potencialCorredorZonas != null && potencialCorredorZonas.size() > 0) {
			throw new SGIErrorException("Esta Zona Ecológica Econômica está associada a um Potencial Corredor de Biodiversidade e não pode ser excluída.");
		}
		
		Integer idZona = model.getId(); 
		
		super.delete(model);
		
		//Integração com o SISLA
		geoUtil.removerZonaEcologicaEconomica(idZona);
	}
	
	/**
	 * 
	 */
	@Override
	@Audited
	public ZonaEcologicaEconomica save(ZonaEcologicaEconomica model, 
		List<ZonaDiretrizEspecifica> zonaDiretrizEspecificas,
		List<ZonaMunicipio> zonaMunicipios) throws SGIException {
		
		boolean insercao = false;
		if(model.getId() == null){
			insercao = true;
		}
		try {
			//Validações
			validateSave(model,
				zonaDiretrizEspecificas,
				zonaMunicipios
			);
			
			//Renomeia e move arquivos Shape para mesma pasta
			handleShapeFiles(model);
			
			//Integracao com SISLA, caso seja uma edição
			if(insercao == false){
				insertSisla(model, zonaMunicipios);
			}
			
			//Inserção no banco
			model = super.save(model);
			insertZonaDiretrizEspecificas(model, zonaDiretrizEspecificas);
			insertZonaMunicipios(model, zonaMunicipios);
    	
			//Integracao com SISLA, caso seja inserção
			if(insercao == true){
				dao.flush();
				insertSisla(model, zonaMunicipios);
			}
			return model;
		} catch (Exception e) {
			//Na inclusão, caso ocorra algum erro, não insere no banco nem no SISLA
			if(insercao == true){
				dao.flush();
				Integer idExcuir = model.getId();
				this.deleteZonaMunicipios(model);
				this.deleteZonaDiretrizEspecificas(model);
				super.delete(model);
				if(idExcuir != null){
					geoUtil.removerZonaEcologicaEconomica(idExcuir);
				}
			}
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
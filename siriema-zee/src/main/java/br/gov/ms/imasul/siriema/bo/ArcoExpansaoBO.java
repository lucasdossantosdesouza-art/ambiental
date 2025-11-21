package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;

import org.apache.commons.lang.StringUtils;

import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.ArcoAcaoGovernamental;
import br.gov.ms.imasul.siriema.entity.ArcoExpansao;
import br.gov.ms.imasul.siriema.entity.ArcoMunicipio;
import br.gov.ms.imasul.siriema.entity.ArcoPotencialCorredor;
import br.gov.ms.imasul.siriema.entity.ArcoRamoAtividade;
import br.gov.ms.imasul.siriema.entity.ArcoZona;
import br.gov.ms.imasul.siriema.entity.EixoArco;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorBiodiversidade;
import br.gov.ms.imasul.siriema.entity.RamoAtividade;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IArcoExpansaoBO.class)
@Stateless(name = "ArcoExpansaoBO")
public class ArcoExpansaoBO extends BaseBO<ArcoExpansao> implements IArcoExpansaoBO {
	
	@Inject
	private GeoUtil geoUtil;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<ArcoExpansao> findFiltered(Class<ArcoExpansao> clazz, Map<String, Object> filters) {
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

					if(filter.getKey().toString().equals("atividadeEconomica")) {
						List<RamoAtividade> atividades = (List<RamoAtividade>) filter.getValue();
						for(int i = 0; i < atividades.size(); i++){
							if(i != 0){
								sql += " AND ";
							}
							sql += "exists (SELECT ara"+ i +".arcoExpansao.id FROM ArcoRamoAtividade ara"+ i +" WHERE " + "ara"+ i +".arcoExpansao.id = obj.id AND " +
									"ara"+ i +".ramoAtividade = :" + filter.getKey().toString() + i + ")";
						}
					}else if(filter.getKey().toString().equals("municipios")) {
						List<Municipio> municipios = (List<Municipio>) filter.getValue();
						for(int i = 0; i < municipios.size(); i++){
							if(i != 0){
								sql += " AND ";
							}
							sql += "exists (SELECT am"+ i +".arcoExpansao.id FROM ArcoMunicipio am"+ i +" WHERE " + "am"+ i +".arcoExpansao.id = obj.id AND " +
									"am"+ i +".municipio = :" + filter.getKey().toString() + i + ")";
						}
					}else if(filter.getKey().toString().equals("zonaEcologicaEconomica")) {
						List<ZonaEcologicaEconomica> zonas = (List<ZonaEcologicaEconomica>) filter.getValue();
						for(int i = 0; i < zonas.size(); i++){
							if(i != 0){
								sql += " AND ";
							}
							sql += "exists (SELECT az"+ i +".arcoExpansao.id FROM ArcoZona az"+ i +" WHERE " + "az"+ i +".arcoExpansao.id = obj.id AND " +
									"az"+ i +".zonaEcologicaEconomica = :" + filter.getKey().toString() + i + ")";
						}
					}else if(filter.getKey().toString().equals("potencialCorredorBiodiversidade")) {
						List<PotencialCorredorBiodiversidade> corredores = (List<PotencialCorredorBiodiversidade>) filter.getValue();
						for(int i = 0; i < corredores.size(); i++){
							if(i != 0){
								sql += " AND ";
							}
							sql += "exists (SELECT apc"+ i +".arcoExpansao.id FROM ArcoPotencialCorredor apc"+ i +" WHERE " + "apc"+ i +".arcoExpansao.id = obj.id AND " +
									"apc"+ i +".potencialCorredorBiodiversidade = :" + filter.getKey().toString() + i + ")";
						}
					}else if(filter.getKey().toString().equals("tipoAcaoGovernamental")) {
						sql += "exists (SELECT aag.arcoExpansao.id FROM ArcoAcaoGovernamental aag WHERE aag.arcoExpansao.id = obj.id AND " +
								"aag.tipoAcaoGovernamental = :" + filter.getKey().toString() + ")";
					}else if(filter.getKey().toString().equals("descricaoAcaoGovernamental")) {
						sql += "exists (SELECT aag.arcoExpansao.id FROM ArcoAcaoGovernamental aag WHERE aag.arcoExpansao.id = obj.id AND " +
								"aag.descricao LIKE :" + filter.getKey().toString() + ")";
					}else if (filter.getKey().toString().equals("sigla")
							|| filter.getKey().toString().equals("nome")
							|| filter.getKey().toString().equals("descricao")) {
						sql += " obj." + filter.getKey().toString() + " LIKE :" + filter.getKey().toString().replace(".", "");
					} else {
						sql += " obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
					}
				}

			}
			sql += " ORDER BY obj.aproximacao.numero ASC, obj.nome ASC";

			BaseQuery<ArcoExpansao> query = dao.<ArcoExpansao> runQuery(sql);

			/**
			 *  Itera o HashMap para a definição dos parâmetros.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "" ) {
					if(filter.getKey().toString().equals("atividadeEconomica")) {
						List<RamoAtividade> atividades = (List<RamoAtividade>) filter.getValue();
						for(int i = 0; i < atividades.size(); i++){
							query.setParam(filter.getKey().toString().replace(".", "") + i, atividades.get(i));
						}
					}else if(filter.getKey().toString().equals("municipios")) {
						List<Municipio> municipios = (List<Municipio>) filter.getValue();
						for(int i = 0; i < municipios.size(); i++){
							query.setParam(filter.getKey().toString().replace(".", "") + i, municipios.get(i));
						}
					}else if(filter.getKey().toString().equals("zonaEcologicaEconomica")) {
						List<ZonaEcologicaEconomica> zonas = (List<ZonaEcologicaEconomica>) filter.getValue();
						for(int i = 0; i < zonas.size(); i++){
							query.setParam(filter.getKey().toString().replace(".", "") + i, zonas.get(i));
						}
					}else if(filter.getKey().toString().equals("potencialCorredorBiodiversidade")) {
						List<PotencialCorredorBiodiversidade> corredores = (List<PotencialCorredorBiodiversidade>) filter.getValue();
						for(int i = 0; i < corredores.size(); i++){
							query.setParam(filter.getKey().toString().replace(".", "") + i, corredores.get(i));
						}
					}else if (filter.getKey().toString().equals("sigla")
							|| filter.getKey().toString().equals("nome")
							|| filter.getKey().toString().equals("descricao")
							|| filter.getKey().toString().equals("descricaoAcaoGovernamental")) {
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
	public List<ArcoExpansao> getOrderedList() throws SGIException {
		try {
			return dao.<ArcoExpansao> runNamedQuery("ArcoExpansao.getOrderedList").getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<ArcoExpansao> findAllByNomeAndAproximacao(String nome, Aproximacao aproximacao) throws SGIException {
		try {
			return dao.<ArcoExpansao> runNamedQuery("ArcoExpansao.findAllByNomeAndAproximacao")
						.setParam("nome", nome)
						.setParam("aproximacao", aproximacao)
						.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ArcoExpansao> findAllByAproximacao(Aproximacao aproximacao) throws SGIException {
		try {
			return dao.<ArcoExpansao> runNamedQuery("ArcoExpansao.findAllByAproximacao")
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
	public List<ArcoAcaoGovernamental> getArcoAcaoGovernamentais(ArcoExpansao model) throws SGIException {
		try {
			return dao.<ArcoAcaoGovernamental> runNamedQuery("ArcoAcaoGovernamental.findAllByArcoExpansao")
						.setParam("arcoExpansao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteArcoAcaoGovernamentais(ArcoExpansao model) throws SGIException {
		try {
			dao.deleteCollection(model, ArcoAcaoGovernamental.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getArcoAcaoGovernamentais().clear();
	}

	/**
	 * 
	 */
	private void insertArcoAcaoGovernamentais(ArcoExpansao model, List<ArcoAcaoGovernamental> list) throws SGIException {
		deleteArcoAcaoGovernamentais(model);

		for (ArcoAcaoGovernamental item : list) {
			item.setArcoExpansao(model);
	        if (!model.getArcoAcaoGovernamentais().contains(item)) {
	        	model.getArcoAcaoGovernamentais().add(item);
	        }
		}
		if (model.getArcoAcaoGovernamentais().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	/**
	 * 
	 */
	@Override
	public List<ArcoPotencialCorredor> getArcoPotencialCorredors(ArcoExpansao model) throws SGIException {
		try {
			return dao.<ArcoPotencialCorredor> runNamedQuery("ArcoPotencialCorredor.findAllByArcoExpansao")
						.setParam("arcoExpansao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 *
	 */
	@Override
	public List<PotencialCorredorBiodiversidade> getPotenciaisCorredoresBiodiversidade(ArcoExpansao model) throws SGIException {
		try {
			List<ArcoPotencialCorredor> arcoPotenciaisCorredores = this.getArcoPotencialCorredors(model);
			List<PotencialCorredorBiodiversidade> potenciaisCorredoresBiodiversidade = new ArrayList<PotencialCorredorBiodiversidade>();

			for(ArcoPotencialCorredor item : arcoPotenciaisCorredores) {
				potenciaisCorredoresBiodiversidade.add(item.getPotencialCorredorBiodiversidade());
			}

			return potenciaisCorredoresBiodiversidade;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}	
	
	/**
	 * 
	 */
	private void deleteArcoPotencialCorredors(ArcoExpansao model) throws SGIException {
		try {
			dao.deleteCollection(model, ArcoPotencialCorredor.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getArcoPotencialCorredors().clear();
	}

	/**
	 * 
	 */
	private void insertArcoPotencialCorredors(ArcoExpansao model, List<ArcoPotencialCorredor> list) throws SGIException {
		deleteArcoPotencialCorredors(model);

		for (ArcoPotencialCorredor item : list) {
			item.setArcoExpansao(model);
	        if (!model.getArcoPotencialCorredors().contains(item)) {
	        	model.getArcoPotencialCorredors().add(item);
	        }
		}
		/*if (model.getArcoPotencialCorredors().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}*/
	}
	/**
	 * 
	 */
	@Override
	public List<ArcoMunicipio> getArcoMunicipios(ArcoExpansao model) throws SGIException {
		try {
			return dao.<ArcoMunicipio> runNamedQuery("ArcoMunicipio.findAllByArcoExpansao")
						.setParam("arcoExpansao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 *
	 */
	@Override
	public List<Municipio> getMunicipios(ArcoExpansao model) throws SGIException {
		try {
			List<ArcoMunicipio> arcoMunicipios = this.getArcoMunicipios(model);
			List<Municipio> municipios = new ArrayList<Municipio>();

			for(ArcoMunicipio item : arcoMunicipios) {
				municipios.add(item.getMunicipio());
			}

			return municipios;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteArcoMunicipios(ArcoExpansao model) throws SGIException {
		try {
			dao.deleteCollection(model, ArcoMunicipio.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getArcoMunicipios().clear();
	}

	/**
	 * 
	 */
	private void insertArcoMunicipios(ArcoExpansao model, List<ArcoMunicipio> list) throws SGIException {
		deleteArcoMunicipios(model);

		for (ArcoMunicipio item : list) {
			item.setArcoExpansao(model);
	        if (!model.getArcoMunicipios().contains(item)) {
	        	model.getArcoMunicipios().add(item);
	        }
		}
		if (model.getArcoMunicipios().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	/**
	 * 
	 */
	@Override
	public List<ArcoZona> getArcoZonas(ArcoExpansao model) throws SGIException {
		try {
			return dao.<ArcoZona> runNamedQuery("ArcoZona.findAllByArcoExpansao")
						.setParam("arcoExpansao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 *
	 */
	@Override
	public List<ZonaEcologicaEconomica> getZonas(ArcoExpansao model) throws SGIException {
		try {
			List<ArcoZona> arcoZonas = this.getArcoZonas(model);
			List<ZonaEcologicaEconomica> zonas = new ArrayList<ZonaEcologicaEconomica>();

			for(ArcoZona item : arcoZonas) {
				zonas.add(item.getZonaEcologicaEconomica());
			}

			return zonas;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteArcoZonas(ArcoExpansao model) throws SGIException {
		try {
			dao.deleteCollection(model, ArcoZona.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getArcoZonas().clear();
	}

	/**
	 * 
	 */
	private void insertArcoZonas(ArcoExpansao model, List<ArcoZona> list) throws SGIException {
		deleteArcoZonas(model);

		for (ArcoZona item : list) {
			item.setArcoExpansao(model);
	        if (!model.getArcoZonas().contains(item)) {
	        	model.getArcoZonas().add(item);
	        }
		}
		if (model.getArcoZonas().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	/**
	 * 
	 */
	@Override
	public List<ArcoRamoAtividade> getArcoRamoAtividades(ArcoExpansao model) throws SGIException {
		try {
			return dao.<ArcoRamoAtividade> runNamedQuery("ArcoRamoAtividade.findAllByArcoExpansao")
						.setParam("arcoExpansao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteArcoRamoAtividades(ArcoExpansao model) throws SGIException {
		try {
			dao.deleteCollection(model, ArcoRamoAtividade.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getArcoRamoAtividades().clear();
	}

	/**
	 * 
	 */
	private void insertArcoRamoAtividades(ArcoExpansao model, List<ArcoRamoAtividade> list) throws SGIException {
		deleteArcoRamoAtividades(model);

		for (ArcoRamoAtividade item : list) {
			item.setArcoExpansao(model);
	        if (!model.getArcoRamoAtividades().contains(item)) {
	        	model.getArcoRamoAtividades().add(item);
	        }
		}
		if (model.getArcoRamoAtividades().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	/**
	 *
	 */
	@Override
	public List<ArcoPotencialCorredor> getArcoPotencialCorredors(ArcoExpansao model, List<PotencialCorredorBiodiversidade> corredores) throws SGIException {
		try {
			List<ArcoPotencialCorredor> arcoPotencialCorredor = new ArrayList<ArcoPotencialCorredor>();
			
			for(PotencialCorredorBiodiversidade item : corredores) {
				ArcoPotencialCorredor registro = new ArcoPotencialCorredor();
				registro.setArcoExpansao(model);
				registro.setPotencialCorredorBiodiversidade(item);
				arcoPotencialCorredor.add(registro);
			}

			return arcoPotencialCorredor;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 *
	 */
	@Override
	public List<ArcoMunicipio> getArcoMunicipios(ArcoExpansao model, List<Municipio> municipios) throws SGIException {
		try {
			List<ArcoMunicipio> arcoMunicipio = new ArrayList<ArcoMunicipio>();
			
			for(Municipio item : municipios) {
				ArcoMunicipio registro = new ArcoMunicipio();
				registro.setArcoExpansao(model);
				registro.setMunicipio(item);
				arcoMunicipio.add(registro);
			}

			return arcoMunicipio;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 *
	 */
	private List<ArcoZona> getArcoZonas(ArcoExpansao model, List<ZonaEcologicaEconomica> zona) throws SGIException {
		try {
			List<ArcoZona> arcoZonas = new ArrayList<ArcoZona>();
			
			for(ZonaEcologicaEconomica item : zona) {
				ArcoZona registro = new ArcoZona();
				registro.setArcoExpansao(model);
				registro.setZonaEcologicaEconomica(item);
				arcoZonas.add(registro);
			}

			return arcoZonas;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * Validando o envio dos ShapeFiles
	 *
	 * @param model
	 * @throws SGIException
	 */
	private void validateShapeFiles(ArcoExpansao model) throws SGIException{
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
	private void validateSave(ArcoExpansao model,
			List<ArcoAcaoGovernamental> arcoAcaoGovernamentais,
			List<ArcoPotencialCorredor> arcoPotencialCorredors,
			List<ArcoMunicipio> arcoMunicipios,
			List<ArcoZona> arcoZonas,
			List<ArcoRamoAtividade> arcoRamoAtividades) throws SGIException{
		//Validando o envio dos ShapeFiles
		validateShapeFiles(model);
		//Validando existência de Atividade Econômica associada
		if(arcoRamoAtividades == null || arcoRamoAtividades.size() < 1){
			throw new SGIErrorException("O Arco de Expansão deve possuir pelo menos uma Atividade Econômica associada.");
		}
		//Validando existência de Ação Governamental associada
		if(arcoAcaoGovernamentais == null || arcoAcaoGovernamentais.size() < 1){
			throw new SGIErrorException("O Arco de Expansão deve possuir pelo menos uma Ação Governamental associada.");
		}
		//Validando existência de Município associado
		if(arcoMunicipios == null || arcoMunicipios.size() < 1){
			throw new SGIErrorException("O Arco de Expansão deve possuir pelo menos um Município associado.");
		}
		//Validando existência de Zona Ecológica Econômica associada
		if(arcoZonas == null || arcoZonas.size() < 1){
			throw new SGIErrorException("O Arco de Expansão deve possuir pelo menos uma Zona Ecológica Econômica associada.");
		}
		//Validando cadastro de dois Arcos de Expansão com mesmo nome e mesma Aproximação
		List<ArcoExpansao> resultado = this.findAllByNomeAndAproximacao(model.getNome(), model.getAproximacao());
		resultado.remove(model);
		if(resultado != null && resultado.size() > 0){
			throw new SGIErrorException("Já existe um Arco de Expansão com o mesmo nome e mesma Aproximação.");
		}
	}
	
	@Override
	@Audited
	public void delete(ArcoExpansao model) throws SGIException {
		//Verificando se há dependência no Eixo de Desenvolvimento 
		List<EixoArco> eixoArcos = dao.<EixoArco> runNamedQuery("EixoArco.findAllByArcoExpansao")
				.setParam("arcoExpansao", model).getResultList();
		if (eixoArcos != null && eixoArcos.size() > 0) {
			throw new SGIErrorException("Este Arco de Expansão está associado a um Eixo de Desenvolvimento e não pode ser excluído.");
		}
		
		Integer idArco = model.getId(); 
		
		super.delete(model);
		
		//Integração com o SISLA
		geoUtil.removerArcoExpansao(idArco);
	}
	
	@Override
	public ArcoExpansao saveAllLists(ArcoExpansao model,
			List<ArcoAcaoGovernamental> arcoAcaoGovernamentais,
			List<PotencialCorredorBiodiversidade> potencialCorredors,
			List<Municipio> municipios,
			List<ZonaEcologicaEconomica> zonas,
			List<ArcoRamoAtividade> arcoRamoAtividades)
			throws SGIException {
		
		return this.save(
			model,
			arcoAcaoGovernamentais,
			this.getArcoPotencialCorredors(model, potencialCorredors),
			this.getArcoMunicipios(model, municipios),
			this.getArcoZonas(model, zonas),
			arcoRamoAtividades
		);
	}
	
	/**
	 * Renomeia e move arquivos Shape para mesma pasta
	 * @param model
	 */
	private void handleShapeFiles(ArcoExpansao model) throws SGIException{
		Map<String, String> lista = new HashMap<String, String>();
		lista.put("shp", model.getShapeFileSHP());
		lista.put("dbf", model.getShapeFileDBF());
		lista.put("shx", model.getShapeFileSHX());
		
		lista = geoUtil.sameName(lista);
		
		model.setShapeFileSHP(lista.get("shp"));
		model.setShapeFileDBF(lista.get("dbf"));
		model.setShapeFileSHX(lista.get("shx"));
	}
	
	private void insertSisla(ArcoExpansao model, List<ArcoMunicipio> arcoMunicipios) throws SGIException{
		if(model.getId() != null){
			List<String> municipios = new ArrayList<String>();			
			for(ArcoMunicipio am : arcoMunicipios) {
				municipios.add(am.getMunicipio().getNome());
			}
			geoUtil.removerArcoExpansao(model.getId());
			geoUtil.inserirArcoExpansao(
					model.getShapeFileSHP(),
					model.getShapeFileSHX(),
					model.getShapeFileDBF(),
					model.getProjecao().getCodigo(),
					model.getId(),
					model.getSigla(),
					model.getNome(),
					model.getAproximacao().getId(),
					StringUtils.join(municipios.toArray(), ", "));
		}else{
			throw new SGIErrorException("Erro ao inserir Arco de Expansão no SISLA.");
		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public ArcoExpansao save(ArcoExpansao model, 
		List<ArcoAcaoGovernamental> arcoAcaoGovernamentais,
		List<ArcoPotencialCorredor> arcoPotencialCorredors,
		List<ArcoMunicipio> arcoMunicipios,
		List<ArcoZona> arcoZonas,
		List<ArcoRamoAtividade> arcoRamoAtividades) throws SGIException {
		
		boolean insercao = false;
		if(model.getId() == null){
			insercao = true;
		}
		try {
			//Validações
			validateSave(model,
				arcoAcaoGovernamentais,
				arcoPotencialCorredors,
				arcoMunicipios,
				arcoZonas,
				arcoRamoAtividades
			);
			
			//Renomeia e move arquivos Shape para mesma pasta
			handleShapeFiles(model);
			
			//Integracao com SISLA, caso seja uma edição
			if(insercao == false){
				insertSisla(model, arcoMunicipios);
			}
			
			model = super.save(model);
			insertArcoAcaoGovernamentais(model, arcoAcaoGovernamentais);
			insertArcoPotencialCorredors(model, arcoPotencialCorredors);
			insertArcoMunicipios(model, arcoMunicipios);
			insertArcoZonas(model, arcoZonas);
			insertArcoRamoAtividades(model, arcoRamoAtividades);
			
			//Integracao com SISLA, caso seja inserção
			if(insercao == true){
				dao.flush();
				insertSisla(model, arcoMunicipios);
			}
			return model;
		} catch (Exception e) {
			//Na inclusão, caso ocorra algum erro, não insere no banco nem no SISLA
			if(insercao == true){
				dao.flush();
				Integer idExcuir = model.getId();
				this.deleteArcoRamoAtividades(model);
				this.deleteArcoZonas(model);
				this.deleteArcoMunicipios(model);
				this.deleteArcoPotencialCorredors(model);
				this.deleteArcoAcaoGovernamentais(model);
				super.delete(model);
				if(idExcuir != null){
					geoUtil.removerArcoExpansao(idExcuir);
				}
			}
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
}
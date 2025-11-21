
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
import br.gov.ms.imasul.siriema.entity.ArcoExpansao;
import br.gov.ms.imasul.siriema.entity.EixoArco;
import br.gov.ms.imasul.siriema.entity.EixoDesenvolvimento;
import br.gov.ms.imasul.siriema.entity.EixoMunicipio;
import br.gov.ms.imasul.siriema.entity.EixoPotencialCorredor;
import br.gov.ms.imasul.siriema.entity.EixoZona;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorBiodiversidade;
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
@Local(IEixoDesenvolvimentoBO.class)
@Stateless(name = "EixoDesenvolvimentoBO")
public class EixoDesenvolvimentoBO extends BaseBO<EixoDesenvolvimento> implements IEixoDesenvolvimentoBO {
	
	@Inject
	GeoUtil geoUtil;
	
	/**
	 * @return
	 */
	@Override
	public List<EixoDesenvolvimento> findAll() {
		return dao.<EixoDesenvolvimento> runNamedQuery("EixoDesenvolvimento.findAll").getResultList();
	}
	
	@Override
	public List<EixoDesenvolvimento> findAllByNomeAndAproximacao(String nome, Aproximacao aproximacao) throws SGIException {
		try {
			return dao.<EixoDesenvolvimento> runNamedQuery("EixoDesenvolvimento.findAllByNomeAndAproximacao")
						.setParam("nome", nome)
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
	public List<EixoZona> getEixoZonas(EixoDesenvolvimento model) throws SGIException {
		try {
			return dao.<EixoZona> runNamedQuery("EixoZona.findAllByEixoDesenvolvimento")
						.setParam("eixoDesenvolvimento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteEixoZonas(EixoDesenvolvimento model) throws SGIException {
		try {
			dao.deleteCollection(model, EixoZona.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getEixoZonas().clear();
	}

	/**
	 * 
	 */
	private void insertEixoZonas(EixoDesenvolvimento model, List<EixoZona> list) throws SGIException {
		deleteEixoZonas(model);

		for (EixoZona item : list) {
			item.setEixoDesenvolvimento(model);
	        if (!model.getEixoZonas().contains(item)) {
	        	model.getEixoZonas().add(item);
	        }
		}
		if (model.getEixoZonas().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	/**
	 * 
	 */
	@Override
	public List<EixoMunicipio> getEixoMunicipios(EixoDesenvolvimento model) throws SGIException {
		try {
			return dao.<EixoMunicipio> runNamedQuery("EixoMunicipio.findAllByEixoDesenvolvimento")
						.setParam("eixoDesenvolvimento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteEixoMunicipios(EixoDesenvolvimento model) throws SGIException {
		try {
			dao.deleteCollection(model, EixoMunicipio.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getEixoMunicipios().clear();
	}

	/**
	 * 
	 */
	private void insertEixoMunicipios(EixoDesenvolvimento model, List<EixoMunicipio> list) throws SGIException {
		deleteEixoMunicipios(model);

		for (EixoMunicipio item : list) {
			item.setEixoDesenvolvimento(model);
	        if (!model.getEixoMunicipios().contains(item)) {
	        	model.getEixoMunicipios().add(item);
	        }
		}
		if (model.getEixoMunicipios().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	/**
	 * 
	 */
	@Override
	public List<EixoPotencialCorredor> getEixoPotencialCorredors(EixoDesenvolvimento model) throws SGIException {
		try {
			return dao.<EixoPotencialCorredor> runNamedQuery("EixoPotencialCorredor.findAllByEixoDesenvolvimento")
						.setParam("eixoDesenvolvimento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteEixoPotencialCorredors(EixoDesenvolvimento model) throws SGIException {
		try {
			dao.deleteCollection(model, EixoPotencialCorredor.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getEixoPotencialCorredors().clear();
	}

	/**
	 * 
	 */
	private void insertEixoPotencialCorredors(EixoDesenvolvimento model, List<EixoPotencialCorredor> list) throws SGIException {
		deleteEixoPotencialCorredors(model);

		for (EixoPotencialCorredor item : list) {
			item.setEixoDesenvolvimento(model);
	        if (!model.getEixoPotencialCorredors().contains(item)) {
	        	model.getEixoPotencialCorredors().add(item);
	        }
		}
		if (model.getEixoPotencialCorredors().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	/**
	 * 
	 */
	@Override
	public List<EixoArco> getEixoArcos(EixoDesenvolvimento model) throws SGIException {
		try {
			return dao.<EixoArco> runNamedQuery("EixoArco.findAllByEixoDesenvolvimento")
						.setParam("eixoDesenvolvimento", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteEixoArcos(EixoDesenvolvimento model) throws SGIException {
		try {
			dao.deleteCollection(model, EixoArco.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getEixoArcos().clear();
	}

	/**
	 * 
	 */
	private void insertEixoArcos(EixoDesenvolvimento model, List<EixoArco> list) throws SGIException {
		deleteEixoArcos(model);

		for (EixoArco item : list) {
			item.setEixoDesenvolvimento(model);
	        if (!model.getEixoArcos().contains(item)) {
	        	model.getEixoArcos().add(item);
	        }
		}
		if (model.getEixoArcos().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	/**
	 * Renomeia e move arquivos Shape para mesma pasta
	 * @param model
	 */
	private void handleShapeFiles(EixoDesenvolvimento model) throws SGIException{
		Map<String, String> lista = new HashMap<String, String>();
		lista.put("shp", model.getShapeFileSHP());
		lista.put("dbf", model.getShapeFileDBF());
		lista.put("shx", model.getShapeFileSHX());
		
		lista = geoUtil.sameName(lista);
		
		model.setShapeFileSHP(lista.get("shp"));
		model.setShapeFileDBF(lista.get("dbf"));
		model.setShapeFileSHX(lista.get("shx"));
	}
	
	private void insertSisla(EixoDesenvolvimento model, List<EixoMunicipio> eixoMunicipios) throws SGIException{
		if(model.getId() != null){
			List<String> municipios = new ArrayList<String>();			
			for(EixoMunicipio em : eixoMunicipios) {
				municipios.add(em.getMunicipio().getNome());
			}
			geoUtil.removerEixoDesenvolvimento(model.getId());
			geoUtil.inserirEixoDesenvolvimento(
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
			throw new SGIErrorException("Erro ao inserir Eixo de Desenvolvimento no SISLA.");
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public EixoDesenvolvimento save(EixoDesenvolvimento model, 
		List<EixoZona> eixoZonas,
		List<EixoMunicipio> eixoMunicipios,
		List<EixoPotencialCorredor> eixoPotencialCorredors,
		List<EixoArco> eixoArcos) throws SGIException {
		
		boolean insercao = false;
		if(model.getId() == null){
			insercao = true;
		}
		try {
			//Renomeia e move arquivos Shape para mesma pasta
			handleShapeFiles(model);
			
			//Integracao com SISLA, caso seja uma edição
			if(insercao == false){
				insertSisla(model, eixoMunicipios);
			}
			
			model = super.save(model);
			insertEixoZonas(model, eixoZonas);   	
			insertEixoMunicipios(model, eixoMunicipios);
			insertEixoPotencialCorredors(model, eixoPotencialCorredors);
			insertEixoArcos(model, eixoArcos);
			
			//Integracao com SISLA, caso seja inserção
			if(insercao == true){
				dao.flush();
				insertSisla(model, eixoMunicipios);
			}
			return model;
		} catch (Exception e) {
			//Na inclusão, caso ocorra algum erro, não insere no banco nem no SISLA
			if(insercao == true){
				dao.flush();
				Integer idExcuir = model.getId();
				this.deleteEixoArcos(model);
				this.deleteEixoPotencialCorredors(model);
				this.deleteEixoMunicipios(model);
				this.deleteEixoZonas(model);
				super.delete(model);
				if(idExcuir != null){
					geoUtil.removerEixoDesenvolvimento(idExcuir);
				}
			}
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<PotencialCorredorBiodiversidade> getPotencialCorredorBiodiversidades(
			EixoDesenvolvimento model) {
		List<EixoPotencialCorredor> eixoPotenciais = getEixoPotencialCorredors(model);
		List<PotencialCorredorBiodiversidade> potenciais = new ArrayList<PotencialCorredorBiodiversidade>();
		for(EixoPotencialCorredor epc : eixoPotenciais) {
			potenciais.add(epc.getPotencialCorredorBiodiversidade());
		}
		return potenciais;
	}

	@Override
	public List<ArcoExpansao> getArcoExpansoes(EixoDesenvolvimento model) {
		List<EixoArco> eixoArcos = getEixoArcos(model);
		List<ArcoExpansao> arcos = new ArrayList<ArcoExpansao>();
		for(EixoArco ea : eixoArcos) {
			arcos.add(ea.getArcoExpansao());
		}
		return arcos;
	}

	@Override
	public List<ZonaEcologicaEconomica> getZonaEcologicaEconomicas(
			EixoDesenvolvimento model) {
		List<EixoZona> eixoZonas = getEixoZonas(model);
		List<ZonaEcologicaEconomica> zonas = new ArrayList<ZonaEcologicaEconomica>();
		for(EixoZona zee : eixoZonas) {
			zonas.add(zee.getZonaEcologicaEconomica());
		}
		return zonas;
	}

	@Override
	public List<Municipio> getMunicipios(EixoDesenvolvimento model) {
		List<EixoMunicipio> eixoMunicipios = getEixoMunicipios(model);
		List<Municipio> municipios = new ArrayList<Municipio>();
		for(EixoMunicipio em : eixoMunicipios) {
			municipios.add(em.getMunicipio());
		}
		return municipios;
	}

	@Override
	public EixoDesenvolvimento saveAll(EixoDesenvolvimento model,
			List<ZonaEcologicaEconomica> zonas, List<Municipio> municipios,
			List<PotencialCorredorBiodiversidade> potenciais,
			List<ArcoExpansao> arcos) {
		
		List<EixoZona> eixoZonas = new ArrayList<EixoZona>();
		for(ZonaEcologicaEconomica zee : zonas) {
			EixoZona ez = new EixoZona();
			ez.setZonaEcologicaEconomica(zee);			
			eixoZonas.add(ez);
		}
		
		List<EixoMunicipio> eixoMunicipios = new ArrayList<EixoMunicipio>();
		for(Municipio m : municipios) {
			EixoMunicipio em = new EixoMunicipio();
			em.setMunicipio(m);
			eixoMunicipios.add(em);
		}
		
		List<EixoPotencialCorredor> eixoPotenciais = new ArrayList<EixoPotencialCorredor>();
		for(PotencialCorredorBiodiversidade pcb : potenciais) {
			EixoPotencialCorredor epc = new EixoPotencialCorredor();
			epc.setPotencialCorredorBiodiversidade(pcb);
			eixoPotenciais.add(epc);
		}
		
		List<EixoArco> eixoArcos = new ArrayList<EixoArco>();
		for(ArcoExpansao ae : arcos) {
			EixoArco ea  = new EixoArco();
			ea.setArcoExpansao(ae);
			eixoArcos.add(ea);
		}
		
		validateSave(model, zonas, municipios, eixoPotenciais, eixoArcos);
		
		return save(model, eixoZonas, eixoMunicipios, eixoPotenciais, eixoArcos);
		
	}

	private void validateSave(EixoDesenvolvimento model,
			List<ZonaEcologicaEconomica> zonas, List<Municipio> municipios,
			List<EixoPotencialCorredor> eixoPotenciais, List<EixoArco> eixoArcos) {
		
		validateShapeFiles(model);
		
		if(zonas == null || zonas.size() < 1){
			throw new SGIErrorException("É necessário no mínimo uma Zona Ecológica associada.");
		}
		
		if(municipios == null || municipios.size() < 1){
			throw new SGIErrorException("É necessário no mínimo um Município associado.");
		}
		
		if(eixoPotenciais == null || eixoPotenciais.size() < 1){
			throw new SGIErrorException("É necessário no mínimo um Eixo de Desenvolvimento associado.");
		}
		
		if(eixoArcos == null || eixoArcos.size() < 1){
			throw new SGIErrorException("É necessário no mínimo um Arco de Expansão associado.");
		}
		
		List<EixoDesenvolvimento> eixosComMesmoNomeEAproximacao = findAllByNomeAndAproximacao(model.getNome(), model.getAproximacao());
		eixosComMesmoNomeEAproximacao.remove(model);
		if(eixosComMesmoNomeEAproximacao != null && eixosComMesmoNomeEAproximacao.size() > 0){
			throw new SGIErrorException("Já existe um Eixo de Desenvolvimento com o mesmo nome e mesma Aproximação.");
		}
		
	}

	/**
	 * Validando o envio dos ShapeFiles
	 *
	 * @param model
	 * @throws SGIException
	 */
	private void validateShapeFiles(EixoDesenvolvimento model) throws SGIException{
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
	
	@SuppressWarnings("unchecked")
	@Override
	public List<EixoDesenvolvimento> findFiltered(EixoDesenvolvimento model, Map<String, Object> filters) {

		String sql = "Select obj from EixoDesenvolvimento obj Where 1=1";
		
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("nome") || filter.getKey().toString().equals("sigla") ) {
					sql += " AND obj."+filter.getKey().toString()+" like :"+filter.getKey().toString();
				}else if (filter.getKey().toString().equals("aproximacao")){
					sql += " AND obj.aproximacao = :aproximacao";
				} else if (filter.getKey().toString().equals("municipios")) { 
					List<Municipio> municipios = (List<Municipio>) filter.getValue();
					for(int i = 0; i < municipios.size(); i++){
						sql += " AND EXISTS (SELECT em" + i + ".municipio.id FROM EixoMunicipio em" + i + " WHERE em" + i + ".eixoDesenvolvimento.id = obj.id AND em" + i + ".municipio = :municipio" + i + ")";
					}
				} else if (filter.getKey().toString().equals("zonas")) { 
					List<ZonaEcologicaEconomica> zonas = (List<ZonaEcologicaEconomica>) filter.getValue();
					for(int i = 0; i < zonas.size(); i++){
						sql += " AND EXISTS (SELECT ez" + i + ".zonaEcologicaEconomica.id FROM EixoZona ez" + i + " WHERE ez" + i + ".eixoDesenvolvimento.id = obj.id AND ez" + i + ".zonaEcologicaEconomica = :zonaEcologicaEconomica" + i + ")";
					}
				} else if (filter.getKey().toString().equals("potenciais")) { 
					List<PotencialCorredorBiodiversidade> potenciais = (List<PotencialCorredorBiodiversidade>) filter.getValue();
					for(int i = 0; i < potenciais.size(); i++){
						sql += " AND EXISTS (SELECT epc" + i + ".potencialCorredorBiodiversidade.id FROM EixoPotencialCorredor epc" + i + " WHERE epc" + i + ".eixoDesenvolvimento.id = obj.id AND epc" + i + ".potencialCorredorBiodiversidade = :potencialCorredorBiodiversidade" + i + ")";
					}
				} else if (filter.getKey().toString().equals("arcos")) { 
					List<ArcoExpansao> arcos = (List<ArcoExpansao>) filter.getValue();
					for(int i = 0; i < arcos.size(); i++){
						sql += " AND EXISTS (SELECT ea" + i + ".arcoExpansao.id FROM EixoArco ea" + i + " WHERE ea" + i + ".eixoDesenvolvimento.id = obj.id AND ea" + i + ".arcoExpansao = :arcoExpansao" + i + ")";
					}
				}
			}
		}
		
		sql += " ORDER BY obj.aproximacao.numero ASC, obj.nome ASC";
		
		BaseQuery<EixoDesenvolvimento> query = dao.<EixoDesenvolvimento> runQuery(sql);

		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("nome") || filter.getKey().toString().equals("sigla")) {
					query.setParam(filter.getKey().toString(), "%"+filter.getValue()+"%");
				} else if(filter.getKey().toString().equals("municipios")){
					List<Municipio> municipios = (List<Municipio>) filter.getValue();
					for(int i = 0; i < municipios.size(); i++){
						query.setParam("municipio" + i, municipios.get(i));
					}
				} else if(filter.getKey().toString().equals("zonas")){
					List<ZonaEcologicaEconomica> zonas = (List<ZonaEcologicaEconomica>) filter.getValue();
					for(int i = 0; i < zonas.size(); i++){
						query.setParam("zonaEcologicaEconomica" + i, zonas.get(i));
					}
				} else if(filter.getKey().toString().equals("potenciais")){
					List<PotencialCorredorBiodiversidade> potenciais = (List<PotencialCorredorBiodiversidade>) filter.getValue();
					for(int i = 0; i < potenciais.size(); i++){
						query.setParam("potencialCorredorBiodiversidade" + i, potenciais.get(i));
					}
				}  else if(filter.getKey().toString().equals("arcos")){
					List<ArcoExpansao> arcos = (List<ArcoExpansao>) filter.getValue();
					for(int i = 0; i < arcos.size(); i++){
						query.setParam("arcoExpansao" + i, arcos.get(i));
					}
				} else {
					query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
		
		return query.getResultList();
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.bo.BaseBO#delete(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Override
	@Audited
	public void delete(EixoDesenvolvimento model) throws SGIException {
		Integer id = model.getId();
		super.delete(model);
		//Integração com o SISLA
		geoUtil.removerEixoDesenvolvimento(id);
	}
	
	

	
}
			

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
import br.gov.ms.imasul.siriema.entity.ArcoPotencialCorredor;
import br.gov.ms.imasul.siriema.entity.EixoPotencialCorredor;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorBiodiversidade;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorMunicipio;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorZona;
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
@Local(IPotencialCorredorBiodiversidadeBO.class)
@Stateless(name = "PotencialCorredorBiodiversidadeBO")
public class PotencialCorredorBiodiversidadeBO extends BaseBO<PotencialCorredorBiodiversidade> implements IPotencialCorredorBiodiversidadeBO {
	
	@Inject
	GeoUtil geoUtil;
	
	@Override
	public List<PotencialCorredorBiodiversidade> findAll() {
		return dao.<PotencialCorredorBiodiversidade> runNamedQuery("PotencialCorredorBiodiversidade.findAll").getResultList();
	}
	
	@Override
	public List<PotencialCorredorBiodiversidade> findAllByAproximacao(Aproximacao aproximacao) throws SGIException {
		try {
			return dao.<PotencialCorredorBiodiversidade> runNamedQuery("PotencialCorredorBiodiversidade.findAllByAproximacao")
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
	public List<PotencialCorredorZona> getPotencialCorredorZonas(PotencialCorredorBiodiversidade model) throws SGIException {
		try {
			return dao.<PotencialCorredorZona> runNamedQuery("PotencialCorredorZona.findAllByPotencialCorredorBiodiversidade")
						.setParam("potencialCorredorBiodiversidade", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deletePotencialCorredorZonas(PotencialCorredorBiodiversidade model) throws SGIException {
		try {
			dao.deleteCollection(model, PotencialCorredorZona.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getPotencialCorredorZonas().clear();
	}

	/**
	 * 
	 */
	private void insertPotencialCorredorZonas(PotencialCorredorBiodiversidade model, List<PotencialCorredorZona> list) throws SGIException {
		deletePotencialCorredorZonas(model);

		for (PotencialCorredorZona item : list) {
			item.setPotencialCorredorBiodiversidade(model);
	        if (!model.getPotencialCorredorZonas().contains(item)) {
	        	model.getPotencialCorredorZonas().add(item);
	        }
		}
		if (model.getPotencialCorredorZonas().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	/**
	 * 
	 */
	@Override
	public List<PotencialCorredorMunicipio> getPotencialCorredorMunicipios(PotencialCorredorBiodiversidade model) throws SGIException {
		try {
			return dao.<PotencialCorredorMunicipio> runNamedQuery("PotencialCorredorMunicipio.findAllByPotencialCorredorBiodiversidade")
						.setParam("potencialCorredorBiodiversidade", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deletePotencialCorredorMunicipios(PotencialCorredorBiodiversidade model) throws SGIException {
		try {
			dao.deleteCollection(model, PotencialCorredorMunicipio.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getPotencialCorredorMunicipios().clear();
	}

	/**
	 * 
	 */
	private void insertPotencialCorredorMunicipios(PotencialCorredorBiodiversidade model, List<PotencialCorredorMunicipio> list) throws SGIException {
		deletePotencialCorredorMunicipios(model);

		for (PotencialCorredorMunicipio item : list) {
			item.setPotencialCorredorBiodiversidade(model);
	        if (!model.getPotencialCorredorMunicipios().contains(item)) {
	        	model.getPotencialCorredorMunicipios().add(item);
	        }
		}
		if (model.getPotencialCorredorMunicipios().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}
	
	private void insertSisla(PotencialCorredorBiodiversidade model, List<PotencialCorredorMunicipio> potencialCorredorMunicipios) throws SGIException{
		if(model.getId() != null){
			List<String> municipios = new ArrayList<String>();			
			for(PotencialCorredorMunicipio pcm : potencialCorredorMunicipios) {
				municipios.add(pcm.getMunicipio().getNome());
			}
			geoUtil.removerPotencialCorredorBiodiversidade(model.getId());
			geoUtil.inserirPotencialCorredorBiodiversidade(model.getShapeFileSHP(), model.getShapeFileSHX(), model.getShapeFileDBF(), model.getProjecao().getCodigo(),
					model.getId(), model.getNome(), model.getAproximacao().getId(), StringUtils.join(municipios.toArray(), ", "));
		}else{
			throw new SGIErrorException("Erro ao inserir Potencial Corredor de Biodiversidade no SISLA.");
		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public PotencialCorredorBiodiversidade save(PotencialCorredorBiodiversidade model, 
		List<PotencialCorredorZona> potencialCorredorZonas,
		List<PotencialCorredorMunicipio> potencialCorredorMunicipios) throws SGIException {
		
		boolean insercao = false;
		if(model.getId() == null){
			insercao = true;
		}
		try {
			//Renomeia e move arquivos Shape para mesma pasta
			handleShapeFiles(model);
			
			//Integracao com SISLA, caso seja uma edição
			if(insercao == false){
				insertSisla(model, potencialCorredorMunicipios);
			}
			
			model = super.save(model);
			insertPotencialCorredorZonas(model, potencialCorredorZonas);   	
			insertPotencialCorredorMunicipios(model, potencialCorredorMunicipios);
			
			//Integracao com SISLA, caso seja inserção
			if(insercao == true){
				dao.flush();
				insertSisla(model, potencialCorredorMunicipios);
			}
			return model;
		} catch (Exception e) {
			//Na inclusão, caso ocorra algum erro, não insere no banco nem no SISLA
			if(insercao == true){
				dao.flush();
				Integer idExcuir = model.getId();
				this.deletePotencialCorredorMunicipios(model);
				this.deletePotencialCorredorZonas(model);
				super.delete(model);
				if(idExcuir != null){
					geoUtil.removerPotencialCorredorBiodiversidade(idExcuir);
				}
			}
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public PotencialCorredorBiodiversidade saveAll(PotencialCorredorBiodiversidade model, 
			List<ZonaEcologicaEconomica> zonaEcologicas,
			List<Municipio> municipios) throws SGIException {
		
		List<PotencialCorredorZona> potencialCorredorZonas = new ArrayList<PotencialCorredorZona>();
		for(ZonaEcologicaEconomica zee : zonaEcologicas) {
			PotencialCorredorZona pcz = new PotencialCorredorZona();
			pcz.setZonaEcologicaEconomica(zee);
			potencialCorredorZonas.add(pcz);
		}
		
		List<PotencialCorredorMunicipio> potencialCorredorMunicipios = new ArrayList<PotencialCorredorMunicipio>();
		for(Municipio m : municipios) {
			PotencialCorredorMunicipio pcm = new PotencialCorredorMunicipio();
			pcm.setMunicipio(m);
			potencialCorredorMunicipios.add(pcm);
		}
		
		validateSave(model, zonaEcologicas, municipios);
		
		return save(model, potencialCorredorZonas, potencialCorredorMunicipios);
	}

	@Override
	public List<ZonaEcologicaEconomica> getZonaEcologicaEconomicas(
			PotencialCorredorBiodiversidade model) {
		List<PotencialCorredorZona> potencialCorredorZonas = getPotencialCorredorZonas(model);
		List<ZonaEcologicaEconomica> zonas = new ArrayList<ZonaEcologicaEconomica>();
		for (PotencialCorredorZona pcz : potencialCorredorZonas) {
			zonas.add(pcz.getZonaEcologicaEconomica());
		}		
		return zonas;
	}

	@Override
	public List<Municipio> getMunicipios(PotencialCorredorBiodiversidade model) {
		List<PotencialCorredorMunicipio> potencialCorredorMunicipios = getPotencialCorredorMunicipios(model);
		List<Municipio> municipios = new ArrayList<Municipio>();
		for(PotencialCorredorMunicipio pcm : potencialCorredorMunicipios) {
			municipios.add(pcm.getMunicipio());
		}
		return municipios;		
	}
	
	/**
	 * Validando o envio dos ShapeFiles
	 *
	 * @param model
	 * @throws SGIException
	 */
	private void validateShapeFiles(PotencialCorredorBiodiversidade model) throws SGIException{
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
	 * @param municipios 
	 * @param zonaEcologicas 
	 * @throws SGIException
	 */
	private void validateSave(PotencialCorredorBiodiversidade model, List<ZonaEcologicaEconomica> zonaEcologicas, List<Municipio> municipios) throws SGIException{
		validateShapeFiles(model);
		
		if(zonaEcologicas == null || zonaEcologicas.size() < 1){
			throw new SGIErrorException("É necessário no mínimo uma Zona Ecológica associada.");
		}
		
		if(municipios == null || municipios.size() < 1){
			throw new SGIErrorException("É necessário no mínimo um Município associado.");
		}
		
		List<PotencialCorredorBiodiversidade> potenciaisComMesmoNomeEAproximacao = findAllByNomeAndAproximacao(model.getNome(), model.getAproximacao());
		potenciaisComMesmoNomeEAproximacao.remove(model);
		if(potenciaisComMesmoNomeEAproximacao != null && potenciaisComMesmoNomeEAproximacao.size() > 0){
			throw new SGIErrorException("Já existe um Potencial Corredor de Biodiversidade com o mesmo nome e mesma Aproximação.");
		}
	}
	
	@Override
	public List<PotencialCorredorBiodiversidade> findAllByNomeAndAproximacao(String nome, Aproximacao aproximacao) throws SGIException {
		try {
			return dao.<PotencialCorredorBiodiversidade> runNamedQuery("PotencialCorredorBiodiversidade.findAllByNomeAndAproximacao")
						.setParam("nome", nome)
						.setParam("aproximacao", aproximacao)
						.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	@Audited
	public void delete(PotencialCorredorBiodiversidade model)
			throws SGIException {
		
		// verificar se ha dependencia no arco		
		List<ArcoPotencialCorredor> arcoPotencialCorredores = dao.<ArcoPotencialCorredor> runNamedQuery("ArcoPotencialCorredor.findAllByPotencialCorredorBiodiversidade")
																.setParam("potencialCorredorBiodiversidade", model).getResultList();
		if (arcoPotencialCorredores != null && arcoPotencialCorredores.size() > 0) {
			throw new SGIErrorException("Este Potencial Corredor de Biodiversidade está associado a um Arco de Expansão e não pode ser excluído.");
		}
		
		// verificar se ha dependencia no eixo		
		List<EixoPotencialCorredor> eixoPotencialCorredores = dao.<EixoPotencialCorredor> runNamedQuery("EixoPotencialCorredor.findAllByPotencialCorredorBiodiversidade")
																.setParam("potencialCorredorBiodiversidade", model).getResultList();
		if (eixoPotencialCorredores != null && eixoPotencialCorredores.size() > 0) {
			throw new SGIErrorException("Este Potencial Corredor de Biodiversidade está associado a um Eixo de Desenvolvimento e não pode ser excluído.");
		}
		
		Integer id = model.getId();
		super.delete(model);		
		//Integração com o SISLA
		geoUtil.removerPotencialCorredorBiodiversidade(id);

	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<PotencialCorredorBiodiversidade> findFiltered(PotencialCorredorBiodiversidade model, Map<String, Object> filters) {

		String sql = "Select obj from PotencialCorredorBiodiversidade obj Where 1=1";
		
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("nome")) {
					sql += " AND obj.nome like :nome";
				}else if (filter.getKey().toString().equals("aproximacao")){
					sql += " AND obj.aproximacao = :aproximacao";
				} else if (filter.getKey().toString().equals("municipios")) { 
					List<Municipio> municipios = (List<Municipio>) filter.getValue();
					for(int i = 0; i < municipios.size(); i++){
						sql += " AND EXISTS (SELECT pcm" + i + ".municipio.id FROM PotencialCorredorMunicipio pcm" + i + " WHERE pcm" + i + ".potencialCorredorBiodiversidade.id = obj.id AND pcm" + i + ".municipio = :municipio" + i + ")";
					}
				} else if (filter.getKey().toString().equals("zonas")) { 
						List<ZonaEcologicaEconomica> zonas = (List<ZonaEcologicaEconomica>) filter.getValue();
						for(int i = 0; i < zonas.size(); i++){
							sql += " AND EXISTS (SELECT pcz" + i + ".zonaEcologicaEconomica.id FROM PotencialCorredorZona pcz" + i + " WHERE pcz" + i + ".potencialCorredorBiodiversidade.id = obj.id AND pcz" + i + ".zonaEcologicaEconomica = :zonaEcologicaEconomica" + i + ")";
						}
					}
			}
		}
		
		sql += " ORDER BY obj.aproximacao.numero ASC, obj.nome ASC";
		
		BaseQuery<PotencialCorredorBiodiversidade> query = dao.<PotencialCorredorBiodiversidade> runQuery(sql);

		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("nome")) {
					query.setParam("nome", "%"+filter.getValue()+"%");
				}else if(filter.getKey().toString().equals("municipios")){
					List<Municipio> municipios = (List<Municipio>) filter.getValue();
					for(int i = 0; i < municipios.size(); i++){
						query.setParam("municipio" + i, municipios.get(i));
					}
				}else if(filter.getKey().toString().equals("zonas")){
					List<ZonaEcologicaEconomica> zonas = (List<ZonaEcologicaEconomica>) filter.getValue();
					for(int i = 0; i < zonas.size(); i++){
						query.setParam("zonaEcologicaEconomica" + i, zonas.get(i));
					}
				}else {
					query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
		
		return query.getResultList();
	}
	
	
	/**
	 * Renomeia e move arquivos Shape para mesma pasta
	 * @param model
	 */
	private void handleShapeFiles(PotencialCorredorBiodiversidade model) throws SGIException{
		Map<String, String> lista = new HashMap<String, String>();
		lista.put("shp", model.getShapeFileSHP());
		lista.put("dbf", model.getShapeFileDBF());
		lista.put("shx", model.getShapeFileSHX());
		
		lista = geoUtil.sameName(lista);
		
		model.setShapeFileSHP(lista.get("shp"));
		model.setShapeFileDBF(lista.get("dbf"));
		model.setShapeFileSHX(lista.get("shx"));
	}
	
	
	

}
			
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.MicroServiceGeoAquiferoClient;
import br.gov.ms.imasul.siriema.domain.Aquifero;
import br.gov.ms.imasul.siriema.domain.Bacia;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.CorpoDaguaMunicipio;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.Projecao;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.util.StringUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import org.apache.commons.lang.StringUtils;
import org.apache.http.client.ClientProtocolException;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.Query;
import java.io.IOException;
import java.util.*;

/**
 *
 */
@Local(ICorpoDaguaBO.class)
@Stateless(name = "CorpoDaguaBO")
public class CorpoDaguaBO extends BaseBO<CorpoDagua> implements ICorpoDaguaBO {

	@EJB
	private ITipoCorpoDaguaBO tipoCorpoDaguaBO;

	@Inject
	private MicroServiceGeoAquiferoClient geoAquiferoClient;

	@Inject GeoUtil geoUtil;


	/**
	 *
	 */
	@Override
	public List<CorpoDaguaMunicipio> getMunicipios(CorpoDagua model) throws SGIException {
		try {
			return dao.<CorpoDaguaMunicipio> runNamedQuery("CorpoDaguaMunicipio.findAllByCorpoDagua")
					.setParam("corpoDagua", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public void deleteMunicipios(CorpoDagua model) throws SGIException {
		try {
			dao.deleteCollection(model, CorpoDaguaMunicipio.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
		model.getMunicipios().clear();
	}

	/**
	 *
	 */
	@Override
	public void insertMunicipios(CorpoDagua model, List<CorpoDaguaMunicipio> list) throws SGIException {
		deleteMunicipios(model);

		for (CorpoDaguaMunicipio item : list) {
			item.setCorpoDagua(model);
			if (!model.getMunicipios().contains(item)) {
				model.getMunicipios().add(item);
			}
		}
		if (model.getMunicipios().isEmpty()) {
			throw new SGIErrorException("O Corpo D'água deve estar associado a pelo menos um Município.");
		}
	}

	/**
	 *
	 */
	@Override
	@Audited
	public CorpoDagua save(CorpoDagua model, List<CorpoDaguaMunicipio> list) throws SGIException {
		try {
			validate(model);
			if(model.getVolumeExplotavelAtual()==null){
				model.setVolumeExplotavelAtual(model.getReservaTotalExplotavel());
			}
			model = super.save(model);
			insertMunicipios(model, list);
			dao.flush();
			Integer idGis = saveGis(model);
			if(idGis != null){
				model.setGeometry(idGis);
			}

			return model;
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), e.getLevel());
		} catch (Exception e) {
			logger.error("Ocorreu um erro ao processar o arquivo Shape.", e);
			throw new SGIErrorException("Ocorreu um erro ao processar o arquivo Shape.");
		}
	}

	private Integer saveGis(CorpoDagua model) throws SGIException,Exception {
		Integer idGis = null;

		if (model != null
				&& model.getShapeFileDBF() != null
				&& model.getShapeFileSHP() != null
				&& model.getShapeFileSHX() != null) {

			try {
				if (model.getTipoCorpoDagua().getCodigo().equals("aquifero")) {
					idGis = this.insereAquifero(
							model.getId(),
							model.getNome(),
							model.getProjecaoArquivosShape(),
							model.getShapeFileSHP(),
							model.getShapeFileSHX(),
							model.getShapeFileDBF());
				} else {
					String wkt = geoUtil.shapeFileToWKT(model.getShapeFileSHP(),model.getShapeFileSHX(),model.getShapeFileDBF() );
					Integer intProjecao = Integer.parseInt(model.getProjecaoArquivosShape().getCodigo());
					Bacia bacia = new Bacia( null, model.getId(),true,null, intProjecao, wkt);
					idGis = geoUtil.insereCorpoDagua(bacia);
				}
			} catch (Exception e) {
				e.printStackTrace();
				String msgError = e.getMessage() != null ? e.getMessage() : "";
				if(msgError == "" && e.getCause() != null && e.getCause().getCause() != null){
					msgError = "Erro ao carregar shape file, favor verificar se os arquivos anexados estão corretos.";
				}
				throw new SGIErrorException(msgError);
			}

		}
		return idGis;
	}

	private Integer insereAquifero(Integer idCorpoDagua, String nome,
								   Projecao projecao, String shp, String shx, String dbf)
			throws Exception {
		String[] wkt = geoUtil.shapeToWKT(shp, shx, dbf);
		return insereCorpoDagua(idCorpoDagua, nome, projecao, wkt);
	}

	public Integer insereCorpoDagua(Integer idCorpoDagua, String nome,
									Projecao projecao, String[] WKT) throws Exception,SGIException {
		if (idCorpoDagua == null)
			throw new SGIErrorException("Id do Corpo D'água inválido.");
		if (projecao == null)
			throw new SGIErrorException("Projeção inválida.");
		if (WKT[1] == null || WKT[1].isEmpty())
			throw new SGIErrorException("WKT inválido.");
		Integer intProjecao = Integer.parseInt(projecao.getCodigo());

		return addAquiferoToGis(idCorpoDagua, nome, intProjecao, WKT);
	}

	public Integer addAquiferoToGis(Integer idAquifero, String nome, Integer intProjecao, String[] WKT) throws  Exception {
		Integer temp = null;
		Aquifero aquifero = null;
		removeAquifero(idAquifero);

		for(int i=0;i<WKT.length;i++) {
			aquifero = new Aquifero( null, nome, idAquifero, intProjecao, null, WKT[i] );

			temp = geoAquiferoClient.saveAquifero( aquifero );
			if (i == 0) {
				temp = aquifero.getId();
			}
		}
		return temp;
	}

	private boolean removeAquifero(Integer id) throws  Exception {
		return new MicroServiceGeoAquiferoClient().deleteAquifero(id);
	}

	private void validate(CorpoDagua model) throws SGIException{
		if(model != null && model.getCorpoDaguaPai() != null){
			if(model.equals(model.getCorpoDaguaPai())){
				throw new SGIErrorException("Favor selecionar um Corpo D'água Pai diferente. Um Corpo D'água não pode ser Pai dele mesmo.");
			}
		}
	}

	public List<CorpoDagua> getRootNodes() throws SGIException {
		return dao.<CorpoDagua>runNamedQuery("CorpoDagua.findRootNodes").getResultList();
	}

	public List<CorpoDagua> getNodes(Integer id) throws SGIException {
		return dao.<CorpoDagua>runNamedQuery("CorpoDagua.findAllByCorpoDaguaId").setParam("id", id).getResultList();
	}

	@Override
	public List<CorpoDagua> findAllAquiferos() throws SGIException {
		List<CorpoDagua> resultado = dao.<CorpoDagua> runNamedQuery("CorpoDagua.findAllAquiferos").setParam("aquifero",  tipoCorpoDaguaBO.findBySlug("aquifero")).getResultList();

		Set<CorpoDagua> unicos = new HashSet<>(resultado);
		List<CorpoDagua> listaOrdenada = new ArrayList<>(unicos);
		Collections.sort(listaOrdenada, new Comparator<CorpoDagua>() {
			@Override
			public int compare(CorpoDagua a1, CorpoDagua a2) {
				if (a1.getNome() == null && a2.getNome() == null) return 0;
				if (a1.getNome() == null) return 1;
				if (a2.getNome() == null) return -1;
				return a1.getNome().compareToIgnoreCase(a2.getNome());
			}
		});
		return listaOrdenada;
	}

	@Override
	public List<CorpoDagua> findAllSubBacias() throws SGIException {
		return dao.<CorpoDagua> runNamedQuery("CorpoDagua.findAllAquiferos").setParam("aquifero",  tipoCorpoDaguaBO.findBySlug("subbacia")).getResultList();
	}

	public List<CorpoDagua> findAllAutoComplete(String corpoDaguaAuto) throws SGIException {
		try {
			return dao.<CorpoDagua> runNamedQuery("CorpoDagua.findAllAutoComplete")
					.setParam("nome",  "%"+corpoDaguaAuto+"%")
					.getResultList();
		} catch (SGIException e) {
			throw new SGIErrorException("Erro ao buscar Corpo D'água.");
		}
	}

	@Override
	public List<CorpoDagua> findByIds(List<Integer> ids) throws SGIException {
		if (ids != null) {
			try {
				String sql = "SELECT a FROM CorpoDagua a WHERE a.idBacia IN (";
				for(Integer i = 0; i < ids.size(); i++){
					if(i > 0)
						sql += ",";
					sql += ids.get(i);
				}
				sql += ")";
				BaseQuery<CorpoDagua> query = dao.<CorpoDagua> runQuery(sql);
				return query.getResultList();
			} catch (SGIException e) {
				e.printStackTrace();
				throw new SGIException("Falha na consulta de Corpos D'água por id.",Level.INFO);
			}

		} else {
			return null;
		}
	}

	@Override
	public List<CorpoDagua> findNotBaciaSubBaciaByIds(List<Integer> ids) throws SGIException {
		if (ids != null) {
			try {
				List<Integer> tipoCorposDagua = new ArrayList<Integer>();
				tipoCorposDagua.add(tipoCorpoDaguaBO.findBySlug("bacia").getId());
				tipoCorposDagua.add(tipoCorpoDaguaBO.findBySlug("subbacia").getId());
				String sql = "SELECT a FROM CorpoDagua a WHERE a.tipoCorpoDagua.id NOT IN (" + StringUtils.join(tipoCorposDagua,",") + ") AND a.idBacia IN (" + StringUtils.join(ids,",") + ")";

				BaseQuery<CorpoDagua> query = dao.<CorpoDagua> runQuery(sql);
				return query.getResultList();
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIException("Falha na consulta de Corpos D'água por id.",Level.INFO);
			}

		} else {
			return null;
		}
	}

	@Override
	public List<CorpoDagua> findSubBaciaById(List<Integer> ids) throws SGIException {
		if (ids != null) {
			try {
				Integer tipoSubBacia = tipoCorpoDaguaBO.findBySlug("subbacia").getId();
				String sql = "SELECT a FROM CorpoDagua a WHERE a.tipoCorpoDagua.id = " + tipoSubBacia + " AND a.idBacia IN (" + StringUtils.join(ids,",") + ")";

				BaseQuery<CorpoDagua> query = dao.<CorpoDagua> runQuery(sql);
				return query.getResultList();
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIException("Falha na consulta de Sub-Bacias por id.",Level.INFO);
			}

		} else {
			return null;
		}
	}

	@Override
	public CorpoDagua findBaciaById(List<Integer> ids) throws SGIException {
		if (ids != null) {
			try {
				Integer tipoBacia = tipoCorpoDaguaBO.findBySlug("bacia").getId();
				String sql = "SELECT a FROM CorpoDagua a WHERE a.tipoCorpoDagua.id = " + tipoBacia + " AND a.idBacia IN (" + StringUtils.join(ids,",") + ")";

				BaseQuery<CorpoDagua> query = dao.<CorpoDagua> runQuery(sql);
				List<CorpoDagua> corposDagua = query.getResultList();
				if(corposDagua == null || corposDagua.size() < 1){
					return null;
				}
				return query.getResultList().get(0);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIException("Falha na consulta de Sub-Bacias por id.",Level.INFO);
			}

		} else {
			return null;
		}
	}

	@Override
	public CorpoDagua findCorpoDAguaById(Integer id) throws SGIException {
		if (id != null) {
			try {
				String sql = "SELECT a FROM CorpoDagua a WHERE a.id = " + id;
				BaseQuery<CorpoDagua> query = dao.<CorpoDagua> runQuery(sql);

				return query.getResultList().get(0);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIException(
						"Falha na consulta de Aquíferos por id.", Level.INFO);
			}
		} else {
			return null;
		}

	}

	@Override
	public Integer getNodesCount(Integer id) throws SGIException {
		Query query= dao.createQuery("SELECT COUNT(a) from CorpoDagua a Where a.corpoDaguaPai.id = :id And a.id != a.corpoDaguaPai.id");
		query.setParameter("id", id);
		Integer count = ((Number) query.getSingleResult()).intValue();
		return count;
	}

	@Override
	public CorpoDaguaMunicipio findCorpoDaguaMunicipio(
			CorpoDagua selecaoAquifero, Municipio municipioPonto) throws Exception {
		return dao.<CorpoDaguaMunicipio> runNamedQuery("CorpoDagua.findCorpoDaguaMunicipioByMunicipioCorpoDagua")
				.setParam("corpoDagua", selecaoAquifero)
				.setParam("municipio", municipioPonto).getSingleResult();
	}

	@Override
	public CorpoDagua findByGeometryId(Integer geometryId) throws SGIException {
		if (geometryId != null) {
			try {
				String sql = "SELECT a FROM CorpoDagua a WHERE a.geometry = " + geometryId;
				BaseQuery<CorpoDagua> query = dao.<CorpoDagua> runQuery(sql);
				return query.getResultList().get(0);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIException(
						"Nenhum objeto foi encontrado na base de dados georreferenciados.", Level.INFO);
			}
		} else {
			return null;
		}

	}

	@Override
	public List<CorpoDagua> buscaCorposDAguaByTiposCorposDAgua(List<String> tiposCorposDagua) throws SGIException {
		if(tiposCorposDagua!=null) {
			return dao.<CorpoDagua>runNamedQuery("CorpoDagua.findCorpoDaguaPorTipoCorposDAgua")
					.setParam("tiposCorposDAguaSlug", tiposCorposDagua).getResultList();
		}
		return null;
	}

}
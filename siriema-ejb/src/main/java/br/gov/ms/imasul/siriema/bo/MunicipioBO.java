package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoMunicipioClient;
import br.gov.ms.imasul.siriema.entity.Estado;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.Projecao;
import br.gov.ms.imasul.siriema.model.CoordenadaDMS;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.webservice.IClienteSISLA;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import com.vividsolutions.jts.io.ParseException;
import org.apache.commons.collections.CollectionUtils;
import org.codehaus.jettison.json.JSONException;

import javax.ejb.EJB;
import javax.inject.Inject;
import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MunicipioBO extends BaseNonEjbBO<Municipio> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	

	@Inject GeoUtil geoUtil;



	public List<Municipio> findAllByEstado(Estado estado) throws SGIException {
		List<Municipio> listMunicipios;
		if (estado != null && estado.isPersistent()) {
			listMunicipios = dao.<Municipio> runNamedQuery("Municipio.findAllByEstado").setParam("estado", estado).getResultList();
		} else {
			listMunicipios = new ArrayList<Municipio>();
		}
		return listMunicipios;
	}

	public Municipio findByCodigoIBGE(String codigo) throws SGIException {
		Municipio municipio;
			municipio = dao.<Municipio> runNamedQuery("Municipio.findByCodigoIBGE").setParam("codigoIBGE", codigo).getSingleResult();
		return municipio;
	}

	public List<Municipio> findAllByEstadoId(Integer id) throws SGIException {
		List<Municipio> listMunicipios;
		if (id != null && id > 0) {
			listMunicipios = dao.<Municipio> runNamedQuery("Municipio.findAllByEstadoId").setParam("id", id).getResultList();
		} else {
			listMunicipios = new ArrayList<Municipio>();
		}
		return listMunicipios;
	}

	public List<Municipio> findAllByEstadoUf(String uf) throws SGIException {
		List<Municipio> listMunicipios;
		if (!uf.equals("") && uf.length() > 0) {
			listMunicipios = dao.<Municipio> runNamedQuery("Municipio.findAllByEstadoUf").setParam("uf", uf).getResultList();
		} else {
			listMunicipios = new ArrayList<Municipio>();
		}
		return listMunicipios;
	}

	public List<Municipio> findAllByNomeAndEstado(String municipio, Estado estado) throws SGIException {
		List<Municipio> listMunicipios;
		if (!municipio.equals("") && municipio.length() > 0) {
			listMunicipios = dao.<Municipio> runNamedQuery("Municipio.findAllByNomeAndEstado").setParam("nome", "%"+municipio+"%").setParam("estado", estado)
					.getResultList();
		} else {
			listMunicipios = new ArrayList<Municipio>();
		}
		return listMunicipios;
	}
	
	public List<Municipio> findAllByNomeAndEstadoId(String municipio, Integer estadoId) throws SGIException {
		List<Municipio> listMunicipios;
		municipio = Normalizer.normalize(municipio, Normalizer.Form.NFKD).replaceAll("[^\\p{ASCII}]", "");
		if (!municipio.equals("") && municipio.length() > 0) {
			listMunicipios = dao.<Municipio> runNamedQuery("Municipio.findAllByNomeAndEstadoId").setParam("nome", municipio).setParam("estadoId", estadoId)
					.getResultList();
		} else {
			listMunicipios = new ArrayList<Municipio>();
		}
		return listMunicipios;
	}

	public List<Municipio> findAllByName(List<br.gov.ms.imasul.siriema.domain.Municipio> municipiosResult) {
		List<Municipio> listMunicipio = new ArrayList<Municipio>();
		Municipio itemMunicipio = null;
		for (br.gov.ms.imasul.siriema.domain.Municipio municipal : municipiosResult) {
			String municipio = Normalizer.normalize(municipal
					.getMunicipio(), Normalizer.Form.NFKD).replaceAll("[^\\p{ASCII}]", "");
			itemMunicipio = dao.<Municipio> runNamedQuery("Municipio.findAllByNomeAndEstadoId").setParam("nome", municipio).setParam("estadoId", HostClient.ESTADO_ID)
					.getSingleResult();
			listMunicipio.add(itemMunicipio);
		}

		return listMunicipio;
	}

	public Municipio findByCodigoIBGE(Integer codigoIBGE) {
		Municipio itemMunicipio = new Municipio();
		itemMunicipio = dao.<Municipio> runNamedQuery("Municipio.findAllByCodigoIBGEAndEstadoId").setParam("codigoIBGE", codigoIBGE).setParam("estadoId", HostClient.ESTADO_ID).getSingleResult();
		return itemMunicipio;
	}

	public List<Municipio> findListMunicipioFromGeo(String wktValida, String projecao) {
		List<br.gov.ms.imasul.siriema.domain.Municipio> municipiosResult = null;

		try {
            municipiosResult = new MicroServiceGeoMunicipioClient().findMunicipioFromWKT( wktValida, Integer.parseInt( projecao ) );
        } catch (Exception e) {
            throw new SGIErrorException( "Ocorreu um erro ao buscar município." );
        }

		return findAllByName( municipiosResult );
	}

		/*
	 *
	 * MÉTODOS PARA BUSCA DO MUNICÍPIO
	 *
	 */

	//Busca o Município a partir do SHP, SHX e DBF
	public Municipio buscarMunicipio(Projecao projecaoLocalizacaoPonto, String shp, String shx, String dbf) throws SGIException{
		geoUtil.copiaShxDbfParaShp(shp, shx, dbf);
		String shapeWKT = "";
		try{
			shapeWKT = geoUtil.shapeFileToWKT(shp);
		} catch (Exception e){
			throw new SGIErrorException("Erro ao carregar shape file.");
		}
		return this.buscarMunicipio(projecaoLocalizacaoPonto, shapeWKT);
	}

	//Busca o Município a partir da latitude (grau, minuto, segundo) e longitude (grau, minuto, segundo)
	public Municipio buscarMunicipio(Projecao projecaoLocalizacaoPonto, Integer latGrau, Integer latMinuto, Double latSegundo, Integer longGrau, Integer longMinuto, Double longSegundo) throws SGIException{
		String latitude = geoUtil.segundoDecimalToGrauDecimal(latGrau, latMinuto, latSegundo).toString();
		String longitude = geoUtil.segundoDecimalToGrauDecimal(longGrau, longMinuto, longSegundo).toString();
		return this.buscarMunicipio(projecaoLocalizacaoPonto, latitude, longitude);
	}
	
	//Busca o Município a partir da coordenadaDMS
	public Municipio buscarMunicipio(CoordenadaDMS coordenada) throws SGIException{
		String latitude = geoUtil.segundoDecimalToGrauDecimal(
				coordenada.getLatGrau(),
				coordenada.getLatMin(),
				coordenada.getLatSeg().doubleValue()).toString();
		String longitude = geoUtil.segundoDecimalToGrauDecimal(
				coordenada.getLongGrau(),
				coordenada.getLongMin(),
				coordenada.getLongSeg().doubleValue()).toString();
		
		return this.buscarMunicipio(coordenada.getProjecao(), latitude, longitude);
	}

	//Busca o Município a partir da latitude e longitude
	public Municipio buscarMunicipio(Projecao projecaoLocalizacaoPonto, String latitude, String longitude) throws SGIException{
		String shapeWKT = "POINT(" + longitude + " " + latitude + ")";
		return this.buscarMunicipio(projecaoLocalizacaoPonto, shapeWKT);
	}
	
	//Busca o Município a partir do WKT
	public Municipio buscarMunicipio(Projecao projecaoLocalizacaoPonto, String shapeWKT) throws SGIException{
		//Recuperando nome do município pelo webservice
		Municipio municipio = null;
		br.gov.ms.imasul.siriema.domain.Municipio municipioResult = null;
		try {
			municipioResult = new MicroServiceGeoMunicipioClient().recuperarMunicipioWkt(shapeWKT,Integer.parseInt(projecaoLocalizacaoPonto.getCodigo()));
		} catch (Exception e) {
			throw new SGIErrorException( "Ocorreu um erro ao buscar município." );
		}
		//Buscando município pelo nome
		if(municipioResult != null ) {
			List<Municipio> municipios = findAllByNomeAndEstadoId( municipioResult.getMunicipio(), HostClient.ESTADO_ID );
			if (CollectionUtils.isNotEmpty(municipios)) {
				municipio = municipios.get( 0 );
			} else {
				throw new SGIErrorException( "Nenhum município encontrado." );
			}
		}
		return municipio;
	}
	
}

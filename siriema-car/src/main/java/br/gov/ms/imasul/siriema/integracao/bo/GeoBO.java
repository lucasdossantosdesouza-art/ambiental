package br.gov.ms.imasul.siriema.integracao.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;
import br.gov.ms.imasul.siriema.entity.AreaImovel;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Projecao;
import br.gov.ms.imasul.siriema.integracao.wrapper.GeoWrapper;
import br.gov.ms.imasul.siriema.util.CRSUtil;
import br.gov.ms.imasul.siriema.util.GeoUtil;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.MultiLineString;
import com.vividsolutions.jts.geom.MultiPoint;
import com.vividsolutions.jts.geom.MultiPolygon;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geom.Polygon;
import com.vividsolutions.jts.io.ParseException;

public class GeoBO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static GeoUtil geoUtil = new GeoUtil();
	
	private ICarBO carBO;
	
	public GeoBO(ICarBO carBO) {
		this.carBO = carBO;
	}
	
	public List<GeoWrapper> getListGeoWrappers(CAR car) throws Exception{
		
		List<GeoWrapper> listGeoWrappers = new ArrayList<GeoWrapper>();
		
		try {
			buildAreasDoImovel(car, listGeoWrappers);
			buildAreasProtegidasPorApp(car, listGeoWrappers);
			buildApp(car, listGeoWrappers);
			buildAreasDeUsoRestrito(car, listGeoWrappers);
			buildAreasDeReservaLegal(car, listGeoWrappers);
			return listGeoWrappers;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Ocorreu um erro na geração dos dados geográficos para integração com o SICAR.");
		}
	}

	private void buildAreasDoImovel(CAR car, List<GeoWrapper> listGeoWrappers) throws JSONException, ParseException {
		//String json = SislaCAR.getAreasImovelFromGrupo(car, GrupoAreaImovel.AREAS_DO_IMOVEL);
		JSONArray jsonArray = new JSONArray("json");
		
		String areaServidaoAdministrativaTotal = "";
		
		EnumSet<ClasseAreaImovel> classesToUnion = EnumSet
													.of(ClasseAreaImovel.UTILIDADE_PUBLICA,
														ClasseAreaImovel.RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA);
		
		for(int i=0; i < jsonArray.length();i++){
			ClasseAreaImovel classeAreaImovel = getClasse(jsonArray, i);
			String wkt = getTheGeom(jsonArray, i);
			
			if(classeAreaImovel.getCodigoSICAR() != "" && wkt != null){
				AreaImovel areaImovel = getAreaImovel(car, classeAreaImovel);
				if(areaImovel != null){
					
					/*Verifica o codigo da classe atual esta no intervalo de codigos para comparaçãom se sim entrará para remoção das interseções*/
					if (Arrays.asList(103, 104, 113, 118, 119).contains(classeAreaImovel.getCodigo())){
						wkt = removeIntersecao(car, classeAreaImovel, wkt);
						
						if(classeAreaImovel.equals(ClasseAreaImovel.UTILIDADE_PUBLICA)){
							String wktAreaComInclinacao25_a_45 = getGeometry(car, ClasseAreaImovel.AREA_DE_USO_RESTRITO_DE_DECLIVIDADE_DE_25_A_45_GRAUS);
							
							wkt = removeIntersection(wkt, wktAreaComInclinacao25_a_45);
							
//							String wktAreaPlaniciePantaneira = getGeometry(car, ClasseAreaImovel.AREA_DE_USO_RESTRITO_DE_PANTANAL_OU_PLANICIE_PANTANEIRA);
//
//							wkt = removeIntersection(wkt, wktAreaPlaniciePantaneira);
						}
					}
					
					if(isValidGeometry(wkt)){
						listGeoWrappers.add(new GeoWrapper(classeAreaImovel.getCodigoSICAR(), areaImovel.getArea(), null, wkt));
					}
				}
			}
			if(classesToUnion.contains(classeAreaImovel)){
				if(areaServidaoAdministrativaTotal == ""){
					areaServidaoAdministrativaTotal = wkt;
				}else{
					areaServidaoAdministrativaTotal = geoUtil.geometryUnion(wkt, areaServidaoAdministrativaTotal);
				}
			}
		}
		
		if(areaServidaoAdministrativaTotal != ""){
			GeoWrapper geoWrapper = new GeoWrapper();
			geoWrapper.setArea(geoUtil.getArea(areaServidaoAdministrativaTotal, CRSUtil.getSirgas2000().toWKT()));
			geoWrapper.setLargura(null);
			geoWrapper.setTipo("AREA_SERVIDAO_ADMINISTRATIVA_TOTAL");
			geoWrapper.setGeoJson(areaServidaoAdministrativaTotal);
			listGeoWrappers.add(geoWrapper);
			String geometryAreaImovel = getGeometry(car, ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);
			String wkt = geoUtil.geometryDifference(geometryAreaImovel, areaServidaoAdministrativaTotal);
			Double area = geoUtil.getArea(wkt, CRSUtil.getSirgas2000().toWKT());
			if(isValidGeometry(wkt)){
				listGeoWrappers.add(new GeoWrapper("AREA_IMOVEL_LIQUIDA", area, null, wkt));
			}
		}
	}

	private String removeIntersecao(CAR car, ClasseAreaImovel classeAreaImovel,
			String wkt) throws JSONException, ParseException {
		String wktRemanescente = null;
		if(!classeAreaImovel.equals(ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA)){
			wktRemanescente = getGeometry(car, ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA);
			
			wkt = removeIntersection(wkt, wktRemanescente);
		}
		
		String wktAreaConsolidadada = null;
		if(!classeAreaImovel.equals(ClasseAreaImovel.AREA_CONSOLIDADA)){
			wktAreaConsolidadada = getGeometry(car, ClasseAreaImovel.AREA_CONSOLIDADA);
			
			wkt = removeIntersection(wkt, wktAreaConsolidadada);
		}
		
		String wktAreaPousio = null;
		if(!classeAreaImovel.equals(ClasseAreaImovel.AREA_DE_POUSIO)){
			wktAreaPousio = getGeometry(car, ClasseAreaImovel.AREA_DE_POUSIO);
			
			wkt = removeIntersection(wkt, wktAreaPousio);
		}
		
		String wktAreaReservatorio = null;
		if(classeAreaImovel.getGrupo().equals(GrupoAreaImovel.AREAS_DO_IMOVEL)){
			wktAreaReservatorio = getGeometry(car, ClasseAreaImovel.RESERVATORIO_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS);
			
			wkt = removeIntersection(wkt, wktAreaReservatorio);
		}
		
		String wktAreaServidaoPublica = null;
		if(!(classeAreaImovel.getGrupo().equals(GrupoAreaImovel.AREAS_PROTEGIDAS_POR_APP) || classeAreaImovel.getGrupo().equals(GrupoAreaImovel.APP_USO_RESTRITO)) || classeAreaImovel.equals(ClasseAreaImovel.RESERVATORIO_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS)){
			wktAreaServidaoPublica = getGeometry(car, ClasseAreaImovel.UTILIDADE_PUBLICA);

			wkt = removeIntersection(wkt, wktAreaServidaoPublica);
		}
		
		
		return wkt;
	}

	private String removeIntersection(String wkt, String geometryToRemove) {
		if(stringIsNotEmpty(geometryToRemove)){
			String intersection = geoUtil.geometryIntersection(wkt, geometryToRemove);
			if(stringIsNotEmpty(intersection)){
				
				Geometry g = null;
				try {
					g = geoUtil.getGeometry(intersection);
				} catch (ParseException e) {
					e.printStackTrace();
				}
				
				if(g.getNumGeometries() > 1){
					for(int i= 0 ; i < g.getNumGeometries() ; i++){
						wkt = geoUtil.geometryDifference(wkt, g.getGeometryN(i).toText());
					}
				}else{
					wkt = geoUtil.geometryDifference(wkt, intersection);
				}
				
				
			}
		}
		return wkt;
	}
	
	private void buildApp(CAR car, List<GeoWrapper> listGeoWrappers) throws JSONException, ParseException {
		//String json = SislaCAR.getAreasImovelFromGrupo(car, GrupoAreaImovel.AREAS_PROTEGIDAS_POR_APP);
		
		if(isValidJson("json")){
			
			JSONArray jsonArray = new JSONArray("json");
			Projecao projecao = getProjecaoSirgas2000();
			
			String wktAreaTotalImovel = getGeometry(car, ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);
			
			String wktRemanescente = getGeometry(car, ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA);;
			
			String appTOTAL = "";
			
			String appAreaVN = "";
			
			for(int i = 0; i < jsonArray.length(); i++){
				String wkt = getTheGeom(jsonArray, i);
				
				if(stringIsNotEmpty(wktRemanescente) && geoUtil.geometryContains(wktRemanescente, wkt)){
					if(appAreaVN.equals("")){
						appAreaVN = wkt;
					}else{
						appAreaVN = geoUtil.geometryUnion(appAreaVN, wkt);
					}
				}
				
				ClasseAreaImovel classe = getClasse(jsonArray, i);
				
				AreaImovel areaProtegida = getAreaImovel(car, classe);

				if(areaProtegida != null && areaProtegida.getReferencia() != null){//possui APP
					areaProtegida.setGeometry(wkt);
					AreaImovel areaAPP = areaProtegida.getReferencia();
					
					String app = carBO.geraAppAreaProtegida(areaProtegida, projecao);
					
					app = geoUtil.geometryIntersection(wktAreaTotalImovel, app);//pega a parte de app que está dentro do imóvel
					areaAPP.setGeometry(app);//seta o novo poligono de app
					GeoWrapper geoWrapper = new GeoWrapper();
					geoWrapper.setArea(areaAPP.getArea());
					
					String tipoApp = null;
					if(areaAPP.getClasse().equals(ClasseAreaImovel.APP_DE_AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE)){
						tipoApp = getTipoAppDeRIO(areaProtegida.getClasse());
					}else{
						tipoApp = areaAPP.getClasse().getCodigoSICAR();
					}
					
					geoWrapper.setTipo(tipoApp);
					
					geoWrapper.setGeoJson(app);
					geoWrapper.setLargura(areaAPP.getLargura());
					
					
					listGeoWrappers.add(geoWrapper);
					
					buildAppEscadinha(areaProtegida.getReferencia(), listGeoWrappers, wktAreaTotalImovel);
					
					if(appTOTAL.equals("")){
						appTOTAL = app;
					}else{
						appTOTAL = geoUtil.geometryUnion(appTOTAL, app);
					}
				}
			}
			
			if(stringIsNotEmpty(appTOTAL)){
				GeoWrapper geoTotalAPP = new GeoWrapper();
				geoTotalAPP.setArea(geoUtil.getArea(appTOTAL, projecao.getWkt()));
				geoTotalAPP.setTipo("APP_TOTAL");
				geoTotalAPP.setGeoJson(appTOTAL);
				geoTotalAPP.setLargura(null);
				listGeoWrappers.add(geoTotalAPP);
			}
			
			if(stringIsNotEmpty(appAreaVN)){
				GeoWrapper geoAppAreaVN = new GeoWrapper();
				geoAppAreaVN.setArea(geoUtil.getArea(appAreaVN, projecao.getWkt()));
				geoAppAreaVN.setLargura(null);
				geoAppAreaVN.setTipo("APP_AREA_VN");
				geoAppAreaVN.setGeoJson(appAreaVN);
				listGeoWrappers.add(geoAppAreaVN);
			}
			
			buildAppRecuperacao(car, listGeoWrappers);
		}
	}

	private String getTipoAppDeRIO(ClasseAreaImovel classeAreaImovel) {
		switch (classeAreaImovel) {
		case AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE_COM_LARGURA_INFERIOR_A_10_M:
			return "APP_RIO_ATE_10";
		case CURSO_DAGUA_DE_10_A_50M:
			return "APP_RIO_10_A_50";
		case CURSO_DAGUA_DE_50_A_200M:
			return "APP_RIO_50_A_200";
		case CURSO_DAGUA_DE_200_A_600M:
			return "APP_RIO_200_A_600";
		case CURSO_DAGUA_ACIMA_DE_600M:
			return "APP_RIO_ACIMA_600";
		default:
			return null;
		}
	}

	private void buildAppRecuperacao(CAR car, List<GeoWrapper> listGeoWrappers) throws JSONException, ParseException {
		String json = "";//SislaCAR.getAreasDeRecomposicaoParaGeracaoDeFeicoes(car);
		if(isValidJson(json)){
			JSONArray jArray = new JSONArray(json);
			String appRecuperacao = "";
			String appTotalARecuperar = "";
			Projecao projecao = getProjecaoSirgas2000();
			for(int i = 0; i < jArray.length(); i++){
				String theGeom = getTheGeom(jArray, i);
				String tipo = jArray.getJSONObject(i).getString("tipo"); 
				if(tipo.equalsIgnoreCase("APP_DEGRADADA")){
					if(appRecuperacao.equals("")){
						appRecuperacao = theGeom;
					}else{
						appRecuperacao = geoUtil.geometryUnion(theGeom, appRecuperacao);
					}
				}
				appTotalARecuperar = appTotalARecuperar.equals("") ? appTotalARecuperar : geoUtil.geometryUnion(theGeom, appTotalARecuperar);
			}
			
			if(stringIsNotEmpty(appRecuperacao)){
				GeoWrapper geoWrapperRecuperacao = new GeoWrapper();
				geoWrapperRecuperacao.setArea(geoUtil.getArea(appRecuperacao, projecao.getWkt()));
				geoWrapperRecuperacao.setTipo("APP_VAZIO");
				geoWrapperRecuperacao.setGeoJson(appRecuperacao);
				listGeoWrappers.add(geoWrapperRecuperacao);
			}
			
			if(stringIsNotEmpty(appTotalARecuperar)){
				GeoWrapper appTotalRecuperacao = new GeoWrapper();
				appTotalRecuperacao.setArea(geoUtil.getArea(appTotalARecuperar, projecao.getWkt()));
				appTotalRecuperacao.setTipo("APP_A_RECUPERAR");
				appTotalRecuperacao.setGeoJson(appTotalARecuperar);
				listGeoWrappers.add(appTotalRecuperacao);
			}
			
		}
	}

	private void buildAppEscadinha(AreaImovel areaProtegida, List<GeoWrapper> listGeoWrappers, String wktAreaTotalImovel) throws JSONException, ParseException {
		String wktAreaConsolidada = getGeometry(areaProtegida.getCAR(), ClasseAreaImovel.AREA_CONSOLIDADA);;
		
		AreaImovel areaAPP = areaProtegida.getReferencia(); 
		if(areaAPP != null){
			Projecao projecao = getProjecaoSirgas2000();		
			if(stringIsNotEmpty(wktAreaConsolidada) && geoUtil.geometryIntersects(areaAPP.getGeometry(), wktAreaConsolidada)){
				String buffer = carBO.getBufferEscadinha(areaAPP.getCAR(), areaProtegida);
				String escadinha = geoUtil.geometryBuffer(areaProtegida.getGeometry(), projecao.getWkt(), Double.valueOf(buffer), true).toText();
				escadinha = geoUtil.geometryIntersection(wktAreaTotalImovel, escadinha);
				Double area = geoUtil.getArea(escadinha, projecao.getWkt());
				if(isValidGeometry(escadinha)){
					GeoWrapper geoWrapper = new GeoWrapper(getTipoEscadinha(areaProtegida.getClasse()), area, null, escadinha);
					listGeoWrappers.add(geoWrapper);
				}
			}
		}
	}

	private void buildAreasDeReservaLegal(CAR car,
			List<GeoWrapper> listGeoWrappers) throws JSONException, ParseException {
		
		String json = "";//SislaCAR.getAreasImovelFromGrupo(car, GrupoAreaImovel.AREAS_DE_RESERVA_LEGAL);
		
		if(isValidJson(json)){
			JSONArray jsonArray = new JSONArray(json);
			Projecao projecao = getProjecaoSirgas2000();
			
			String areaRLTotal = "";
			String areaRLAverbada = "";
			String areaRLProposta = "";
			for(int i=0; i < jsonArray.length(); i++){
				ClasseAreaImovel classe = getClasse(jsonArray, i);
				String wkt = getTheGeom(jsonArray, i);
				
				if(classe.equals(ClasseAreaImovel.RESERVA_LEGAL_AVERBADA)){
					areaRLAverbada = areaRLAverbada.equals("") ? areaRLAverbada : geoUtil.geometryUnion(areaRLAverbada, wkt);
				}
				
				if (EnumSet
						.of(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA,
								ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR)
						.contains(classe)) {
					areaRLProposta = areaRLProposta.equals("") ? areaRLProposta : geoUtil.geometryUnion(areaRLProposta, wkt);
				}
				areaRLTotal = areaRLTotal.equals("") ? areaRLTotal : geoUtil.geometryUnion(areaRLTotal, wkt);
			}
			
			if(!areaRLAverbada.equals("")){
				GeoWrapper geoWrapper = new GeoWrapper();
				geoWrapper.setArea(geoUtil.getArea(areaRLAverbada, projecao.getWkt()));
				geoWrapper.setGeoJson(areaRLAverbada);
				geoWrapper.setLargura(null);
				geoWrapper.setTipo("ARL_AVERBADA");
				listGeoWrappers.add(geoWrapper);
			}
			
			if(!areaRLProposta.equals("")){
				GeoWrapper geoWrapper = new GeoWrapper();
				geoWrapper.setArea(geoUtil.getArea(areaRLProposta, projecao.getWkt()));
				geoWrapper.setGeoJson(areaRLProposta);
				geoWrapper.setLargura(null);
				geoWrapper.setTipo("ARL_PROPOSTA");
				listGeoWrappers.add(geoWrapper);
			}
			
			if(!areaRLTotal.equals("")){
				GeoWrapper geoWrapper = new GeoWrapper();
				geoWrapper.setArea(geoUtil.getArea(areaRLTotal, projecao.getWkt()));
				geoWrapper.setGeoJson(areaRLTotal);
				geoWrapper.setLargura(null);
				geoWrapper.setTipo("ARL_TOTAL");
				listGeoWrappers.add(geoWrapper);
			}
		}
	}

	private void buildAreasProtegidasPorApp(CAR car,
			List<GeoWrapper> listGeoWrappers) throws JSONException, ParseException {
		String json = "";//SislaCAR.getAreasImovelFromGrupo(car, GrupoAreaImovel.AREAS_PROTEGIDAS_POR_APP);
		
		if(isValidJson(json)){
			JSONArray jsonArray = new JSONArray(json);
			
			for(int i=0; i < jsonArray.length(); i++){
				ClasseAreaImovel classeAreaImovel = getClasse(jsonArray, i);
				String wkt = getTheGeom(jsonArray, i);
				
				if(classeAreaImovel.getCodigoSICAR() != "" && !classeAreaImovel.getCodigoSICAR().equalsIgnoreCase("NASCENTE_OLHO_DAGUA")){
					AreaImovel areaImovel = getAreaImovel(car, classeAreaImovel);
					
					if (areaImovel != null) {
						
						/*Verifica o codigo da classe atual esta no intervalo de codigos para comparaçãom se sim entrará para remoção das interseções*/
						if(Arrays.asList(121, 122, 123, 124, 125, 126, 127).contains(classeAreaImovel.getCodigo())){
							wkt = removeIntersecao(car, classeAreaImovel, wkt);
						}
						
						if(isValidGeometry(wkt)){
							listGeoWrappers.add(new GeoWrapper(classeAreaImovel.getCodigoSICAR(), areaImovel.getArea(), areaImovel.getLargura(), wkt));
						}
					}
				
				}else if(classeAreaImovel.getCodigoSICAR() != "" && classeAreaImovel.getCodigoSICAR().equalsIgnoreCase("NASCENTE_OLHO_DAGUA")){
					AreaImovel areaImovel = getAreaImovel(car, classeAreaImovel);
					if(areaImovel != null){
						Geometry geometry = geoUtil.getGeometry(wkt);
						if(geometry .getNumGeometries() > 1){
							for(int j = 0; j < geometry.getNumGeometries();j++){
								GeoWrapper geoWrapper = new GeoWrapper();
								geoWrapper.setArea(areaImovel.getArea());
								geoWrapper.setTipo(classeAreaImovel.getCodigoSICAR());
								geoWrapper.setGeoJson(geometry.getGeometryN(j).toText());
								geoWrapper.setLargura(areaImovel.getLargura());
								listGeoWrappers.add(geoWrapper);
							}
						}else{
							if(!geometry.isEmpty()){
								listGeoWrappers.add(new GeoWrapper(classeAreaImovel.getCodigoSICAR(), areaImovel.getArea(), areaImovel.getLargura(), geometry.toText()));
							}
						}
					}
				}
			}
		}
	}

	private boolean isValidGeometry(String wkt) {
		return wkt != null && !wkt.equalsIgnoreCase("GEOMETRY EMPTY");
	}
	
	private void buildAreasDeUsoRestrito(CAR car,
			List<GeoWrapper> listGeoWrappers) throws JSONException, ParseException {
		String json = "";//SislaCAR.getAreasImovelFromGrupo(car, GrupoAreaImovel.AREAS_DE_USO_RESTRITO);
		
		if(isValidJson(json)){
			JSONArray jsonArray = new JSONArray(json);
			
			for(int i=0; i < jsonArray.length(); i++){
				ClasseAreaImovel classe = getClasse(jsonArray, i);
				String wkt = getTheGeom(jsonArray, i);
				
				if(stringIsNotEmpty(wkt) && Arrays.asList(137, 138).contains(classe.getCodigo())){
					String wktAreaServidaoPublica = getGeometry(car, ClasseAreaImovel.UTILIDADE_PUBLICA);
					
					wkt = removeIntersection(wkt, wktAreaServidaoPublica);
				}
				
				if(!classe.getCodigoSICAR().equals("")){
					AreaImovel areaImovel = getAreaImovel(car, classe);
					GeoWrapper geoWrapper = new GeoWrapper();
					geoWrapper.setTipo(classe.getCodigoSICAR());
					geoWrapper.setGeoJson(wkt);
					geoWrapper.setArea(geoUtil.getArea(wkt, getProjecaoSirgas2000().getWkt()));
					if(areaImovel != null){
						geoWrapper.setLargura(areaImovel.getLargura());
					}
					listGeoWrappers.add(geoWrapper);
				}
			}
		}
	}
	
	private boolean isValidJson(String json) {
		return StringUtils.isNotEmpty(json) && json.replace("[]", "").length() > 0;
	}
	
	private AreaImovel getAreaImovel(CAR car, ClasseAreaImovel classeAreaImovel) {
		List<AreaImovel> areas = carBO.getAreaImovelByClasseAndCar(car, EnumSet.of(classeAreaImovel));
		if(areas == null || areas.isEmpty()){
			return null;
		}
		return areas.get(0);
	}

	private String getTheGeom(JSONArray jsonArray, int index) throws JSONException, ParseException {
		Geometry geometry  = geoUtil.getGeometry(jsonArray.getJSONObject(index).getString("the_geom"));
		if(geometry instanceof Point || geometry instanceof MultiPoint){
			return geometry.toText();
		}else if(geometry instanceof Polygon){
				return new GeometryFactory().createMultiPolygon(new Polygon[]{(Polygon)geometry}).toText();
		}else if(geometry instanceof MultiLineString || geometry instanceof LineString){
			return geoUtil.geometryBuffer(geometry, CRSUtil.getSirgas2000().toWKT(), 0.00001, false).toText();
		}else{
			if(geometry instanceof MultiPolygon){
				return geometry.toText();
			}
		}
		return null;
	}

	private ClasseAreaImovel getClasse(JSONArray jsonArray, int index) throws JSONException {
		Integer classe  = jsonArray.getJSONObject(index).getInt("classe");
		return ClasseAreaImovel.findByCodigo(classe);
	}
	
	private String getGeometry(CAR car, ClasseAreaImovel classe) throws JSONException, ParseException {
		String json ="";// SislaCAR.getAllAreasImovel(car);
		
		if(isValidJson(json)){
			JSONArray jsonArray = new JSONArray(json);
			
			for(int i = 0; i< jsonArray.length();i++){
				JSONObject jsonObject = jsonArray.getJSONObject(i);
				if(ClasseAreaImovel.findByCodigo(jsonObject.getInt("classe")).equals(classe)){
					return geoUtil.getGeometry(jsonObject.getString("the_geom")).toText();
				}
			}
		}
		return null;
	}
	
	private String getTipoEscadinha(ClasseAreaImovel classe) {
		switch (classe) {
			case AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE_COM_LARGURA_INFERIOR_A_10_M:
				return "APP_ESCADINHA_RIO_ATE_10";
			case CURSO_DAGUA_DE_10_A_50M:
				return "APP_ESCADINHA_RIO_10_A_50";
			case CURSO_DAGUA_DE_50_A_200M:
				return "APP_ESCADINHA_RIO_50_A_200";
			case CURSO_DAGUA_DE_200_A_600M:
				return "APP_ESCADINHA_RIO_200_A_600";
			case CURSO_DAGUA_ACIMA_DE_600M:
				return "APP_ESCADINHA_RIO_ACIMA_ 600";
			case VEREDA:
				return "APP_ESCADINHA_VEREDA";
			case LAGO_OU_LAGOA_NATURAL:
				return "APP_ESCADINHA_LAGO_NATURAL";
			case NASCENTE_OU_OLHO_DAGUA_PERENE:
				return "APP_ESCADINHA_NASCENTE_OLHO_DAGUA";
		default:
			return null;
		}
	}
	
	private Projecao getProjecaoSirgas2000() {
		return new Projecao("4674", CRSUtil.getSirgas2000().toWKT());
	}

	private boolean stringIsNotEmpty(String s) {
		return StringUtils.isNotEmpty(s);
	}
}

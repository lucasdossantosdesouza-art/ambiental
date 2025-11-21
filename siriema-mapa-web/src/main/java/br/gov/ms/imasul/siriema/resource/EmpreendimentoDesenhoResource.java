package br.gov.ms.imasul.siriema.resource;

import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.bo.IEmpreendimentoBO;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoAreaImovelLicenciamentoClient;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.Wrapper.AreaImovelLicenciamentoWrapper;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.model.GeoJSONObject;
import br.gov.ms.imasul.siriema.model.GeoJSONType;
import br.gov.ms.imasul.siriema.service.EmpreendimentoService;
import br.gov.ms.imasul.siriema.util.CRSUtil;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.PrecisionModel;
import com.vividsolutions.jts.io.ParseException;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.ObjectUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.geotools.geojson.feature.FeatureJSON;
import org.geotools.geojson.geom.GeometryJSON;
import org.opengis.feature.Feature;
import org.opengis.feature.simple.SimpleFeature;
import org.opengis.referencing.crs.CoordinateReferenceSystem;

import javax.annotation.PostConstruct;
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.naming.InitialContext;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import java.io.BufferedReader;
import java.io.Serializable;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Path("/empreendimento/desenho")
@RequestScoped
public class EmpreendimentoDesenhoResource implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final Logger log = Logger.getRootLogger();

    public static final String EMP_MEMBER = "empreendimento";
    public static final String CAR_MEMBER = "car";
    public static final String STATUS_MEMBER = "status";
    public static final String DESENHO_MEMBER = "desenho";
    public static final String CLASSE_MEMBER = "classe";
    public static final String GRUPO_MEMBER = "grupo";
    public static final String LARGURA_MEMBER = "largura";

    private static final String EMPREENDIMENTOBO_JNDI_PATH = "java:app/siriema-ejb/EmpreendimentoBO!br.gov.ms.imasul.siriema.bo.IEmpreendimentoBO";
    private static IEmpreendimentoBO bo;

    private static final String CARBO_JNDI_PATH = "java:app/siriema-car/CarBO!br.gov.ms.imasul.siriema.bo.ICarBO";
    private static ICarBO carBO;

    private GeoUtil geoUtil = new GeoUtil();


    @Inject
    private EmpreendimentoService empreendimentoService;

    private Empreendimento  empreendimento;

    private CAR car;

    private static final CoordinateReferenceSystem DEFAULT_CRS = CRSUtil.getSirgas2000();

    @PostConstruct
    public void init() {
    }

    static {
        try {
            bo = (IEmpreendimentoBO) new InitialContext().lookup(EMPREENDIMENTOBO_JNDI_PATH);
            carBO = (ICarBO) new InitialContext().lookup(CARBO_JNDI_PATH);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public EmpreendimentoDesenhoResource(){
        super();
    }

    @POST
    @Path("/load")
    @Consumes("application/json")
    @Produces("application/json")
    public JSONObject load(JSONObject json) {
        try {
            log.debug(">---- LOAD Service ----<"
                    + System.getProperty("line.separator"));

            JSONObject response = parse(json);
            response.put(DESENHO_MEMBER, getAsGeoJSON(this.empreendimento, this.car));

            log.debug("<<<<< RESPONSE Json >>>>>"
                    + System.getProperty("line.separator") + response.toString());

            return response;
        } catch (WebApplicationException e) {
            throw e;
        } catch (SGIException e) {
            e.printStackTrace();
            throw new WebApplicationException(Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build());
        } catch (Exception e) {
            e.printStackTrace();
            throw new WebApplicationException(Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("").build());
        }
    }

    private GeoJSONObject getAsGeoJSON(Empreendimento empreendimento, CAR car) throws Exception {
        GeoJSONObject featureCollection = new GeoJSONObject(GeoJSONType.FEATURECOLLECTION);
        featureCollection.setCRS(CRSUtil.getJson(DEFAULT_CRS));

        if (empreendimento != null) {
            JSONArray areasEmpreendimento = new JSONArray(empreendimentoService.recuperaEmpreendimento(empreendimento, false));
            for (int i = 0; i < areasEmpreendimento.length(); i++) {
                JSONObject area = areasEmpreendimento.getJSONObject(i);
                GeoJSONObject feature = GeoJSONObject.buildFeatureWithWkt(area.getString("geometry"));
                feature.addProperty(CLASSE_MEMBER, area.getString("tipo"));

                featureCollection.addFeature(feature);
            }

        }
        if (car != null) {
            JSONArray areasDoImovel = new JSONArray(empreendimentoService.recuperaAreaImovel(car));

            for (int i = 0; i < areasDoImovel.length(); i++) {
                JSONObject area = areasDoImovel.getJSONObject(i);

                GeoJSONObject feature = GeoJSONObject.buildFeatureWithWkt(area.getString("geometry"));
                feature.addProperty(CLASSE_MEMBER, area.getInt("cl"));
                feature.addProperty(GRUPO_MEMBER, area.getInt("gr"));

                feature.addProperty(LARGURA_MEMBER, 0);

                featureCollection.addFeature(feature);
            }

        } else if(CollectionUtils.isNotEmpty(empreendimento.getEmpreendimentoImoveis())) {
            List<AreaImovelLicenciamentoWrapper> wrappers = new MicroServiceGeoAreaImovelLicenciamentoClient().getAreasImovelLicenciamento(empreendimento.getEmpreendimentoImoveis().get(0).getImovel().getId(),4674);


            for (AreaImovelLicenciamentoWrapper areaImovelLicenciamento : wrappers) {

                GeoJSONObject feature = GeoJSONObject.buildFeatureWithWkt(areaImovelLicenciamento.getWkt());
                feature.addProperty(CLASSE_MEMBER, areaImovelLicenciamento.getClasse());
                feature.addProperty(GRUPO_MEMBER, ClasseAreaImovel.findByCodigo(areaImovelLicenciamento.getClasse()).getGrupo().getCodigo());

                feature.addProperty(LARGURA_MEMBER, 0);

                featureCollection.addFeature(feature);

            }

        } else {
            return null;
        }
        return featureCollection;
    }

    private JSONObject parse(JSONObject json) throws Exception {
        if (json.has(EMP_MEMBER)) {
            this.empreendimento = findEmpreendimento(json.getInt(EMP_MEMBER));
            log.debug(">>>>> REQUEST Json <<<<<"
                    + System.getProperty("line.separator") + json.toString());
        }

        if (json.has(CAR_MEMBER)
                && !json.get("car").equals("null")
                && !json.get("car").equals("")
                && json.isNull((String) json.get(CAR_MEMBER))) {
            this.car = findCAR(json.getInt(CAR_MEMBER));
            log.debug(">>>>> REQUEST Json <<<<<"
                    + System.getProperty("line.separator") + json.toString());

        } else if (CollectionUtils.isNotEmpty(this.empreendimento.getEmpreendimentoImoveis())){
             log.debug(">>>>> REQUEST Json <<<<<"
                    + System.getProperty("line.separator") + json.toString());
        } else {
            throw new WebApplicationException(Response.status(Response.Status.BAD_REQUEST).entity("").build());
        }

        JSONObject parsed = new JSONObject(json.toString());
        parsed.put(STATUS_MEMBER, "ok");

        return parsed;

    }

    private Empreendimento findEmpreendimento(Integer id) {
        Empreendimento empreendimento = bo.findById(Empreendimento.class, id);

        if (empreendimento == null) {
            throw new WebApplicationException(Response.status(Response.Status.NOT_FOUND).entity("").build());
        }
        return empreendimento;
    }

    private CAR findCAR(Integer id) {
        CAR car = carBO.findById(CAR.class, id);

        if (car == null) {
            throw new WebApplicationException(Response.status(Response.Status.NOT_FOUND).entity("").build());
        }
        return car;
    }

    @POST
    @Path("/app")
    @Consumes("application/json")
    @Produces("application/json")
    public JSONObject app(JSONObject json) {
        try {
            log.debug(">---- APP Service ----<"
                    + System.getProperty("line.separator"));

            log.debug(">>>>> REQUEST Json <<<<<"
                    + System.getProperty("line.separator") + json.toString());

            FeatureJSON fjson = new FeatureJSON(new GeometryJSON(new PrecisionModel(PrecisionModel.FLOATING).getMaximumSignificantDigits()));
            SimpleFeature feature  = fjson.readFeature(new BufferedReader(new StringReader(json.toString())));
            Geometry geometry = (Geometry) feature.getDefaultGeometryProperty().getValue();

            JSONObject response = new JSONObject();

            if (!(geometry.isEmpty())) {
                Integer classe = geoUtil.getClasseProperty(feature);
                Double largura = geoUtil.getLarguraProperty(feature);

                ClasseAreaImovel classeAreaProtegida = ClasseAreaImovel.findByCodigo(classe);
                ClasseAreaImovel classeAreaAPP = ClasseAreaImovel.getAPP(classeAreaProtegida);

                Projecao projecao = new Projecao(CRSUtil.getCode(DEFAULT_CRS).toString(), CRSUtil.getWkt(DEFAULT_CRS));
                this.car = findCAR(Integer.valueOf(geoUtil.getProperty(feature, "car").toString()));

                AreaImovel areaProtegida = new AreaImovel(classeAreaProtegida);
                areaProtegida.setGeometry(geometry.toText());
                areaProtegida.setLargura(largura);
                areaProtegida.setCAR(this.car);

                GeoJSONObject featureCollection = new GeoJSONObject(GeoJSONType.FEATURECOLLECTION);
                featureCollection.setCRS(CRSUtil.getJson(DEFAULT_CRS));

                GeoJSONObject gjAPP = GeoJSONObject.buildFeatureType(carBO.geraAppAreaProtegida(areaProtegida, projecao));
                gjAPP.addProperty(CLASSE_MEMBER, classeAreaAPP.getCodigo().toString());
                featureCollection.addFeature(gjAPP);

                response.put(DESENHO_MEMBER, featureCollection);
                response.put(STATUS_MEMBER, "ok");
            }

            log.debug("<<<<< RESPONSE Json >>>>>"
                    + System.getProperty("line.separator") + response.toString());

            return response;
        } catch (WebApplicationException e) {
            throw e;
        } catch (JSONException | ParseException e) {
            e.printStackTrace();
            throw new WebApplicationException(Response.status(Response.Status.BAD_REQUEST).entity("").build());
        } catch (SGIException e) {
            e.printStackTrace();
            throw new WebApplicationException(Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build());
        } catch (Exception e) {
            e.printStackTrace();
            throw new WebApplicationException(Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("").build());
        }
    }

    @POST
    @Path("/override")
    @Consumes("application/json")
    @Produces("application/json")
    public JSONObject override(JSONObject json) {
        try {
            log.debug(">---- OVERRIDE Service ----<"
                    + System.getProperty("line.separator"));

            JSONObject response = parse(json);

            Projecao projecao = new Projecao(
                    String.valueOf(CRSUtil.getCode(DEFAULT_CRS)),
                    CRSUtil.getWkt(DEFAULT_CRS));

            List<Feature> featureCollection = getAsFeatureCollection(json.getJSONObject(DESENHO_MEMBER));

            carBO.preProcessamentoGeorreferenciamento(this.car, featureCollection, projecao);
            Map<ClasseAreaImovel, AreaImovel> feicoes = carBO.processaGeorreferenciamento(this.car, featureCollection, projecao);
            carBO.processaDetalhesImovel(this.car, feicoes, projecao);
            carBO.processaSobreposicoesImovel(this.car, feicoes, projecao);

            response.put(DESENHO_MEMBER, getAsGeoJSON(this.empreendimento, this.car));

            log.debug("<<<<< RESPONSE Json >>>>>"
                    + System.getProperty("line.separator") + response.toString());

            return response;
        } catch (WebApplicationException e) {
            throw e;
        } catch (JSONException | ParseException e) {
            e.printStackTrace();
            throw new WebApplicationException(Response.status(Response.Status.BAD_REQUEST).entity("").build());
        } catch (SGIException e) {
            e.printStackTrace();
            throw new WebApplicationException(Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build());
        } catch (Exception e) {
            e.printStackTrace();
            throw new WebApplicationException(Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("").build());
        }
    }

    private List<Feature> getAsFeatureCollection(JSONObject geojson) throws Exception {
        if (geojson != null) {
            FeatureJSON fjson = new FeatureJSON(new GeometryJSON(new PrecisionModel(PrecisionModel.FLOATING).getMaximumSignificantDigits()));
            List<Feature> featureCollection = new ArrayList<Feature>();
            JSONArray features = geojson.getJSONArray("features");
            for (int i = 0; i < features.length(); i++) {
                JSONObject f = features.getJSONObject(i);
                SimpleFeature feature  = fjson.readFeature(new BufferedReader(new StringReader(f.toString())));
                featureCollection.add(feature);
            }
            return featureCollection;
        } else {
            return null;
        }
    }

}

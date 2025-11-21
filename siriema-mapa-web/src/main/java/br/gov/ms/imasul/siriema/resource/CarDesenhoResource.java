package br.gov.ms.imasul.siriema.resource;

import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.bo.IEmpreendimentoBO;
import br.gov.ms.imasul.siriema.bo.ProcessoBO;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.imasul.siriema.model.GeoJSONObject;
import br.gov.ms.imasul.siriema.model.GeoJSONType;
import br.gov.ms.imasul.siriema.service.CarService;
import br.gov.ms.imasul.siriema.service.EmpreendimentoService;
import br.gov.ms.imasul.siriema.util.CRSUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import com.vividsolutions.jts.io.ParseException;
import org.apache.commons.collections.CollectionUtils;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.opengis.referencing.FactoryException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import java.io.Serializable;
import java.util.List;

import static br.gov.ms.imasul.siriema.resource.EmpreendimentoDesenhoResource.CLASSE_MEMBER;
import static br.gov.ms.imasul.siriema.resource.EmpreendimentoDesenhoResource.GRUPO_MEMBER;

@Path("/car/desenho")
@RequestScoped
public class CarDesenhoResource implements Serializable {
    private static final Logger LOGGER = LoggerFactory.getLogger(CarDesenhoResource.class);

    private static final String DESENHO_MEMBER = "desenho";

    @Inject
    private SecurityMB securityMB;

    @Inject
    private EmpreendimentoService empreendimentoService;

    @Inject
    private CarService carService;

    private CAR car;
    private CAR carConflito;

    private transient ICarBO carBo;

    private transient IEmpreendimentoBO empreendimentoBO;

    @Inject
    ProcessoBO processoBO;

    @POST
    @Path("/load")
    @Consumes("application/json")
    @Produces("application/json")
    public JSONObject load(JSONObject json) {
        LOGGER.debug(">--------------- LOAD CAR SERVICE --------------< {0}", System.getProperty("line.separator"));

        JSONObject response;

        try {
            carBo = (ICarBO) new InitialContext().lookup("java:app/siriema-car/CarBO!br.gov.ms.imasul.siriema.bo.ICarBO");
            empreendimentoBO = (IEmpreendimentoBO) new InitialContext().lookup("java:app/siriema-ejb/EmpreendimentoBO!br.gov.ms.imasul.siriema.bo.IEmpreendimentoBO");

            response = parse(json);

            response.put(DESENHO_MEMBER, getAsGeoJSON(this.car));
        } catch (FactoryException | JSONException | ParseException | NamingException e) {
            LOGGER.error("Ocorreu um erro ao realizar ao processar a requisição ", e);
            throw new WebApplicationException(Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("").build());
        }

        return response;
    }

    private GeoJSONObject getAsGeoJSON(CAR car) throws FactoryException, JSONException, ParseException {

        GeoJSONObject featureCollection = new GeoJSONObject( GeoJSONType.FEATURECOLLECTION );
        featureCollection.setCRS( CRSUtil.getJson( CRSUtil.getSirgas2000() ) );
        if (carConflito == null) {
            if (car.getRecomposicao() == 0) {

                JSONArray areasDoImovel = new JSONArray( empreendimentoService.recuperaAreaImovel( car ) );

                for (int posicaoArea = 0; posicaoArea < areasDoImovel.length(); posicaoArea++) {
                    JSONObject area = areasDoImovel.getJSONObject( posicaoArea );

                    GeoJSONObject feature = GeoJSONObject.buildFeatureWithWkt(area.getString("geometry"));

                    feature.addProperty( CLASSE_MEMBER, area.get( "cl" ) );
                    feature.addProperty( GRUPO_MEMBER, area.get( "gr" ) );
                    feature.addProperty( "largura", 0 );

                    featureCollection.addFeature( feature );
                }

                List<TcraeCar> tcraes = carBo.buscaListTcraeCarByCar( car );

                if (tcraes != null && !tcraes.isEmpty()) {
                    for (TcraeCar tcrae : tcraes) {
                        adicionarAreasDeTcrae( featureCollection, tcrae );
                    }
                }

            }

//            Adiciona no mapa do arcgis o shape dos empreendimentos
            if(securityMB.getLoggedIn().isTecnico()){
                List<Empreendimento> empreendimentos = empreendimentoBO.findEmpreendimentoVinculadosAProcessosAmbientaisByCar(car);
                if(CollectionUtils.isNotEmpty(empreendimentos)){
                    for (Empreendimento empreendimento : empreendimentos) {
                        adicionarAreasDoEmpreendimento(featureCollection, empreendimento);
                    }
                }
            }


            adicionarAreasDeRecomposicao( featureCollection, car );
        }else{
            adicionarAreasDeConflito( featureCollection,car );
        }
        return featureCollection;
    }

    private void adicionarAreasDeTcrae(GeoJSONObject featureCollection, TcraeCar tcrae) throws JSONException, ParseException {
        JSONArray areasDoTcrae = new JSONArray(carService.recuperaAreaTcrae(tcrae.getId()));
        for (int i = 0; i < areasDoTcrae.length(); i++) {
            JSONObject area = areasDoTcrae.getJSONObject(i);

            GeoJSONObject feature = GeoJSONObject.buildFeatureWithWkt(area.getString("wkt"));
            feature.addProperty(CLASSE_MEMBER, area.get("classe"));

            feature.addProperty("numeroTcrae", area.get("numerotcrae"));

            featureCollection.addFeature(feature);
        }
    }

    private void adicionarAreasDoEmpreendimento(GeoJSONObject featureCollection, Empreendimento empreendimento) throws JSONException, ParseException {
        JSONArray areasEmpreendimento = new JSONArray(empreendimentoService.recuperaEmpreendimento(empreendimento, true));
        for (int i = 0; i < areasEmpreendimento.length(); i++) {
            JSONObject area = areasEmpreendimento.getJSONObject(i);
            GeoJSONObject feature = GeoJSONObject.buildFeatureWithWkt(area.getString("geometry"));
            feature.addProperty(CLASSE_MEMBER, area.getString("tipo"));

            featureCollection.addFeature(feature);
        }
    }



    private void adicionarAreasDeRecomposicao(GeoJSONObject featureCollection, CAR car) throws JSONException, ParseException {
        JSONArray areasRecompisicao = new JSONArray(carService.recuperaAreaRecomposicao(car.getId()));
        for (int i = 0; i < areasRecompisicao.length(); i++) {
            JSONObject area = areasRecompisicao.getJSONObject(i);
            GeoJSONObject feature = GeoJSONObject.buildFeatureWithWkt(area.getString("wkt"));
            feature.addProperty(CLASSE_MEMBER, "000");
            feature.addProperty(GRUPO_MEMBER, "ÁREAS DE RECOMPOSICÃO");

            featureCollection.addFeature(feature);
        }
        if (car.getRecomposicao() == 1) {
            JSONArray areasDoImovel = new JSONArray( empreendimentoService.recuperaAreaImovel( car ) );

            for (int posicaoArea = 0; posicaoArea < areasDoImovel.length(); posicaoArea++) {
                JSONObject area = areasDoImovel.getJSONObject( posicaoArea );
                Integer grupo = null;
                Integer classe = null;

                if (area.get( "gr" ) != null) {
                    grupo = area.getInt( "gr" );
                }

                if (area.get( "cl" ) != null) {
                    classe = area.getInt( "cl" );
                }

                GeoJSONObject feature = GeoJSONObject.buildFeatureWithWkt( area.getString( "geometry" ) );
                if (grupo == 1 || grupo == 4 || classe == 101 || classe == 104) {
                    feature.addProperty( CLASSE_MEMBER, area.get( "cl" ) );
                    feature.addProperty( GRUPO_MEMBER, grupo );
                    feature.addProperty( "largura", area.getDouble( "largura" ) );
                }
                featureCollection.addFeature( feature );
            }
        }
    }

    private void adicionarAreasDeConflito(GeoJSONObject featureCollection, CAR car) throws JSONException, ParseException {
        JSONArray areasConflito = new JSONArray(carService.recuperaAreaByConflito(car.getId(),carConflito));
        for (int i = 0; i < areasConflito.length(); i++) {
            JSONObject area = areasConflito.getJSONObject(i);

            GeoJSONObject feature = GeoJSONObject.buildFeatureWithWkt(area.getString("geometry"));

            if(area.getInt( "cl" ) == 3){
                feature.addProperty(CLASSE_MEMBER, "003");
            }else if(area.getInt( "cl" ) == 2){
                feature.addProperty(CLASSE_MEMBER, "002");
            }else{
                feature.addProperty(CLASSE_MEMBER, "001");
            }

            feature.addProperty(GRUPO_MEMBER, "9");

            featureCollection.addFeature(feature);
        }
    }

    private JSONObject parse(JSONObject json) throws JSONException {
        if (!json.has("car")) {
            throw new WebApplicationException(Response.status(Response.Status.BAD_REQUEST).entity("").build());
        }
        this.car = carBo.findById(CAR.class, json.getInt("car"));
        this.car.setRecomposicao( json.getInt("recomposicao") );

        if(!json.isNull("conflito")){
            carConflito = carBo.findById(CAR.class, json.getInt("conflito"));
        }

        JSONObject parsed = new JSONObject((json.toString()));

        parsed.put("status", "ok");

        return parsed;
    }


}

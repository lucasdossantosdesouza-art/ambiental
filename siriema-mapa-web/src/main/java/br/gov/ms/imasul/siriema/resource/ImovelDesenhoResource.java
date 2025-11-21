package br.gov.ms.imasul.siriema.resource;

import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.bo.IImovelBO;
import br.gov.ms.imasul.siriema.bo.ImovelBO;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Imovel;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.imasul.siriema.model.GeoJSONObject;
import br.gov.ms.imasul.siriema.model.GeoJSONType;
import br.gov.ms.imasul.siriema.service.CarService;
import br.gov.ms.imasul.siriema.service.EmpreendimentoService;
import br.gov.ms.imasul.siriema.service.ImovelService;
import br.gov.ms.imasul.siriema.util.CRSUtil;
import com.vividsolutions.jts.io.ParseException;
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

@Path("imovel/desenho")
@RequestScoped
public class ImovelDesenhoResource implements Serializable {
    private static final Logger LOGGER = LoggerFactory.getLogger(ImovelDesenhoResource.class);

    private static final String DESENHO_MEMBER = "desenho";

    @Inject
    private ImovelService imovelService;

    private Imovel imovel;

    private transient IImovelBO imovelBO;

    @POST
    @Path("/load")
    @Consumes("application/json")
    @Produces("application/json")
    public JSONObject load(JSONObject json) {
        LOGGER.debug(">--------------- LOAD IMOVEL SERVICE --------------< {0}", System.getProperty("line.separator"));

        JSONObject response;

        try {
            imovelBO = (IImovelBO) new InitialContext().lookup("java:app/siriema-ejb/ImovelBO!br.gov.ms.imasul.siriema.bo.IImovelBO");

            response = parse(json);

            response.put(DESENHO_MEMBER, getAsGeoJSON(this.imovel));
        } catch (FactoryException | JSONException | ParseException | NamingException e) {
            LOGGER.error("Ocorreu um erro ao realizar ao processar a requisição ", e);
            throw new WebApplicationException(Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("").build());
        }

        return response;
    }

    private GeoJSONObject getAsGeoJSON(Imovel imovel) throws FactoryException, JSONException, ParseException {

        GeoJSONObject featureCollection = new GeoJSONObject( GeoJSONType.FEATURECOLLECTION );
        featureCollection.setCRS( CRSUtil.getJson( CRSUtil.getSirgas2000() ) );
        if (imovel != null) {
            Integer projecao = Integer.valueOf(imovel.getProjecaoGeorreferenciamento().getCodigo());
            JSONArray areasDoImovel = new JSONArray( imovelService.recuperaAreaImovel(imovel.getId(), projecao));

                for (int posicaoArea = 0; posicaoArea < areasDoImovel.length(); posicaoArea++) {
                    JSONObject area = areasDoImovel.getJSONObject( posicaoArea );

                    GeoJSONObject feature = GeoJSONObject.buildFeatureWithWkt(area.getString("geometry"));

                    feature.addProperty( CLASSE_MEMBER, area.get( "classe" ) );

                    featureCollection.addFeature( feature );
                }


        }
        return featureCollection;
    }


    private JSONObject parse(JSONObject json) throws JSONException {
        if (!json.has("id")) {
            throw new WebApplicationException(Response.status(Response.Status.BAD_REQUEST).entity("").build());
        }
        this.imovel = imovelBO.findById(Imovel.class, json.getInt("id"));

        JSONObject parsed = new JSONObject((json.toString()));

        parsed.put("status", "ok");

        return parsed;
    }


}

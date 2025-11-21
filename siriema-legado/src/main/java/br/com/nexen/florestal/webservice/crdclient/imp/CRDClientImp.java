package br.com.nexen.florestal.webservice.crdclient.imp;

import br.com.nexen.florestal.domain.wrapper.*;
import br.com.nexen.florestal.webservice.crdclient.CRDClient;
import feign.Feign;
import feign.Response;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import javax.enterprise.context.RequestScoped;
import javax.inject.Named;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Named
@RequestScoped
public class CRDClientImp {

    private String URI_API_CRD;

    private static Logger logger = Logger.getRootLogger();

    private CRDClient apiCRDClient;

    public CRDClientImp() {
        URI_API_CRD = "http://api.ms.gov.br/apicrd";
        logger.debug(URI_API_CRD);
    }

    private CRDClient getCRDClient() {
        try {
            apiCRDClient = Feign.builder().encoder(new JacksonEncoder())
                    .decoder(new JacksonDecoder()).target(CRDClient.class, URI_API_CRD);
        }catch (Exception e){
            e.printStackTrace();
        }
        return apiCRDClient;
    }

    public Double consultarUnidadeMonetaria(Date data, int tipo) throws IOException {
        apiCRDClient = getCRDClient();
        Response response = apiCRDClient.consultarUnidadeMonetaria(buildParametros(data, tipo));
        if(response.status() == 200) {
            LinkedHashMap<Object, Object> object = (LinkedHashMap<Object, Object>) new JacksonDecoder().decode(response, Object.class);
            return (Double) object.get("Valor");
        }
        if(response.status() == 401) {
            logger.debug("Status:401 - Usuário ou senha inválidos.");
        }
        if(response.status() == 500) {
            logger.debug("Status:500 - Erro interno no servidor.");
        }
        return null;
    }

    private Map<Object, String> buildParametros(Date data, int tipo) {
        Map<Object, String> params = new HashMap<>();
        DateFormat formatDate = new SimpleDateFormat("yyyyMM");
        String dataFormatada = formatDate.format(data);
        params.put("consultarUnidadeMonetaria.referencia", dataFormatada);
        params.put("consultarUnidadeMonetaria.tipo", String.valueOf(tipo));
        return params;
    }
}

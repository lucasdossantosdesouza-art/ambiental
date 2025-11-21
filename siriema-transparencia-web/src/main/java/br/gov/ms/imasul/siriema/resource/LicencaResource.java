package br.gov.ms.imasul.siriema.resource;

import br.gov.ms.imasul.siriema.wrapper.URLArquivoWrapper;
import com.google.gson.Gson;
import org.codehaus.jettison.json.JSONObject;
import br.gov.ms.imasul.siriema.service.LicencaService;

import javax.annotation.PostConstruct;
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.io.*;

@Path("/licenca")
@RequestScoped
public class LicencaResource implements Serializable {

    @Inject
    private LicencaService licencaService;

    private static String CODIGO_SEGURANCA = "codigoSeguranca";

    private String codigoSeguranca;

    @PostConstruct
    public void init() {
    }


    @Path("/salvarlicenca")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String salvarLicenca(JSONObject json){
        try {
            String response = parse(json);
            URLArquivoWrapper urlArquivoWrapper =  licencaService.imprimirLicenca(response);
            return new Gson().toJson(urlArquivoWrapper);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private String parse(JSONObject json) throws Exception {
        if (json.has(CODIGO_SEGURANCA)) {
            this.codigoSeguranca = json.getString(CODIGO_SEGURANCA);
        } else {
            throw new WebApplicationException(Response.status(Response.Status.BAD_REQUEST).entity("").build());
        }
        return this.codigoSeguranca;
    }

    public String getCodigoSeguranca() {
        return codigoSeguranca;
    }

    public void setCodigoSeguranca(String codigoSeguranca) {
        this.codigoSeguranca = codigoSeguranca;
    }
}
package br.gov.ms.imasul.siriema.resource;

import br.com.nexen.florestal.util.ProcessoDocumentosZIP;
import org.apache.commons.io.IOUtils;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.io.FileInputStream;
import java.io.Serializable;

@Path("/processodigital")
public class ProcessoDigitalResource implements Serializable {

    private static final long serialVersionUID = 1L;

    @Path("documentoszip/{pkprocesso}")
    @GET
    @Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response zipDocumentosProcessoDigital(@PathParam("pkprocesso") int pkProcesso) {
        try {
            final ProcessoDocumentosZIP processoDocumentosZIP = new ProcessoDocumentosZIP(pkProcesso);
            byte[] processo = IOUtils.toByteArray(new FileInputStream(processoDocumentosZIP.getZip().getAbsolutePath()));
            if (processo != null) {
                return Response.ok(processo).build();
            }
            return Response.status(400).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
    }
}

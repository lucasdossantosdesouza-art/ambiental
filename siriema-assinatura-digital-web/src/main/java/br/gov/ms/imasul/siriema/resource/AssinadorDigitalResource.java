package br.gov.ms.imasul.siriema.resource;

import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.consumer.ConsumerTransparenciaGPLA;
import br.gov.ms.imasul.siriema.entity.AssinaturaDigital;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.service.AssinadorDigitalService;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import org.apache.commons.lang.StringUtils;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import javax.ejb.EJB;
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/assinadordigital")
@RequestScoped
public class AssinadorDigitalResource implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private AssinadorDigitalService assinadorDigitalService;

    @Inject
    private SecurityMB securityMB;

    @Inject
    ConsumerTransparenciaGPLA consumerTransparenciaGPLA;

    @POST
    @Path("updateDocumento")
    @Consumes({MediaType.APPLICATION_JSON})
    @Produces({MediaType.APPLICATION_JSON})
    public Response updateDocumento(JSONObject jsonObject) {
        try {
            JSONArray  jsonArray = ((JSONArray)jsonObject.get("pdfs"));
            List<AssinaturaDigital> assinaturasDigitais = new ArrayList<AssinaturaDigital>();
            for(int i = 0; i < jsonArray.length(); i++) {
                JSONObject licencaAssinada = jsonArray.getJSONObject(i);
                assinaturasDigitais.add(assinadorDigitalService.save(licencaAssinada, securityMB.getLoggedIn()));
            }
            enviaEmail(assinaturasDigitais);
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return Response.ok().entity(jsonObject).build();
    }

    private void enviaEmail(List<AssinaturaDigital> assinaturasDigitais) {
        for (AssinaturaDigital assinaturaDigital : assinaturasDigitais) {
            if(assinaturaDigital.getAssinaturaDigitalLicenca() != null){ //licenca

                enviaEmail(assinaturaDigital.getRequerente(), assinaturaDigital,
                        "assinaturadigital/templates/licencaAssinadaDisponivelParaDownload.html",
                        "IMASUL: e-Florestal - Licença "+ assinaturaDigital.getAssinaturaDigitalLicenca().getLicenca().getNumeracaoAnual());
            } else { //portaria
                enviaEmail(assinaturaDigital.getRequerente(), assinaturaDigital,
                        "assinaturadigital/templates/portariaAssinadaDisponivelParaDownload.html",
                        "IMASUL: Outorga - Portaria "+ assinaturaDigital.getAssinaturaDigitalPortariaOutorga().getPortariaOutorga().getNumero());
            }
        }
    }

    private void enviaEmail(Pessoa pessoa, AssinaturaDigital model, String path, String subject) {
        if(pessoa != null && StringUtils.isNotEmpty(pessoa.getEmail())) {
            try {
                MailSenderUtil mail = new MailSenderUtil("", "");

                String messageTemplate = mail.templateFromFile(path);

                Map<String, Object> map = new HashMap<String, Object>();
                map.put("PESSOA.NOME", pessoa.getNomePessoa());

                map.put("PROCESSO.NUMERO", model.getNumeroProcesso().toString());
                map.put("SERVER_NAME_TRANSPARENCIA", consumerTransparenciaGPLA.createServerName());

                if(model.getAssinaturaDigitalPortariaOutorga() != null) {
                    map.put("ASSINATURA.NUMERO", model.getAssinaturaDigitalPortariaOutorga().getPortariaOutorga().getNumero().toString());
                    map.put("ASSINATURA.CODIGOSEGURANCA", model.getAssinaturaDigitalPortariaOutorga().getPortariaOutorga().getCodigoSeguranca().toString());
                    map.put("URL_QRCODE", consumerTransparenciaGPLA.createServerName() +
                        "/validacaoportariaoutorga?qrcode=" +
                        model.getAssinaturaDigitalPortariaOutorga().getPortariaOutorga().getCodigoSeguranca().toString());

                } else {
                    map.put("ASSINATURA.NUMERO", model.getAssinaturaDigitalLicenca().getLicenca().getNumeracaoAnual().toString());
                    map.put("ASSINATURA.CODIGOSEGURANCA", model.getAssinaturaDigitalLicenca().getLicenca().getCodigoSeguranca().toString());
                    map.put("URL_QRCODE", consumerTransparenciaGPLA.createServerName() +
                            "/validacaolicenca?qrcode=" +
                            model.getAssinaturaDigitalLicenca().getLicenca().getCodigoSeguranca().toString());
                }


                map.put("PESSOA.EMAIL", pessoa.getEmail());
                map.put("SERVER.HOST", mail.getHostName());

                String messageBody = XMail.transformMailTemplate(messageTemplate,map);

                mail.addEmail(pessoa.getEmail());
                mail.setSubject(subject);
                mail.setMessage(messageBody);
                mail.send();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
package br.gov.ms.imasul.siriema.resource;

import br.gov.ms.imasul.siriema.bo.IAreaImovelBO;
import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.bo.ILaudoTecnicoGRFBO;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.wrapper.LaudoTecnicoGRFWrapper;
import org.apache.log4j.Logger;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.io.Serializable;
import java.text.DecimalFormat;

@Path("/laudoTecnicoGRFRS")
public class LaudoTecnicoGRFRS implements Serializable {

    private static final long serialVersionUID = 1L;

    private static Logger log = Logger.getLogger(LicenciamentoAmbientalSchedulerRS.class);

    private static ICarBO carBO;
    private static IAreaImovelBO areaImovelBO;
    private static ILaudoTecnicoGRFBO laudoTecnicoGRFBO;

    public LaudoTecnicoGRFRS(){
        try {
            carBO = (ICarBO) new InitialContext()
                    .lookup("java:app/siriema-car/CarBO!br.gov.ms.imasul.siriema.bo.ICarBO");
            areaImovelBO = (IAreaImovelBO) new InitialContext()
                    .lookup("java:app/siriema-car/AreaImovelBO!br.gov.ms.imasul.siriema.bo.IAreaImovelBO");
            laudoTecnicoGRFBO = (ILaudoTecnicoGRFBO) new InitialContext()
                    .lookup("java:app/siriema-ejb/LaudoTecnicoGRFBO!br.gov.ms.imasul.siriema.bo.ILaudoTecnicoGRFBO");
        } catch (NamingException e) {
            log.error("Ocorreu um erro ao buscar o serviço [LaudoTecnicoGRFRS]", e);
        }
    }

    @Path("/obterDadosLaudoTecnicoGRF/{idLaudo}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response obterDadosLaudoTecnicoGRF(@PathParam("idLaudo") Integer idLaudo){
        try {
            LaudoTecnicoGRFWrapper laudoTecnicoGRFWrapper = laudoTecnicoGRFBO.setarDadosLaudoTecnico(idLaudo);
            if (laudoTecnicoGRFWrapper != null) {
                setarDadosCAR(laudoTecnicoGRFWrapper);
                return Response.ok(laudoTecnicoGRFWrapper).build();
            }
            return Response.status(400).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
    }

    @Path("/obterArquivoZipadoPeloProcesso/{idProcesso}")
    @GET
    @Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response obterArquivoZipadoPeloProcesso(@PathParam("idProcesso") Integer idProcesso){
        try {
            byte[] imagens = laudoTecnicoGRFBO.obterZipLaudosDoProcesso(idProcesso);
            if (imagens != null && imagens.length > 0) {
                return Response.ok(imagens).header("Content-Disposition", "attachment; filename=" + idProcesso + ".zip").build();
            }
            return Response.status(400).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
    }


    private void setarDadosCAR(LaudoTecnicoGRFWrapper laudoTecnicoGRFWrapper) {
        laudoTecnicoGRFWrapper.setarDadosCAR(obterAreaPassivoReservaLegal(laudoTecnicoGRFWrapper), obterAreaReservaLegal(laudoTecnicoGRFWrapper),
                obterAreaDeRecomposicaoDeApp(laudoTecnicoGRFWrapper));
    }

    private String obterAreaDeRecomposicaoDeApp(LaudoTecnicoGRFWrapper laudoTecnicoGRFWrapper) {
        if (laudoTecnicoGRFWrapper.getProcesso().getEmpreendimento().getCar() != null) {
            return new DecimalFormat("0.0000").format(carBO.getAreaDeRecomposicaoDeApp(laudoTecnicoGRFWrapper.getProcesso().getEmpreendimento().getCar()));
        }
        return new DecimalFormat("0.0000").format( 0.00d);
    }

    private Double obterAreaPassivoReservaLegal(LaudoTecnicoGRFWrapper laudoTecnicoGRFWrapper) {
        if (ObjectUtil.allNotNull(laudoTecnicoGRFWrapper.getProcesso(),
                laudoTecnicoGRFWrapper.getProcesso().getEmpreendimento(),
                laudoTecnicoGRFWrapper.getProcesso().getEmpreendimento().getCar(),
                laudoTecnicoGRFWrapper.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoRL(),
                laudoTecnicoGRFWrapper.getProcesso().getEmpreendimento().getCar().getRegularizacaoPassivoRL().getPossuiPassivoRL())) {
            return carBO.getDeficitReservaLegal(laudoTecnicoGRFWrapper.getProcesso().getEmpreendimento().getCar());
        }
        return 0.0;
    }

    private Double obterAreaReservaLegal(LaudoTecnicoGRFWrapper laudoTecnicoGRFWrapper) {
        if (ObjectUtil.allNotNull(laudoTecnicoGRFWrapper.getProcesso(), laudoTecnicoGRFWrapper.getProcesso().getEmpreendimento())) {
            return areaImovelBO.obterAreaPropostaReservaLegalPeloCAR(laudoTecnicoGRFWrapper.getProcesso().getEmpreendimento().getCar());
        }
        return null;
    }
}

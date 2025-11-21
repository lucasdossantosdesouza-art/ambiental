package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.imp.CarServiceClientImp;
import br.gov.ms.imasul.siriema.domain.TipoRelatorio;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.imasul.siriema.exception.RelatorioTcraeWrapperException;
import br.gov.ms.sgi.crud.bo.BaseBO;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Default
@Stateless(name = "DownloadTcraeCarBO")
@Local(IDownloadTcraeCar.class)
public class DownloadTcraeCarBO extends BaseBO<TcraeCar> implements IDownloadTcraeCar {
    @Inject
    private CarServiceClientImp carServiceClientImp;

    @Override
    public void realizarDownloadTermoCompromissoTcrae(TipoRelatorio tipoRelatorio, Integer numero,String codigoSegurancaTcrae, HttpServletResponse response, FacesContext contextoDaPagina) throws IOException, RelatorioTcraeWrapperException {
        byte[] relatorioCertificado = carServiceClientImp.downloadRelatorioTcrae(codigoSegurancaTcrae);

        response.setContentType("application/pdf");
        if(TipoRelatorio.TERMO_COMPROMISSO_INSTITUICAO_DE_COTAS_DE_RESERVA_AMBIENTAL_ESTADUAL.equals(tipoRelatorio)) {
            response.setHeader("Content-Disposition", "attachment;filename=".concat("TermoCompromisso").concat(numero.toString()).concat(".pdf"));
        }else{
            response.setHeader("Content-Disposition", "attachment;filename=".concat("Tcrae").concat(numero.toString()).concat(".pdf"));
        }


        response.getOutputStream().write(relatorioCertificado);
        response.getOutputStream().flush();

        contextoDaPagina.responseComplete();
    }
}

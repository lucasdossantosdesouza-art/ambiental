package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.imp.CarServiceClientImp;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.exception.RelatorioCertificadoWrapperException;
import br.gov.ms.sgi.crud.bo.BaseBO;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Default
@Stateless(name = "DownloadCertificadoCarBO")
@Local(IDownloadCertificadoCar.class)
public class DownloadCertificadoCarBO extends BaseBO<CAR> implements IDownloadCertificadoCar {
    @Inject
    private CarServiceClientImp carServiceClientImp;

    @Override
    public void realizarDownloadCertificadoCar(String codigoSegurancaCar, HttpServletResponse response, FacesContext contextoDaPagina) throws IOException, RelatorioCertificadoWrapperException {
        byte[] relatorioCertificado = carServiceClientImp.downloadRelatorioCertificado(codigoSegurancaCar);

        response.setContentType("application/pdf");

        response.getOutputStream().write(relatorioCertificado);
        response.getOutputStream().flush();

        contextoDaPagina.responseComplete();
    }
}

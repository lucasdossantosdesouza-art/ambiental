package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.imp.CarServiceClientImp;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.exception.TermoDeCompensacaoDeReservaLegalException;
import br.gov.ms.sgi.crud.bo.BaseBO;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Default
@Stateless(name="DownloadTermoDeCompensacaoDeReservaLegalBO")
@Local(IDownloadTermoDeCompensacaoDeReservaLegal.class)
public class DownloadTermoDeCompensacaoDeReservaLegalBO extends BaseBO<CAR> implements IDownloadTermoDeCompensacaoDeReservaLegal{
    @Inject
    private CarServiceClientImp carServiceClientImp;

    @Override
    public void realizarDownloadTermoDeCompensacaoDeReservaLegal(String codigoSegurancaCar, HttpServletResponse response, FacesContext contextoDaPagina) throws IOException,TermoDeCompensacaoDeReservaLegalException {
        byte[] termoDeCompensacaoDeReservaLegal  = carServiceClientImp.downloadTermoDeCompensacaoDeReservaLegal(codigoSegurancaCar);

        response.setContentType("application/pdf");
        response.getOutputStream().write(termoDeCompensacaoDeReservaLegal);
        response.getOutputStream().flush();

        contextoDaPagina.responseComplete();
    }
}

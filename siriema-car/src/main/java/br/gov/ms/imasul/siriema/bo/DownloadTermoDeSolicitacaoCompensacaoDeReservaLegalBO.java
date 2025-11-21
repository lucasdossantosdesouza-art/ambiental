package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.imp.CarServiceClientImp;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.exception.TermoDeSolicitacaoCompensacaoDeReservaLegalException;
import br.gov.ms.sgi.crud.bo.BaseBO;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Default
@Stateless(name="DownloadTermoDeSolicitacaoCompensacaoDeReservaLegalBO")
@Local(IDownloadTermoDeSolicitacaoCompensacaoDeReservaLegal.class)
public class DownloadTermoDeSolicitacaoCompensacaoDeReservaLegalBO extends BaseBO<CAR> implements IDownloadTermoDeSolicitacaoCompensacaoDeReservaLegal{
    @Inject
    private CarServiceClientImp carServiceClientImp;

    @Override
    public void realizarDownloadTermoDeSolicitacaoCompensacaoDeReservaLegal(String codigoSegurancaCar, HttpServletResponse response, FacesContext contextoDaPagina) throws IOException,TermoDeSolicitacaoCompensacaoDeReservaLegalException {
        byte[] termoDeSolicitacaoCompensacaoDeReservaLegal  = carServiceClientImp.downloadTermoDeSolicitacaoCompensacaoDeReservaLegal(codigoSegurancaCar);

        response.setContentType("application/pdf");
        response.getOutputStream().write(termoDeSolicitacaoCompensacaoDeReservaLegal);
        response.getOutputStream().flush();

        contextoDaPagina.responseComplete();
    }
}

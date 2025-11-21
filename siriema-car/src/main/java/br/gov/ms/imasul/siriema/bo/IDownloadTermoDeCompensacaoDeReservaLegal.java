package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.exception.TermoDeCompensacaoDeReservaLegalException;

import javax.ejb.Local;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Local
public interface IDownloadTermoDeCompensacaoDeReservaLegal {
    void realizarDownloadTermoDeCompensacaoDeReservaLegal(String codigoSegurancaCar, HttpServletResponse response, FacesContext contextoDaPagina) throws IOException,TermoDeCompensacaoDeReservaLegalException;
}

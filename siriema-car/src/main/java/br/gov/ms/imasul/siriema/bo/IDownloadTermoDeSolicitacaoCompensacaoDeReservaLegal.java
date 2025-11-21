package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.exception.TermoDeSolicitacaoCompensacaoDeReservaLegalException;

import javax.ejb.Local;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Local
public interface IDownloadTermoDeSolicitacaoCompensacaoDeReservaLegal {
    void realizarDownloadTermoDeSolicitacaoCompensacaoDeReservaLegal(String codigoSegurancaCar, HttpServletResponse response, FacesContext contextoDaPagina) throws IOException,TermoDeSolicitacaoCompensacaoDeReservaLegalException;
}

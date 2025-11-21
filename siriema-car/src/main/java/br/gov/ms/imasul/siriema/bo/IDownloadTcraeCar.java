package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.TipoRelatorio;
import br.gov.ms.imasul.siriema.exception.RelatorioTcraeWrapperException;

import javax.ejb.Local;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Local
public interface IDownloadTcraeCar {
    void realizarDownloadTermoCompromissoTcrae(TipoRelatorio tipoRelatorio,Integer numero, String codigoSegurancaTcrae, HttpServletResponse response, FacesContext contextoDaPagina) throws IOException, RelatorioTcraeWrapperException;
}

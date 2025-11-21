package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.exception.FiscalizacaoRelatorioException;

import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface IDownloadRelatorioFiscalizacao {
    void    realizarDownloadRelatorioFiscalizacao(String codigoDeSeguranca, String numero, HttpServletResponse response, FacesContext contextoDaPagina, String fileprefix)
            throws IOException, FiscalizacaoRelatorioException;

    void enviarEmail(Integer id, String tipo) throws IOException;
}

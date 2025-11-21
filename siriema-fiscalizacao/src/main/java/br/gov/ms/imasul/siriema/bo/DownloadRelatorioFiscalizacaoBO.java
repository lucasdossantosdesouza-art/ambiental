package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.imp.FiscalizacaoServiceClientImp;
import br.gov.ms.imasul.siriema.exception.FiscalizacaoRelatorioException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Default
@Stateless(name="DownloadRelatorioFiscalizacaoBO")
@Local(IDownloadRelatorioFiscalizacao.class)
public class DownloadRelatorioFiscalizacaoBO implements IDownloadRelatorioFiscalizacao{

    @Inject
    private FiscalizacaoServiceClientImp fiscalizacaoServiceClientImp;

    @Override
    public void realizarDownloadRelatorioFiscalizacao(String codigoDeSeguranca, String numero, HttpServletResponse response, FacesContext contextoDaPagina, String fileprefix) throws IOException, FiscalizacaoRelatorioException {
        byte[] relatorioFiscalizacao  = fiscalizacaoServiceClientImp.downloadRelatorioFiscalizacao(codigoDeSeguranca, numero);
        String filename = (fileprefix != null
                ? fileprefix
                : Long.toHexString(System.currentTimeMillis()))  + ".pdf";
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment;filename=\"" + filename + "\";");
        response.getOutputStream().write(relatorioFiscalizacao);
        response.getOutputStream().flush();

        contextoDaPagina.responseComplete();
    }

    @Override
    public void enviarEmail(Integer id, String tipo) throws IOException {
        fiscalizacaoServiceClientImp.enviarEmail(id, tipo);
    }
}

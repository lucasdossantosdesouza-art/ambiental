package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.bo.ILicencaBO;
import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.imasul.siriema.entity.Licenca;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.imasul.siriema.util.ReportsUtil;
import br.gov.ms.imasul.siriema.util.ShapeImovelUtil;
import br.gov.ms.imasul.siriema.util.ShapeRenderUtil;
import br.gov.ms.imasul.siriema.wrapper.URLArquivoWrapper;
import br.gov.ms.sgi.crud.view.util.UploadUtil;

import javax.ejb.EJB;
import javax.inject.Inject;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

public class LicencaService {

    private final static String SERVER_PROPERTIES = "META-INF/server.properties";

    private Licenca licenca;

    @Inject
    private UploadUtil uploadUtil;

    @EJB
    ILicencaBO licencaBo;

    public URLArquivoWrapper imprimirLicenca(String codigoSeguranca) {
        this.licenca = licencaBo.findLicencaByCodigoSeguranca(codigoSeguranca);
        try {
            byte[] pdf = geraImpressao(licenca);
            String fileprefix = "LICENCA_" + licenca.getNumeracaoAnual().replace("/", "");
            String filename = (fileprefix != null ? fileprefix : Long.toHexString(System.currentTimeMillis()))  + ".pdf";
            String url = uploadUtil.saveTempFile(filename, pdf);
            return new URLArquivoWrapper(filename, url);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private byte[] geraImpressao(Licenca licenca) throws Exception {
        Map<String, Object> params = new HashMap<String, Object>();
        byte[] documentoLicenca = null;

        params.put("pkLicenca", licenca.getPkLicenca().toString());

        documentoLicenca = JasperUtil.export(getCaminhoRelatorio(licenca), params);
        System.out.println("### Documento licenca: " + documentoLicenca);
        Empreendimento empreendimento = licenca.getProcesso().getEmpreendimento();
        if (empreendimento.possuiShapefile()) {
            byte[] documentoMapa = new ShapeRenderUtil().renderShapeToPDF(licenca);
            return JasperUtil.merge(documentoLicenca, documentoMapa);
        } else {
            return documentoLicenca;
        }
    }

    private String getCaminhoRelatorio(Licenca licenca) {
        String path = null;
        String uri = licenca.getRelatorio().getFileName();
        path = getReportsBaseDir() + ReportsUtil.getRelatorioLicenca(licenca,uri);
        return path;
    }

    private static String getReportsBaseDir() {
        return LicencaService.class.
                getProtectionDomain().getCodeSource().getLocation().getPath()
                .substring(0, LicencaService.class.getProtectionDomain().getCodeSource().getLocation().getPath().indexOf("WEB-INF"));
    }

    public Licenca getLicenca() {
        return licenca;
    }

    public void setLicenca(Licenca licenca) {
        this.licenca = licenca;
    }

}

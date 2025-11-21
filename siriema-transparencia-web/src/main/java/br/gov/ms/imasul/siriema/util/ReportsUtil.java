package br.gov.ms.imasul.siriema.util;

import br.gov.ms.imasul.siriema.entity.Licenca;
import org.apache.commons.lang.StringUtils;

public class ReportsUtil {

    public static String getRelatorioLicenca(Licenca licenca, String path) {
        if(licenca.getProcesso() != null && licenca.getProcesso().getEmpreendimento() != null && licenca.getProcesso().getEmpreendimento().getCar() != null) {
            int indexStr = StringUtils.lastIndexOf(path, ".");
            StringBuilder stringBuilder = new StringBuilder(licenca.getRelatorio().getFileName());
            path = stringBuilder.insert(indexStr, "CAR").toString();
        }
        return path;
    }

}

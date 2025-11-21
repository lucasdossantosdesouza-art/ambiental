package br.gov.ms.imasul.siriema.util;

import javax.inject.Named;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Named
public class ValorSaldoUtil {

    public static Double ajustaValorCom5CasasDecimais(Double valor){
        return  new BigDecimal(valor).setScale(5, RoundingMode.HALF_UP).doubleValue();
    }
}

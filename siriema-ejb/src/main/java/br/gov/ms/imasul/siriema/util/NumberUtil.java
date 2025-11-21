package br.gov.ms.imasul.siriema.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class NumberUtil {

	private List<Integer> nro = new ArrayList<Integer>();
	
		
    private String qualificadores[][] = {
            { "", "" }, { "mil", "mil" }, { "milhão", "milhões" },
            { "bilhão", "bilhões" }, { "trilhão", "trilhões" },
            { "quatrilhão", "quatrilhões" }, { "quintilhão", "quintilhões" },
            { "sextilhão", "sextilhões" }, { "septilhão", "septilhões" } };

    private String numeros[][] = {
            { "zero", "um", "dois", "três", "quatro", "cinco", "seis", "sete",
                    "oito", "nove", "dez", "onze", "doze", "treze", "quatorze",
                    "quinze", "desesseis", "desessete", "dezoito", "desenove" },
            { "vinte", "trinta", "quarenta", "cinquenta", "sessenta",
                    "setenta", "oitenta", "noventa" },
            { "cem", "cento", "duzentos", "trezentos", "quatrocentos",
                    "quinhentos", "seiscentos", "setecentos", "oitocentos",
                    "novecentos" } };






   public NumberUtil(Integer number) {
	   if(number == null){
		   throw new NullPointerException("Não são aceitos valores nulos.");
	   }
	   
	   if(number < 0){
		   throw new RuntimeException("Não são aceitos valores negativos.");
	   }
	   
	   nro = Arrays.asList(number);
   }

  /**
     * <p>
     * Mostra o valor do número por extenso.
     * </p>
     *
     * @return String com o valor do número por extenso.
     * @since JDK 1.5
     */
   	public String getNumeroExtenso(){

    	StringBuffer buf = new StringBuffer();
    	
    	int ct;

        for (ct = nro.size() - 1; ct > 0; ct--) {
            // Se ja existe texto e o atual não é zero
            if (buf.length() > 0 && !ehGrupoZero(ct)) {
                buf.append(" e ");
            }
            buf.append(numToString(nro.get(ct).intValue(), ct));
        }
        if (buf.length() > 0) {
            if (ehUnicoGrupo())
                buf.append(" de ");
            while (buf.toString().endsWith(" "))
                buf.setLength(buf.length() - 1);
            if (ehPrimeiroGrupoUm())
                buf.insert(0, "h");
            if (nro.size() == 2 && nro.get(1).intValue() == 1) {
                buf.append(" real");
            } else {
                buf.append(" reais");
            }
            if (nro.get(0).intValue() != 0) {
                buf.append(" e ");
            }
        }
        if (nro.get(0).intValue() != 0) {
            buf.append(numToString(nro.get(0).intValue(), 0));
        }
        return buf.toString();
   	}

    /**
     * <p>
     * Identifica se a quantidade de dígitos do primeiro grupo do valor for
     * igual a uma unidade.
     * </p>
     *
     * @return boolean <code><b>true</b></code> se a quantidade de dígitos do
     *         primeiro grupo for igual a 1. <code><b>false</b></code> se a
     *         quantidade de dígitos do primeiro grupo for maior que 1.
     * @since JDK 1.5
     */
    private boolean ehPrimeiroGrupoUm() {
        if (nro.get(nro.size() - 1).intValue() == 1)
            return true;
        return false;
    }

    

    /**
     * <p>
     * Identifica se o número só possui a casa decimal a ser convertida por
     * extenso, além da casa centezimal (dos centavos) obviamente.
     * </p>
     * <p>
     * Obs.: Grupos são também conhecidos por casas, assim como, casas decimais,
     * casas de milhar, milhão, bilhão, trilhão, etc.
     * </p>
     *
     * @return boolean <code><b>true</b></code> se a posição do dígito no
     *         número conter um valor maior que 1. <code><b>false</b></code>
     *         se a posição do dígito no número conter um valor igual a zero.
     * @since JDK 1.5
     */
    private boolean ehUnicoGrupo() {
        if (nro.size() <= 3)
            return false;
        if (!ehGrupoZero(1) && !ehGrupoZero(2))
            return false;
        boolean hasOne = false;
        for (int i = 3; i < nro.size(); i++) {
            if (nro.get(i).intValue() != 0) {
                if (hasOne)
                    return false;
                hasOne = true;
            }
        }
        return true;
    }

    /**
     * <p>
     * Identifica se o número não possui a casa decimal (valor inteiro igual a
     * zero) restando apenas a casa centezimal (dos centavos) a ser convertida
     * por extenso.
     * </p>
     * <p>
     * Obs.: Grupos são também conhecidos por casas, assim como, casas decimais,
     * casas de milhar, milhão, bilhão, trilhão, etc.
     * </p>
     *
     * @param ps
     *            posição do dígito no número.
     * @return boolean <code><b>true</b></code> se a posição do dígito no
     *         número conter um valor maior que 1. <code><b>false</b></code>
     *         se a posição do dígito no número conter um valor igual a zero.
     * @since JDK 1.5
     */
    private boolean ehGrupoZero(int ps) {
        if (ps <= 0 || ps >= nro.size())
            return true;
        return nro.get(ps).intValue() == 0;
    }

    /**
     * <p>
     * Converte um número em uma String para identificar o posicionamento de
     * seus dígitos.
     * </p>
     *
     * @param numero
     *            Parte inteira do número (do valor monetário).
     * @param escala
     *            Parte centezimal do número (dos centavos).
     * @return String O número informado convertido em String.
     * @since JDK 1.5
     */
    private String numToString(int numero, int escala) {
        int unidade = (numero % 10);
        int dezena = (numero % 100); // * nao pode dividir por 10 pois
                                        // verifica
        // de 0..19
        int centena = (numero / 100);

        StringBuffer buf = new StringBuffer();

        if (numero != 0) {
            if (centena != 0) {
                if (dezena == 0 && centena == 1) {
                    buf.append(numeros[2][0]);
                } else {
                    buf.append(numeros[2][centena]);
                }
            }

            if ((buf.length() > 0) && (dezena != 0)) {
                buf.append(" e ");
            }
            if (dezena > 19) {
                dezena /= 10;
                buf.append(numeros[1][dezena - 2]);
                if (unidade != 0) {
                    buf.append(" e ");
                    buf.append(numeros[0][unidade]);
                }
            } else if (centena == 0 || dezena != 0) {
                buf.append(numeros[0][dezena]);
            }

            if (numero == 1) {
            	 buf.append(" ");
                buf.append(qualificadores[escala][0]);
            } else {
                buf.append(qualificadores[escala][1]);
            }
        }

        return buf.toString();
    }
    
    public static Double format(Double d, Integer limiteCasasDecimais){
    	return new Double(String.format("%.".concat(limiteCasasDecimais.toString()).concat("f"), d).replace(",", "."));
    }
    
	public static double getDoubleOrZero(Double d){
    	return d != null && (!d.isInfinite()) && (!d.isNaN()) ? d : 0.0;
    }
	
	public static Boolean isValidDouble(Double numero) {
		return numero != null && !numero.isNaN() && !numero.isInfinite();
	}
}
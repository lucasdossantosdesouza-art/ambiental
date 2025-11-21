package br.gov.ms.imasul.siriema.util;


import java.io.Serializable;
import java.math.BigDecimal;
import java.text.*;
import java.util.Date;
import java.util.Locale;

public class Util implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 613067099433908575L;

	public static String maskInsert(String value, String mask)
			throws ParseException {

		javax.swing.text.MaskFormatter maskFormat = new javax.swing.text.MaskFormatter(
				mask);
		maskFormat.setValueContainsLiteralCharacters(false);
		return maskFormat.valueToString(value);

	}

	/**
	 * Executa a validação de uma String contendo valor numérico, retornando seu
	 * valor formatado de acordo com a máscara.
	 * 
	 * @param numero
	 *            String com o valor número a ser validada.
	 * @param maxInt
	 *            Número máximo de dígitos da parte inteira do número.
	 * @param maxDec
	 *            Número máximo de dígitos da parte decimal do número.
	 * @return Retorna uma String com valor numérico formatada.
	 */
	@SuppressWarnings("static-access")
	public static String getNumber(BigDecimal bd, int maxInt, int maxDec,
			boolean digAgrupa) {
		bd = (bd == null ? BigDecimal.valueOf(0) : bd);
		DecimalFormat dc = new DecimalFormat(getPattern(maxInt, maxDec,
				digAgrupa), DecimalFormatSymbols.getInstance(new Locale("pt",
				"br")));
		return dc.format(bd.setScale(maxDec, bd.ROUND_FLOOR));
	}

	/*
	 * Retorna uma máscara (pattern) para ser aplicado ao número.
	 * 
	 * @param maxInt Número máximo de dígitos da parte inteira do número.
	 * 
	 * @param maxDec Número máximo de dígitos da parte decimal do número.
	 */
	public static String getPattern(int maxInt, int maxDec, boolean digAgrupa) {
		String maskIntNum = "";
		String maskDecNum = "";
		String newMask = "";
		int x;
		for (int i = 0; i < (maxInt - maxDec - 1); i++) {
			maskIntNum += "#";
		}
		maskIntNum = maskIntNum.concat("0");
		for (int i = 0; i < maxDec; i++) {
			maskDecNum += "0";
		}
		for (x = maskIntNum.length(); x > 3; x = (x - 3)) {
			newMask = (digAgrupa ? ",".concat(maskIntNum.substring((x - 3), x))
					.concat(newMask) : maskIntNum.substring((x - 3), x).concat(
					newMask));
		}
		newMask = maskIntNum.substring(0, x).concat(newMask);
		return newMask.concat((maskDecNum.trim().length() > 0 ? "."
				.concat(maskDecNum) : maskDecNum));
	}

	public static String formatNumber(Number value) {
		if(value==null){
			return "";
		}
		
		DecimalFormatSymbols dfs = new DecimalFormatSymbols(new Locale("pt",
				"br"));
		String formatobr = "#,##0.00";
		DecimalFormat formatter = new DecimalFormat(formatobr, dfs);
		return formatter.format(value);
	}

	public static Date format(Date data, String format) throws Exception {

		DateFormat formatoData = new SimpleDateFormat(format);
		return formatoData.parse(formatoData.format(data));
	}
}
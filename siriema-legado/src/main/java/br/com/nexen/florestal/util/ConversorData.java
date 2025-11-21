package br.com.nexen.florestal.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ConversorData {

	/**************************************************************************
	 * Converte String para DATE
	 **************************************************************************/
	public Date converter(String data, String formato) {
		Date saida = null;
		SimpleDateFormat sdf = new SimpleDateFormat(formato);
		try {
			saida = sdf.parse(data);
		} catch (ParseException ex) {
			ex.printStackTrace();
		}
		return saida;
	}

	public Date strToDate(String data, String string) {
		return strToDate(data, "dd/MM/yyyy");
	}

	/**************************************************************************
	 * Converte DATE para String
	 **************************************************************************/
	public static String formatDate(Date data) {
		return formatDate(data, "dd/MM/yyyy");
	}

	public static String formatDate(Date data, String formato) {
		SimpleDateFormat sdf = new SimpleDateFormat(formato);
		return sdf.format(data);
	}

}

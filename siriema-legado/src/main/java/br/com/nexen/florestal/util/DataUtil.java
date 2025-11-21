package br.com.nexen.florestal.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * Classe utilitária para tratamentos de data
 * @author Gaspar
 *
 */
public class DataUtil {
	
	private static SimpleDateFormat formatoData;
	private static SimpleDateFormat formatoDataHora;
	private static SimpleDateFormat formatoDataArquivo;

	
	static{
		formatoData = new SimpleDateFormat("dd/MM/yyyy");
		formatoDataHora = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		formatoDataArquivo = new SimpleDateFormat("dd_MM_yyyy");
	}
	
	/**
	 * Retorna objeto java.util.Date no formato padrão (dd/MM/yyyy)
	 * @param data
	 * @return
	 * @author Gaspar 
	 */
	public static Date getData(String data){
		Date dt = null;
		try {
			dt = formatoData.parse(data);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return dt;
	}
	
	/**
	 * Retorna String no formato padrão de data (dd/MM/yyyy)
	 * @param data
	 * @return
	 * @author Gaspar
	 */
	public static String getData(Date data){
		String dt = null;
		dt = formatoData.format(data);
		return dt;
	}
	
	/**
	 * Retorna objeto Date no formato data hora (dd/MM/yyyy HH:mm:ss)
	 * @param datahora
	 * @return
	 * @author Gaspar
	 */
	public static Date getDataHora(String datahora){
		Date  dtHr = null;
		try {
			dtHr = formatoDataHora.parse(datahora);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return dtHr;
	}
	
	/**
	 * Retorna String com formato data hora (dd/MM/yyyy HH:mm:ss)
	 * @param datahora
	 * @return
	 * @author Gaspar
	 */
	public static String getDataHora(Date datahora){
		String dtHr = null;
		dtHr = formatoDataHora.format(datahora);
		return dtHr;
	}

	public static String getDataArquivo(Date datahora){
		String dtHr = null;
		dtHr = formatoDataArquivo.format(datahora);
		return dtHr;
	}

	/**
	 * Método para Formatar as horas para 00:00:00.
	 */

	public static Date formatDateTimeStamp(Date data) {
		try {
			if (data != null) {
				Calendar calendar = Calendar.getInstance();
				calendar.setTime(data);
				calendar.set(Calendar.HOUR_OF_DAY,0);
				calendar.set(Calendar.MINUTE,0);
				calendar.set(Calendar.SECOND,0);
				calendar.set(Calendar.MILLISECOND,0);
				calendar.set(Calendar.AM_PM, Calendar.AM);
				return calendar.getTime();
			}
			return null;
		}catch (Exception e){
			throw new RuntimeException(e.getMessage());
		}
	}

}

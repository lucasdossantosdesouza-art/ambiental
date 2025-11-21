package br.gov.ms.imasul.siriema.util;

import javax.inject.Named;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * @author dmota
 * 
 */
public class DateUtil{

	public final static String DEFAULT_DATETIME_FORMAT = "dd/MM/yyyy HH:mm";
	public final static String DEFAULT_DATE_FORMAT = "dd/MM/yyyy";
	public final static String DEFAULT_TIME_FORMAT = "HH:mm";
	public static final Locale local = new Locale("pt", "BR");
	
	/**
	 * @param date1		Primeira data para comparação
	 * @param date2		Segunda data para comparação
	 * @return Igual zero(0) para data iguais, menor do que 0 para primeira data
	 *         anterior à segunda, maior do que 0 para a primeira data maior do
	 *         que a segunda
	 */ 
	public static int compare(Date date1, Date date2) {
		return date1.compareTo(date2);
	}
	
	public static int compareDateOnly(Date date1, Date date2) throws ParseException {
		DateFormat df = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
		return compare(df.parse(df.format(date1)), df.parse(df.format(date2)));
	}
	
	public static String format(Date date) {
		DateFormat df = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
		return df.format(date);
	}
	
	public static String format(Date date, String format) {
		DateFormat df = new SimpleDateFormat(format);
		return df.format(date);
	}

	public static Date today() throws ParseException {
		DateFormat df = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
		Date today = df.parse(df.format(new Date()));
		return today;
	}

	/**
	 * @param param		String de data no formato dd/MM/yyyy
	 * @return Date		Data formatada pelo pattern
	 */ 
	public static Date get(String param) throws ParseException {
		DateFormat df = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
		return df.parse(param);
	}
	
	/**
	 * @param param		String de data para formatação
	 * @param format	String do pattern de formatação utilizando dd=Dia, MM=Mês, yyyy=Ano, HH=hora, mm=minuto ...
	 * @return Date		Data formatada pelo pattern especificado
	 */ 
	public static Date get(String param, String format) throws ParseException {
		DateFormat df = new SimpleDateFormat(format);
		return df.parse(param);
	}
	
	/**
	 * Método para Combinar a Data e o Tempo em uma só porção
	 * @param date		Data onde vai ser armazenado a porção data
	 * @param time		Data onde vai ser armazenado a porção tempo
	 * @return Date		Data formatada com a junção de Data e Hora, Minutos, segundos, milisegundos
	 */ 
	public static Date dateTime(Date date, Date time) {
		Calendar c1 = Calendar.getInstance();
		c1.setTime(date);
		
		Calendar c2 = Calendar.getInstance();
		c2.setTime(time);
		
		c1.set(Calendar.HOUR_OF_DAY, c2.get(Calendar.HOUR_OF_DAY));
		c1.set(Calendar.MINUTE, c2.get(Calendar.MINUTE));
		c1.set(Calendar.SECOND, c2.get(Calendar.SECOND));
		c1.set(Calendar.MILLISECOND, c2.get(Calendar.MILLISECOND));
		
		return c1.getTime();
	}
	
	/**
	 * Método para Combinar a Data e o Tempo em uma só porção
	 * 
	 * @param date		Data inicial da operação
	 * @param amount	Quantidade de unidades para adição(+) ou subtração(-)
	 * @param 
	 *            Campo do calendário para modificação. Ex: Calendar.YEAR,
	 *            Calendar.MONTH, Calendar.DAY_OF_MONTH, Calendar.HOUR_OF_DAY,
	 *            etc ...
	 * @return Date Data após o processamento da operação
	 */ 
	public static Date add(Date date, Integer amount, int calendarField) {
		Calendar c1 = Calendar.getInstance();
		c1.setTime(date);
		c1.add(calendarField, amount);
		
		return c1.getTime();
	}
	
	public static Calendar getCalendar(Date date) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar;
	}
	
	public static int getYear(Date date) {
		return getCalendar(date).get(Calendar.YEAR);
	}
	
	public static int getMonth(Date date) {
		return getCalendar(date).get(Calendar.MONTH)+1;
	}
	
	public static int getDay(Date date) {
		return getCalendar(date).get(Calendar.DAY_OF_MONTH);
	}
	

	/**
	 * Método para Formatar a Data no primeiro Dia do Primeiro Mês do Ano.
	 * @param int		Inteiro onde vai ser armazenado a porção ano
	 * @return Date		Data formatada com o Ano atual no primeiro Dia do Primeiro Mês.
	 */ 
	public static Date firstDayInYear(int year){
		Calendar calendar = Calendar.getInstance();
		calendar.set(Calendar.YEAR, year);
		calendar.set(Calendar.MONTH, 0);
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		return calendar.getTime();
		
	}
	
	public static Date getDataComHoraFinal(Date date) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.set(Calendar.HOUR_OF_DAY, calendar.getMaximum(Calendar.HOUR_OF_DAY));
		calendar.set(Calendar.MINUTE, calendar.getMaximum(Calendar.MINUTE));
		calendar.set(Calendar.SECOND, calendar.getMaximum(Calendar.SECOND));
		calendar.set(Calendar.MILLISECOND, calendar.getMaximum(Calendar.MILLISECOND));

		return calendar.getTime();
	}
	
	/**
	 * Retorna a data com o 1º dia do mês.
	 * 
	 * @param data
	 *            Data informada de referência.
	 * @return
	 */
	public static Date getFirstDayOfMonth(Date data) {

		Date aux = new Date(data.getTime());
		Calendar c = Calendar.getInstance(local);
		c.setTime(aux);
		c.set(Calendar.DAY_OF_MONTH, 1);
		return c.getTime();
	}
	
	/**
	 * Retorna a data com o último dia do mês.
	 * 
	 * @param data
	 *            Data informada de referência.
	 * @return
	 */
	public static Date getLastDayOfMonth(Date data) {

		Date aux = new Date(data.getTime());
		Calendar c = Calendar.getInstance(local);
		c.setTime(aux);
		c.set(Calendar.DAY_OF_MONTH, c.getActualMaximum(Calendar.DAY_OF_MONTH));
		return c.getTime();
	}

	/**
	 * Retorna a quantidade de dias decorridos até a data atual.
	 *
	 * @param data
	 *            Data informada de referência.
	 * @return String
	 * 			  Valor formatado;
	 */
	public static int getDaysElapsed(Date data) throws ParseException {
		Date today = new Date();
		long dt = (today.getTime() - data.getTime()) + 3600000;
		Long diasCorridosAnoLong = (dt / 86400000L);
		Integer diasDecorridos = Integer.valueOf(diasCorridosAnoLong.toString());
		return diasDecorridos;
	}

	/**
	 * Método para Formatar as horas para 00:00:00.
	 */

	public static Date formatDateTimeStamp(Date data) {
		if (data != null) {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(data);
			calendar.set(Calendar.HOUR_OF_DAY,0);
			calendar.set(Calendar.MINUTE,0);
			calendar.set(Calendar.SECOND,0);
			return calendar.getTime();
		}
		return null;
	}
}

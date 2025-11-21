package br.com.nexen.florestal.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.florestal.model.PagamentoCTE;
import br.com.nexen.xfweb.exception.FacadeInfoException;

/**
 * Essa classe é um utilitário para a calculo de datas.<br>
 * 
 * @author Letícia Calmon
 */
public class CalendarioUtil {

	/**
	 * Retorna o trimestre correspondente ao mes passado
	 * 
	 * @param mes
	 * @return Integer
	 */
	public static Integer getTrimestreMes(Integer mes) {
		Integer trimestre = 0;
		switch (mes) {
		case Calendar.JANUARY:
		case Calendar.FEBRUARY:
		case Calendar.MARCH: {
			trimestre = PagamentoCTE.PRIMEIRO;
			break;
		}
		case Calendar.APRIL:
		case Calendar.MAY:
		case Calendar.JUNE: {
			trimestre = PagamentoCTE.SEGUNDO;
			break;
		}
		case Calendar.JULY:
		case Calendar.AUGUST:
		case Calendar.SEPTEMBER: {
			trimestre = PagamentoCTE.TERCEIRO;
			break;
		}
		case Calendar.OCTOBER:
		case Calendar.NOVEMBER:
		case Calendar.DECEMBER: {
			trimestre = PagamentoCTE.QUARTO;
			break;
		}
		}
		return trimestre;
	}

	/**
	 * Retorna o mes correspondente ao trimestre passado
	 * 
	 * @param trimestre
	 * @return Integer
	 */
	public static Integer getUltimoMesTrimestre(Integer trimestre) {
		Integer mes = 0;
		switch (trimestre) {
		case 1: {
			mes = Calendar.MARCH;
			break;
		}
		case 2: {
			mes = Calendar.JUNE;
			break;
		}
		case 3: {
			mes = Calendar.SEPTEMBER;
			break;
		}
		case 4: {
			mes = Calendar.DECEMBER;
			break;
		}
		}
		return mes;
	}

	/**
	 * Retorna o ultimo dia util da data passada (mes e ano)
	 * 
	 * @param data
	 * @return Date
	 */
	public static Date getUltimoDiaUtil(Date data) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(data);

		Integer ultimoDia = calendar
				.getActualMaximum(GregorianCalendar.DAY_OF_MONTH);
		calendar.set(Calendar.DAY_OF_MONTH, ultimoDia);

		/**
		 * Se o ultimo dia do mes for um Sabado, o ultimo dia util é o dia
		 * anterior (a sexta) Se o ultimo dia do mes for um Domingo, o ultimo
		 * dia util é 2 dias anteriores (a sexta)
		 */
		if (calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
			calendar.add(Calendar.DAY_OF_MONTH, -2);
		} else if (calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
			calendar.add(Calendar.DAY_OF_MONTH, -1);
		}

		return calendar.getTime();
	}

	/**
	 * Retorna o n-esimo dia util da data passada (mes e ano) Ex. quinto dia
	 * útil de outubro/2008 -> 7/10/2008
	 * 
	 * @param data
	 * @param quantidade
	 * @return Date
	 */
	public static Date getDiaUtil(Date data, Integer quantidade) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(data);

		calendar.set(Calendar.DAY_OF_MONTH, 1);

		while (calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY
				|| calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
			calendar.add(Calendar.DAY_OF_MONTH, 1);
		}

		Integer i = 1;

		while (quantidade > i) {
			calendar.add(Calendar.DAY_OF_MONTH, 1);
			if (calendar.get(Calendar.DAY_OF_WEEK) != Calendar.SUNDAY
					&& calendar.get(Calendar.DAY_OF_WEEK) != Calendar.SATURDAY) {
				i++;
			}
		}

		return calendar.getTime();
	}

	public static Integer getAnoAtual() {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		return calendar.get(Calendar.YEAR);
	}

	/**
	 * Retorna todos os anos existentes entre o lançamento do decreto do CTE e o
	 * ano atual
	 * 
	 * @return
	 */
	public static Iterator<Integer> getAnosPossiveisCTE() throws FacadeInfoException {
		try {
			List<Integer> anos = new ArrayList<Integer>();
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Date dataPublicacao = sdf.parse(Cte.DATA_PUBLICACAO_DECRETO);
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(dataPublicacao);
			Integer anoInicial = calendar.get(Calendar.YEAR);
			Integer anoFinal = CalendarioUtil.getAnoAtual();
			for (Integer i = anoInicial; i <= anoFinal; i++) {
				anos.add(i);
			}

			return anos.iterator();
		} catch (ParseException e) {
			throw new FacadeInfoException(
					"Ocorreu um erro no cálculo da data. "
							+ "Favor contactar o administrador do sistema.");
		}
	}

	public static boolean isAnoBissexto(Integer ano) {
		/**
		 * Se ano módulo 400 é 0 então bissexto Senão se ano módulo 100 é 0
		 * então não_bissexto Senão se ano módulo 4 é 0 então bissexto Senão
		 * não_bissexto
		 */
		if (ano % 400 == 0) {
			return true;
		} else if (ano % 100 == 0) {
			return false;
		} else if (ano % 4 == 0) {
			return true;
		} else {
			return false;
		}
	}

}

package br.com.nexen.florestal.util;

import java.util.Calendar;
import java.util.Date;

import javax.persistence.EntityManager;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.util.QueryUtil;

public class EntidadeUtil {
	/**
	 * getDataRevalidacao Retorna a nova data de validade do RAF - usa a data de
	 * registro atual e muda o ano para +1 o mes para março e o dia para o
	 * último dia útil de março
	 * 
	 * @throws FacadeErrorException
	 * @return String
	 */
	public static Date getDataRevalidacao(Date dataValidade)
			throws FacadeErrorException {

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(dataValidade);
		calendar.add(Calendar.YEAR, 1);
		calendar.set(Calendar.MONTH, Calendar.MARCH);
		calendar.set(Calendar.DAY_OF_MONTH, 31);
		if (calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
			calendar.set(Calendar.DAY_OF_MONTH, 29);
		} else if (calendar.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
			calendar.set(Calendar.DAY_OF_MONTH, 30);
		}
		dataValidade = calendar.getTime();

		return dataValidade;
	}

	public static synchronized String getNextRAF(EntityManager broker) {
		String nextRaf = "";

		Integer lastRaf = (Integer) QueryUtil
				.getSingleResultFromNamedQuery("Entidade.getNextRAF");

		nextRaf = String.valueOf(++lastRaf);

		int num = nextRaf.length();
		if (num < 6) {
			// completa com zeros a esquerda.
			for (int i = 0; i < (6 - num); i++) {
				nextRaf = "0" + nextRaf;
			}
		}
		return nextRaf;
	}
}

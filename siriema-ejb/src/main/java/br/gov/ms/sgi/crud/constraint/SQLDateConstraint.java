package br.gov.ms.sgi.crud.constraint;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.annotation.SQLDate;

public class SQLDateConstraint extends BaseConstraint<SQLDate, Date> {
	
	private static final String SQLSERVER_DATETIME_LIMIT = "01/01/1753";

	/**
	 * Valida a data e m relação à data limite do SQL Server
	 * @param data para validação
	 * @return true para datas iguais ou superiores ao limite
	 */
	@Override
	public boolean validate(Date data) {
		DateFormat df = new SimpleDateFormat(DateUtil.DEFAULT_DATE_FORMAT);
		try {
			if (DateUtil.compare(data,df.parse(SQLSERVER_DATETIME_LIMIT)) >= 0) {
				return true;
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		return false;
	}
	
}

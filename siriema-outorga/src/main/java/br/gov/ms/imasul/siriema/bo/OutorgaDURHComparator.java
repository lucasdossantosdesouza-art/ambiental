package br.gov.ms.imasul.siriema.bo;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.entity.ProcessoOutorgaDeclaracaoUso;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.exception.SGIException;

public class OutorgaDURHComparator implements Comparator<Outorga> {
	
	private IBaseDAO dao;

	public OutorgaDURHComparator(IBaseDAO dao) {
			this.dao = dao;
	}

	@Override
	public int compare(Outorga o1, Outorga o2) {
		try {
			return DateUtil.compareDateOnly(getDataEnvioDURHMaisAntiga(o1),getDataEnvioDURHMaisAntiga(o2));
		} catch (ParseException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	// Data da DURH mais antiga da solicitação
	private Date getDataEnvioDURHMaisAntiga(Outorga o) {
		List<ProcessoOutorgaDeclaracaoUso> poduList = dao
				.<ProcessoOutorgaDeclaracaoUso> runNamedQuery("ProcessoOutorgaDeclaracaoUso.findAllByProcessoOutorga")
				.setParam("processoOutorga", o).getResultList();
		Date maisAntiga;
		Calendar c = new GregorianCalendar();
		c.set(Calendar.DAY_OF_MONTH, 30);
		c.set(Calendar.MONTH, 12);
		c.set(Calendar.YEAR, 9999);
		maisAntiga = c.getTime();
		for (ProcessoOutorgaDeclaracaoUso podu : poduList) {
			DeclaracaoUso du = podu.getDeclaracaoUso();
			if(du.getDataEnvio().before(maisAntiga)){
				maisAntiga = du.getDataEnvio();
			}
		}
		return maisAntiga;
	}
}
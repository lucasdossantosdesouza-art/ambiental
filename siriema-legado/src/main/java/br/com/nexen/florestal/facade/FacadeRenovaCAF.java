package br.com.nexen.florestal.facade;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;

public class FacadeRenovaCAF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger
			.getLogger(FacadeRenovaCAF.class);

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		XRequest request = facadeContext.getRequest();
		Integer pkCaf = request.getXOId();

		Caf caf = Caf.findByPrimaryKey(pkCaf);
		caf = facadeContext.getEntityManager().merge(caf);
		Date validade = null;
		validade = caf.getDataValidade();
		if (caf.getStatus().equals(Caf.ATIVO)) {
			Calendar cal = Calendar.getInstance(new Locale("pt", "br"));
			cal.setTime(new Date());
			cal.add(Calendar.DAY_OF_MONTH, 10);
			logger.debug("Validade: " + format.format(validade));
			logger.debug("Data atual: " + format.format(cal.getTime()));
			logger.debug("epoca de validar? " + cal.getTime().after(validade));
			if (!cal.getTime().after(validade)) {
				throw new FacadeInfoException(
						"A revalidação só é possível a partir de 10 dias antes da data de validade.");
			}
		} else if (caf.getStatus().equals(Caf.PENDENTE)) {
			throw new FacadeInfoException(
					"Você precisa completar seu Caf antes de revalidá-lo.");
		} else if (caf.getStatus().equals(Caf.SUSPENSO)) {
			throw new FacadeInfoException(
					"O seu Caf encontra-se Suspenso. Favor procurar mais informações nÓRGÃO AMBIENTAL.");
		} else if (caf.getStatus().equals(Caf.NOTIFICADO)) {
			throw new FacadeInfoException(
					"O seu Caf encontra-se Notificado. Favor procurar mais informações nÓRGÃO AMBIENTAL.");
		}

		Calendar cal = buildDataValidade();
		
		validade = cal.getTime();
		caf.setDataValidade(validade);
		caf.setDataUltimaRevalidacao(new Date());

	}

	private Calendar buildDataValidade() {
		Calendar cal = Calendar.getInstance(new Locale("pt", "br"));
		cal.add(Calendar.YEAR, 1);
		cal.set(Calendar.MONTH, Calendar.MARCH);
		cal.set(Calendar.DAY_OF_MONTH, 31);
		return cal;
	}
}

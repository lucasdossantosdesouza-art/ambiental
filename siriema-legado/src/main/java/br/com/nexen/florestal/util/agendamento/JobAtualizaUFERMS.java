package br.com.nexen.florestal.util.agendamento;

import java.util.*;
import javax.enterprise.inject.Default;
import javax.persistence.Persistence;
import br.com.nexen.florestal.model.UFERMS;
import br.com.nexen.florestal.util.DataUtil;
import br.com.nexen.florestal.webservice.crdclient.imp.CRDClientImp;
import br.com.nexen.florestal.webservice.daemswebserviceclient.imp.DaemsWebServiceClientImp;
import br.com.nexen.xfweb.model.ModuleConfiguration;
import br.com.nexen.xfweb.util.VariableCache;
import br.com.nexen.xfweb.util.XContext;
import br.com.nexen.florestal.domain.wrapper.*;

@Default
public class JobAtualizaUFERMS extends Job {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute() {
		try {
			CRDClientImp crdClientImp = new CRDClientImp();

			Calendar calendar = processaHora();

			System.out.println("\nCalendario: "+calendar);

			Double valor = crdClientImp.consultarUnidadeMonetaria(calendar.getTime(), 3);

			System.out.println("Valor Uferms: " + valor);

			if(valor == null) return;

			System.out.println("Valor Uferms: " + valor);

			em = Persistence.createEntityManagerFactory("xfweb").createEntityManager();
			em.getTransaction().begin();

			System.out.println("Entity Manager: "+ em.getEntityManagerFactory());

			UFERMS uferms = UFERMS.findByData(calendar.getTime(), em);

			System.out.println("Uferms: " + uferms);

			if (uferms == null) {
				UFERMS uf = new UFERMS();
				uf.setData(DataUtil.formatDateTimeStamp(calendar.getTime()));
				uf.setValor(valor);
				em.persist(uf);
				System.out.println("Uferms: " + uf);

				ModuleConfiguration moduleConfiguration = ModuleConfiguration.findByModuleAndName(XContext.VariableModule.getModule(), "VALOR.UFERMS");
				moduleConfiguration.setValue(valor.toString().replace(".",","));
				em.merge(moduleConfiguration);
				VariableCache.getInstance().put(XContext.VariableModule.getModule(),"VALOR.UFERMS", valor.toString().replace(".",","));
			}
			em.getTransaction().commit();



		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			em.close();
		}
	}

	private Calendar processaHora(){
		Calendar calendar = Calendar.getInstance();
		calendar.set(Calendar.DAY_OF_MONTH,1);
		calendar.set(Calendar.MINUTE,0);
		calendar.set(Calendar.SECOND,0);
		calendar.set(Calendar.MILLISECOND,0);
		calendar.set(Calendar.HOUR,0);
		calendar.set(Calendar.AM_PM, Calendar.AM);
		return calendar;
	}
}

/**
 * 
 */
package br.com.nexen.florestal.util.agendamento;

import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.enterprise.inject.Default;
import javax.persistence.EntityManager;

import br.com.nexen.florestal.model.Boleto;
import br.com.nexen.florestal.model.Boleto.SituacaoBoleto;
import br.com.nexen.xfweb.jpa.JPAUtil;

@Default
public class JobVencimentoBoleto extends Job {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Override
	public void execute() {
		EntityManager em = JPAUtil.createEntityManager();
		try {
			Date dataAtual = new Date();
			Calendar vencimentoBoleto = Calendar.getInstance();
			
			List<Boleto> listBoleto =  Boleto.findByDataVencimento(dataAtual);
			for (Iterator<Boleto> iterator = listBoleto.iterator(); iterator.hasNext();) {
				Boleto boleto = (Boleto) iterator.next();
				vencimentoBoleto.setTime(boleto.getDataVencimento());
				vencimentoBoleto.add(Calendar.DAY_OF_MONTH, 2);

				if (vencimentoBoleto.getTime().before(dataAtual)) {
					boleto.setSituacaoBoleto(SituacaoBoleto.VENCIDO);
					em.getTransaction().begin();
					em.merge(boleto);
					em.getTransaction().commit();
				}
			}
		} catch (Exception e) {
			log.error(e);
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
		} finally {
			em.close();
		}
	}
}

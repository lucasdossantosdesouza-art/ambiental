package br.com.nexen.florestal.facade.delete;

import java.util.List;

import javax.persistence.Query;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.BateriaForno;
import br.com.nexen.florestal.model.detalhe.Carvoaria;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class DeleteCarvoaria extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final Logger logger = Logger.getLogger(DeleteCarvoaria.class);
	
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		logger.debug("TENTOU REMOVER A CARVOARIA.");
		
		Carvoaria carvoaria = (Carvoaria) facadeContext
				.getAttribute(ProcessoBO.PERSISTED_MODEL);

		if (carvoaria != null && carvoaria.getPkCarvoaria() != null) {

			logger.debug("NAO ENTROU PRA EXCLUIR.");

			List<BateriaForno> baterias = BateriaForno.findByCarvoaria(
					carvoaria, facadeContext.getEntityManager());
			String qryString = "";

			/**
			 * Excluir as fontes de materia prima da carvoaria
			 */
			qryString = "Delete From CarvoariaFonteMateriaPrimaCarvoaria fm Where fm.bateriaForno.id = :id";
			Query query1 = facadeContext.getEntityManager().createQuery(
					qryString);

			qryString = "Delete From CarvoariaTipoForno fm Where fm.bateriaForno.id = :id";
			Query query2 = facadeContext.getEntityManager().createQuery(
					qryString);
			for (BateriaForno bateriaForno : baterias) {
				query1.setParameter("id", bateriaForno.getId());
				query1.executeUpdate();

				/**
				 * Exclui os tipos de forno da carvoaria
				 */
				query2.setParameter("id", bateriaForno.getId());
				query2.executeUpdate();
			}

			facadeContext.getEntityManager().flush();
			
			/**
			 * Exclui as baterias de forno da carvoaria
			 */
			qryString = "Delete From BateriaForno bf Where bf.carvoaria.pkCarvoaria = :pkCarvoaria";
			query1 = facadeContext.getEntityManager().createQuery(qryString);
			query1.setParameter("pkCarvoaria", carvoaria.getPkCarvoaria());
			query1.executeUpdate();
		}

	}

}

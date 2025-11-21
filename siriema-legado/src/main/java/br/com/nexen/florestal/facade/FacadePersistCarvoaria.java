package br.com.nexen.florestal.facade;

import java.util.Map;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.BateriaForno;
import br.com.nexen.florestal.model.detalhe.Carvoaria;
import br.com.nexen.florestal.model.detalhe.CarvoariaFonteMateriaPrimaCarvoaria;
import br.com.nexen.florestal.model.detalhe.CarvoariaTipoForno;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadePersistCarvoaria extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Map<String, BateriaForno> map = (Map<String, BateriaForno>) session.get("baterias");
		
		if(map == null || map.isEmpty()){
			throw new FacadeErrorException("A carvoaria deve possuir ao mínimo uma bateria de fornos.");
		}
	
	}

	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Map<String, BateriaForno> map = (Map<String, BateriaForno>) session.get("baterias");

		Carvoaria carvoaria = (Carvoaria) facadeContext
				.getAttribute(ProcessoBO.PERSISTED_MODEL);
		if(carvoaria.getLicenca()!=null){
			carvoaria = Carvoaria.findByProcesso(carvoaria.getLicenca().getProcesso(), facadeContext.getEntityManager());
		}

		if (carvoaria.getLicenca() == null) {
			
			persisteBateriaForno(facadeContext, map, carvoaria);
			
		
		}
	}
	
	
	private void persisteBateriaForno(XFacadeContext facadeContext, Map<String, BateriaForno> baterias,
			Carvoaria carvoaria) {
		for (BateriaForno bateriaForno : baterias.values()) {
				bateriaForno.setCarvoaria(carvoaria);
				facadeContext.getEntityManager().persist(bateriaForno);
				
				/**
				 * Persiste os tipos de forno
				 */
				persisteTiposForno(facadeContext, bateriaForno);
		

				/**
				 * Persiste as fontes de materia prima
				 */
				persisteFontesMateriaPrima(facadeContext, bateriaForno);
		}
	}

	private void persisteTiposForno(XFacadeContext facadeContext,
			BateriaForno bateriaForno) {
		if ( bateriaForno.getCarvoariaTiposFornos() != null) {
			for (CarvoariaTipoForno carvoariaTipoForno : bateriaForno.getCarvoariaTiposFornos()) {
				carvoariaTipoForno.setBateriaForno(bateriaForno);
				facadeContext.getEntityManager().persist(carvoariaTipoForno);
			}
		}

	}

	private void persisteFontesMateriaPrima(XFacadeContext facadeContext,
			BateriaForno bateriaForno) {

		if (bateriaForno.getCarvoariaFontesMateriaPrimaCarvoaria() != null) {
			for (CarvoariaFonteMateriaPrimaCarvoaria obj : bateriaForno.getCarvoariaFontesMateriaPrimaCarvoaria()) {
				obj.setBateriaForno(bateriaForno);
				facadeContext.getEntityManager().persist(obj);
			}
		}
	}
}

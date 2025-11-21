package br.com.nexen.florestal.facade.load;

import java.util.Hashtable;
import java.util.List;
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

public class LoadCarvoaria extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);

		Carvoaria carvoaria = (Carvoaria) facadeContext
				.getAttribute(ProcessoBO.PERSISTED_MODEL);
		if (carvoaria != null && carvoaria.getPkCarvoaria()!=null) {
			/**
			 * Carrega as baterias de fornos
			 */
			List<BateriaForno> baterias = BateriaForno.findByCarvoaria(carvoaria, facadeContext.getEntityManager());

			Map<String, BateriaForno> map = new Hashtable<String, BateriaForno>();
			
			session.put("baterias", map);
			/**
			 * Carrega as fontes de materia prima e os tipos de forno
			 */
			for (BateriaForno bateriaForno : baterias) {
				
				map.put(bateriaForno.getNome(), bateriaForno);
				
				List<CarvoariaFonteMateriaPrimaCarvoaria> fontes = CarvoariaFonteMateriaPrimaCarvoaria
				.findAllByBateriaForno(bateriaForno, facadeContext.getEntityManager());
				
				List<CarvoariaTipoForno> tipoFornos = CarvoariaTipoForno
				.findAllByBateriaForno(bateriaForno, facadeContext.getEntityManager());
			
				
				bateriaForno.setCarvoariaFontesMateriaPrimaCarvoaria(fontes);
				bateriaForno.setCarvoariaTiposFornos(tipoFornos);
			}

		}
	}

}

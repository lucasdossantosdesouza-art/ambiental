package br.com.nexen.florestal.facade;

import java.util.List;

import br.com.nexen.florestal.model.CarimboProduto;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * <p>
 * Title: CFLORESTAL - Sistema de Controle Florestal
 * </p>
 * <p>
 * Description: SEMARH - Sistema de Controle Florestal
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author not attributable
 * @version 1.0
 */

public class CarimboEletronicoEstorno extends EmptyFacade {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext

	) throws FacadeInfoException, FacadeException, FacadeWarnException,
			FacadeErrorException {

		Integer pkCarimboProduto = facadeContext.getRequest().getXOId();
		CarimboProduto carimboProduto = CarimboProduto
				.findByPrimaryKey(pkCarimboProduto);

		List<CarimboProduto> listCarimboProduto = CarimboProduto
				.findByCarimboEletronicoCarimboProdutoStatus(carimboProduto.getCarimboEletronico(),
						carimboProduto, CarimboProduto.CANCELADO);

		if (!listCarimboProduto.isEmpty()) {
			throw new FacadeInfoException("O produto já foi estornado");

		}
		if (carimboProduto.getQuantidade() < 0.0d) {
			throw new FacadeInfoException("O produto já foi estornado");

		}

		CarimboProduto estorno = new CarimboProduto();

		estorno.setCarimboEletronico(carimboProduto.getCarimboEletronico());
		estorno.setProduto(carimboProduto.getProduto());
		estorno.setQuantidade(-1 * carimboProduto.getQuantidade());
		estorno.setUnidade(carimboProduto.getUnidade());
		estorno.setStatus(CarimboProduto.PENDENTE);
		estorno.setCarimboProdutoEstornado(carimboProduto);
		// estorno.setEntidadeEstorno(facadeContext.getRequest().getLoginUser().getPkUser());
		facadeContext.getEntityManager().persist(estorno);

	}

}

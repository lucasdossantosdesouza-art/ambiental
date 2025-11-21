package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.entity.CartorioImovel;
import br.gov.ms.imasul.siriema.entity.Imovel;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;

public class CartorioImovelBO extends BaseNonEjbBO<CartorioImovel> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public CartorioImovelBO() {

	}

	public List<CartorioImovel> findAllByImovel(Imovel imovel) {
		return dao.<CartorioImovel>runNamedQuery("CartorioImovel.findAllByImovel").setParam("imovel", imovel).getResultList();
	}

}

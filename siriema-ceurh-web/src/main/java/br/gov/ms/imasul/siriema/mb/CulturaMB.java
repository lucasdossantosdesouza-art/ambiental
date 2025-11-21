package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ICulturaBO;
import br.gov.ms.imasul.siriema.domain.TipoCultura;
import br.gov.ms.imasul.siriema.entity.Cultura;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class CulturaMB extends BaseMB<Cultura> {

	@EJB ICulturaBO culturaBO;
	
	private List<Cultura> listCulturaAquicultura;
	private List<Cultura> listCulturaAgricultura;
	

	public List<Cultura> getListCulturaAgricultura() {
		try {
			setListCulturaAgricultura(culturaBO.findAllByTipoCultura(TipoCultura.AGRICULTURA));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		
		return listCulturaAgricultura;
	}

	public void setListCulturaAgricultura(List<Cultura> listCulturaAgricultura) {
		this.listCulturaAgricultura = listCulturaAgricultura;
	}

	/**
	 * @return the listCulturaAquicultura
	 */
	public List<Cultura> getListCulturaAquicultura() {
		try {
			setListCulturaAquicultura(culturaBO.findAllByTipoCultura(TipoCultura.AQUICULTURA));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		
		return listCulturaAquicultura;
	}

	/**
	 * @param listCulturaAquicultura the listCulturaAquicultura to set
	 */
	public void setListCulturaAquicultura(List<Cultura> listCulturaAquicultura) {
		this.listCulturaAquicultura = listCulturaAquicultura;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public List<Cultura> getList() {
		this.orderListBy = "nome";
		return super.getList();
	}
	
	
}
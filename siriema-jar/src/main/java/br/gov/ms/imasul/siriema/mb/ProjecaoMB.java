package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.Processo;
import org.opengis.referencing.FactoryException;

import br.gov.ms.imasul.siriema.bo.ProjecaoBO;
import br.gov.ms.imasul.siriema.domain.SistemaCoordenada;
import br.gov.ms.imasul.siriema.entity.Projecao;
import br.gov.ms.imasul.siriema.util.CRSUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class ProjecaoMB extends BaseMB<Projecao> {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject ProjecaoBO projecaoBO;

	@Override
	public List<Projecao> getList() {
		this.orderListBy = "nome";
		return super.getList();
	}

	public List<Projecao> listOrderedBy(String order) {
		orderListBy = order;
		List<Projecao> newList = new ArrayList<>();
		for(Projecao p : getList()) {
			if(Boolean.FALSE.equals(p.getDepreciado())) {
				newList.add(p);
			}
		}
		return newList;
	}
	
	public List<Projecao> getListLatLong() {
		try {
			return projecaoBO.findAllBySistemaCoordenada(SistemaCoordenada.LATLONG);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	public String getWKTFormated(){
		try {
			return CRSUtil.formatCRS(model.getWkt());
		} catch (FactoryException e) {
			log.debug(e);
		}
		return model.getWkt();
	}
}

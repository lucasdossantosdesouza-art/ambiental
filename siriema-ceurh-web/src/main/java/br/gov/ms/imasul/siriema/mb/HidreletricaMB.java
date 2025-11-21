package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IHidreletricaBO;
import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.entity.Hidreletrica;
import br.gov.ms.imasul.siriema.entity.PrevisaoGeracaoHidreletrica;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author lcmaia
 *
 */
@Named
@ConversationScoped
public class HidreletricaMB extends BaseMB<Hidreletrica> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB private IHidreletricaBO bo;
	
	private List<PrevisaoGeracaoHidreletrica> listCollector = new ArrayList<PrevisaoGeracaoHidreletrica>();
	
	private PrevisaoGeracaoHidreletrica previsaoGeracaoHidreletrica = new PrevisaoGeracaoHidreletrica();

	private List<MesesAno> mesesAno = new ArrayList<MesesAno>();

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.bean.BaseMB#viewNew()
	 */
	@Override
	public String viewNew() {
		if(getConversation().isTransient()){
			getConversation().begin();
		}
		return super.viewNew();
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.bean.BaseMB#viewEdit()
	 */
	@Override
	public String viewEdit() {
		try {
			listCollector = bo.getMesesAnos(model);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return super.viewEdit();
	}

	@PostConstruct
	public void init() {
		if (!isTableRendered()) {
			renderTable();
		}
	}

	public void renderTable() {

		for (MesesAno obj : MesesAno.values()) {
			PrevisaoGeracaoHidreletrica previsao = new PrevisaoGeracaoHidreletrica();
			previsao.setMesesAno(obj);
			listCollector.add(previsao);
		}
	}
	
	private boolean isTableRendered() {
		return (this.listCollector != null && this.listCollector.size() == 12);
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.bean.BaseMB#save()
	 */
	@Override
	public String save(Boolean endConversation) {
		try {
			handleUpload();
			if(model==null){
				model = new Hidreletrica();
			}
			bo.save(model, getListCollector());
			if (!getConversation().isTransient()) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}		
		return viewDefault();
	}
	
	public String addRow() {
		for(MesesAno ma : mesesAno) {
			PrevisaoGeracaoHidreletrica obj = new PrevisaoGeracaoHidreletrica();
			obj.setPrevisaoGeracao(previsaoGeracaoHidreletrica.getPrevisaoGeracao());
			obj.setMesesAno(ma);
			listCollector.add(obj);
		}
		previsaoGeracaoHidreletrica = new PrevisaoGeracaoHidreletrica();
		return null;
	}
	
	public String deleteRow(PrevisaoGeracaoHidreletrica object) {
		listCollector.remove(object);
		return null;
	}

	/**
	 * @return the listCollector
	 */
	public List<PrevisaoGeracaoHidreletrica> getListCollector() {
		return listCollector;
	}

	/**
	 * @param listCollector the listCollector to set
	 */
	public void setListCollector(List<PrevisaoGeracaoHidreletrica> listCollector) {
		this.listCollector = listCollector;
	}

	/**
	 * @return the mineracaoSubstanciaMaterial
	 */
	public PrevisaoGeracaoHidreletrica getHidreletricaSubstanciaMaterial() {
		return previsaoGeracaoHidreletrica;
	}

	
	/**
	 * @return the previsaoGeracaoHidreletrica
	 */
	public PrevisaoGeracaoHidreletrica getPrevisaoGeracaoHidreletrica() {
		return previsaoGeracaoHidreletrica;
	}

	/**
	 * @param mineracaoSubstanciaMaterial the mineracaoSubstanciaMaterial to set
	 */
	public void setPrevisaoGeracaoHidreletrica(
			PrevisaoGeracaoHidreletrica previsaoGeracaoHidreletrica) {
		this.previsaoGeracaoHidreletrica = previsaoGeracaoHidreletrica;
	}

	/**
	 * @return the mesesAno
	 */
	public List<MesesAno> getMesesAno() {
		return mesesAno;
	}

	/**
	 * @param mesesAno the mesesAno to set
	 */
	public void setMesesAno(List<MesesAno> mesesAno) {
		this.mesesAno = mesesAno;
	}

}
	
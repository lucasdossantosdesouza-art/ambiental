package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ITermeletricaBO;
import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.entity.Termeletrica;
import br.gov.ms.imasul.siriema.entity.PrevisaoGeracaoTermeletrica;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author lcmaia
 * 
 */
@Named
@ConversationScoped
public class TermeletricaMB extends BaseMB<Termeletrica> {

	private static final long serialVersionUID = 1L;

	@EJB
	private ITermeletricaBO bo;

	private List<PrevisaoGeracaoTermeletrica> listCollector = new ArrayList<PrevisaoGeracaoTermeletrica>();

	private PrevisaoGeracaoTermeletrica previsaoGeracaoTermeletrica = new PrevisaoGeracaoTermeletrica();

	private List<MesesAno> mesesAno = new ArrayList<MesesAno>();

	/*
	 * (non-Javadoc)
	 * 
	 * @see br.gov.ms.sgi.crud.view.bean.BaseMB#viewNew()
	 */
	@Override
	public String viewNew() {
		if (getConversation().isTransient()) {
			getConversation().begin();
		}

		return super.viewNew();
	}

	@PostConstruct
	public void init() {
		if (!isTableRendered()) {
			renderTable();
		}
	}

	public void renderTable() {

		for (MesesAno obj : MesesAno.values()) {
			PrevisaoGeracaoTermeletrica previsao = new PrevisaoGeracaoTermeletrica();
			previsao.setMesesAno(obj);
			listCollector.add(previsao);
		}
	}

	private boolean isTableRendered() {
		return (this.listCollector != null && this.listCollector.size() == 12);
	}

	/*
	 * (non-Javadoc)
	 * 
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

	/*
	 * (non-Javadoc)
	 * 
	 * @see br.gov.ms.sgi.crud.view.bean.BaseMB#save()
	 */
	@Override
	public String save(Boolean endConversation) {
		try {
			handleUpload();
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
		for (MesesAno ma : mesesAno) {
			PrevisaoGeracaoTermeletrica obj = new PrevisaoGeracaoTermeletrica();
			obj.setPrevisaoGeracao(previsaoGeracaoTermeletrica
					.getPrevisaoGeracao());
			obj.setMesesAno(ma);
			listCollector.add(obj);
		}
		previsaoGeracaoTermeletrica = new PrevisaoGeracaoTermeletrica();
		return null;
	}

	public String deleteRow(PrevisaoGeracaoTermeletrica object) {
		listCollector.remove(object);
		return null;
	}

	/**
	 * @return the listCollector
	 */
	public List<PrevisaoGeracaoTermeletrica> getListCollector() {
		return listCollector;
	}

	/**
	 * @param listCollector
	 *            the listCollector to set
	 */
	public void setListCollector(List<PrevisaoGeracaoTermeletrica> listCollector) {
		this.listCollector = listCollector;
	}

	/**
	 * @return the mineracaoSubstanciaMaterial
	 */
	public PrevisaoGeracaoTermeletrica getTermeletricaSubstanciaMaterial() {
		return previsaoGeracaoTermeletrica;
	}

	/**
	 * @return the previsaoGeracaoTermeletrica
	 */
	public PrevisaoGeracaoTermeletrica getPrevisaoGeracaoTermeletrica() {
		return previsaoGeracaoTermeletrica;
	}

	/**
	 * @param mineracaoSubstanciaMaterial
	 *            the mineracaoSubstanciaMaterial to set
	 */
	public void setPrevisaoGeracaoTermeletrica(
			PrevisaoGeracaoTermeletrica previsaoGeracaoTermeletrica) {
		this.previsaoGeracaoTermeletrica = previsaoGeracaoTermeletrica;
	}

	/**
	 * @return the mesesAno
	 */
	public List<MesesAno> getMesesAno() {
		return mesesAno;
	}

	/**
	 * @param mesesAno
	 *            the mesesAno to set
	 */
	public void setMesesAno(List<MesesAno> mesesAno) {
		this.mesesAno = mesesAno;
	}

}

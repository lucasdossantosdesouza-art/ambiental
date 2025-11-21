package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IInfraEstruturaBO;
import br.gov.ms.imasul.siriema.entity.InfraEstrutura;
import br.gov.ms.imasul.siriema.entity.InfraEstruturaTipoIntervencao;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author lcmaia
 * 
 */
@Named
@ConversationScoped
public class InfraEstruturaMB extends BaseMB<InfraEstrutura> {

	private static final long serialVersionUID = 1L;

	@EJB
	private IInfraEstruturaBO bo;

	private List<InfraEstruturaTipoIntervencao> listCollector = new ArrayList<InfraEstruturaTipoIntervencao>();

	private InfraEstruturaTipoIntervencao infraEstruturaTipoIntervencao = new InfraEstruturaTipoIntervencao();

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

	/*
	 * (non-Javadoc)
	 * 
	 * @see br.gov.ms.sgi.crud.view.bean.BaseMB#viewEdit()
	 */
	@Override
	public String viewEdit() {
		try {
			listCollector = bo.getTipoIntervencoes(model);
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
			if (this.model == null) {
				this.model = new InfraEstrutura();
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
		validacaoUtil.assertRequired(infraEstruturaTipoIntervencao.getTipoIntervencao(), "Tipo de Intervenção - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return null;
		
		boolean valido = true;

		for(InfraEstruturaTipoIntervencao tipoIntervencao : listCollector) {
			
			if (tipoIntervencao.getTipoIntervencao().equals(infraEstruturaTipoIntervencao.getTipoIntervencao())) {
				valido = false;
				break;
			}
			
		}
		
		if (valido) {
			listCollector.add(infraEstruturaTipoIntervencao);
		}
		else {
			facesUtil.addErrorMessage(null, "Este Tipo de Intervenção já foi adicionada nesta Infra-estrutura.");
		}
		infraEstruturaTipoIntervencao = new InfraEstruturaTipoIntervencao();
		return null;
	}

	public String deleteRow(InfraEstruturaTipoIntervencao object) {
		listCollector.remove(object);
		return null;
	}

	/**
	 * @return the listCollector
	 */
	public List<InfraEstruturaTipoIntervencao> getListCollector() {
		return listCollector;
	}

	/**
	 * @param listCollector
	 *            the listCollector to set
	 */
	public void setListCollector(
			List<InfraEstruturaTipoIntervencao> listCollector) {
		this.listCollector = listCollector;
	}

	/**
	 * @return the infraEstruturaTipoIntervencao
	 */
	public InfraEstruturaTipoIntervencao getInfraEstruturaTipoIntervencao() {
		return infraEstruturaTipoIntervencao;
	}

	/**
	 * @param infraEstruturaTipoIntervencao
	 *            the infraEstruturaTipoIntervencao to set
	 */
	public void setInfraEstruturaTipoIntervencao(
			InfraEstruturaTipoIntervencao infraEstruturaTipoIntervencao) {
		this.infraEstruturaTipoIntervencao = infraEstruturaTipoIntervencao;
	}

}

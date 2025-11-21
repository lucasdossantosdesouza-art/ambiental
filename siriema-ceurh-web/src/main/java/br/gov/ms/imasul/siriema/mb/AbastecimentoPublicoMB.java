
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IAbastecimentoPublicoBO;
import br.gov.ms.imasul.siriema.entity.AbastecimentoPublico;
import br.gov.ms.imasul.siriema.entity.AbastecimentoPublicoMunicipio;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class AbastecimentoPublicoMB extends BaseMB<AbastecimentoPublico> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB
	private IAbastecimentoPublicoBO abastecimentoBO;

	private AbastecimentoPublicoMunicipio abastecimentoMunicipio = new AbastecimentoPublicoMunicipio();
	
	private List<AbastecimentoPublicoMunicipio> listCollector = new ArrayList<AbastecimentoPublicoMunicipio>();

	@Override
	public String viewEdit() {
		try {
			listCollector = abastecimentoBO.getMunicipios(model);
		} catch (SGIException e) {
			e.printStackTrace();
		}
		return super.viewEdit();
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.bean.BaseMB#save()
	 */
	@Override
	public String save(Boolean endConversation) {
		try {
			if (this.model == null) {
				this.model = new AbastecimentoPublico();
			}			
			abastecimentoBO.deleteMunicipios(model);		
			abastecimentoBO.save(model, getListCollector());
			
			if (!getConversation().isTransient()) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}			
		return viewDefault();
	}

	public void addRow()
	{
		validacaoUtil.assertRequired(abastecimentoMunicipio.getMunicipio(), "Município - Preenchimento Obrigatório");
		validacaoUtil.assertRequired(abastecimentoMunicipio.getPopulacaoAtendida(), "População Atendida - Preenchimento Obrigatório");
		validacaoUtil.assertRequired(abastecimentoMunicipio.getConsumo(), "Consumo - Preenchimento Obrigatório");

		if (!validacaoUtil.isValid()) return;
		
		listCollector.add(abastecimentoMunicipio);
		abastecimentoMunicipio = new AbastecimentoPublicoMunicipio();
	}
	
	public String deleteRow(AbastecimentoPublicoMunicipio abastecimentoMunicipio) {
		listCollector.remove(abastecimentoMunicipio);
		return null;
	}
	
	public AbastecimentoPublicoMunicipio getAbastecimentoMunicipio() {
		return abastecimentoMunicipio;
	}

	public void setAbastecimentoMunicipio(
			AbastecimentoPublicoMunicipio abastecimentoMunicipio) {
		this.abastecimentoMunicipio = abastecimentoMunicipio;
	}

	public List<AbastecimentoPublicoMunicipio> getListCollector() {
		return listCollector;
	}

	public void setListCollector(List<AbastecimentoPublicoMunicipio> listCollector) {
		this.listCollector = listCollector;
	}

}
	
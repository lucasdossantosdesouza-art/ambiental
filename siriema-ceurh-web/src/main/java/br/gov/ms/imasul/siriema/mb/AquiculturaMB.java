package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IAquiculturaBO;
import br.gov.ms.imasul.siriema.entity.Aquicultura;
import br.gov.ms.imasul.siriema.entity.AquiculturaCultura;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author lcmaia
 *
 */
@Named
@ConversationScoped
public class AquiculturaMB extends BaseMB<Aquicultura> {

	private static final long serialVersionUID = 1L;
	
	@EJB private IAquiculturaBO aquiculturaBO;
	
	@Inject DeclaracaoUsoMB declaracaoUsoMB;
	
	private List<AquiculturaCultura> listCollector = new ArrayList<AquiculturaCultura>();
	
	private AquiculturaCultura aquiculturaCultura = new AquiculturaCultura();
	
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
			listCollector = aquiculturaBO.getCulturas(model);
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
			handleUpload();
			if(this.model==null){
				this.model = new Aquicultura();
			}
			model = aquiculturaBO.save(model);
			aquiculturaBO.deleteCulturas(model);
			aquiculturaBO.insertCulturas(model, getListCollector());
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}		
		return viewDefault();
	}

	public void addAquiculturaCultura() {
		validacaoUtil.assertRequired(aquiculturaCultura.getCultura(), "Cultura - Preenchimento obrigatório");
		validacaoUtil.assertRequired(aquiculturaCultura.getEspecie(), "Espécie - Preenchimento obrigatório");
		validacaoUtil.assertRequired(aquiculturaCultura.getEstruturaCultivo(), "Estrutura de Cultivo - Preenchimento obrigatório");
		if (declaracaoUsoMB.getModel().getTipoPontoInterferencia().getId() != 3) {
			validacaoUtil.assertRequired(aquiculturaCultura.getTipoAtividade(),
					"Tipo de Atividade - Preenchimento obrigatório");
			validacaoUtil.assertRequired(
					aquiculturaCultura.getAreaTotalCultivo(),
					"Área Total de Cultivo (m²) - Preenchimento obrigatório");
			validacaoUtil.assertRequired(aquiculturaCultura.getProducao(),
					"Produção - Preenchimento obrigatório");
			validacaoUtil.assertRequired(
					aquiculturaCultura.getUnidadeProducao(),
					"Unidade de Medida - Preenchimento obrigatório");
		}
		if (!validacaoUtil.isValid()) return;
		
		listCollector.add(aquiculturaCultura);
		aquiculturaCultura = new AquiculturaCultura();
	}
	
	public String deleteAquiculturaCultura(AquiculturaCultura ac) {
		listCollector.remove(ac);
		return null;
	}

	/**
	 * @return the listCollector
	 */
	public List<AquiculturaCultura> getListCollector() {
		return listCollector;
	}

	/**
	 * @param listCollector the listCollector to set
	 */
	public void setListCollector(List<AquiculturaCultura> listCollector) {
		this.listCollector = listCollector;
	}

	/**
	 * @return the aquiculturaCultura
	 */
	public AquiculturaCultura getAquiculturaCultura() {
		return aquiculturaCultura;
	}

	/**
	 * @param aquiculturaCultura the aquiculturaCultura to set
	 */
	public void setAquiculturaCultura(AquiculturaCultura aquiculturaCultura) {
		this.aquiculturaCultura = aquiculturaCultura;
	}

}
	
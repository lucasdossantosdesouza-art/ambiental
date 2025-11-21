package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.TipoTratamentoEfluente;
import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IDessedentacaoAnimalBO;
import br.gov.ms.imasul.siriema.bo.ITipoEspecieBO;
import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.entity.DessedentacaoAnimal;
import br.gov.ms.imasul.siriema.entity.DessedentacaoAnimalTipoEspecie;
import br.gov.ms.imasul.siriema.entity.TipoEspecie;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author lcmaia
 * 
 */
@Named
@ConversationScoped
public class DessedentacaoAnimalMB extends BaseMB<DessedentacaoAnimal> {

	@SuppressWarnings("unused")
	private Integer somaQuantidade;
	@SuppressWarnings("unused")
	private Double somaConsumo;
	@SuppressWarnings("unused")
	private Double totalConsumoGeral;
	
	private List<TipoEspecie> tipoEspecieSourceList = new ArrayList<TipoEspecie>();
	private List<TipoEspecie> tipoEspecieTargetList = new ArrayList<TipoEspecie>();
	private DualListModel<TipoEspecie> tipoEspecieDualList = new DualListModel<TipoEspecie>();
	
	@EJB ITipoEspecieBO tipoEspecieBO;
	@EJB IDessedentacaoAnimalBO dessedentacaoAnimalBO;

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

	private static final long serialVersionUID = 1L;

	@EJB
	private IDessedentacaoAnimalBO bo;

	private List<DessedentacaoAnimalTipoEspecie> listCollector = new ArrayList<DessedentacaoAnimalTipoEspecie>();

	private DessedentacaoAnimalTipoEspecie dessedentacaoAnimalTipoEspecie = new DessedentacaoAnimalTipoEspecie();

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
		populateTipoEspecieDualList();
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
			listCollector = model.getTipoEspecies();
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
			if (!getConversation().isTransient()) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
		return viewDefault();
	}

	public String addRow() {
		validacaoUtil.assertRequired(dessedentacaoAnimalTipoEspecie.getTipoEspecie(), "Tipos de Espécies - Preenchimento obrigatório")
		.assertRequired(dessedentacaoAnimalTipoEspecie.getQuantidade(), "Quantidade - Preenchimento obrigatório")
		.assertRequired(dessedentacaoAnimalTipoEspecie.getConsumo(), "Consumo - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid())
			return null;
		if (model != null) {
			if (model.getId() == null) {
				model = bo.save(model);
			}
			bo.addTipoEspecieByDessedentacaoAnimal(model,dessedentacaoAnimalTipoEspecie);
			model.setTipoEspecies(bo.getTipoEspecies(model));
			listCollector.clear();
			listCollector.addAll(model.getTipoEspecies());
			dessedentacaoAnimalTipoEspecie = new DessedentacaoAnimalTipoEspecie();

		}
		return null;
	}

	public String deleteRow(DessedentacaoAnimalTipoEspecie object) {
		dessedentacaoAnimalBO.removeTipoEspecieByDessedentacaoAnimal(model, object);
		model.setTipoEspecies(bo.getTipoEspecies(model));
		listCollector = model.getTipoEspecies();
		return null;
	}

	/**
	 * @return the listCollector
	 */
	public List<DessedentacaoAnimalTipoEspecie> getListCollector() {
		return listCollector;
	}

	/**
	 * @param listCollector
	 *            the listCollector to set
	 */
	public void setListCollector(
			List<DessedentacaoAnimalTipoEspecie> listCollector) {
		this.listCollector = listCollector;
	}

	/**
	 * @return the infraEstruturaTipoIntervencao
	 */
	public DessedentacaoAnimalTipoEspecie getDessedentacaoAnimalTipoEspecie() {
		return dessedentacaoAnimalTipoEspecie;
	}

	/**
	 * @param infraEstruturaTipoIntervencao
	 *            the infraEstruturaTipoIntervencao to set
	 */
	public void setDessedentacaoAnimalTipoEspecie(
			DessedentacaoAnimalTipoEspecie dessedentacaoAnimalTipoEspecie) {
		this.dessedentacaoAnimalTipoEspecie = dessedentacaoAnimalTipoEspecie;
	}

	public Integer getSomaQuantidade() {
		Integer total = 0;
		for (DessedentacaoAnimalTipoEspecie obj : listCollector) {
			total += obj.getQuantidade() != null ? obj.getQuantidade(): 0;
		}
		return total;
	}

	/**
	 * @param somaQuantidade
	 *            the somaQuantidade to set
	 */
	public void setSomaQuantidade(Integer somaQuantidade) {
		this.somaQuantidade = somaQuantidade;
	}

	/**
	 * @return the totalConsumoGeral
	 */
	public Double getTotalConsumoGeral() {
		Double total = 0d;
		for (DessedentacaoAnimalTipoEspecie obj : listCollector) {
			total += obj.getTotal() != null ? obj.getTotal() : 0.0d;
		}
		return total;

	}

	/**
	 * @param totalConsumoGeral
	 *            the totalConsumoGeral to set
	 */
	public void setTotalConsumoGeral(Double totalConsumoGeral) {
		this.totalConsumoGeral = totalConsumoGeral;
	}

	/**
	 * @return the somaConsumo
	 */
	public Double getSomaConsumo() {
		Double total = 0d;
		for (DessedentacaoAnimalTipoEspecie obj : listCollector) {
			total += obj.getConsumo() != null ? obj.getConsumo(): 0;
		}
		return total;

	}

	/**
	 * @param somaConsumo
	 *            the somaConsumo to set
	 */
	public void setSomaConsumo(Double somaConsumo) {
		this.somaConsumo = somaConsumo;
	}

	public List<TipoEspecie> getTipoEspecieSourceList() {
		return tipoEspecieSourceList;
	}

	public void setTipoEspecieSourceList(List<TipoEspecie> tipoEspecieSourceList) {
		this.tipoEspecieSourceList = tipoEspecieSourceList;
	}

	public List<TipoEspecie> getTipoEspecieTargetList() {
		return tipoEspecieTargetList;
	}

	public void setTipoEspecieTargetList(List<TipoEspecie> tipoEspecieTargetList) {
		this.tipoEspecieTargetList = tipoEspecieTargetList;
	}

	public DualListModel<TipoEspecie> getTipoEspecieDualList() {
		return tipoEspecieDualList;
	}

	public void setTipoEspecieDualList(DualListModel<TipoEspecie> tipoEspecieDualList) {
		this.tipoEspecieDualList = tipoEspecieDualList;
	}
	
	@PostConstruct
	public void populateTipoEspecieDualList(){
		try {
			tipoEspecieSourceList = tipoEspecieBO.getTipoEspecie();
			tipoEspecieTargetList = dessedentacaoAnimalBO.getTipoEspecie(this.model) ;
			tipoEspecieSourceList.removeAll(tipoEspecieTargetList);
			tipoEspecieDualList = new DualListModel<TipoEspecie>(tipoEspecieSourceList,tipoEspecieTargetList);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public void saveDessedentacao(){
		List<DessedentacaoAnimalTipoEspecie> dessedentacaoAnimalTipoEspecies = buildDessedentacaoTipoEspecie(model, tipoEspecieDualList.getTarget());
		model.setTipoEspecies(dessedentacaoAnimalTipoEspecies);
		bo.save(model);
	}

	private List<DessedentacaoAnimalTipoEspecie> buildDessedentacaoTipoEspecie(DessedentacaoAnimal model, List<TipoEspecie> tipoEspecies) {
		List<DessedentacaoAnimalTipoEspecie> dessedentacaoAnimalTipoEspecies = new ArrayList<>();
		for (TipoEspecie tipo : tipoEspecies) {
			DessedentacaoAnimalTipoEspecie dessedentacaoAnimalTipoEspecie = new DessedentacaoAnimalTipoEspecie();
			dessedentacaoAnimalTipoEspecie.setDessedentacaoAnimal(model);
			dessedentacaoAnimalTipoEspecie.setTipoEspecie(tipo);
			dessedentacaoAnimalTipoEspecies.add(dessedentacaoAnimalTipoEspecie);
		}
		return dessedentacaoAnimalTipoEspecies;
	}

}

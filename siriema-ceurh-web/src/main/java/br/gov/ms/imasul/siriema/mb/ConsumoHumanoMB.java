package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IConsumoHumanoBO;
import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.entity.ConsumoHumano;
import br.gov.ms.imasul.siriema.entity.PopulacaoAtendida;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author lcmaia
 *
 */
@Named
@ConversationScoped
public class ConsumoHumanoMB extends BaseMB<ConsumoHumano> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB private IConsumoHumanoBO bo;
	
	private List<PopulacaoAtendida> listCollector = new ArrayList<PopulacaoAtendida>();
	
	private PopulacaoAtendida populacaoAtendida = new PopulacaoAtendida();
	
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
			listCollector = bo.getPopulacaoAtendidas(model);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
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
			if(model==null){
				model = new ConsumoHumano();
			}
			model = bo.save(model);
			bo.deletePopulacaoAtendidas(model);
			bo.insertPopulacaoAtendidas(model, getListCollector());
			if (!getConversation().isTransient()) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}		
		return viewDefault();
	}
	
	public String addRow() {
		validacaoUtil.assertRequired(populacaoAtendida.getQuantidadePessoas(), "População Atendida - Preenchimento obrigatório");
		validacaoUtil.assertRequired(populacaoAtendida.getConsumo(), "Consumo - Preenchimento obrigatório");
		validacaoUtil.assertRequired(mesesAno, "Meses do Ano - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return null;		
		
		for(MesesAno ma : mesesAno) {
			PopulacaoAtendida obj = new PopulacaoAtendida();
			obj.setConsumo(populacaoAtendida.getConsumo());
			obj.setQuantidadePessoas(populacaoAtendida.getQuantidadePessoas());
			obj.setMesesAno(ma);
			listCollector.add(obj);
		}

		populacaoAtendida = new PopulacaoAtendida();
		
		mesesAno.clear();
		
		return null;
	}
	
	public String deleteRow(PopulacaoAtendida object) {
		listCollector.remove(object);
		return null;
	}

	/**
	 * @return the listCollector
	 */
	public List<PopulacaoAtendida> getListCollector() {
		return listCollector;
	}

	/**
	 * @param listCollector the listCollector to set
	 */
	public void setListCollector(List<PopulacaoAtendida> listCollector) {
		this.listCollector = listCollector;
	}

	/**
	 * @return the populacaoAtendida
	 */
	public PopulacaoAtendida getPopulacaoAtendida() {
		return populacaoAtendida;
	}

	/**
	 * @param populacaoAtendida the populacaoAtendida to set
	 */
	public void setPopulacaoAtendida(PopulacaoAtendida populacaoAtendida) {
		this.populacaoAtendida = populacaoAtendida;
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
	
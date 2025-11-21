package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IMineracaoBO;
import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.Mineracao;
import br.gov.ms.imasul.siriema.entity.MineracaoSubstanciaMineral;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author lcmaia
 *
 */
@Named
@ConversationScoped
public class MineracaoMB extends BaseMB<Mineracao> {


	private static final long serialVersionUID = 1L;
	
	@EJB private IMineracaoBO bo;
	
	@Inject DeclaracaoUsoMB declaracaoUsoMB;
	
	private List<MineracaoSubstanciaMineral> listCollector = new ArrayList<MineracaoSubstanciaMineral>();
	
	private MineracaoSubstanciaMineral mineracaoSubstanciaMineral = new MineracaoSubstanciaMineral();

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
			listCollector = bo.getSubstanciaMinerais(model);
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
			if (this.model == null) {
				this.model = new Mineracao();
			}
			
			DeclaracaoUso declaracaoUso = declaracaoUsoMB.getModel();
			
			if(declaracaoUso != null && declaracaoUso.getTipoPontoInterferencia().equals(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES)){
				
				if(model.getDbo() != null && model.getDbo() < 0){
					this.facesUtil.addWarningMessage(null, "Informe o DBO com valor acima de zero");
				}
				if(model.getTemperatura() != null && model.getTemperatura() < 0){
					this.facesUtil.addWarningMessage(null, "Informe a Temperatura com valor acima de zero");
				}
				if(model.getNitrogenioAmoniacalTotal() != null && model.getNitrogenioAmoniacalTotal() < 0){
					this.facesUtil.addWarningMessage(null, "Informe o Nitrogênio Amoniacal Total com valor acima de zero");
				}
				if(model.getFosforoTotal() != null && model.getFosforoTotal() < 0){
					this.facesUtil.addWarningMessage(null, "Informe o Fósforo Total com valor acima de zero");
				}
				if(model.getMediaDbo() != null && model.getMediaDbo() < 0){
					this.facesUtil.addWarningMessage(null, "Informe a Média de DBO com valor acima de zero");
				}
				if(model.getMediaFosforoTotal() != null && model.getMediaFosforoTotal() < 0){
					this.facesUtil.addWarningMessage(null, "Informe a Média de Fósforo Total com valor acima de zero");
				}
				if(model.getMediaNitrogenioAmoniacalTotal() != null && model.getMediaNitrogenioAmoniacalTotal() < 0){
					this.facesUtil.addWarningMessage(null, "Informe a Média de Nitrogênio Amoniacal Total com valor acima de zero");
				}		
						
				bo.save(model);
				
			}else{
				bo.deleteSubstanciaMinerais(model);
				bo.save(model, getListCollector());
			}
			
			if (!getConversation().isTransient()) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}		
		return viewDefault();
	}
	
	public String addRow() {
		validacaoUtil.assertRequired(mineracaoSubstanciaMineral.getSubstanciaMineral(), "Substância Mineral - Preenchimento obrigatório");
		validacaoUtil.assertRequired(mineracaoSubstanciaMineral.getProducaoDiaria(), "Produção Diária - Preenchimento obrigatório");
		validacaoUtil.assertRequired(mineracaoSubstanciaMineral.getUnidadeProducaoDiaria(), "Unidade de Medida (Produção Diária) - Preenchimento obrigatório");
		validacaoUtil.assertRequired(mineracaoSubstanciaMineral.getProducaoDiaria(), "Produção Mensal - Preenchimento obrigatório");
		validacaoUtil.assertRequired(mineracaoSubstanciaMineral.getUnidadeProducaoDiaria(), "Unidade de Medida (Produção Mensal) - Preenchimento obrigatório");
		validacaoUtil.assertRequired(mesesAno, "Meses do Ano - Preenchimento obrigatório");
		validacaoUtil.assertRequired(mineracaoSubstanciaMineral.getConsumoAgua(), "Consumo de Água - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return null;	
		
		for(MesesAno ma : mesesAno) {
			MineracaoSubstanciaMineral obj = new MineracaoSubstanciaMineral();
			obj.setConsumoAgua(mineracaoSubstanciaMineral.getConsumoAgua());
			obj.setProducaoDiaria(mineracaoSubstanciaMineral.getProducaoDiaria());
			obj.setProducaoMensal(mineracaoSubstanciaMineral.getProducaoMensal());
			obj.setSubstanciaMineral(mineracaoSubstanciaMineral.getSubstanciaMineral());
			obj.setUnidadeProducaoDiaria(mineracaoSubstanciaMineral.getUnidadeProducaoDiaria());
			obj.setUnidadeProducaoMensal(mineracaoSubstanciaMineral.getUnidadeProducaoMensal());
			obj.setMesesAno(ma);
			listCollector.add(obj);
		}

		mineracaoSubstanciaMineral = new MineracaoSubstanciaMineral();
		
		mesesAno.clear();
		return null;
	}
	
	public String deleteRow(MineracaoSubstanciaMineral object) {
		listCollector.remove(object);
		return null;
	}

	/**
	 * @return the listCollector
	 */
	public List<MineracaoSubstanciaMineral> getListCollector() {
		return listCollector;
	}

	/**
	 * @param listCollector the listCollector to set
	 */
	public void setListCollector(List<MineracaoSubstanciaMineral> listCollector) {
		this.listCollector = listCollector;
	}

	/**
	 * @return the mineracaoSubstanciaMaterial
	 */
	public MineracaoSubstanciaMineral getMineracaoSubstanciaMaterial() {
		return mineracaoSubstanciaMineral;
	}

	/**
	 * @return the mineracaoSubstanciaMineral
	 */
	public MineracaoSubstanciaMineral getMineracaoSubstanciaMineral() {
		return mineracaoSubstanciaMineral;
	}

	/**
	 * @param mineracaoSubstanciaMaterial the mineracaoSubstanciaMaterial to set
	 */
	public void setMineracaoSubstanciaMineral(
			MineracaoSubstanciaMineral mineracaoSubstanciaMineral) {
		this.mineracaoSubstanciaMineral = mineracaoSubstanciaMineral;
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
	
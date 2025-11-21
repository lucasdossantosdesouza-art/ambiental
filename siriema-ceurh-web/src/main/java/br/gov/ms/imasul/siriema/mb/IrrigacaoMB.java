package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IIrrigacaoBO;
import br.gov.ms.imasul.siriema.bo.ISistemaIrrigacaoBO;
import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.entity.Irrigacao;
import br.gov.ms.imasul.siriema.entity.IrrigacaoCultura;
import br.gov.ms.imasul.siriema.entity.IrrigacaoSistemasIrrigacao;
import br.gov.ms.imasul.siriema.entity.SistemaIrrigacao;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author lcmaia
 *
 */
@Named
@ConversationScoped
public class IrrigacaoMB extends BaseMB<Irrigacao> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB private IIrrigacaoBO irrigacaoBO;
	
	@EJB private ISistemaIrrigacaoBO sistemaIrrigacaoBO;
	
	private List<IrrigacaoCultura> listIrrigacaoCultura = new ArrayList<>();
	
	private IrrigacaoCultura irrigacaoCultura = new IrrigacaoCultura();
	
	private List<MesesAno> mesesAno = new ArrayList<>();
	
	private SistemaIrrigacao sistemaIrrigacao = new SistemaIrrigacao();
	
	private List<SistemaIrrigacao> listSistemaIrrigacao = new ArrayList<>();
	
	private List<SistemaIrrigacao> listSistemaIrrigacaoDelecao = new ArrayList<>();
	
	private Map<SistemaIrrigacao, List<IrrigacaoCultura>> mapSistemaIrrigacao = new HashMap<>();
	
	private boolean editandoSistema = false;
	
	@Override
	public String viewNew() {
		if(getConversation().isTransient()){
			getConversation().begin();
		}
		return super.viewNew();
	}
	
	@Override
	public String viewEdit() {
		try {
			listSistemaIrrigacao = irrigacaoBO.getSistemaIrrigacoes(model);
			if(mapSistemaIrrigacao.size()>0){
				mapSistemaIrrigacao = new HashMap<>();
			}
			for(SistemaIrrigacao sistemaIrrigacao : listSistemaIrrigacao){
				mapSistemaIrrigacao.put(sistemaIrrigacao, sistemaIrrigacao.getIrrigacaoCulturas());
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return super.viewEdit();
	}
	
	public void limpaVariaveis(){
		this.listIrrigacaoCultura.clear();;
		this.irrigacaoCultura = new IrrigacaoCultura();
		this.mesesAno.clear();
		this.sistemaIrrigacao = new SistemaIrrigacao();
		this.editandoSistema = false;
		this.listSistemaIrrigacaoDelecao = new ArrayList<>();
	}
	
	@Override
	public String save(Boolean endConversation) {
		if(listSistemaIrrigacao.isEmpty()){
			facesUtil.addWarningMessage(null, "É necessário ao menos um Sitema de Irrigigação.");
			return null;
		}
		if(model == null)
			model = new Irrigacao();
		
		for(SistemaIrrigacao sistemaIrrigacao : listSistemaIrrigacaoDelecao){
			if(sistemaIrrigacao.isPersistent()){
				irrigacaoBO.deleteIrrigacaoSistemasIrrigacoes(model);
			}
		}
		
		List<IrrigacaoSistemasIrrigacao> listSave = irrigacaoBO.setupSave(this.model, mapSistemaIrrigacao);
		irrigacaoBO.save(this.model, listSave);
		
		limpaVariaveis();
		return null;
	}
	
	public void addIrrigacaoCultura() {
		validacaoUtil.assertRequired(irrigacaoCultura.getCultura(), "Cultura - Preenchimento obrigatório");
		validacaoUtil.assertRequired(irrigacaoCultura.getInicioPlantio(), "Início do Plantio - Preenchimento obrigatório");
		validacaoUtil.assertRequired(mesesAno, "Meses do Ano - Preenchimento obrigatório");
		validacaoUtil.assertRequired(irrigacaoCultura.getAreaIrrigada(), "Área Irrigada (ha) da Cultura - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return;	
		
		for(MesesAno ma : mesesAno) {
			IrrigacaoCultura obj = new IrrigacaoCultura();
			obj.setAreaIrrigada(irrigacaoCultura.getAreaIrrigada());
			obj.setCultura(irrigacaoCultura.getCultura());
			obj.setMesesAno(ma);
			obj.setInicioPlantio(irrigacaoCultura.getInicioPlantio());
			obj.setSistemaIrrigacao(sistemaIrrigacao);
			listIrrigacaoCultura.add(obj);
		}
		irrigacaoCultura = new IrrigacaoCultura();
		mesesAno.clear();
	}
	
	public String deleteIrrigacaoCultura(IrrigacaoCultura ic) {
		listIrrigacaoCultura.remove(ic);
		return null;
	}
	
	public void addSistema() {
		validacaoUtil.assertRequired(sistemaIrrigacao.getMetodoIrrigacao(), "Tipo de sistema de irrigação - Preenchimento obrigatório");
		validacaoUtil.assertRequired(sistemaIrrigacao.getReusoAgua(), "Reuso da Água - Preenchimento obrigatório");
		if(listIrrigacaoCultura.isEmpty()){
			facesUtil.addErrorMessage(null, "Ao menos uma Cultura Irrigada deve ser informada.");
		}
		
		if (!validacaoUtil.isValid()) return;
		
		if(!editandoSistema)
			listSistemaIrrigacao.add(sistemaIrrigacao);
		
		List<IrrigacaoCultura> listIrrigacaoCulturaADD = new ArrayList<>(listIrrigacaoCultura);
		if(mapSistemaIrrigacao.containsKey(sistemaIrrigacao)){
			mapSistemaIrrigacao.get(sistemaIrrigacao).clear();
			mapSistemaIrrigacao.get(sistemaIrrigacao).addAll(listIrrigacaoCulturaADD);
		} else {
			mapSistemaIrrigacao.put(sistemaIrrigacao, listIrrigacaoCulturaADD);
		}
		
		limpaVariaveis();
	}
	
	public void deleteSistema(SistemaIrrigacao si) {
		listSistemaIrrigacao.remove(si);
		listSistemaIrrigacaoDelecao.add(si);
		mapSistemaIrrigacao.remove(si);
	}
	
	public void editarSistema(SistemaIrrigacao si){
		this.sistemaIrrigacao = si;
		this.listIrrigacaoCultura = new ArrayList<>(mapSistemaIrrigacao.get(si));
		this.editandoSistema = true;
	}

	public List<IrrigacaoCultura> getListIrrigacaoCultura() {
		return listIrrigacaoCultura;
	}


	public void setListIrrigacaoCultura(List<IrrigacaoCultura> listIrrigacaoCultura) {
		this.listIrrigacaoCultura = listIrrigacaoCultura;
	}


	public IrrigacaoCultura getIrrigacaoCultura() {
		return irrigacaoCultura;
	}


	public void setIrrigacaoCultura(IrrigacaoCultura irrigacaoCultura) {
		this.irrigacaoCultura = irrigacaoCultura;
	}


	public List<MesesAno> getMesesAno() {
		return mesesAno;
	}


	public void setMesesAno(List<MesesAno> mesesAno) {
		this.mesesAno = mesesAno;
	}


	public List<SistemaIrrigacao> getListSistemaIrrigacao() {
		return listSistemaIrrigacao;
	}


	public void setListSistemaIrrigacao(List<SistemaIrrigacao> listSistemaIrrigacao) {
		this.listSistemaIrrigacao = listSistemaIrrigacao;
	}

	public SistemaIrrigacao getSistemaIrrigacao() {
		if(sistemaIrrigacao == null)
			sistemaIrrigacao = new SistemaIrrigacao();
		return sistemaIrrigacao;
	}

	public void setSistemaIrrigacao(SistemaIrrigacao sistemaIrrigacao) {
		this.sistemaIrrigacao = sistemaIrrigacao;
	}

	public Map<SistemaIrrigacao, List<IrrigacaoCultura>> getMapSistemaIrrigacao() {
		return mapSistemaIrrigacao;
	}
	
	public List<IrrigacaoCultura> getIrrigacaoCulturaBySistema(SistemaIrrigacao sistema){
		return mapSistemaIrrigacao.get(sistema);
	}
}
	

package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.SelectEvent;
import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IConfiguracaoOutorgaPontoBO;
import br.gov.ms.imasul.siriema.bo.IDependenciaTipoProcessoOutorgaBO;
import br.gov.ms.imasul.siriema.bo.ITipoProcessoOutorgaBO;
import br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.CondicionanteGeralOutorga;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoOutorgaPonto;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoPontoFinalidade;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoUsoOutorga;
import br.gov.ms.imasul.siriema.entity.DependenciaTipoProcessoOutorga;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.GrupoPontoOutorga;
import br.gov.ms.imasul.siriema.entity.ItemPontoOutorga;
import br.gov.ms.imasul.siriema.entity.OutorgaPontoDocumento;
import br.gov.ms.imasul.siriema.entity.PontoFinalidadeDocumento;
import br.gov.ms.imasul.siriema.entity.TipoProcessoCondicionanteGeralOutorga;
import br.gov.ms.imasul.siriema.entity.TipoProcessoOutorga;
import br.gov.ms.imasul.siriema.entity.TipoProcessoOutorgaDocumento;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;


/**
 * 
 */
@Named
@ConversationScoped
public class TipoProcessoOutorgaMB extends BaseMB<TipoProcessoOutorga> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB ITipoProcessoOutorgaBO tipoProcessoOutorgaBO;
	@EJB IConfiguracaoOutorgaPontoBO configuracaoOutorgaPontoBO;
	@EJB IDependenciaTipoProcessoOutorgaBO dependenciaTipoProcessoOutorgaBO;
	
	@Inject TipoFinalidadeUsoMB tipoFinalidadeUsoMB;
	
	private List<TipoPontoInterferencia> listTipoPontoInterferencias = new ArrayList<>();
	
	private DualListModel<TipoFinalidadeUso> tipoFinalidadeUsoDualList = new DualListModel<>();
	private List<TipoFinalidadeUso> tipoFinalidadeUsoSourceList = new ArrayList<>();
	private List<TipoFinalidadeUso> tipoFinalidadeUsoTargetList = new ArrayList<>();
	
	private ConfiguracaoOutorgaPonto configuracaoOutorgaPonto = new ConfiguracaoOutorgaPonto();
	private ConfiguracaoOutorgaPonto configuracaoOutorgaPontoAnterior = new ConfiguracaoOutorgaPonto();
	private List<ConfiguracaoPontoFinalidade> listConfiguracaoPontoFinalidade = new ArrayList<>();
	private List<ConfiguracaoOutorgaPonto> listConfiguracaoOutorgaPontos = new ArrayList<ConfiguracaoOutorgaPonto>();
	private ConfiguracaoUsoOutorga configuracaoUsoOutorga = new ConfiguracaoUsoOutorga();
	private List<ConfiguracaoUsoOutorga> listConfiguracaoUsoOutorga = new ArrayList<ConfiguracaoUsoOutorga>();
	private boolean atualizarConfiguracaoOutorgaPonto = false;
	
	private TipoProcessoOutorgaDocumento tipoProcessoOutorgaDocumento = new TipoProcessoOutorgaDocumento();
	private List<TipoProcessoOutorgaDocumento> listTipoProcessoOutorgaDocumento = new ArrayList<TipoProcessoOutorgaDocumento>();

	private List<GrupoPontoOutorga> listGrupoPontoOutorga = new ArrayList<>();
	private List<ItemPontoOutorga> listItemPontoOutorga = new ArrayList<>();
	private DualListModel<TipoPontoInterferencia> tipoPontoInterferenciaDualListModel = new DualListModel<>(); 
	private List<TipoPontoInterferencia> tipoPontoInterferenciaSourceList = new ArrayList<>();
	private List<TipoPontoInterferencia> tipoPontoInterferenciaTargetList = new ArrayList<>();
	
	private GrupoPontoOutorga grupoPontoOutorga = new GrupoPontoOutorga();
	private boolean atualizarGrupoPonto = false;
	
	private TipoPontoInterferencia tipoPontoInterferenciaOutorgaPontoDocumento;
	private OutorgaPontoDocumento outorgaPontoDocumento = new OutorgaPontoDocumento();
	private List<OutorgaPontoDocumento> listOutorgaPontoDocumento = new ArrayList<OutorgaPontoDocumento>();
	private List<ConfiguracaoOutorgaPonto> listDocumentoConfiguracaoOutorgaPonto = new ArrayList<ConfiguracaoOutorgaPonto>();
	private Boolean atualizarOutorgaPontoDocumento = false;
	private TipoPontoInterferencia tipoPontoInterferenciaAnterior;
	
	private ConfiguracaoOutorgaPonto configuracaoOutorgaPontoSelected = new ConfiguracaoOutorgaPonto();
	
	private Documento documentoSelected = new Documento();
	private TipoPontoInterferencia tipoPontoInterferenciaSelected;
	private TipoFinalidadeUso tipoFinalidadeUsoSelected;
	private TipoProcessoOutorga tipoProcessoOutorgaSelected = new TipoProcessoOutorga();
	
	private PontoFinalidadeDocumento pontoFinalidadeDocumento = new PontoFinalidadeDocumento();
	private List<PontoFinalidadeDocumento> listPontoFinalidadeDocumento = new ArrayList<PontoFinalidadeDocumento>();
	private List<ConfiguracaoPontoFinalidade> listDocumentoConfiguracaoPontoFinalidade = new ArrayList<ConfiguracaoPontoFinalidade>();
	private ConfiguracaoPontoFinalidade configuracaoPontoFinalidadeAnterior = new ConfiguracaoPontoFinalidade();

	private TipoPontoInterferencia tipoPontoInterferenciaFinalidadeDocumento;
	private TipoFinalidadeUso tipoFinalidadeUsoDocumento;
	private List<TipoFinalidadeUso> listFinalidadeUsoFiltrada = new ArrayList<TipoFinalidadeUso>();
	
	private DependenciaTipoProcessoOutorga dependenciaTipoProcessoOutorga = new DependenciaTipoProcessoOutorga();
	private List<DependenciaTipoProcessoOutorga> listDependenciaTipoProcessoOutorga = new ArrayList<DependenciaTipoProcessoOutorga>();
	
	private boolean atualizarConfiguracaoCusto = false;
	
	private boolean possuiPrazoCumprimento = false;
	
	private Boolean atualizarFinalidadeDocumento = false;
	
	private Boolean editingConfiguracaoOutorgaPonto;
	
	private TipoProcessoCondicionanteGeralOutorga tipoProcessoCondicionanteGeralOutorga = new TipoProcessoCondicionanteGeralOutorga();
	private List<TipoProcessoCondicionanteGeralOutorga> listTipoProcessoCondicionanteGeralOutorga = new ArrayList<TipoProcessoCondicionanteGeralOutorga>();
	private Map<TipoProcessoCondicionanteGeralOutorga, List<TipoProcessoCondicionanteGeralOutorga>> mapTipoProcessoCondicionanteGeralOutorga = new HashMap<TipoProcessoCondicionanteGeralOutorga, List<TipoProcessoCondicionanteGeralOutorga>>();
	private TipoProcessoCondicionanteGeralOutorga tipoProcessoCondicionanteGeralOutorgaDelete = new TipoProcessoCondicionanteGeralOutorga();
	private TipoPontoInterferencia tipoPontoSearchCondicionante;
	private TipoFinalidadeUso tipoFinalidadeSearchCondicionante;
	private String messageDeleteCondicionante;
	
	private List<String> listTipoProcessoCondicionanteGeralOutorgaToReorder = new ArrayList<String>();
	private Boolean researchingCondicionantes;

	@Override
	public String viewEdit() {
		try {

			if (model == null) {
				this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
				return null;
			}

			this.setResearchingCondicionantes(false);
			this.listConfiguracaoUsoOutorga = tipoProcessoOutorgaBO.getConfiguracaoUsoOutorgas(model);
			this.listTipoProcessoOutorgaDocumento = tipoProcessoOutorgaBO.getTipoProcessoOutorgaDocumentos(model);
			this.listConfiguracaoOutorgaPontos = tipoProcessoOutorgaBO.getConfiguracaoOutorgaPontos(model);
			this.listGrupoPontoOutorga = tipoProcessoOutorgaBO.getGrupoPontoOutorgas(model);
			this.listDependenciaTipoProcessoOutorga = tipoProcessoOutorgaBO.getDependenciasTipoProcessoOutorga(model);
			this.listTipoProcessoCondicionanteGeralOutorga = tipoProcessoOutorgaBO.getTipoProcessoCondicionanteGeralOutorgas(model);
			orderListTipoProcessoOutorgaCondicionanteGeral();
			this.geraMapTipoProcessoCondicionanteGeralOutorga(this.listTipoProcessoCondicionanteGeralOutorga);
			viewOrderTipoProcessoCondicionantes();
			saveOrderedTipoProcessoCondicionantes();
			if(model.getPrazoCumprimento()!=null){
				setPossuiPrazoCumprimento(true);
			}
			
			listConfiguracaoPontoFinalidade.clear();
			
			for(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto: listConfiguracaoOutorgaPontos){
				if (configuracaoOutorgaPonto != null) {
					listConfiguracaoPontoFinalidade.addAll(configuracaoOutorgaPonto.getConfiguracaoPontoFinalidades());
				}
			}
			
		} catch (SGIException e) {
			e.printStackTrace();
		}
		return super.viewEdit();
	}

	public void addConfiguracaoUso(){
		validacaoUtil
			.assertRequired(configuracaoUsoOutorga.getUsaAgua(),
					"Usuário já faz uso de água? - Preenchimento obrigatório")
			.assertRequired(configuracaoUsoOutorga.getPossuiLicencaAutorizacaoParaUsoDeAgua(),
					"Usuário possui Licença/Autorização para o uso de água? - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return;
		
		for(ConfiguracaoUsoOutorga configuracao : this.listConfiguracaoUsoOutorga){
			if(configuracao.getUsaAgua()
					.equals(this.configuracaoUsoOutorga.getUsaAgua()) 
					&& configuracao.getPossuiLicencaAutorizacaoParaUsoDeAgua()
						.equals(this.configuracaoUsoOutorga.getPossuiLicencaAutorizacaoParaUsoDeAgua())) {
					this.facesUtil.addWarningMessage(null,"Essa Configuração de Uso ja foi adicionada.");
					return;
			}
		}
		
		configuracaoUsoOutorga.setTipoProcessoOutorga(this.model);
		listConfiguracaoUsoOutorga.add(this.configuracaoUsoOutorga);
		configuracaoUsoOutorga = new ConfiguracaoUsoOutorga();
	}
	
	public void deleteConfiguracaoUso(ConfiguracaoUsoOutorga configuracao){
		this.listConfiguracaoUsoOutorga.remove(configuracao);
	}
	
	public void addDependencia(){
		validacaoUtil
			.assertRequired(this.dependenciaTipoProcessoOutorga.getTipoProcessoOutorgaDependente(),
					"Tipo de Processo de Outorga - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return;
		
		if(this.listDependenciaTipoProcessoOutorga.contains(this.dependenciaTipoProcessoOutorga)) {
			this.facesUtil.addErrorMessage(null,"Esse Tipo de Processo Outorga ja foi adicionado.");
			return;
		}
		
		this.listDependenciaTipoProcessoOutorga.add(this.dependenciaTipoProcessoOutorga);
		this.dependenciaTipoProcessoOutorga = new DependenciaTipoProcessoOutorga();
	}
	
	public void deleteDependencia(DependenciaTipoProcessoOutorga dependencia){
		this.listDependenciaTipoProcessoOutorga.remove(dependencia);
	}
	
	public void addDocumentoTipoProcesso(){
		validacaoUtil
		.assertRequired(tipoProcessoOutorgaDocumento.getDocumento(),
				"Documento de Tipo de processo - Preenchimento obrigatório")
		.assertRequired(tipoProcessoOutorgaDocumento.getObrigatorio(),
				"Documento é obrigatório? - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return;
		
		for(TipoProcessoOutorgaDocumento documento : listTipoProcessoOutorgaDocumento){
			if(documento.getDocumento().equals(this.tipoProcessoOutorgaDocumento.getDocumento())){
				this.facesUtil.addErrorMessage(null, "Documento ja foi adicionado.");
				return;
			}
		}
		
		tipoProcessoOutorgaDocumento.setTipoProcessoOutorga(this.model);
		listTipoProcessoOutorgaDocumento.add(this.tipoProcessoOutorgaDocumento);
		tipoProcessoOutorgaDocumento = new TipoProcessoOutorgaDocumento();
	}
	
	public void deleteDocumentoTipoProcesso(TipoProcessoOutorgaDocumento documento){
		this.listTipoProcessoOutorgaDocumento.remove(documento);
	}
	
	public DualListModel<TipoFinalidadeUso> getTipoFinalidadeUsoDualList() {
		return tipoFinalidadeUsoDualList;
	}
	
	public void populateTipoFinalidadeUsoDualList(){
		if (configuracaoOutorgaPonto.getTipoPontoInterferencia().equals(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES)) {
			this.tipoFinalidadeUsoSourceList = new ArrayList<>(tipoFinalidadeUsoMB.getTiposFinalidadeUsoToLancamento()); 
		}else {
			this.tipoFinalidadeUsoSourceList = new ArrayList<>(
					Arrays.asList(TipoFinalidadeUso.values()));	
		}
		
	this.tipoFinalidadeUsoSourceList.removeAll(this.tipoFinalidadeUsoTargetList);
	this.tipoFinalidadeUsoDualList.setSource(tipoFinalidadeUsoSourceList);
	}
	
	public List<ConfiguracaoOutorgaPonto> getDocumentoConfiguracaoOutorgaPonto(){
		listDocumentoConfiguracaoOutorgaPonto.clear();
		for(ConfiguracaoOutorgaPonto configuracao : this.listConfiguracaoOutorgaPontos){
			if(!configuracao.getOutorgaPontoDocumentos().isEmpty()){
				listDocumentoConfiguracaoOutorgaPonto.add(configuracao);
			}
		}
		return listDocumentoConfiguracaoOutorgaPonto;
	}
	
	public void addDocumentoPontoInterferencia(){
		validacaoUtil
		.assertRequired(this.outorgaPontoDocumento.getDocumento(),
				"Documento de Ponto de Interferência - Preenchimento obrigatório")
		.assertRequired(this.outorgaPontoDocumento.getObrigatorio(),
				"Documento é obrigatório? - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return;
		
		for(OutorgaPontoDocumento documento : listOutorgaPontoDocumento){
			if(documento.getDocumento().equals(this.outorgaPontoDocumento.getDocumento())){
				this.facesUtil.addErrorMessage(null, "Documento ja foi adicionado.");
				return;
			}
		}
		
		this.listOutorgaPontoDocumento.add(outorgaPontoDocumento);
		this.outorgaPontoDocumento = new OutorgaPontoDocumento();
	}
	
	public void deleteDocumentoPontoInterferencia(OutorgaPontoDocumento documento){
		this.listOutorgaPontoDocumento.remove(documento);
	}
	
	public void addDocumentoConfiguracaoOutorgaPonto(){
		
		validacaoUtil
		.assertRequired(this.tipoPontoInterferenciaOutorgaPontoDocumento,
				"Selecione um Tipo Ponto Interferência - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return;
		
		if(this.listOutorgaPontoDocumento.isEmpty()){
			this.facesUtil.addErrorMessage(null, "Adicione ao menos um documento para o Tipo Ponto Interferência");
			return;
		}
		
		if(atualizarOutorgaPontoDocumento == false){
			List<ConfiguracaoOutorgaPonto> listaConfiguracoesPontoAdicionadas = new ArrayList<ConfiguracaoOutorgaPonto>();
			listaConfiguracoesPontoAdicionadas = getDocumentoConfiguracaoOutorgaPonto();
			
			for(ConfiguracaoOutorgaPonto configuracao : listaConfiguracoesPontoAdicionadas){
				if(tipoPontoInterferenciaOutorgaPontoDocumento.equals(configuracao.getTipoPontoInterferencia())){
					this.facesUtil.addErrorMessage(null, "Tipo de Ponto de Interfência já cadastrado");
					return;
				}
			}
		}
		
		ConfiguracaoOutorgaPonto configuracaoOutorga = new ConfiguracaoOutorgaPonto();
		
		for(ConfiguracaoOutorgaPonto configuracao : this.listConfiguracaoOutorgaPontos){
			if(this.tipoPontoInterferenciaOutorgaPontoDocumento.equals(configuracao.getTipoPontoInterferencia())){
				configuracaoOutorga = configuracao;
			}
		}
		
		if(configuracaoOutorgaPontoAnterior != null) {
			if(!configuracaoOutorga.getTipoPontoInterferencia().equals(configuracaoOutorgaPontoAnterior.getTipoPontoInterferencia())){
				this.configuracaoOutorgaPontoAnterior.getOutorgaPontoDocumentos().clear();
				this.configuracaoOutorgaPontoAnterior = new ConfiguracaoOutorgaPonto();
			}
		}
		
		for(OutorgaPontoDocumento documento : this.listOutorgaPontoDocumento){
			documento.setConfiguracaoOutorgaPonto(configuracaoOutorga);
		}
		
		configuracaoOutorga.getOutorgaPontoDocumentos().clear();
		configuracaoOutorga.getOutorgaPontoDocumentos().addAll(listOutorgaPontoDocumento);
		resetDocumentoConfiguracaoOutorgaPonto();
	}
	
	public void atualizarDocumentoConfiguracaoOutorgaPonto(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto){
		this.atualizarOutorgaPontoDocumento = true;
		this.configuracaoOutorgaPontoAnterior = configuracaoOutorgaPonto;
		
		this.listOutorgaPontoDocumento.clear();
		this.listOutorgaPontoDocumento.addAll(configuracaoOutorgaPonto.getOutorgaPontoDocumentos());
		this.tipoPontoInterferenciaOutorgaPontoDocumento = configuracaoOutorgaPonto.getTipoPontoInterferencia();
	}
	
	public void resetDocumentoConfiguracaoOutorgaPonto(){
		this.listOutorgaPontoDocumento = new ArrayList<OutorgaPontoDocumento>();
		this.tipoPontoInterferenciaOutorgaPontoDocumento = null;
		this.atualizarOutorgaPontoDocumento = false;
		this.configuracaoOutorgaPontoAnterior = null;
	}
	
	public void deleteDocumentoConfiguracaoOutorgaPonto(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto){
		configuracaoOutorgaPonto.getOutorgaPontoDocumentos().clear();
	}
	
	public void populaTipoFinalidadeDocumentoOutorga(){
		ConfiguracaoOutorgaPonto configuracaoOutorga = new ConfiguracaoOutorgaPonto();
		this.listFinalidadeUsoFiltrada = new ArrayList<TipoFinalidadeUso>();
		
		for(ConfiguracaoOutorgaPonto configuracao : this.listConfiguracaoOutorgaPontos){
			if(this.tipoPontoInterferenciaFinalidadeDocumento.equals(configuracao.getTipoPontoInterferencia())){
				configuracaoOutorga = configuracao;
			}
		}
		this.listFinalidadeUsoFiltrada.addAll(this.copyListTipoFinalidadeUsoFromConfiguracaoOutorgaPonto(configuracaoOutorga));
	}
	
	public void addPontoFinalidadeDocumento(){
		validacaoUtil
		.assertRequired(this.pontoFinalidadeDocumento.getDocumento(),
				"Documento de Finalidade de uso - Preenchimento obrigatório")
		.assertRequired(this.pontoFinalidadeDocumento.getObrigatorio(),
				"Documento é obrigatório? - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return;
		
		for(PontoFinalidadeDocumento documento : listPontoFinalidadeDocumento){
			if(documento.getDocumento().equals(this.pontoFinalidadeDocumento.getDocumento())){
				this.facesUtil.addErrorMessage(null, "Documento ja foi adicionado.");
				return;
			}
		}
		
		this.listPontoFinalidadeDocumento.add(pontoFinalidadeDocumento);
		this.pontoFinalidadeDocumento = new PontoFinalidadeDocumento();
	}
	
	public void deletePontoFinalidadeDocumento(PontoFinalidadeDocumento documento){
		this.listPontoFinalidadeDocumento.remove(documento);
	}
	
	public void resetDocumentoConfiguracaoOutorgaFinalidade(){
		this.listPontoFinalidadeDocumento = new ArrayList<PontoFinalidadeDocumento>();
		this.tipoPontoInterferenciaFinalidadeDocumento = null;
		this.tipoFinalidadeUsoDocumento = null;
		this.atualizarFinalidadeDocumento = false;
		this.configuracaoPontoFinalidadeAnterior = null;
	}
	
	public void deleteDocumentoConfiguracaoOutorgaFinalidade(ConfiguracaoPontoFinalidade configuracaoFinalidade){
		configuracaoFinalidade.getPontoFinalidadeDocumentos().clear();
	}
	
	public void atualizarDocumentoConfiguracaoOutorgaFinalidade(ConfiguracaoPontoFinalidade configuracaoFinalidade){
		this.atualizarFinalidadeDocumento = true;
		this.configuracaoPontoFinalidadeAnterior = configuracaoFinalidade;
		
		this.listPontoFinalidadeDocumento.clear();
		this.listPontoFinalidadeDocumento.addAll(configuracaoFinalidade.getPontoFinalidadeDocumentos());
		this.tipoPontoInterferenciaFinalidadeDocumento = configuracaoFinalidade.getConfiguracaoOutorgaPonto().getTipoPontoInterferencia();
		populaTipoFinalidadeDocumentoOutorga();
		this.tipoFinalidadeUsoDocumento = configuracaoFinalidade.getTipoFinalidadeUso();
	}
	
	public void addDocumentoConfiguracaoOutorgaFinalidade(){
		
		validacaoUtil
		.assertRequired(this.tipoPontoInterferenciaFinalidadeDocumento,
				"Selecione um Tipo Ponto Interferência - Preenchimento obrigatório")
		.assertRequired(this.tipoFinalidadeUsoDocumento,
				"Selecione uma Finalidade de Uso - Preenchimento obrigatório")
		.assertRequired(this.listPontoFinalidadeDocumento, 
				"Adicione ao menos um documento para a Finalidade de Uso");
		
		if (!validacaoUtil.isValid()) return;
		
		if(atualizarFinalidadeDocumento == false){
			List<ConfiguracaoPontoFinalidade> listConfiguracoesAdicionadas = new ArrayList<ConfiguracaoPontoFinalidade>();
			listConfiguracoesAdicionadas = getDocumentoConfiguracaoPontoFinalidade();
			
			for(ConfiguracaoPontoFinalidade configuracao : listConfiguracoesAdicionadas){
				if(tipoPontoInterferenciaFinalidadeDocumento.equals(configuracao.getConfiguracaoOutorgaPonto().getTipoPontoInterferencia())
						&& tipoFinalidadeUsoDocumento.equals(configuracao.getTipoFinalidadeUso())){
					this.facesUtil.addErrorMessage(null, "Tipo de Ponto de Interfência e Finalidade de Uso já cadastrados");
					return;
				}
			}
		}
		
		ConfiguracaoOutorgaPonto configuracaoPonto = new ConfiguracaoOutorgaPonto();
		ConfiguracaoPontoFinalidade configuracaoFinalidade = new ConfiguracaoPontoFinalidade();
		
		for(ConfiguracaoOutorgaPonto configuracao : this.listConfiguracaoOutorgaPontos){
			if(this.tipoPontoInterferenciaFinalidadeDocumento.equals(configuracao.getTipoPontoInterferencia())){
				configuracaoPonto = configuracao;
			}
		}
		
		for(ConfiguracaoPontoFinalidade configuracao : this.listConfiguracaoPontoFinalidade){
			if(this.tipoFinalidadeUsoDocumento.equals(configuracao.getTipoFinalidadeUso()) 
					&& configuracao.getConfiguracaoOutorgaPonto() == configuracaoPonto){
				configuracaoFinalidade = configuracao;
			}
		}
		
		if(this.configuracaoPontoFinalidadeAnterior != null){
			this.configuracaoPontoFinalidadeAnterior.getPontoFinalidadeDocumentos().clear();
			this.configuracaoPontoFinalidadeAnterior = new ConfiguracaoPontoFinalidade();
		}
		
		for(PontoFinalidadeDocumento documento : this.listPontoFinalidadeDocumento){
			documento.setConfiguracaoPontoFinalidade(configuracaoFinalidade);
		}
		
		getDocumentoConfiguracaoPontoFinalidade();
		
		configuracaoFinalidade.getPontoFinalidadeDocumentos().clear();
		configuracaoFinalidade.getPontoFinalidadeDocumentos().addAll(listPontoFinalidadeDocumento);
		this.listPontoFinalidadeDocumento = new ArrayList<PontoFinalidadeDocumento>();
		this.tipoFinalidadeUsoDocumento = null;
		this.tipoPontoInterferenciaFinalidadeDocumento = null;
		this.atualizarFinalidadeDocumento = false;
	}
	
	public List<ConfiguracaoPontoFinalidade> getDocumentoConfiguracaoPontoFinalidade(){
		listDocumentoConfiguracaoPontoFinalidade.clear();
		
		for(ConfiguracaoPontoFinalidade configuracao : this.listConfiguracaoPontoFinalidade){
			if(!configuracao.getPontoFinalidadeDocumentos().isEmpty()){
				listDocumentoConfiguracaoPontoFinalidade.add(configuracao);
			}
		}
		
		return listDocumentoConfiguracaoPontoFinalidade;
	}
	
	/*
	public List<ConfiguracaoPontoFinalidade> getDocumentoConfiguracaoPontoFinalidade(){
		listDocumentoConfiguracaoPontoFinalidade.clear();
		
		for (ConfiguracaoOutorgaPonto cop : listConfiguracaoOutorgaPontos) {
			for(ConfiguracaoPontoFinalidade configuracao : cop.getConfiguracaoPontoFinalidades()){
				if(!configuracao.getPontoFinalidadeDocumentos().isEmpty()){
					listDocumentoConfiguracaoPontoFinalidade.add(configuracao);
				}
			}
		}
		System.out.println("Tamanho da lista de conf ponto finalidade: " +  listDocumentoConfiguracaoPontoFinalidade.size());
		return listDocumentoConfiguracaoPontoFinalidade;
	}*/

	public void setTipoFinalidadeUsoDualList(
			DualListModel<TipoFinalidadeUso> tipoFinalidadeUsoDualList) {
		this.tipoFinalidadeUsoDualList = tipoFinalidadeUsoDualList;
	}
	
	public ConfiguracaoOutorgaPonto getConfiguracaoOutorgaPonto() {
		return configuracaoOutorgaPonto;
	}

	public void setConfiguracaoOutorgaPonto(
			ConfiguracaoOutorgaPonto configuracaoOutorgaPonto) {
		this.configuracaoOutorgaPonto = configuracaoOutorgaPonto;
	}

	public List<ConfiguracaoOutorgaPonto> getListConfiguracaoOutorgaPontos() {
		return listConfiguracaoOutorgaPontos;
	}

	public void setListConfiguracaoOutorgaPontos(
			List<ConfiguracaoOutorgaPonto> listConfiguracaoOutorgaPontos) {
		this.listConfiguracaoOutorgaPontos = listConfiguracaoOutorgaPontos;
	}

	public boolean isAtualizarConfiguracaoFinalidadeUso() {
		return atualizarConfiguracaoOutorgaPonto;
	}

	public void setAtualizarConfiguracaoFinalidadeUso(boolean atualizar) {
		this.atualizarConfiguracaoOutorgaPonto = atualizar;
	}
	
	public ConfiguracaoUsoOutorga getConfiguracaoUsoOutorga() {
		return configuracaoUsoOutorga;
	}

	public void setConfiguracaoUsoOutorga(
			ConfiguracaoUsoOutorga configuracaoUsoOutorga) {
		this.configuracaoUsoOutorga = configuracaoUsoOutorga;
	}

	public List<ConfiguracaoUsoOutorga> getListConfiguracaoUsoOutorga() {
		return listConfiguracaoUsoOutorga;
	}

	public void setListConfiguracaoUsoOutorga(
			List<ConfiguracaoUsoOutorga> listConfiguracaoUsoOutorga) {
		this.listConfiguracaoUsoOutorga = listConfiguracaoUsoOutorga;
	}

	
	public List<GrupoPontoOutorga> getListGrupoPontoOutorga() {
		return listGrupoPontoOutorga;
	}

	public void setListGrupoPontoOutorga(List<GrupoPontoOutorga> listGrupoPontoOutorga) {
		this.listGrupoPontoOutorga = listGrupoPontoOutorga;
	}

	public List<ItemPontoOutorga> getListItemPontoOutorga() {
		return listItemPontoOutorga;
	}

	public void setListItemPontoOutorga(List<ItemPontoOutorga> listItemPontoOutorga) {
		this.listItemPontoOutorga = listItemPontoOutorga;
	}

	public DualListModel<TipoPontoInterferencia> getTipoPontoInterferenciaDualListModel() {
		this.tipoPontoInterferenciaSourceList = new ArrayList<>();
		for(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto: listConfiguracaoOutorgaPontos){
			if(!this.tipoPontoInterferenciaSourceList.contains(configuracaoOutorgaPonto.getTipoPontoInterferencia())){
				this.tipoPontoInterferenciaSourceList.add(configuracaoOutorgaPonto.getTipoPontoInterferencia());
			}
		}
		this.tipoPontoInterferenciaSourceList.removeAll(this.tipoPontoInterferenciaTargetList);
		tipoPontoInterferenciaDualListModel.setSource(this.tipoPontoInterferenciaSourceList);
		return tipoPontoInterferenciaDualListModel;
	}

	public void setTipoPontoInterferenciaDualListModel(
			DualListModel<TipoPontoInterferencia> tipoPontoInterferenciaDualListModel) {
		this.tipoPontoInterferenciaDualListModel = tipoPontoInterferenciaDualListModel;
	}

	public List<TipoPontoInterferencia> getTipoPontoInterferenciaSourceList() {
		return tipoPontoInterferenciaSourceList;
	}

	public void setTipoPontoInterferenciaSourceList(
			List<TipoPontoInterferencia> tipoPontoInterferenciaSourceList) {
		this.tipoPontoInterferenciaSourceList = tipoPontoInterferenciaSourceList;
	}

	public List<TipoPontoInterferencia> getTipoPontoInterferenciaTargetList() {
		return tipoPontoInterferenciaTargetList;
	}

	public void setTipoPontoInterferenciaTargetList(
			List<TipoPontoInterferencia> tipoPontoInterferenciaTargetList) {
		this.tipoPontoInterferenciaTargetList = tipoPontoInterferenciaTargetList;
	}

	public boolean isAtualizarGrupoPonto() {
		return atualizarGrupoPonto;
	}

	public void setAtualizarGrupoPonto(boolean atualizarGrupoPonto) {
		this.atualizarGrupoPonto = atualizarGrupoPonto;
	}

	public GrupoPontoOutorga getGrupoPontoOutorga() {
		return grupoPontoOutorga;
	}

	public void setGrupoPontoOutorga(GrupoPontoOutorga grupoPontoOutorga) {
		this.grupoPontoOutorga = grupoPontoOutorga;
	}

	public List<TipoPontoInterferencia> getListTipoPontoInterferencias() {
		listTipoPontoInterferencias = new ArrayList<>(Arrays.asList(TipoPontoInterferencia.values()));
		listTipoPontoInterferencias.remove(TipoPontoInterferencia.OUTROSUSOS);
		return listTipoPontoInterferencias;
	}

	public void setListTipoPontoInterferencias(
			List<TipoPontoInterferencia> listTipoPontoInterferencias) {
		this.listTipoPontoInterferencias = listTipoPontoInterferencias;
	}

	public void addConfiguracaoOutorgaPonto(){
		editingConfiguracaoOutorgaPonto = false;
		validacaoUtil.assertRequired(this.getConfiguracaoOutorgaPonto().getTipoPontoInterferencia(), "Ponto de Interferência - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(this.tipoFinalidadeUsoDualList.getTarget(), "Finalidade de Uso - Preenchimento Obrigatório.");
		
		if(!validacaoUtil.isValid()){
			if(atualizarConfiguracaoOutorgaPonto && tipoFinalidadeUsoDualList.getTarget().isEmpty()){
				this.tipoFinalidadeUsoDualList.getTarget().addAll(tipoFinalidadeUsoTargetList);
			}
			return;
		}
		
		Collections.sort(tipoFinalidadeUsoDualList.getTarget(), new Comparator<TipoFinalidadeUso>() {
			public int compare(TipoFinalidadeUso o1, TipoFinalidadeUso o2) {
				return o1.getValor().compareTo(o2.getValor());
			}
		});
		
		this.removeConfiguracaoOutorgaPonto(configuracaoOutorgaPonto, false);
		this.setAtualizarConfiguracaoFinalidadeUso(false);
		for (ConfiguracaoOutorgaPonto configuracaoOutorgaPonto : listConfiguracaoOutorgaPontos) {
			if (configuracaoOutorgaPonto.getTipoPontoInterferencia().equals(this.getConfiguracaoOutorgaPonto().getTipoPontoInterferencia()) && !this.getConfiguracaoOutorgaPonto().isPersistent()) {
				this.tipoFinalidadeUsoDualList.setTarget(this.tipoFinalidadeUsoTargetList);
				this.getTipoFinalidadeUsoDualList();
				facesUtil.addErrorMessage(null,"Esse Tipo de Ponto de Interferencia já foi adicionado");
				return;
			}
		}//32468
		if(!this.configuracaoOutorgaPonto.isPersistent()){
			this.configuracaoOutorgaPonto.setTipoProcessoOutorga(model);
		}
		addTipoFinalidadeUsoInListConfiguracaoPontoFinalidade();
		this.listConfiguracaoOutorgaPontos.add(configuracaoOutorgaPonto);
		
		this.setAtualizarGrupoPonto(true);
		this.atualizarListaDeGrupoPontoOutorga();

		
		this.configuracaoOutorgaPonto = new ConfiguracaoOutorgaPonto();
		this.tipoFinalidadeUsoDualList = new DualListModel<>();
		this.tipoFinalidadeUsoTargetList = new ArrayList<>();
		this.getTipoFinalidadeUsoDualList();
		this.tipoPontoInterferenciaFinalidadeDocumento = null;
	}

	 

	private void addTipoFinalidadeUsoInListConfiguracaoPontoFinalidade() {
		configuracaoOutorgaPontoBO.addTipoFinalidadeUsoInListConfiguracaoPontoFinalidade(configuracaoOutorgaPonto, tipoFinalidadeUsoDualList.getTarget(), listConfiguracaoPontoFinalidade);
	}
	
	private List<TipoFinalidadeUso> copyListTipoFinalidadeUsoFromConfiguracaoOutorgaPonto(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto) {
		return configuracaoOutorgaPontoBO.copyListTipoFinalidadeUsoFromConfiguracaoOutorgaPonto(configuracaoOutorgaPonto, listConfiguracaoPontoFinalidade);
	}
	
	public String finalidadesPorConfiguracaoOutorgaPonto(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto){
		StringBuffer retorno = new StringBuffer();
		List<TipoFinalidadeUso> listTipoFinalidadeUso = this.copyListTipoFinalidadeUsoFromConfiguracaoOutorgaPonto(configuracaoOutorgaPonto);
		Iterator<TipoFinalidadeUso> iterator = listTipoFinalidadeUso.iterator();
		while(iterator.hasNext()){
			TipoFinalidadeUso finalidadeUso = iterator.next();
			
			if(configuracaoOutorgaPonto.getTipoPontoInterferencia() == TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES){
				retorno.append(finalidadeUso.getValorAlternativo());
			} else {
				retorno.append(finalidadeUso.getValor());
			}
			if(iterator.hasNext()){
				retorno.append(", ");
			}
		}
		return  retorno.toString();
	}
	
	public void editarConfiguracaoOutorgaPonto(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto){
		editingConfiguracaoOutorgaPonto = true;
		this.configuracaoOutorgaPontoAnterior = new ConfiguracaoOutorgaPonto(this.model, configuracaoOutorgaPonto.getTipoPontoInterferencia(), configuracaoOutorgaPonto.getConfiguracaoPontoFinalidades());
		if(this.isAtualizarConfiguracaoFinalidadeUso()){
			this.listConfiguracaoOutorgaPontos.add(this.configuracaoOutorgaPonto);
			this.addTipoFinalidadeUsoInListConfiguracaoPontoFinalidade();
		}
		
		this.setAtualizarConfiguracaoFinalidadeUso(true);
		
		if(this.listConfiguracaoOutorgaPontos.isEmpty()){
			this.setAtualizarGrupoPonto(false);
		}
		
		tipoFinalidadeUsoDualList = new DualListModel<>();
		this.tipoFinalidadeUsoTargetList = new ArrayList<>();
		this.tipoFinalidadeUsoTargetList.addAll(this.copyListTipoFinalidadeUsoFromConfiguracaoOutorgaPonto(configuracaoOutorgaPonto));
		this.tipoFinalidadeUsoDualList.setTarget(tipoFinalidadeUsoTargetList);
		this.setConfiguracaoOutorgaPonto(configuracaoOutorgaPonto);
		populateTipoFinalidadeUsoDualList();
	}
	
	public void removeConfiguracaoOutorgaPonto(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto, boolean removeFromView){
		this.setAtualizarGrupoPonto(true);
		configuracaoOutorgaPontoAnterior = new ConfiguracaoOutorgaPonto(configuracaoOutorgaPonto.getTipoProcessoOutorga(), configuracaoOutorgaPonto.getTipoPontoInterferencia(), configuracaoOutorgaPonto.getConfiguracaoPontoFinalidades());			
		
		listConfiguracaoOutorgaPontos.remove(configuracaoOutorgaPonto);
		
		if(removeFromView){
			for(ConfiguracaoPontoFinalidade finalidade: configuracaoOutorgaPonto.getConfiguracaoPontoFinalidades()){
				Iterator<ConfiguracaoPontoFinalidade> it = this.listConfiguracaoPontoFinalidade.iterator();
				while (it.hasNext()) {
					if(it.next().getId() == finalidade.getId()){
						it.remove();
					}
					
				}
			}
		}
		
		
		getDocumentoConfiguracaoPontoFinalidade();
		
		this.atualizarListaDeGrupoPontoOutorga();
		
		this.tipoPontoInterferenciaFinalidadeDocumento = null;
	}
	
	

	private void atualizarListaDeGrupoPontoOutorga() {
		if(this.isAtualizarGrupoPonto()){
			List<GrupoPontoOutorga> listGrupoPontoOutorgaToRemove = new ArrayList<>(listGrupoPontoOutorga);
			for(GrupoPontoOutorga grupoPontoOutorga: listGrupoPontoOutorgaToRemove){
				List<ItemPontoOutorga> itemPontoOutorgas = new ArrayList<>(grupoPontoOutorga.getItemPontoOutorgas());
				for(ItemPontoOutorga ipo: itemPontoOutorgas){
					listGrupoPontoOutorga.remove(grupoPontoOutorga);
					if(this.getConfiguracaoOutorgaPonto().getTipoPontoInterferencia() != null){
						if (ipo.getTipoPontoInterferencia()
								.equals(configuracaoOutorgaPontoAnterior.getTipoPontoInterferencia())
								&& !this.getConfiguracaoOutorgaPonto().getTipoPontoInterferencia()
										.equals(configuracaoOutorgaPontoAnterior.getTipoPontoInterferencia())) {
							grupoPontoOutorga.getItemPontoOutorgas().remove(ipo);
						} 
					}else if(ipo.getTipoPontoInterferencia()
								.equals(configuracaoOutorgaPontoAnterior.getTipoPontoInterferencia()) && 
								this.getConfiguracaoOutorgaPonto().getTipoPontoInterferencia() == null){
							grupoPontoOutorga.getItemPontoOutorgas().remove(ipo);
					}
					
					if(!grupoPontoOutorga.getItemPontoOutorgas().isEmpty() && grupoPontoOutorga.getItemPontoOutorgas().size() > 1){
						listGrupoPontoOutorga.add(grupoPontoOutorga);
					}
				}
			}
			this.setAtualizarGrupoPonto(false);
		}
	}
	
	public void cancelarConfiguracaoOutorgaPonto(){
//		if(this.isAtualizarConfiguracaoFinalidadeUso()){
//			this.listConfiguracaoOutorgaPontos.add(configuracaoOutorgaPonto);
//			this.addTipoFinalidadeUsoInListConfiguracaoPontoFinalidade();
//		}
		editingConfiguracaoOutorgaPonto=false;
		this.setAtualizarConfiguracaoFinalidadeUso(false);
		configuracaoOutorgaPonto = new ConfiguracaoOutorgaPonto();
		this.tipoFinalidadeUsoDualList = new DualListModel<>();
	}
	
	public void addPontosInGrupoPontos(){
		this.listItemPontoOutorga = new ArrayList<>();
		this.tipoPontoInterferenciaTargetList = this.tipoPontoInterferenciaDualListModel.getTarget();
		
		validacaoUtil.assertRequired(this.tipoPontoInterferenciaTargetList, "Selecione ao menos um ponto de interferencia.");
		if(!validacaoUtil.isValid()){return;}
		
		if(this.tipoPontoInterferenciaTargetList.size() < 2){
			facesUtil.addErrorMessage(null, "Você precisa de ao menos dois Tipos de Ponto de Interferencia para montar a combinação.");
			return;
		}
		
		GrupoPontoOutorga grupoPontoOutorga = new GrupoPontoOutorga();
		grupoPontoOutorga.setTipoProcessoOutorga(model);
		for(TipoPontoInterferencia pontoInterferencia: this.getTipoPontoInterferenciaTargetList()){
			ItemPontoOutorga itemPontoOutorga = new ItemPontoOutorga();
			itemPontoOutorga.setGrupoPontoOutorga(grupoPontoOutorga);
			itemPontoOutorga.setTipoPontoInterferencia(pontoInterferencia);
			listItemPontoOutorga.add(itemPontoOutorga);
		}
		
		if(!existeGruposIguais()){
			facesUtil.addErrorMessage(null, "Já existe uma combinação com essas propriedades.");
			return;
		}
		
		grupoPontoOutorga.getItemPontoOutorgas().addAll(listItemPontoOutorga);
		this.listGrupoPontoOutorga.add(grupoPontoOutorga);
		this.tipoPontoInterferenciaTargetList = new ArrayList<>();
		this.tipoPontoInterferenciaDualListModel = new DualListModel<>();
		this.setAtualizarGrupoPonto(false);
	}

	private boolean existeGruposIguais() {
		List<TipoPontoInterferencia> listPontoInterferenciasTargetList = new ArrayList<>();
		for(TipoPontoInterferencia tipoPontoInterferencia: this.tipoPontoInterferenciaTargetList){
			listPontoInterferenciasTargetList.add(tipoPontoInterferencia);
		}
		
		for(GrupoPontoOutorga gpo: this.getListGrupoPontoOutorga()){
			List<TipoPontoInterferencia> listPontoInterferencia = new ArrayList<>();
			preencheListTipoDePontoFromGrupoPontoOutorga(gpo,
					listPontoInterferencia);
			
			listPontoInterferenciasTargetList.removeAll(listPontoInterferencia);
			listPontoInterferencia.removeAll(this.tipoPontoInterferenciaTargetList);
			
			if(listPontoInterferencia.isEmpty() && listPontoInterferenciasTargetList.isEmpty()){
				this.tipoPontoInterferenciaTargetList = new ArrayList<>();
				this.tipoPontoInterferenciaDualListModel = new DualListModel<>();
				return false;
			}
		}
		return true;
	}

	private void preencheListTipoDePontoFromGrupoPontoOutorga(
			GrupoPontoOutorga gpo,
			List<TipoPontoInterferencia> listPontoInterferencia) {
		for(ItemPontoOutorga itemPontoOutorga: gpo.getItemPontoOutorgas()){
			listPontoInterferencia.add(itemPontoOutorga.getTipoPontoInterferencia());
		}
	}
	
	public String pontosDoGrupo(List<ItemPontoOutorga> listItemPontoOutorgas){
		StringBuffer retorno = new StringBuffer();
		
		for(ItemPontoOutorga itemPontoOutorga: listItemPontoOutorgas){
			retorno.append(itemPontoOutorga.getTipoPontoInterferencia().getValor());
			retorno.append(" + ");
		}
		
		if(retorno.length() > 0){
			retorno.setLength(retorno.length() - 3);
		}
		
		return retorno.toString();
	}
	
	public void removerGrupoPontoOutorga(GrupoPontoOutorga grupoPontoOutorga){
		this.listGrupoPontoOutorga.remove(grupoPontoOutorga);
	}
	
	public void editarGrupoPontoOutorga(GrupoPontoOutorga grupoPontoOutorga){
		if(this.isAtualizarGrupoPonto()){
			this.listGrupoPontoOutorga.add(this.grupoPontoOutorga);
		}
		
		this.tipoPontoInterferenciaDualListModel = new DualListModel<>();
		this.setGrupoPontoOutorga(grupoPontoOutorga);
		this.setAtualizarGrupoPonto(true);
		List<TipoPontoInterferencia> tipoPontoInterferencias = new ArrayList<>();
		preencheListTipoDePontoFromGrupoPontoOutorga(grupoPontoOutorga, tipoPontoInterferencias);
		this.removerGrupoPontoOutorga(grupoPontoOutorga);
		this.tipoPontoInterferenciaTargetList = new ArrayList<>();
		this.tipoPontoInterferenciaTargetList.addAll(tipoPontoInterferencias);
		this.tipoPontoInterferenciaDualListModel.setTarget(this.tipoPontoInterferenciaTargetList);
	}
	
	public void cancelarGrupoOutorgaPonto(){
		if(isAtualizarGrupoPonto()){
			this.listGrupoPontoOutorga.add(grupoPontoOutorga);
		}
		this.tipoPontoInterferenciaTargetList = new ArrayList<>();
		this.tipoPontoInterferenciaDualListModel = new DualListModel<>();
		this.setAtualizarGrupoPonto(false);
		this.setGrupoPontoOutorga(new GrupoPontoOutorga());
	}
	
	@Override
	public String viewNew() {
		this.setResearchingCondicionantes(false);
		beginConversation();
		return super.viewNew();
	}
	
	@Override
	public String viewDetail() {
		String detailRetorno = super.viewDetail();
		if(detailRetorno == null){
			return null;
		}
		
		this.listConfiguracaoUsoOutorga = tipoProcessoOutorgaBO.getConfiguracaoUsoOutorgas(model);
		this.listTipoProcessoOutorgaDocumento = tipoProcessoOutorgaBO.getTipoProcessoOutorgaDocumentos(model);
		this.listConfiguracaoOutorgaPontos = tipoProcessoOutorgaBO.getConfiguracaoOutorgaPontos(model);
		this.listGrupoPontoOutorga = tipoProcessoOutorgaBO.getGrupoPontoOutorgas(model);
		this.listDependenciaTipoProcessoOutorga = tipoProcessoOutorgaBO.getDependenciasTipoProcessoOutorga(model);
		this.listTipoProcessoCondicionanteGeralOutorga = tipoProcessoOutorgaBO.getTipoProcessoCondicionanteGeralOutorgas(model);
		this.geraMapTipoProcessoCondicionanteGeralOutorga(this.listTipoProcessoCondicionanteGeralOutorga);
		
		for(ConfiguracaoOutorgaPonto cop: listConfiguracaoOutorgaPontos){
			cop.getConfiguracaoPontoFinalidades().clear();
			cop.getConfiguracaoPontoFinalidades().addAll(configuracaoOutorgaPontoBO.getConfiguracaoPontoFinalidades(cop));
		}
		
		return detailRetorno;
	}
	
	public TipoProcessoOutorgaDocumento getTipoProcessoOutorgaDocumento() {
		return tipoProcessoOutorgaDocumento;
	}

	public void setTipoProcessoOutorgaDocumento(
			TipoProcessoOutorgaDocumento tipoProcessoOutorgaDocumento) {
		this.tipoProcessoOutorgaDocumento = tipoProcessoOutorgaDocumento;
	}

	public List<TipoProcessoOutorgaDocumento> getListTipoProcessoOutorgaDocumento() {
		return listTipoProcessoOutorgaDocumento;
	}

	public void setListTipoProcessoOutorgaDocumento(
			List<TipoProcessoOutorgaDocumento> listTipoProcessoOutorgaDocumento) {
		this.listTipoProcessoOutorgaDocumento = listTipoProcessoOutorgaDocumento;
	}

	public OutorgaPontoDocumento getOutorgaPontoDocumento() {
		return outorgaPontoDocumento;
	}

	public void setOutorgaPontoDocumento(OutorgaPontoDocumento outorgaPontoDocumento) {
		this.outorgaPontoDocumento = outorgaPontoDocumento;
	}

	public List<OutorgaPontoDocumento> getListOutorgaPontoDocumento() {
		return listOutorgaPontoDocumento;
	}

	public void setListOutorgaPontoDocumento(
			List<OutorgaPontoDocumento> listOutorgaPontoDocumento) {
		this.listOutorgaPontoDocumento = listOutorgaPontoDocumento;
	}

	public ConfiguracaoOutorgaPonto getConfiguracaoOutorgaPontoSelected() {
		return configuracaoOutorgaPontoSelected;
	}

	public void setConfiguracaoOutorgaPontoSelected(
			ConfiguracaoOutorgaPonto configuracaoOutorgaPontoSelected) {
		this.configuracaoOutorgaPontoSelected = configuracaoOutorgaPontoSelected;
	}

	public TipoPontoInterferencia getTipoPontoInterferenciaOutorgaPontoDocumento() {
		return tipoPontoInterferenciaOutorgaPontoDocumento;
	}

	public void setTipoPontoInterferenciaOutorgaPontoDocumento(
			TipoPontoInterferencia tipoPontoInterferenciaOutorgaPontoDocumento) {
		this.tipoPontoInterferenciaOutorgaPontoDocumento = tipoPontoInterferenciaOutorgaPontoDocumento;
	}

	public boolean isPossuiPrazoCumprimento() {
		return possuiPrazoCumprimento;
	}

	public void setPossuiPrazoCumprimento(boolean possuiPrazoCumprimento) {
		this.possuiPrazoCumprimento = possuiPrazoCumprimento;
	}

	public Boolean getAtualizarOutorgaPontoDocumento() {
		return atualizarOutorgaPontoDocumento;
	}

	public void setAtualizarOutorgaPontoDocumento(
			Boolean atualizarOutorgaPontoDocumento) {
		this.atualizarOutorgaPontoDocumento = atualizarOutorgaPontoDocumento;
	}

	public TipoPontoInterferencia getTipoPontoInterferenciaAnterior() {
		return tipoPontoInterferenciaAnterior;
	}

	public void setTipoPontoInterferenciaAnterior(
			TipoPontoInterferencia tipoPontoInterferenciaAnterior) {
		this.tipoPontoInterferenciaAnterior = tipoPontoInterferenciaAnterior;
	}
	
	public void setTipoProcessoOutorgaDocumentoToView(TipoProcessoOutorgaDocumento tipoProcessoOutorga){
		this.deixaObjetosDeVisualizacaoNulos();
		this.setDocumentoSelected(tipoProcessoOutorga.getDocumento());
		this.setTipoProcessoOutorgaSelected(tipoProcessoOutorga.getTipoProcessoOutorga());
	}
	
	public void setOutorgaPontoDocumentoToView(OutorgaPontoDocumento outorgaPontoDocumento){
		this.deixaObjetosDeVisualizacaoNulos();
		this.setDocumentoSelected(outorgaPontoDocumento.getDocumento());
		this.setTipoProcessoOutorgaSelected(outorgaPontoDocumento.getConfiguracaoOutorgaPonto().getTipoProcessoOutorga());
		this.setTipoPontoInterferenciaSelected(outorgaPontoDocumento.getConfiguracaoOutorgaPonto().getTipoPontoInterferencia());
	}
	
	public void setPontoFinalidadeDocumentoToView(PontoFinalidadeDocumento finalidadeDocumento){
		this.deixaObjetosDeVisualizacaoNulos();
		this.setDocumentoSelected(finalidadeDocumento.getDocumento());
		this.setTipoProcessoOutorgaSelected(finalidadeDocumento.getConfiguracaoPontoFinalidade().getConfiguracaoOutorgaPonto().getTipoProcessoOutorga());
		this.setTipoPontoInterferenciaSelected(finalidadeDocumento.getConfiguracaoPontoFinalidade().getConfiguracaoOutorgaPonto().getTipoPontoInterferencia());
		this.setTipoFinalidadeUsoSelected(finalidadeDocumento.getConfiguracaoPontoFinalidade().getTipoFinalidadeUso());
	}
	
	private void deixaObjetosDeVisualizacaoNulos(){
		this.setDocumentoSelected(null);
		this.setTipoProcessoOutorgaSelected(null);
		this.setTipoPontoInterferenciaSelected(null);
		this.setTipoFinalidadeUsoSelected(null);
	}
	
	public Documento getDocumentoSelected() {
		return documentoSelected;
	}

	public void setDocumentoSelected(Documento documentoSelected) {
		this.documentoSelected = documentoSelected;
	}

	public TipoPontoInterferencia getTipoPontoInterferenciaSelected() {
		return tipoPontoInterferenciaSelected;
	}

	public void setTipoPontoInterferenciaSelected(
			TipoPontoInterferencia tipoPontoInterferenciaSelected) {
		this.tipoPontoInterferenciaSelected = tipoPontoInterferenciaSelected;
	}

	public TipoFinalidadeUso getTipoFinalidadeUsoSelected() {
		return tipoFinalidadeUsoSelected;
	}

	public void setTipoFinalidadeUsoSelected(TipoFinalidadeUso tipoFinalidadeUsoSelected) {
		this.tipoFinalidadeUsoSelected = tipoFinalidadeUsoSelected;
	}

	public TipoProcessoOutorga getTipoProcessoOutorgaSelected() {
		return tipoProcessoOutorgaSelected;
	}

	public void setTipoProcessoOutorgaSelected(
			TipoProcessoOutorga tipoProcessoOutorgaSelected) {
		this.tipoProcessoOutorgaSelected = tipoProcessoOutorgaSelected;
	}
	
	public List<OutorgaPontoDocumento> getListDetailOutorgaPontoDocumento(){
		List<OutorgaPontoDocumento> outorgaPontoDocumentos = new ArrayList<>();
		for(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto: listConfiguracaoOutorgaPontos){
			if(!configuracaoOutorgaPonto.getOutorgaPontoDocumentos().isEmpty()){
				outorgaPontoDocumentos.addAll(configuracaoOutorgaPonto.getOutorgaPontoDocumentos());
			}
		}
		return outorgaPontoDocumentos;
	}
	
	public List<PontoFinalidadeDocumento> getListFinalidadeDocumentos(){
		List<PontoFinalidadeDocumento> finalidadeDocumentos = new ArrayList<>();
		for(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto: listConfiguracaoOutorgaPontos){
			for(ConfiguracaoPontoFinalidade pontoFinalidade: configuracaoOutorgaPonto.getConfiguracaoPontoFinalidades()){
				if(!pontoFinalidade.getPontoFinalidadeDocumentos().isEmpty()){
					finalidadeDocumentos.addAll(pontoFinalidade.getPontoFinalidadeDocumentos());
				}
			}
		}
		return finalidadeDocumentos;
	}

	public PontoFinalidadeDocumento getPontoFinalidadeDocumento() {
		return pontoFinalidadeDocumento;
	}

	public void setPontoFinalidadeDocumento(PontoFinalidadeDocumento pontoFinalidadeDocumento) {
		this.pontoFinalidadeDocumento = pontoFinalidadeDocumento;
	}

	public List<PontoFinalidadeDocumento> getListPontoFinalidadeDocumento() {
		return listPontoFinalidadeDocumento;
	}

	public void setListPontoFinalidadeDocumento(
			List<PontoFinalidadeDocumento> listPontoFinalidadeDocumento) {
		this.listPontoFinalidadeDocumento = listPontoFinalidadeDocumento;
	}
	
	public TipoPontoInterferencia getTipoPontoInterferenciaFinalidadeDocumento() {
		return tipoPontoInterferenciaFinalidadeDocumento;
	}

	public void setTipoPontoInterferenciaFinalidadeDocumento(
			TipoPontoInterferencia tipoPontoInterferenciaFinalidadeDocumento) {
		this.tipoPontoInterferenciaFinalidadeDocumento = tipoPontoInterferenciaFinalidadeDocumento;
	}

	public Boolean getAtualizarFinalidadeDocumento() {
		return atualizarFinalidadeDocumento;
	}

	public void setAtualizarFinalidadeDocumento(
			Boolean atualizarFinalidadeDocumento) {
		this.atualizarFinalidadeDocumento = atualizarFinalidadeDocumento;
	}
	
	public TipoFinalidadeUso getTipoFinalidadeUsoDocumento() {
		return tipoFinalidadeUsoDocumento;
	}

	public void setTipoFinalidadeUsoDocumento(TipoFinalidadeUso tipoFinalidadeUsoDocumento) {
		this.tipoFinalidadeUsoDocumento = tipoFinalidadeUsoDocumento;
	}

	public List<TipoFinalidadeUso> getListFinalidadeUsoFiltrada() {
		return listFinalidadeUsoFiltrada;
	}

	public void setListFinalidadeUsoFiltrada(
			List<TipoFinalidadeUso> listFinalidadeUsoFiltrada) {
		this.listFinalidadeUsoFiltrada = listFinalidadeUsoFiltrada;
	}

	public ConfiguracaoPontoFinalidade getConfiguracaoPontoFinalidadeAnterior() {
		return configuracaoPontoFinalidadeAnterior;
	}

	public void setConfiguracaoPontoFinalidadeAnterior(
			ConfiguracaoPontoFinalidade configuracaoPontoFinalidadeAnterior) {
		this.configuracaoPontoFinalidadeAnterior = configuracaoPontoFinalidadeAnterior;
	}
	
	@Override
	public String save() {
		try {
			
			if(!listsIsValid()){
				return null;
			}
			
			if(!isPossuiPrazoCumprimento()){
				model.setPrazoCumprimento(null);
			}else{
				if(model.getPrazoCumprimento()==null){
					facesUtil.addErrorMessage(null, "É necessário informar o prazo de cumprimento de Outorga.");
					return null;
				}
			}
			
			model = tipoProcessoOutorgaBO.save(this.model, 
											   this.listConfiguracaoUsoOutorga, 
											   this.listGrupoPontoOutorga, 
											   this.listTipoProcessoOutorgaDocumento, 
											   this.listConfiguracaoOutorgaPontos,
											   this.listDependenciaTipoProcessoOutorga,
											   this.listTipoProcessoCondicionanteGeralOutorga);
			
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	

	@Override
	public String delete() {
		List<DependenciaTipoProcessoOutorga> dependenciaTipoProcessoOutorgas = dependenciaTipoProcessoOutorgaBO.findAllByTipoProcessoOutorgaDependente(this.model);
		if(!dependenciaTipoProcessoOutorgas.isEmpty()){
			facesUtil.addErrorMessage(null, "O Tipo de Processo selecionado não pode ser excluído pois consta como dependência de outro Tipo de Processo.");
			return null;
		}
		
		return super.delete();
	}

	private boolean listsIsValid() {
		if(listConfiguracaoOutorgaPontos.isEmpty()){
			facesUtil.addErrorMessage(null, "Informe ao menos uma configuração de Tipo Ponto Interferencia.");
			return false;
		}
		
		return true;
	}
	
	@Override
	public String viewDelete() {
		try {
			String retorno = super.viewDelete();
			
			if(retorno == null){
				return null;
			}
			
			tipoProcessoOutorgaBO.delete(model);
			return retorno;
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	public List<TipoProcessoOutorga> getListTipoProcessoOutorga() {
		List<TipoProcessoOutorga> listTipoProcesso = this.list;
		
		if(listTipoProcesso.contains(this.model)){
			listTipoProcesso.remove(this.model);
		}
		
		return listTipoProcesso;
	}
	
	public void addCondicionante() {
		validacaoUtil.assertRequired(tipoProcessoCondicionanteGeralOutorga.getCondicionanteGeralOutorga(), "Condicionante - Preenchimento obrigatório.");
		
		if(!validacaoUtil.isValid()){
			return;
		}
		
		if(validaAddCondicionante()){
			facesUtil.addErrorMessage(null, "Essa Condicionante já foi associada a esse Tipo de Processo. Favor selecionar uma Condicionante diferente.");
			return;
		}
		
		if(this.tipoProcessoCondicionanteGeralOutorga.getTipoPontoInterferencia() == null 
				&& this.tipoProcessoCondicionanteGeralOutorga.getTipoFinalidadeUso() != null) {
			facesUtil.addErrorMessage(null, "Não é permitido inserir Finalidade de Uso se não for selecionado um Ponto de Interferência, por favor selecione um Ponto de Interferência.");
			return;
		}

		this.listTipoProcessoCondicionanteGeralOutorga.add(tipoProcessoCondicionanteGeralOutorga);
		this.tipoProcessoCondicionanteGeralOutorga = new TipoProcessoCondicionanteGeralOutorga();
		geraMapTipoProcessoCondicionanteGeralOutorga(this.listTipoProcessoCondicionanteGeralOutorga);
		this.viewOrderTipoProcessoCondicionantes();
		this.saveOrderedTipoProcessoCondicionantes();
	}
	
	public boolean validaAddCondicionante() {
		for(TipoProcessoCondicionanteGeralOutorga tpcg : this.listTipoProcessoCondicionanteGeralOutorga) {
			if (tpcg.getCondicionanteGeralOutorga().equals(this.tipoProcessoCondicionanteGeralOutorga.getCondicionanteGeralOutorga())) {
				
				if((tpcg.getTipoPontoInterferencia() == null && tpcg.getTipoFinalidadeUso() == null)
						|| (this.tipoProcessoCondicionanteGeralOutorga.getTipoPontoInterferencia() == null && this.tipoProcessoCondicionanteGeralOutorga.getTipoFinalidadeUso() == null)) {
					return true;
				} else {
					if(tpcg.getTipoPontoInterferencia() == this.tipoProcessoCondicionanteGeralOutorga.getTipoPontoInterferencia()
								&& tpcg.getTipoFinalidadeUso() == this.tipoProcessoCondicionanteGeralOutorga.getTipoFinalidadeUso()) {
						return true;
					}
				}
			}
		}
		
		return false;
	}
	
	public void geraMapTipoProcessoCondicionanteGeralOutorga(List<TipoProcessoCondicionanteGeralOutorga> listTipoProcessoCondicionante) {
		this.mapTipoProcessoCondicionanteGeralOutorga = new LinkedHashMap<TipoProcessoCondicionanteGeralOutorga, List<TipoProcessoCondicionanteGeralOutorga>>();
		List<TipoProcessoCondicionanteGeralOutorga> copyListTipoProcessoCondicionanteGeralOutorga = new ArrayList<TipoProcessoCondicionanteGeralOutorga>();
		copyListTipoProcessoCondicionanteGeralOutorga.addAll(listTipoProcessoCondicionante);
		List<CondicionanteGeralOutorga> condicionantesProcessadas = new ArrayList<CondicionanteGeralOutorga>();
		
		
		for(TipoProcessoCondicionanteGeralOutorga tpcg : listTipoProcessoCondicionante) {
			
			if(!condicionantesProcessadas.contains(tpcg.getCondicionanteGeralOutorga())) {
				
				if(tpcg.getTipoPontoInterferencia() == null && tpcg.getTipoFinalidadeUso() == null) {
					mapTipoProcessoCondicionanteGeralOutorga.put(tpcg, new ArrayList<TipoProcessoCondicionanteGeralOutorga>());
					condicionantesProcessadas.add(tpcg.getCondicionanteGeralOutorga());
				} else {
					List<TipoProcessoCondicionanteGeralOutorga> filter = filterTipoProcessoCondicionanteByCondicionante(tpcg, listTipoProcessoCondicionante);
					TipoProcessoCondicionanteGeralOutorga pai;
					
					if(filter.size() > 1) {
						pai = new TipoProcessoCondicionanteGeralOutorga(filter.get(0).getCondicionanteGeralOutorga());
						mapTipoProcessoCondicionanteGeralOutorga.put(pai, filter);
						
					} else {
						pai = filter.get(0);
						mapTipoProcessoCondicionanteGeralOutorga.put(pai, new ArrayList<TipoProcessoCondicionanteGeralOutorga>());
					}
					
					condicionantesProcessadas.add(filter.get(0).getCondicionanteGeralOutorga());
				}
			}
		}
	}
	
	public List<TipoProcessoCondicionanteGeralOutorga> 
		filterTipoProcessoCondicionanteByCondicionante(TipoProcessoCondicionanteGeralOutorga tpcg, 
													   List<TipoProcessoCondicionanteGeralOutorga> list) {
		List<TipoProcessoCondicionanteGeralOutorga> filter = new ArrayList<TipoProcessoCondicionanteGeralOutorga>();
		
		for(TipoProcessoCondicionanteGeralOutorga obj : list) {
			if(obj.getCondicionanteGeralOutorga().equals(tpcg.getCondicionanteGeralOutorga())) {
				filter.add(obj);
			}
		}
		
		return filter;
	}
	
	public void validaDeleteCondicionante(TipoProcessoCondicionanteGeralOutorga tpcg) {
		setTipoProcessoCondicionanteGeralOutorgaDelete(tpcg);
		this.setMessageDeleteCondicionante("Deseja remover a Condicionante Geral?");
	}
	
	public void validaDeleteAllTipoProcessoCondicionantesByCondicionante(TipoProcessoCondicionanteGeralOutorga tpcg) {
		setTipoProcessoCondicionanteGeralOutorgaDelete(tpcg);
		if(!this.mapTipoProcessoCondicionanteGeralOutorga.get(tpcg).isEmpty()) {
			this.setMessageDeleteCondicionante("Ao remover a Condicionante Geral serão removidas as suas associações com os seus Tipos de Ponto de Interferência e Tipos de Finalidade de Uso. Deseja continuar?");
		} else {
			this.setMessageDeleteCondicionante("Deseja remover a Condicionante Geral?");
		}
	}
	
	public void deleteCondicionante() {
		this.listTipoProcessoCondicionanteGeralOutorga.remove(getTipoProcessoCondicionanteGeralOutorgaDelete());
		
		geraMapTipoProcessoCondicionanteGeralOutorga(this.listTipoProcessoCondicionanteGeralOutorga);
		this.viewOrderTipoProcessoCondicionantes();
		this.saveOrderedTipoProcessoCondicionantes();
	}
	
	public void deleteAllTipoProcessoCondicionantesByCondicionante() {
		Iterator<TipoProcessoCondicionanteGeralOutorga> iterator = this.listTipoProcessoCondicionanteGeralOutorga.iterator(); 
		
		while (iterator.hasNext()){ 
			TipoProcessoCondicionanteGeralOutorga it = iterator.next(); 
			
			if(it.getCondicionanteGeralOutorga().equals(getTipoProcessoCondicionanteGeralOutorgaDelete().getCondicionanteGeralOutorga())) {
				iterator.remove();
			}
		}
		
		geraMapTipoProcessoCondicionanteGeralOutorga(this.listTipoProcessoCondicionanteGeralOutorga);
		this.viewOrderTipoProcessoCondicionantes();
		this.saveOrderedTipoProcessoCondicionantes();
	}
	
	public void searchCondicionante() {
		List<TipoProcessoCondicionanteGeralOutorga> listSearch = new ArrayList<TipoProcessoCondicionanteGeralOutorga>(this.listTipoProcessoCondicionanteGeralOutorga);
		setResearchingCondicionantes(false);
		
		Iterator<TipoProcessoCondicionanteGeralOutorga> iterator = listSearch.iterator();
		
		while (iterator.hasNext()) { 
			TipoProcessoCondicionanteGeralOutorga it = iterator.next(); 
			
			if((this.tipoPontoSearchCondicionante != null && this.tipoPontoSearchCondicionante != it.getTipoPontoInterferencia())
					|| (this.tipoFinalidadeSearchCondicionante != null && this.tipoFinalidadeSearchCondicionante != it.getTipoFinalidadeUso())) {
				setResearchingCondicionantes(true);
				iterator.remove();
			}
		}
		
		geraMapTipoProcessoCondicionanteGeralOutorga(listSearch);
	}
	
	public void clearSearchCondicionante() {
		this.tipoPontoSearchCondicionante = null;
		this.tipoFinalidadeSearchCondicionante = null;
		setResearchingCondicionantes(false);
		
		
		
		geraMapTipoProcessoCondicionanteGeralOutorga(this.listTipoProcessoCondicionanteGeralOutorga);
		
		
		
		viewOrderTipoProcessoCondicionantes();
		saveOrderedTipoProcessoCondicionantes();
	}
	
	
	public void resetConfiguracaoCustasProcessuais() {
		this.model.setValorRelatorioTecnico(null);
		this.model.setPercentualCustoAdministrativo(null);
		this.model.setNumeroTecnicosAnalise(null);
		this.model.setNumeroHorasAnalise(null);
		this.model.setCustoHoraTecnicos(null);
		this.model.setUsarNumeroDURHs(null);
	}
	
	public void selectCondicionante(SelectEvent event) {
		CondicionanteGeralOutorga condicionante = (CondicionanteGeralOutorga) event.getObject();
		this.tipoProcessoCondicionanteGeralOutorga.setCondicionanteGeralOutorga(condicionante);
	}
	
	public List<ConfiguracaoPontoFinalidade> getListDocumentoConfiguracaoPontoFinalidade() {
		return listDocumentoConfiguracaoPontoFinalidade;
	}

	public void setListDocumentoConfiguracaoPontoFinalidade(
			List<ConfiguracaoPontoFinalidade> listDocumentoConfiguracaoPontoFinalidade) {
		this.listDocumentoConfiguracaoPontoFinalidade = listDocumentoConfiguracaoPontoFinalidade;
	}

	public DependenciaTipoProcessoOutorga getDependenciaTipoProcessoOutorga() {
		return dependenciaTipoProcessoOutorga;
	}

	public void setDependenciaTipoProcessoOutorga(
			DependenciaTipoProcessoOutorga dependenciaTipoProcessoOutorga) {
		this.dependenciaTipoProcessoOutorga = dependenciaTipoProcessoOutorga;
	}

	public List<DependenciaTipoProcessoOutorga> getListDependenciaTipoProcessoOutorga() {
		return listDependenciaTipoProcessoOutorga;
	}

	public void setListDependenciaTipoProcessoOutorga(List<DependenciaTipoProcessoOutorga> listDependenciaTipoProcessoOutorga) {
		this.listDependenciaTipoProcessoOutorga = listDependenciaTipoProcessoOutorga;
	}

	public List<ConfiguracaoPontoFinalidade> listConfiguracaoPontoFinalidade(ConfiguracaoOutorgaPonto configuracaoOutorgaPonto){
		List<ConfiguracaoPontoFinalidade> pontoFinalidades = new ArrayList<>();
		if (configuracaoOutorgaPonto != null) {
			pontoFinalidades = configuracaoOutorgaPonto
					.getConfiguracaoPontoFinalidades();
		}
		
		Collections.sort(pontoFinalidades, new Comparator<ConfiguracaoPontoFinalidade>() {
			public int compare(ConfiguracaoPontoFinalidade o1, ConfiguracaoPontoFinalidade o2) {
				return o1.getTipoFinalidadeUso().getValor().compareTo(o2.getTipoFinalidadeUso().getValor());
			}
		});
		return pontoFinalidades;
	}

	public boolean isAtualizarConfiguracaoCusto() {
		return atualizarConfiguracaoCusto;
	}

	public void setAtualizarConfiguracaoCusto(boolean atualizarConfiguracaoCusto) {
		this.atualizarConfiguracaoCusto = atualizarConfiguracaoCusto;
	}

	public TipoProcessoCondicionanteGeralOutorga getTipoProcessoCondicionanteGeralOutorga() {
		return tipoProcessoCondicionanteGeralOutorga;
	}

	public void setTipoProcessoCondicionanteGeralOutorga(
			TipoProcessoCondicionanteGeralOutorga tipoProcessoCondicionanteGeralOutorga) {
		this.tipoProcessoCondicionanteGeralOutorga = tipoProcessoCondicionanteGeralOutorga;
	}

	public List<TipoProcessoCondicionanteGeralOutorga> getListTipoProcessoCondicionanteGeralOutorga() {
		return listTipoProcessoCondicionanteGeralOutorga;
	}

	public void setListTipoProcessoCondicionanteGeralOutorga(
			List<TipoProcessoCondicionanteGeralOutorga> listTipoProcessoCondicionanteGeralOutorga) {
		this.listTipoProcessoCondicionanteGeralOutorga = listTipoProcessoCondicionanteGeralOutorga;
	}

	public TipoPontoInterferencia getTipoPontoSearchCondicionante() {
		return tipoPontoSearchCondicionante;
	}

	public void setTipoPontoSearchCondicionante(
			TipoPontoInterferencia tipoPontoSearchCondicionante) {
		this.tipoPontoSearchCondicionante = tipoPontoSearchCondicionante;
	}

	public TipoFinalidadeUso getTipoFinalidadeSearchCondicionante() {
		return tipoFinalidadeSearchCondicionante;
	}

	public void setTipoFinalidadeSearchCondicionante(
			TipoFinalidadeUso tipoFinalidadeSearchCondicionante) {
		this.tipoFinalidadeSearchCondicionante = tipoFinalidadeSearchCondicionante;
	}

	public List<Map.Entry<TipoProcessoCondicionanteGeralOutorga, List<TipoProcessoCondicionanteGeralOutorga>>> getMapTipoProcessoCondicionanteGeralOutorga() {
	    Set<Map.Entry<TipoProcessoCondicionanteGeralOutorga, List<TipoProcessoCondicionanteGeralOutorga>>> list = this.mapTipoProcessoCondicionanteGeralOutorga.entrySet();
	    return new ArrayList<Map.Entry<TipoProcessoCondicionanteGeralOutorga, List<TipoProcessoCondicionanteGeralOutorga>>>(list);
	}
	
	public void viewOrderTipoProcessoCondicionantes() {
		this.listTipoProcessoCondicionanteGeralOutorgaToReorder = new ArrayList<String>();
		
		for (Map.Entry<TipoProcessoCondicionanteGeralOutorga, List<TipoProcessoCondicionanteGeralOutorga>> pair : this.mapTipoProcessoCondicionanteGeralOutorga.entrySet()) {
			this.listTipoProcessoCondicionanteGeralOutorgaToReorder.add(pair.getKey().getCondicionanteGeralOutorga().getDescricao());
		}
	}
	
	public void saveOrderedTipoProcessoCondicionantes() {
		int i = 0;
		Map<TipoProcessoCondicionanteGeralOutorga, List<TipoProcessoCondicionanteGeralOutorga>> 
			sorted = new LinkedHashMap<TipoProcessoCondicionanteGeralOutorga, List<TipoProcessoCondicionanteGeralOutorga>>();
		
		for (String descicao : this.listTipoProcessoCondicionanteGeralOutorgaToReorder) {
			for (Map.Entry<TipoProcessoCondicionanteGeralOutorga, List<TipoProcessoCondicionanteGeralOutorga>> entry : this.mapTipoProcessoCondicionanteGeralOutorga.entrySet()) {
				if(entry.getKey().getCondicionanteGeralOutorga().getDescricao().equals(descicao)) {
					entry.getKey().setOrdem(i);
					
					for (TipoProcessoCondicionanteGeralOutorga tpcg : entry.getValue()) {
						tpcg.setOrdem(i);
					}
					
					sorted.put(entry.getKey(), entry.getValue());
					
					break;
				}
			}
			
			for(TipoProcessoCondicionanteGeralOutorga tpcg : this.listTipoProcessoCondicionanteGeralOutorga) {
				if(tpcg.getCondicionanteGeralOutorga().getDescricao().equals(descicao)) {
					tpcg.setOrdem(i);
				}
			}
			
			i++;
		}
		
		orderListTipoProcessoOutorgaCondicionanteGeral();
		
		mapTipoProcessoCondicionanteGeralOutorga = sorted;
	}

	private void orderListTipoProcessoOutorgaCondicionanteGeral() {
		Collections.sort(this.listTipoProcessoCondicionanteGeralOutorga, new Comparator<TipoProcessoCondicionanteGeralOutorga>() {
			@Override
			public int compare(TipoProcessoCondicionanteGeralOutorga o1,
					TipoProcessoCondicionanteGeralOutorga o2) {
				
				Integer ordem1 = o1.getOrdem();
				Integer ordem2 = o2.getOrdem();
				
				if(ordem1 == null || ordem2 ==null){
					return 0;
				}
				
				return ordem1.compareTo(ordem2);
			}
		});
	}
	
	public void setMapTipoProcessoCondicionanteGeralOutorga(
			Map<TipoProcessoCondicionanteGeralOutorga, List<TipoProcessoCondicionanteGeralOutorga>> mapTipoProcessoCondicionanteGeralOutorga) {
		this.mapTipoProcessoCondicionanteGeralOutorga = mapTipoProcessoCondicionanteGeralOutorga;
	}

	public TipoProcessoCondicionanteGeralOutorga getTipoProcessoCondicionanteGeralOutorgaDelete() {
		return tipoProcessoCondicionanteGeralOutorgaDelete;
	}

	public void setTipoProcessoCondicionanteGeralOutorgaDelete(
			TipoProcessoCondicionanteGeralOutorga tipoProcessoCondicionanteGeralOutorgaDelete) {
		this.tipoProcessoCondicionanteGeralOutorgaDelete = tipoProcessoCondicionanteGeralOutorgaDelete;
	}

	public String getMessageDeleteCondicionante() {
		return messageDeleteCondicionante;
	}

	public void setMessageDeleteCondicionante(String messageDeleteCondicionante) {
		this.messageDeleteCondicionante = messageDeleteCondicionante;
	}

	public Boolean getEditingConfiguracaoOutorgaPonto() {
		return editingConfiguracaoOutorgaPonto;
	}

	public void setEditingConfiguracaoOutorgaPonto(
			Boolean editingConfiguracaoOutorgaPonto) {
		this.editingConfiguracaoOutorgaPonto = editingConfiguracaoOutorgaPonto;
	}
	
	public List<String> getListTipoProcessoCondicionanteGeralOutorgaToReorder() {
		return listTipoProcessoCondicionanteGeralOutorgaToReorder;
	}

	public void setListTipoProcessoCondicionanteGeralOutorgaToReorder(
			List<String> listTipoProcessoCondicionanteGeralOutorgaToReorder) {
		this.listTipoProcessoCondicionanteGeralOutorgaToReorder = listTipoProcessoCondicionanteGeralOutorgaToReorder;
	}

	public Boolean getResearchingCondicionantes() {
		return researchingCondicionantes;
	}

	public void setResearchingCondicionantes(Boolean researchingCondicionantes) {
		this.researchingCondicionantes = researchingCondicionantes;
	}

	public List<TipoProcessoOutorga> listExceptOrderedBy(String order) {
		List<TipoProcessoOutorga> tiposProcessoOutorga = super.listOrderedBy(order);

		Iterator<TipoProcessoOutorga> iterator = tiposProcessoOutorga.iterator();
		while (iterator.hasNext()) {
			TipoProcessoOutorga tipoProcessoOutorga = iterator.next();
			if (tipoProcessoOutorga.getSigla().equals("TRANSF")) {
				iterator.remove();
			}
			if (!tipoProcessoOutorga.isAtivo()) {
				iterator.remove();
			}
		}

		return tiposProcessoOutorga;
	}

	public String processoAtivo() {
		if(model.isAtivo()) {
			return "Sim";
		}
		return "Não";
	}

}
				
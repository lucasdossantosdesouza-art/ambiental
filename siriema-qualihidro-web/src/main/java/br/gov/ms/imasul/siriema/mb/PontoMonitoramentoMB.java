
package br.gov.ms.imasul.siriema.mb;

import br.com.common.util.CollectionUtil;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.model.CoordenadaDMS;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import net.sf.jasperreports.engine.JasperPrint;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.TransferEvent;
import org.primefaces.model.DualListModel;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.application.ConfigurableNavigationHandler;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 *
 */
@Named
@ConversationScoped
public class PontoMonitoramentoMB extends BaseMB<PontoMonitoramento> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private PontoMonitoramentoPadraoQualidade pontoMonitoramentoPadraoQualidade = new PontoMonitoramentoPadraoQualidade();
	private List<PontoMonitoramentoPadraoQualidade> pontoMonitoramentoPadraoQualidades = new ArrayList<PontoMonitoramentoPadraoQualidade>();

	private PontoMonitoramentoImagem uploadImagem;
	private List<PontoMonitoramentoImagem> pontoMonitoramentoImagens = new ArrayList<PontoMonitoramentoImagem>();
	
	private DualListModel<Demanda> demandasPrincipalDualList = new DualListModel<Demanda>();
	private List<Demanda> demandasPrincipalSourceList = new ArrayList<Demanda>();
	private List<Demanda> demandasPrincipalTargetList = new ArrayList<Demanda>();

	private DualListModel<Demanda> demandasSecundariaDualList = new DualListModel<Demanda>();
	private List<Demanda> demandasSecundariaSourceList = new ArrayList<Demanda>();
	private List<Demanda> demandasSecundariaTargetList = new ArrayList<Demanda>();

	private List<CorpoDagua> corpoDaguaList = new ArrayList<CorpoDagua>();

	private List<DemandaPontoMonitoramento> demandaPontoMonitoramentosPrimaria = new ArrayList<DemandaPontoMonitoramento>();
	private List<DemandaPontoMonitoramento> demandaPontoMonitoramentosSecundaria = new ArrayList<DemandaPontoMonitoramento>();

	private List<CorpoDaguaMunicipio> municipiosList = new ArrayList<CorpoDaguaMunicipio>();

	private String tipoPessoa;

	private PontoMonitoramentoImagem imagemSelecionada;
	
	private Date dataInclusao;
	
	private CoordenadaDMS coordenadaPesquisa = new CoordenadaDMS();
	
	private Integer id;

	private CorpoDagua corpoDagua;

	private String jsessionid;
	
	private String numero;

	@EJB ICorpoDaguaBO corpoDaguaBO;
	@EJB IDemandaBO demandaBO;
	@EJB IPontoMonitoramentoBO pontoMonitoramentoBO;
	@EJB ITipoCorpoDaguaBO tipoCorpoDaguaBO;
	@Inject GeoUtil geoUtil;
	@Inject UploadMB uploadMB;
	@Inject MunicipioBO municipioBO;

	@Override
	public String viewNew() {
		if (getConversation().isTransient()) {
			getConversation().begin();
		}
		return super.viewNew();
	}

	@Override
	public String viewEdit() {
		populateDemandasPrincipalDualList();
		populateDemandasSecundariaDualList();
		setupModel();
		return super.viewEdit();
	}

	@Override
	public String viewDetail() 	{
		setupModelDetail();
		return super.viewDetail();
	}
	
	@Override
	public List<PontoMonitoramento> getList() {
		try {
			if (list == null) {
				list = pontoMonitoramentoBO.findAll();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;
	}

	@Override
	public String save(Boolean endConversation) {
		try {
			
			validacaoUtil.assertRequired(model.getLatitude(), "Latitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(model.getLongitude(), "Longitude - Preenchimento obrigatório");
			validacaoUtil.assertRequired(model.getProjecaoLocalizacaoPonto(), "Projeção - Preenchimento obrigatório");

			if (!validacaoUtil.isValid()) return null;
			
			handleUpload();
			pontoMonitoramentoBO.save(
				model,
				getPontoMonitoramentoPadraoQualidades(),
				demandasPrincipalDualList.getTarget(),
				demandasSecundariaDualList.getTarget(),
				pontoMonitoramentoImagens
			);
			if (!getConversation().isTransient() && endConversation) {
				getConversation().end();
			}
			
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}

	@Override
	public String delete() {
		try {
			pontoMonitoramentoImagens = pontoMonitoramentoBO.getPontoMonitoramentoImagems(model);
			pontoMonitoramentoBO.delete(model);
			removeImagensRelacionadas();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return viewDefault();
		}
		//Definindo o model como null para que o crudBar desabilite o botão de excluir.
		model = null;

		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return viewDefault();
	}
	
	@Override
	public String cancel() {
		try {
			for (PontoMonitoramentoImagem item : pontoMonitoramentoImagens) {
				if (!item.isPersistent()) {
					uploadMB.removeFile(item.getArquivo());
				}
			}
		} catch (SGIException e) {
			e.printStackTrace();
		}
		return super.cancel();
	}
	
	/**
	 * Método para inicialização das variáveis, carregando seus valores a partir do model.
	 */
	private void setupModelDetail(){
		if(model != null){
			try {
				demandaPontoMonitoramentosPrimaria = pontoMonitoramentoBO.getDemandasPrincipais(model, true);
				demandaPontoMonitoramentosSecundaria = pontoMonitoramentoBO.getDemandasSecundarias(model, true);
				setupModel();
			} catch (SGIException e) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * Método para inicialização das variáveis, carregando seus valores a partir do model.
	 */
	private void setupModel(){
		if(model != null){
			try {
				pontoMonitoramentoPadraoQualidades = pontoMonitoramentoBO.getPadraoQualidades(model);
				pontoMonitoramentoImagens = pontoMonitoramentoBO.getPontoMonitoramentoImagems(model);
				this.corpoDagua = new CorpoDagua();
				if(model.getCorpoDagua() != null){
					corpoDagua.setNome(this.model.getCorpoDagua().getNome());
				} else {
					corpoDagua.setNome(this.model.getNomeCorpoDagua());
				}
			} catch (SGIException e) {
				e.printStackTrace();
			}
		}
	}

	public String viewFilter() {
		if (!filters.isEmpty()) {
			try {
				if (super.getConversation().isTransient()) {
					super.getConversation().begin();
				}
				//Realiza a pesquisa
				list = pesquisaFiltrada();
				if(FacesUtil.getFacesContext().getMessageList().size() != 0)
					return null;
			}catch (SGIInfoException e) {
				e.printStackTrace();
				this.facesUtil.addInfoMessage(null, e.getMessage());
				return null;
			}catch (Exception e) {
				e.printStackTrace();
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}
	
	public void viewFilterPlanoMonitoramento() {
		if (!filters.isEmpty()) {
			try {
				//Realiza a pesquisa
				list = pesquisaFiltrada();
			}catch (SGIInfoException e) {
				e.printStackTrace();
				this.facesUtil.addInfoMessage(null, e.getMessage());
			}catch (Exception e) {
				e.printStackTrace();
				this.facesUtil.addErrorMessage(null, e.getMessage());
			}
		}
	}
	
	private void populateDemandasPrincipalDualList() {
		try {
			demandasPrincipalSourceList = demandaBO.findAll(Demanda.class);

			List<DemandaPontoMonitoramento> listaDemandasPrincipal = pontoMonitoramentoBO.getDemandasPrincipais(model, false);
			for (DemandaPontoMonitoramento ldp : listaDemandasPrincipal) {
				demandasPrincipalTargetList.add(ldp.getDemanda());
			}
			
			demandasPrincipalSourceList.removeAll(demandasPrincipalTargetList);
			demandasPrincipalDualList = new DualListModel<Demanda>(demandasPrincipalSourceList, demandasPrincipalTargetList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public DualListModel<Demanda> getDemandasPrincipalDualList() {
		try {
			
			demandasPrincipalSourceList = demandaBO.findAll(Demanda.class, "nome ASC");
			
			demandasPrincipalSourceList.removeAll(demandasPrincipalTargetList);
			
			demandasPrincipalDualList.setSource(demandasPrincipalSourceList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		
		return demandasPrincipalDualList;
	}

	public void setDemandasPrincipalDualList(
			DualListModel<Demanda> demandasPrincipalDualList) {
		this.demandasPrincipalDualList = demandasPrincipalDualList;
	}
	
	public void onTransferDemandaPrincipal(TransferEvent event) {
		for(Object item : event.getItems()) {
			if (!demandasPrincipalTargetList.contains(item)) {
				demandasPrincipalTargetList.add((Demanda) item);
			} else {
				demandasPrincipalTargetList.remove((Demanda) item);
			}
        }

		demandasPrincipalDualList.setTarget(demandasPrincipalTargetList);
    }
	
	private void populateDemandasSecundariaDualList() {
		try {
			
			demandasSecundariaSourceList = demandaBO.findAll(Demanda.class);

			List<DemandaPontoMonitoramento> listaDemandasPrincipal = pontoMonitoramentoBO.getDemandasSecundarias(model, false);
			for (DemandaPontoMonitoramento ldp : listaDemandasPrincipal) {
				demandasSecundariaTargetList.add(ldp.getDemanda());
			}
			
			demandasSecundariaSourceList.removeAll(demandasSecundariaTargetList);
			demandasSecundariaDualList = new DualListModel<Demanda>(demandasSecundariaSourceList, demandasSecundariaTargetList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public DualListModel<Demanda> getDemandasSecundariaDualList() {
		try {
			
			demandasSecundariaSourceList = demandaBO.findAll(Demanda.class, "nome ASC");
			
			demandasSecundariaSourceList.removeAll(demandasSecundariaTargetList);
			
			demandasSecundariaDualList.setSource(demandasSecundariaSourceList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		
		return demandasSecundariaDualList;
	}

	public void setDemandasSecundariaDualList(
			DualListModel<Demanda> demandasSecundariaDualList) {
		this.demandasSecundariaDualList = demandasSecundariaDualList;
	}
	
	public void onTransferDemandaSecundaria(TransferEvent event) {
		for(Object item : event.getItems()) {
			if (!demandasSecundariaTargetList.contains(item)) {
				demandasSecundariaTargetList.add((Demanda) item);
			} else {
				demandasSecundariaTargetList.remove((Demanda) item);
			}
        }

		demandasSecundariaDualList.setTarget(demandasSecundariaTargetList);
    }
	
	public List<DemandaPontoMonitoramento> getDemandaPontoMonitoramentosPrimaria() {
		return demandaPontoMonitoramentosPrimaria;
	}

	public void setDemandaPontoMonitoramentosPrimaria(
			List<DemandaPontoMonitoramento> demandaPontoMonitoramentosPrimaria) {
		this.demandaPontoMonitoramentosPrimaria = demandaPontoMonitoramentosPrimaria;
	}

	public List<DemandaPontoMonitoramento> getDemandaPontoMonitoramentosSecundaria() {
		return demandaPontoMonitoramentosSecundaria;
	}

	public void setDemandaPontoMonitoramentosSecundaria(
			List<DemandaPontoMonitoramento> demandaPontoMonitoramentosSecundaria) {
		this.demandaPontoMonitoramentosSecundaria = demandaPontoMonitoramentosSecundaria;
	}
	
	public void setCoordenadas() {
		//Validações
		validacaoUtil.assertRequired(model.getLatGrau(), "Grau da Latitude - Preenchimento obrigatório");
		validacaoUtil.assertRequired(model.getLatMin(), "Minuto da Latitude - Preenchimento obrigatório");
		validacaoUtil.assertRequired(model.getLatSeg(), "Segundo da Latitude - Preenchimento obrigatório");
		validacaoUtil.assertRequired(model.getLongGrau(), "Grau da Longitude - Preenchimento obrigatório");
		validacaoUtil.assertRequired(model.getLongMin(), "Minuto da Longitude - Preenchimento obrigatório");
		validacaoUtil.assertRequired(model.getLongSeg(), "Segundo da Longitude - Preenchimento obrigatório");
		validacaoUtil.assertRequired(model.getProjecaoLocalizacaoPonto(), "Projeção - Preenchimento obrigatório");

		if (!validacaoUtil.isValid()) return;

		model.setMunicipioLocalizacaoPonto(null);
		model.setCorpoDagua(null);

		//Setando latitude e longitude
		model.setLatitude(model.getLatGrau() * (-1) + "°" + model.getLatMin() + '\'' + model.getLatSeg() + '"');
		model.setLongitude(model.getLongGrau() * (-1) + "°" + model.getLongMin() + '\'' + model.getLongSeg() + '"');

		try {
			//Buscando município por latitude/longitude
			Municipio municipio = municipioBO.buscarMunicipio(
				this.model.getProjecaoLocalizacaoPonto(),
				this.model.getLatGrau() * (-1),
				this.model.getLatMin(),
				this.model.getLatSeg(),
				this.model.getLongGrau() * (-1),
				this.model.getLongMin(),
				this.model.getLongSeg()
			);
			this.model.setMunicipioLocalizacaoPonto(municipio);
			//Buscando corpo d'água por latitude/longitude
			List<CorpoDagua> corposDagua = geoUtil.buscarCorposDagua(
				model.getProjecaoLocalizacaoPonto(),
				this.model.getLatGrau() * (-1),
				this.model.getLatMin(),
				this.model.getLatSeg(),
				this.model.getLongGrau() * (-1),
				this.model.getLongMin(),
				this.model.getLongSeg(),
				false
			);
			if(corposDagua != null && corposDagua.size() > 0){
				setCorpoDagua(corposDagua.get(0));
			}
		} catch (SGIException e) {
			//facesUtil.addInfoMessage(null, e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void addPadraoQualidade(){
		validacaoUtil.assertRequired(pontoMonitoramentoPadraoQualidade.getMatriz(), "Matriz - Preenchimento obrigatório");
		validacaoUtil.assertRequired(pontoMonitoramentoPadraoQualidade.getPadraoQualidade(), "Padrão de Qualidade - Preenchimento obrigatório");

		if (!validacaoUtil.isValid()) return;

		try {
			pontoMonitoramentoBO.validateAddPadraoQualidade(pontoMonitoramentoPadraoQualidade, pontoMonitoramentoPadraoQualidades);
			pontoMonitoramentoPadraoQualidades.add(pontoMonitoramentoPadraoQualidade);
			pontoMonitoramentoPadraoQualidade = new PontoMonitoramentoPadraoQualidade();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public void removePadraoQualidade(PontoMonitoramentoPadraoQualidade ponto){
		pontoMonitoramentoPadraoQualidades.remove(ponto);
	}

	@SuppressWarnings("unchecked")
	private List<PontoMonitoramento> pesquisaFiltrada() throws SGIException{
		boolean fazerInterseccao = false;
		List<PontoMonitoramento> listGeo = null, listFilter, list = null;

		//Verifica se os campos de georreferenciamento estão preenchidos, indicando que deverá fazer pesquisa georreferenciada
		if(isPesquisaGeorreferenciada()){
			//Fazendo pesquisa georreferenciada
			listGeo = pesquisaGeorreferenciada();
			//Seta a variável, indicando que ao fim do processo, deverá fazer a intersecção dos resultados obtidos do Filtro com o Georeferenciamento
			fazerInterseccao = true;
		}

		//Removendo variáveis de georreferenciamento dos filters
		limpaFiltersGeorreferenciamento();

		//Fazendo pesquisa por filtro
		if(tipoPessoa != null){
			filters.put("tipoPessoa", tipoPessoa);
		}
		listFilter = new ArrayList<>();
		try {
			listFilter = pontoMonitoramentoBO.findFiltered((Class<PontoMonitoramento>)getModelInstance().getClass(), filters);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		//Aplicando intersecção ou não
		if(fazerInterseccao == true && listGeo != null){
			list = intersection(listGeo, listFilter);
		}else if(fazerInterseccao == true && listGeo == null){
			list = new ArrayList<PontoMonitoramento>();
		}else{
			list = listFilter;
		}

		return list;
	}

	private List<PontoMonitoramento> pesquisaGeorreferenciada() throws SGIException{
		//Variáveis
		String latGrau = null, latMin = null, latSeg = null, longGrau = null, longMin = null, longSeg = null;
		Integer codigoProjecao = null, margemErro = null;
		CorpoDagua corpoDagua = null;
		List<PontoMonitoramento> listPontos = null;
		List<Integer> pontosInt = null;

		//Mapeando valores para variáveis
		if(filters.containsKey("corpoDagua") && filters.get("corpoDagua") != null){
			corpoDagua = (CorpoDagua) filters.get("corpoDagua");
		}else{
			latGrau = filters.get("latGrau").toString();
			latMin = filters.get("latMin").toString();
			latSeg = filters.get("latSeg").toString();
			longGrau = filters.get("longGrau").toString();
			longMin = filters.get("longMin").toString();
			longSeg = filters.get("longSeg").toString();
			if(filters.containsKey("projecaoLocalizacaoPonto") && filters.get("projecaoLocalizacaoPonto") != null){
				codigoProjecao = Integer.parseInt(filters.get("projecaoLocalizacaoPonto").toString());
			}
			if(filters.containsKey("margemErro") && filters.get("margemErro") != null && !filters.get("margemErro").toString().isEmpty()){
				margemErro = Integer.parseInt(filters.get("margemErro").toString());
			}
		}

		//Pesquisando por Coordenadas
		if(latGrau != null && latMin != null && latSeg != null && longGrau != null && longMin != null && longSeg != null){
			if(margemErro == null){
				throw new SGIInfoException("Selecionar Margem de Erro.");
			}
			if(codigoProjecao == null){
				throw new SGIInfoException("Selecionar Projeção.");
			}
			//Adicionando sinal no grau
			latGrau = "-" + latGrau;
			longGrau = "-" + longGrau;
			//Chamando método para busca
			pontosInt = geoUtil.pesquisaPontosMonitoramentoPorCoordenada(latGrau, latMin, latSeg, longGrau, longMin, longSeg, codigoProjecao, margemErro);
		}else if(corpoDagua != null){
			List<CorpoDagua> listCorposDagua = new ArrayList<CorpoDagua>();

			//Caso o Corpo D'água seja Bacia ou Sub-Bacia, devem ser consideradas todos os Pontos de Monitoramento inclusos na Bacia ou Sub-Bacia, pois se tratam de um Corpo D'água representado por um polígono.
			if(tipoCorpoDaguaBO.findTiposCorposDaguaBySlugs(Arrays.asList("bacia", "subbacia")).contains(corpoDagua.getTipoCorpoDagua())){
				margemErro = 0;
			}else if (!corpoDagua.getTipoCorpoDagua().equals(tipoCorpoDaguaBO.findBySlug("aquifero"))){
			//Para os outros tipos de Corpo D'água, que são representados por uma linha, devem ser consideradas os Pontos de Monitoramento incluso no Corpo D'água ou em um raio de 1.000m (mil metros)
				margemErro = 1000;
				//Caso o Corpos D'água seja do tipo Rio, todos os seus Trechos de Rio são retornados para a pesquisa.
				if(corpoDagua.getTipoCorpoDagua().equals(tipoCorpoDaguaBO.findBySlug("rio")))
					listCorposDagua = corpoDaguaBO.getNodes(Integer.parseInt(corpoDagua.getId().toString()));
			}

			//Incluindo o ID do rio ou techo de rio
			listCorposDagua.add(corpoDagua);

			if(listCorposDagua != null && listCorposDagua.size() > 0){
				//Iterando para "transformar" em uma Lista de Integers com os Ids dos Corpos D'água onde a busca deve ser realizada
				List<Integer> listIdsTrechosDeRio = new ArrayList<Integer>();
				for(Integer i = 0; i < listCorposDagua.size(); i++){
					listIdsTrechosDeRio.add(listCorposDagua.get(i).getId());
				}

				//Chamando o método para a busca
				pontosInt = geoUtil.pesquisaPontoMonitoramentoPorCorposDagua(listIdsTrechosDeRio, margemErro);
			}
		}

		//Buscando no banco
		if(pontosInt != null && pontosInt.size() > 0){
			listPontos = pontoMonitoramentoBO.findByGeometries(pontosInt);
		}

		return listPontos;
	}

	private boolean isPesquisaGeorreferenciada(){
		boolean retorno = false;
		if(
			(filters.get("latGrau") != null && !filters.get("latGrau").toString().isEmpty() &&
			filters.get("latMin") != null && !filters.get("latMin").toString().isEmpty() &&
			filters.get("latSeg") != null && !filters.get("latSeg").toString().isEmpty() &&
			filters.get("longGrau") != null && !filters.get("longGrau").toString().isEmpty() &&
			filters.get("longGrau") != null && !filters.get("longMin").toString().isEmpty() &&
			filters.get("longSeg") != null && !filters.get("longSeg").toString().isEmpty()) ||
			filters.get("corpoDagua") != null
		){
			retorno = true;
		}
		return retorno;
	}

	private void limpaFiltersGeorreferenciamento(){
		filters.remove("projecaoLocalizacaoPonto");
		filters.remove("margemErro");
		filters.remove("corpoDagua");
		filters.remove("latGrau");
		filters.remove("latMin");
		filters.remove("latSeg");
		filters.remove("longGrau");
		filters.remove("longMin");
		filters.remove("longSeg");
	}
	
	@Override
	public String lazySearch() {
		if (coordenadaPesquisa.isValid()) {
			filters.put("coordenadaPonto", coordenadaPesquisa);
		}
		if(filters.get("identificacaoCliente") != null && tipoPessoa != null && !tipoPessoa.isEmpty()){
			filters.put("tipoPessoa", tipoPessoa);
		}
		return super.lazySearch();
	}	
	
	@Override
	public void clearFilters() {
		coordenadaPesquisa = new CoordenadaDMS();
		super.clearFilters();
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(PontoMonitoramento.class, pontoMonitoramentoBO, filters);
		}
	}
	
	public String getLatitudeSisla(){
		if(model.getLatitude() == null)
			return "";
		return model.getLatitude().replace("'", " ").replace("°", " ").replace("\"", " ");
	}

	public String getLongitudeSisla(){
		if(model.getLongitude() == null)
			return "";
		return model.getLongitude().replace("'", " ").replace("°", " ").replace("\"", " ");
	}

	/**
	 * @return the pontoMonitoramentoPadraoQualidade
	 */
	public PontoMonitoramentoPadraoQualidade getPontoMonitoramentoPadraoQualidade() {
		return pontoMonitoramentoPadraoQualidade;
	}

	/**
	 * @param pontoMonitoramentoPadraoQualidade the pontoMonitoramentoPadraoQualidade to set
	 */
	public void setPontoMonitoramentoPadraoQualidade(
			PontoMonitoramentoPadraoQualidade pontoMonitoramentoPadraoQualidade) {
		this.pontoMonitoramentoPadraoQualidade = pontoMonitoramentoPadraoQualidade;
	}

	/**
	 * @return the pontoMonitoramentoPadraoQualidades
	 */
	public List<PontoMonitoramentoPadraoQualidade> getPontoMonitoramentoPadraoQualidades() {
		return pontoMonitoramentoPadraoQualidades;
	}

	/**
	 * @param pontoMonitoramentoPadraoQualidades the pontoMonitoramentoPadraoQualidades to set
	 */
	public void setPontoMonitoramentoPadraoQualidades(
			List<PontoMonitoramentoPadraoQualidade> pontoMonitoramentoPadraoQualidades) {
		this.pontoMonitoramentoPadraoQualidades = pontoMonitoramentoPadraoQualidades;
	}

	/**
	 * @return the tipoPessoa
	 */
	public String getTipoPessoa() {
		return tipoPessoa;
	}

	/**
	 * @param tipoPessoa the tipoPessoa to set
	 */
	public void setTipoPessoa(String tipoPessoa) {
		this.tipoPessoa = tipoPessoa;
	}

	public void uploadImagens(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
	        event.setPhaseId(PhaseId.INVOKE_APPLICATION);
	        event.queue();
	    } else {
	    	if (dataInclusao == null) {
	    		facesUtil.addErrorMessage(null, "Data das imagens - Campo obrigatório");
	    		return;
	    	} 
	    	
	    	if (dataInclusao.after(new Date())) {
	    		facesUtil.addErrorMessage(null, "A Data da Imagem não pode ser maior que a data atual.");
	    		return;
	    	}	    	
	    	
			uploadImagem = new PontoMonitoramentoImagem();
			uploadImagem.setArquivo(uploadMB.doUpload(event));
			uploadImagem.setDataInclusao(dataInclusao);
			pontoMonitoramentoImagens.add(uploadImagem);
	    }
    }

	public List<PontoMonitoramentoImagem> getPontoMonitoramentoImagens() {
		return pontoMonitoramentoImagens;
	}

	public void setPontoMonitoramentoImagens(
			List<PontoMonitoramentoImagem> pontoMonitoramentoImagens) {
		this.pontoMonitoramentoImagens = pontoMonitoramentoImagens;
	}

	public PontoMonitoramentoImagem getImagemSelecionada() {
		return imagemSelecionada;
	}

	public void setImagemSelecionada(PontoMonitoramentoImagem imagemSelecionada) {
		this.imagemSelecionada = imagemSelecionada;
	}

	public void removeUploadedImage() throws SGIException {
		if (pontoMonitoramentoImagens.contains(imagemSelecionada)) {
			pontoMonitoramentoBO.deletePontoMonitoramentoImagem(getModel(), imagemSelecionada);
			pontoMonitoramentoImagens.remove(imagemSelecionada);
			uploadMB.removeFile(imagemSelecionada.getArquivo());
		}
	}

	private void removeImagensRelacionadas() {
		try {
			if (pontoMonitoramentoImagens.size() > 0) {
				for (PontoMonitoramentoImagem item : pontoMonitoramentoImagens) {
					uploadMB.removeFile(item.getArquivo());
				}
			}
		} catch (SGIException e) {
			e.printStackTrace();
		}
	}

	public String viewGaleria() throws SGIException {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um Ponto de Monitoramento para visualizar sua Galeria.");
			return viewDefault();
		} else {
			if (super.getConversation().isTransient()) {
				super.getConversation().begin();
			}
			pontoMonitoramentoImagens = pontoMonitoramentoBO.getPontoMonitoramentoImagems(model);
			return "galeriaDetail?faces-redirect=true";
		}
	}

	/**
	 * Método para intersecção de listas
	 * @param list1
	 * @param list2
	 * @return
	 */
	private <T> List<T> intersection(List<T> list1, List<T> list2) {
		List<T> list = new ArrayList<T>();

		for (T t : list1) {
			if(list2.contains(t)) {
				list.add(t);
			}
		}

		return list;
	}

	public Date getDataInclusao() {
		return dataInclusao;
	}

	public void setDataInclusao(Date dataInclusao) {
		this.dataInclusao = dataInclusao;
	}
	
	/**
	 * Método para impressão do(s) ponto(s) de monitoramento do plano de monitoramento selecioando
	 */
	public void imprimirPontoMonitoramento() {
		if (this.model != null && this.model.isPersistent()) {
			ReportUtil reportUtil = new ReportUtil();
			Connection conn = reportUtil.getConnection(); 
			try {
				JasperPrint print = pontoMonitoramentoBO.imprimirPontoMonitoramento(reportUtil.getCaminhoArquivo(), this.model, conn);
				reportUtil.viewRelatorio("application/pdf", print);
			} catch (Exception e) {
				e.printStackTrace();
				this.facesUtil.addErrorMessage(null, e.getMessage());
			} finally {
				try {
					conn.close();
				} catch (SQLException e2) {
					this.facesUtil.addErrorMessage(null, e2.getMessage());	
				}
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para esta operação.");
		}
	}
	
	/**
	 * Método para recuperar um Ponto de Monitoramento
	 * @param numero
	 * @return List<PontoMonitoramento>
	 */
	public List<PontoMonitoramento> autoComplete(String numero) {
		try {

			List<PontoMonitoramento> listPontos = pontoMonitoramentoBO.autoComplete(numero); 
//					demandaBO.autoCompleteDemanda(nome);

			if (listPontos != null && !listPontos.isEmpty()) {
				return listPontos;
			} else {
				return null;
			}

		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar pontos.");
			return null;
		}
	}

	public CoordenadaDMS getCoordenadaPesquisa() {
		return coordenadaPesquisa;
	}

	public void setCoordenadaPesquisa(CoordenadaDMS coordenadaPesquisa) {
		this.coordenadaPesquisa = coordenadaPesquisa;
	}
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
		this.model = pontoMonitoramentoBO.findById(PontoMonitoramento.class, id);

		viewDetail();
		
	}

	public String getJsessionid() {
		return jsessionid;
	}

	public void setJsessionid(String jsessionid) {
		this.jsessionid = jsessionid;
		String idSession = FacesUtil.getHttpSession().getId();
		FacesContext context = FacesUtil.getFacesContext();
		ConfigurableNavigationHandler handler = (ConfigurableNavigationHandler) context.getApplication().getNavigationHandler();
		
		if(!jsessionid.equals(idSession)) {
			handler.performNavigation("session_page");
		}
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
		this.model = pontoMonitoramentoBO.findByNumero(numero);
		viewDetail();
	}

	public List<CorpoDagua> getListCorpoDagua() {
		if(CollectionUtil.ehNuloOuVazio(this.corpoDaguaList)){
			this.corpoDaguaList = corpoDaguaBO.buscaCorposDAguaByTiposCorposDAgua(Arrays.asList(
					"aquifero",
                    "bacia",
                    "corixo",
                    "corrego",
                    "outros",
                    "ribeirao",
                    "rio",
                    "subbacia",
                    "vazante")
            );
		}
		return this.corpoDaguaList;
	}

	public List<CorpoDagua> getCorpoDaguaList() {
		return corpoDaguaList;
	}

	public void buildCorpoDaguaList() {
		List<CorpoDagua> corposDagua = new ArrayList<>();
		corpoDaguaList = getListCorpoDagua();
		for (CorpoDagua corpoDagua: corpoDaguaList) {
			List<CorpoDaguaMunicipio> municipios = corpoDaguaBO.getMunicipios(corpoDagua);
			if(municipios.size() > 0){
				for(CorpoDaguaMunicipio corpoDaguaMunicipio : municipios) {
					CorpoDagua c = new CorpoDagua();
					c.setNome(corpoDagua.getNome());
					c.setCorpoDaguaPai(corpoDagua.getCorpoDaguaPai());
					c.setId(corpoDagua.getId());
					c.setTipoCorpoDagua(corpoDagua.getTipoCorpoDagua());
					c.getCorpoDaguaPai().setCorpoDaguaPai(corpoDagua.getCorpoDaguaPai().getCorpoDaguaPai());
					c.setMunicipio(corpoDaguaMunicipio.getMunicipio().getNome());
					corposDagua.add(c);
				}
			} else {
				corposDagua.add(corpoDagua);
			}
		}
		corpoDaguaList = corposDagua;
	}

	public void setCorpoDaguaList(List<CorpoDagua> corpoDaguaList) {
		this.corpoDaguaList = corpoDaguaList;
	}

    public List<CorpoDaguaMunicipio> getMunicipiosList() {
        return municipiosList;
    }

    public void setMunicipiosList(List<CorpoDaguaMunicipio> municipiosList) {
        this.municipiosList = municipiosList;
    }

	public CorpoDagua getCorpoDagua() {
		return corpoDagua;
	}

	public void setCorpoDagua(CorpoDagua corpoDagua) {
		if (corpoDagua != null) {
			this.corpoDagua = new CorpoDagua();
			this.corpoDagua.setNome(corpoDagua.getNome());
            this.model.setCorpoDagua(corpoDagua);
		} else {
			if (model.isPersistent() || this.corpoDagua != null) {
				this.model.setNomeCorpoDagua(this.corpoDagua.getNome());
				if(this.model.getCorpoDagua() != null){
					this.model.getCorpoDagua().setNome(this.model.getNomeCorpoDagua());
					this.model.setCorpoDagua(null);
				}
			}
		}
	}
}
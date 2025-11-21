package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoDeclividadeClient;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoEmpreendimentoClient;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.util.FileSystemUtil;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.imasul.siriema.wrapper.DeclividadeWrapper;
import br.gov.ms.imasul.siriema.wrapper.RespostaConsultaWrapper;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.UploadUtil;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.io.ParseException;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.collections.CollectionUtils;
import org.javers.common.collections.Sets;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.SortOrder;
import org.primefaces.model.UploadedFile;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.File;
import java.io.IOException;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.*;

/**
 *
 */
@Named
@ConversationScoped
public class EmpreendimentoMB extends BaseMB<Empreendimento> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private PessoaEmpreendimento pessoaEmpreendimento = new PessoaEmpreendimento();

	private List<PessoaEmpreendimento> pessoaEmpreendimentos = new ArrayList<PessoaEmpreendimento>();

	@Inject
	private SearchPessoaMB searchPessoaMB;

	private EmpreendimentoMunicipio empreendimentoMunicipio = new EmpreendimentoMunicipio();

	private List<EmpreendimentoMunicipio> empreendimentoMunicipios = new ArrayList<EmpreendimentoMunicipio>();


	private EmpreendimentoImovel empreendimentoImovel = new EmpreendimentoImovel();

	private List<EmpreendimentoImovel> empreendimentoImoveis = new ArrayList<EmpreendimentoImovel>();

	private EmpreendimentoBacia empreendimentoBacia = new EmpreendimentoBacia();

	private List<EmpreendimentoBacia> empreendimentoBacias = new ArrayList<EmpreendimentoBacia>();

	private List<TipoEmpreendimento> tiposEmpreendimentoList = new ArrayList<>();

	private List<ProcessoEmpreendimento> processosEmpreendimento = new ArrayList<>();
	private List<ProcessoEmpreendimento> processosVinculados = new ArrayList<>();

	private boolean naoValidarEmpreendimentoRestricaoTerraIndigena;

	private List<Imovel> imoveisEmpreendimento = new ArrayList<>();

	private Pessoa proprietarioSelecionado;

	private Imovel imovelDoProprietarioSelecionado;

	@Inject
	ImovelMB imovelMB;

	@Inject
	private br.com.nexen.florestal.bo.EmpreendimentoBO empreendimentoProxy;

	@Inject
	TipoEmpreendimentoBO tipoEmpreendimentoBO;

	@EJB
	IEmpreendimentoBO empreendimentoBO;

	@Inject
	PessoaEmpreendimentoBO pessoaEmpreendimentoBO;

	@EJB
	ProcessoEmpreendimentoBO processoEmpreendimentoBO;

	@EJB
	IPessoaBO pessoaBO;

	@EJB
	IEmpreendimentoCarBO iCarBO;

	@EJB
	IEmpreendimentoAreaImovelBO areaImovelBO;

	@EJB
	IImovelBO imovelBO;

	@Inject
	MunicipioBO municipioBO;

	@Inject
	PendenciaProcessoBO pendenciaProcessoBO;

	@EJB
	IOficioPendenciaBO oficioPendenciaBO;

	@Inject
	ProcessoBO processoBO;

	@EJB
	IUcsSemShapeBO ucsSemShapeBO;

	@EJB
	ILicencaBO licencaBO;

	@Inject
	@PessoaLoggedIn
	IPessoa pessoaLoggedIn;

	@Inject
	private SecurityMB security;

	private UploadedFile shapeFileSHP;
	private UploadedFile shapeFileDBF;
	private UploadedFile shapeFileSHX;

	private String urlShapeFileSHP;
	private String urlShapeFileDBF;
	private String urlShapeFileSHX;

	private Projecao projecao;
	private String numeroCAR;
	private CAR carEmpreendimento;
	private Map<ClasseAreaImovel, Double> areasImovel = new HashMap<>();

	private ProcessoEmpreendimento processoEmpreendimento;

	private Boolean contemCAR = Boolean.FALSE;
	private Boolean pesquisaCar = true;

	public Boolean getShapeFoiProcessado() {
		return shapeFoiProcessado;
	}

	public void setShapeFoiProcessado(Boolean shapeFoiProcessado) {
		this.shapeFoiProcessado = shapeFoiProcessado;
	}

	private Boolean shapeFoiProcessado = false;

	@Inject
	private UploadUtil uploadUtil;

	private List<DeclividadeWrapper> declividadeWrappers = new ArrayList<>();

	private boolean responsal = false;
	private boolean viewDetailPossuiProcessoForaDosiriema = false;

	private boolean verificaMunicipioDoShape = false;

	private boolean necessitaShapeFile = true;

	private boolean tocaAPPemAUCRecomposicao;

	public boolean isVerificaMunicipioDoShape() {
		return verificaMunicipioDoShape;
	}

	public void setVerificaMunicipioDoShape(boolean verificaMunicipioDoShape) {
		this.verificaMunicipioDoShape = verificaMunicipioDoShape;
	}

	private Integer idDetail = 0;

	public Integer getIdDetail() {
		return idDetail;
	}

	public void setIdDetail(Integer idDetail) {
		if (idDetail != null) {
			this.model = empreendimentoBO.findById(Empreendimento.class, idDetail);
			if (model != null && model.isPersistent()) {
				this.setRelacao(this.model);
			}
			viewDetail();
		}
		this.idDetail = idDetail;
	}

	public br.com.nexen.florestal.bo.EmpreendimentoBO getEmpreendimentoProxy() {
		return empreendimentoProxy;
	}

	public void setEmpreendimentoProxy(
			br.com.nexen.florestal.bo.EmpreendimentoBO empreendimentoProxy) {
		this.empreendimentoProxy = empreendimentoProxy;
	}

	public EmpreendimentoMB() {
		orderListBy = "nome";
	}

	@PostConstruct
	private void init() {
		processoEmpreendimento = new ProcessoEmpreendimento();
	}


	@Override
	public String viewNew() {
		beginConversation();
		resetPessoaEmpreendimento();
		updateListTiposEmpreendimentosNaVisaoInternaAndExterna();
		return super.viewNew();
	}

	private void updateListTiposEmpreendimentosNaVisaoInternaAndExterna() {
		if (security.getLoggedIn().isTecnico()) {
			tiposEmpreendimentoList = tipoEmpreendimentoBO.findAll(TipoEmpreendimento.class, "nome");
		} else {
			tiposEmpreendimentoList = tipoEmpreendimentoBO.findTiposEmpreendimentoAtivo(model);

		}
	}

	private void resetPessoaEmpreendimento() {
		if (pessoaEmpreendimento == null) {
			pessoaEmpreendimento = new PessoaEmpreendimento();
		}

		if (!TipoPessoa.TECNICO.equals(security.getProfile())) {
			pessoaEmpreendimento.setPessoa((Pessoa)pessoaLoggedIn);
		}
	}

	public boolean isInterno(){
		return TipoPessoa.TECNICO.equals(security.getProfile());
	}

	public PessoaEmpreendimento getPessoaEmpreendimento() {
		return pessoaEmpreendimento;
	}


	public void setPessoaEmpreendimento(PessoaEmpreendimento pessoaEmpreendimento) {
		this.pessoaEmpreendimento = pessoaEmpreendimento;
	}

	public void getGeraCruzamentos() throws Exception{
		try {


			Geometry geoEmpreendimento = uniFeicoes();
			model.setWkt( geoEmpreendimento.toText() );
			empreendimentoBO.gerarCruzamentos( model );
			getBuscarCruzamentosApp();
			getBuscarCruzamentosAreasReservaLegal();
			getBuscarOutrosCruzamentos();
			getBuscarCruzamentosUcsSemShape();
			this.facesUtil.addInfoMessage( null, "Reprocessamento de sobreposições realizado com sucesso");

		} catch (Exception e) {
			this.facesUtil.addErrorMessage( null, "Ocorreu algum erro ao reprocessar sobreposições" + (e.getMessage() != null ? " : " + e.getMessage() : "") );

		}

	}

	public List<PessoaEmpreendimento> getPessoaEmpreendimentos() {
		return pessoaEmpreendimentos;
	}


	public void setPessoaEmpreendimentos(List<PessoaEmpreendimento> pessoaEmpreendimentos) {
		this.pessoaEmpreendimentos = pessoaEmpreendimentos;
	}

	public void addPessoaEmpreendimento() {
		pessoaEmpreendimento.setPessoa(searchPessoaMB.getAutoCompleteSelected());

		validacaoUtil.assertRequired(pessoaEmpreendimento.getPessoa(), "Pessoa - Preenchimento obrigatório");
		validacaoUtil.assertRequired(pessoaEmpreendimento.getPapel(), "Papel - Preenchimento obrigatório");
		if (!validacaoUtil.isValid()) return;

		if (this.pessoaEmpreendimentos != null && !pessoaEmpreendimentos.isEmpty()) {
			int count = 0;
			for (PessoaEmpreendimento obj : pessoaEmpreendimentos) {
				if (obj.getPessoa().equals(pessoaEmpreendimento.getPessoa())) {
					facesUtil.addWarningMessage(null, "A pessoa escolhida já associada ao empreendimento.");
					return;
				}
				// garante que apenas um requerente seja selecionado.
				if (obj.getPapel().getCodigo().equalsIgnoreCase(Papel.REQUERENTE)) {
					count++;
				}
			}
			if (count > 0 && pessoaEmpreendimento.getPapel().getCodigo().equals("requerente")) {
				facesUtil.addWarningMessage(null, "O empreendimento só pode possuir um requerente.");
				return;
			}
		}

		if (pessoaEmpreendimento.getPapel().getCodigo().equals("responsavel_tecnico")
				&& pessoaEmpreendimento.getPessoa().getTipo().equals(TipoPessoa.JURIDICA)) {
			facesUtil.addWarningMessage(null, "Apenas pessoas físicas podem assumir o papel de responsável técnico de um empreendimento.");
			return;
		}

		pessoaEmpreendimentos.add(pessoaEmpreendimento);
		pessoaEmpreendimento = new PessoaEmpreendimento();
		searchPessoaMB.setAutoCompleteSelected(null);
	}

	public void deletePessoaEmpreendimento(PessoaEmpreendimento pessoaEmpreendimento) {
		pessoaEmpreendimentos.remove(pessoaEmpreendimento);
		resetPessoaEmpreendimento();
	}

	public void addEmpreendimentoImovel() {
		empreendimentoImovel.setImovel(imovelMB.getImovelSelected());

		if (!validacaoUtil.assertRequired(empreendimentoImovel.getImovel(), "Imóvel - Preenchimento obrigatório")
				.assertRequired(empreendimentoImovel.getPapelEmpreendimentoImovel(), "Papel - Preenchimento obrigatório")
				.isValid()) return;

		if (this.empreendimentoImoveis != null && !this.empreendimentoImoveis.isEmpty()) {
			for (EmpreendimentoImovel obj : this.empreendimentoImoveis) {
				if (obj.getImovel().equals(empreendimentoImovel.getImovel())) {
					this.facesUtil.addWarningMessage(null, "Imóvel já associado.");
					return;
				}
			}
		}

		empreendimentoImoveis.add(empreendimentoImovel);
		empreendimentoImovel = new EmpreendimentoImovel();
		imovelMB.setImovelSelected(null);
	}

	public void deleteEmpreendimentoImovel(EmpreendimentoImovel empreendimentoImovel) {
		empreendimentoImoveis.remove(empreendimentoImovel);
	}

	public void addEmpreendimentoBacia() {
		if (!validacaoUtil.assertRequired(empreendimentoBacia.getBacia(), "Bacia - Preenchimento obrigatório").isValid())
			return;

		if (this.empreendimentoBacias != null && !empreendimentoBacias.isEmpty()) {
			for (EmpreendimentoBacia obj : empreendimentoBacias) {
				if (obj.getBacia().equals(empreendimentoBacia.getBacia())) {
					facesUtil.addWarningMessage(null, "Bacia já associada.");
					return;
				}
			}
		}

		empreendimentoBacias.add(empreendimentoBacia);
		empreendimentoBacia = new EmpreendimentoBacia();
	}

	public void deleteEmpreendimentoBacia(EmpreendimentoBacia empreendimentoBacia) {
		empreendimentoBacias.remove(empreendimentoBacia);
	}

	public void addMunicipio() {
		if (!validacaoUtil.assertRequired(empreendimentoMunicipio.getMunicipio(), "Município - Preenchimento obrigatório").isValid())
			return;

		if (this.empreendimentoMunicipios != null && !empreendimentoMunicipios.isEmpty()) {
			for (EmpreendimentoMunicipio obj : empreendimentoMunicipios) {
				if (obj.getMunicipio().equals(empreendimentoMunicipio.getMunicipio())) {
					facesUtil.addWarningMessage(null, "Município já associado.");
					return;
				}
			}
		}
		empreendimentoMunicipios.add(empreendimentoMunicipio);
		empreendimentoMunicipio = new EmpreendimentoMunicipio();
	}

	public void deleteMunicipio(EmpreendimentoMunicipio municipio) {
		empreendimentoMunicipios.remove(municipio);
		if (empreendimentoMunicipios.size() == 0) {
			setVerificaMunicipioDoShape(false);
		}
	}

	public EmpreendimentoMunicipio getEmpreendimentoMunicipio() {
		return empreendimentoMunicipio;
	}


	public void setEmpreendimentoMunicipio(EmpreendimentoMunicipio empreendimentoMunicipio) {
		this.empreendimentoMunicipio = empreendimentoMunicipio;
	}


	public List<EmpreendimentoMunicipio> getEmpreendimentoMunicipios() {
		return empreendimentoMunicipios;
	}


	public void setEmpreendimentoMunicipios(List<EmpreendimentoMunicipio> empreendimentoMunicipios) {
		this.empreendimentoMunicipios = empreendimentoMunicipios;
	}

	public EmpreendimentoImovel getEmpreendimentoImovel() {
		return empreendimentoImovel;
	}

	public void setEmpreendimentoImovel(EmpreendimentoImovel empreendimentoImovel) {
		this.empreendimentoImovel = empreendimentoImovel;
	}

	public List<EmpreendimentoImovel> getEmpreendimentoImoveis() {
		return empreendimentoImoveis;
	}

	public void setEmpreendimentoImoveis(
			List<EmpreendimentoImovel> empreendimentoImoveis) {
		this.empreendimentoImoveis = empreendimentoImoveis;
	}

	public EmpreendimentoBacia getEmpreendimentoBacia() {
		return empreendimentoBacia;
	}

	public void setEmpreendimentoBacia(EmpreendimentoBacia empreendimentoBacia) {
		this.empreendimentoBacia = empreendimentoBacia;
	}

	public List<EmpreendimentoBacia> getEmpreendimentoBacias() {
		return empreendimentoBacias;
	}

	public void setEmpreendimentoBacias(
			List<EmpreendimentoBacia> empreendimentoBacias) {
		this.empreendimentoBacias = empreendimentoBacias;
	}

	public String save() {
		return save(true);
	}

	public String save(Boolean endConversation) {

		try {
			if (pessoaEmpreendimentos.isEmpty()) {
				validacaoUtil.assertRequired(pessoaEmpreendimento.getPapel(), "Papel - Preenchimento obrigatório");
				resetPessoaEmpreendimento();
			}

			handleUpload();

			try {
				this.model.setProjecao(projecao);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			String naoValidar = naoValidarEmpreendimentoRestricaoTerraIndigena ? "empreendimento_restricao_terraindigena" : null;
			naoValidar += ";arearestrita";
			Geometry geoEmpreendimento = uniFeicoes();
			empreendimentoBO.save(model, carEmpreendimento, contemCAR, empreendimentoBacias, empreendimentoMunicipios, pessoaEmpreendimentos, naoValidar, processosEmpreendimento,geoEmpreendimento);

			endConversation();
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null,"Ocorreu algum erro ao salvar empreendimento" + (e.getMessage() != null ? " : " + e.getMessage() : ""));

			return null;
		}
		catch (Exception e) {
			this.facesUtil.addErrorMessage(null,"Ocorreu algum erro ao salvar empreendimento" + (e.getMessage() != null ? " : " + e.getMessage() : ""));

			return null;
		}
		return facesUtil.redirectToPageWithMessage(viewDefaultRedirect(), "Operação realizada com sucesso.", SGIException.Level.INFO);
	}

	@Override
	public String viewEdit() {
		if (model == null){
			facesUtil.addErrorMessage(null, "Favor selecionar um Empreendimento. ");
			return null;
		}

		// verifica, caso esteja no ambiente externo, se o empreendimento pode ou nao ser editado
		if (!TipoPessoa.TECNICO.equals(security.getProfile())) {
			String msg = empreendimentoProxy.podeEditar(this.model.getId());
			if(msg != null){
				facesUtil.addWarningMessage(null, msg);
				return null;
			}
		}

		if(!security.getProfile().equals(TipoPessoa.TECNICO)){
			try {
				validaEdicaoEmpreendimentoDeLicenciamentoAmbiental(model);
			}catch (SGIException e) {
				facesUtil.addWarningMessage(null,e.getMessage());
				e.printStackTrace();
				return null;
			}
		}

		try {
			validaSeJaTemLicencaEmitida(model);
		}catch (SGIException e) {
			facesUtil.addWarningMessage(null,e.getMessage());
			e.printStackTrace();
			return null;
		}


		if (model.getShapeFileSHP() != null && model.getShapeFileSHX() != null && model.getShapeFileDBF() != null) {

			this.urlShapeFileSHX = model.getShapeFileSHX();
			this.urlShapeFileSHP = model.getShapeFileSHP();
			this.urlShapeFileDBF = model.getShapeFileDBF();
			this.projecao = model.getProjecao();

			setVerificaMunicipioDoShape(true);
		}

		this.setRelacao(this.model);
		setEmpreendimentoImovelParaVisualizar();
		updateListTiposEmpreendimentosNaVisaoInternaAndExterna();

		contemCAR = model.getCar() != null;
		if(model.getContemObrasLineares() == null){
			model.setContemObrasLineares(!contemCAR);
		}

		return super.viewEdit();
	}

	private void setEmpreendimentoImovelParaVisualizar() {
		for (EmpreendimentoImovel empreendimentoImovelEdicao: model.getEmpreendimentoImoveis()) {
			empreendimentoImovel = empreendimentoImovelEdicao;
		}
	}

	private void validaSeJaTemLicencaEmitida(Empreendimento model) throws SGIException {

		List<Processo> processos = processoBO.findAllByEmpreendimento(model);
		for (Processo processo :processos) {
			List<Licenca> licencas = licencaBO.findAllByPkProcesso(processo.getPkProcesso());
			for (Licenca licenca :licencas) {
				if(!Arrays.asList(SituacaoLicenca.RASCUNHO,SituacaoLicenca.CANCELADA).contains(licenca.getSituacao()) ){
					throw new SGIWarnException("Não é permitido editar um empreendimento que encontra-se " +
							"vinculado a um processo no qual já foi emitida uma licença. Em caso de dúvidas entre em contato com ÓRGÃO AMBIENTAL.");
				}
			}
		}

	}

	public boolean processoEstaFormado(Processo processo){
		return !TipoEtapa.PRE_PROCESSO.equals(processo.getCaminho().getEtapa().getTipo());
	}

	private void validaEdicaoEmpreendimentoDeLicenciamentoAmbiental(Empreendimento model)throws SGIException{
		boolean passouNaValidacao = false;
		List<Processo> processos = processoBO.findProcessoByEmpreeendimento(model);
		if(CollectionUtils.isEmpty(processos)){
			passouNaValidacao = true;
		} else{
			for (Processo processo :processos) {

				if ((EmissaoLicenca.MANUAL).equals(processo.getTipoProcesso().getEmissaoLicenca())){
					List<PendenciaProcesso> pendencias = pendenciaProcessoBO.findPendenciaAbertaByProcesso(processo.getId());
					List<OficioPendencia> oficioPendencias = oficioPendenciaBO.findOficioPendenciaEnviadoByProcesso(processo.getId());

					if (( !processoEstaFormado(processo) && (!Processo.StatusPagamento.Pago.equals(processo.getStatusPagamento()) || CollectionUtils.isNotEmpty(pendencias) ))
							|| ( processoEstaFormado(processo) && CollectionUtils.isNotEmpty(oficioPendencias))) {
						passouNaValidacao = true;
					}

				} else if ((EmissaoLicenca.AUTOMATICO).equals(processo.getTipoProcesso().getEmissaoLicenca())){
					List<Licenca> licencas = licencaBO.findAllByProcessoESituacoes(processo,
							EnumSet.of(SituacaoLicenca.EMITIDA, SituacaoLicenca.SUSPENSA));
					if (!licencas.isEmpty()){
						throw new SGIWarnException("Não é permitido editar um empreendimento que encontra-se " +
								"vinculado a um processo no qual já foi emitida uma licença. Em caso de duvidas entre em contato com ÓRGÃO AMBIENTAL.");
					}else {
						passouNaValidacao = true;
					}
				}
			}
		}

		if (!passouNaValidacao){
			throw new SGIWarnException("Não é permitido editar um empreendimento que encontra-se " +
					"vinculado a um processo em análise! Para edição, solicite ao técnico responsável a " +
					"abertura de uma pendência.");
		}
	}

	@Override
	public String viewDetail() {
		if (model == null){
			facesUtil.addErrorMessage(null, "Favor selecionar um Empreendimento. ");
			return null;
		}
		this.setRelacao(this.model);
		updateListTiposEmpreendimentosNaVisaoInternaAndExterna();
		contemCAR = model.getCar() != null;

		/*try {
			Geometry geoEmpreendimento = uniFeicoes();
			if(geoEmpreendimento != null && geoEmpreendimento.toText() != null) {
				model.setWkt(geoEmpreendimento.toText());
				declividadeWrappers = new MicroServiceGeoDeclividadeClient().getDeclividadeSobreEmpreendimento(model.getWkt(),
						Integer.parseInt(model.getProjecao().getCodigo()));
			}
		} catch (Exception e) {
			throw new SGIWarnException("Erro ao gerar Declividade");
		}*/

		return super.viewDetail();
	}

	public List<CruzamentoEmpreendimento> getBuscarCruzamentosApp() {
		List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos =
				empreendimentoBO.findAllCruzamentos( model.getId() );
		List<CruzamentoEmpreendimento> cruzamentoEmpreendimentoList = new ArrayList<>(  );
		for (CruzamentoEmpreendimento cruzamentoEmpreendimento: cruzamentoEmpreendimentos) {
			if(cruzamentoEmpreendimento.getClasse() != null &&
					cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() == 1){
				cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
			}
		}

		return cruzamentoEmpreendimentoList;
	}
	public List<CruzamentoEmpreendimento> getBuscarCruzamentosAreasReservaLegal(){
		List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos =
				empreendimentoBO.findAllCruzamentos( model.getId() );
		List<CruzamentoEmpreendimento> cruzamentoEmpreendimentoList = new ArrayList<>(  );
		for (CruzamentoEmpreendimento cruzamentoEmpreendimento: cruzamentoEmpreendimentos) {
			if(cruzamentoEmpreendimento.getClasse() != null &&
					cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() == 3){
				cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
			}
		}
		return cruzamentoEmpreendimentoList;
	}
	public List<UcsSemShape> getBuscarCruzamentosUcsSemShape(){
		List<UcsSemShape> ucsSemShapes = new ArrayList<>();
		if(model.getEmpreendimentoMunicipios() != null && !model.getEmpreendimentoMunicipios().isEmpty()){
			for(EmpreendimentoMunicipio empreendimento : model.getEmpreendimentoMunicipios()){
				List<UcsSemShape> temp = new ArrayList<>();
				temp = ucsSemShapeBO.findAllInMunicipio( empreendimento.getMunicipio().getCodigoIBGE());
				if (!temp.isEmpty()) ucsSemShapes.addAll(temp);
			}
		}
		return ucsSemShapes;
	}
	public List<CruzamentoEmpreendimento> getBuscarOutrosCruzamentos(){
		List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos =
				empreendimentoBO.findAllCruzamentos( model.getId() );
		List<CruzamentoEmpreendimento> cruzamentoEmpreendimentoList = new ArrayList<>(  );
		String terraIndigena = "";
		String ucs = "";
		String zas = "";
//		String rioTaquari = ""; Product Backlog Item 256979 - esconder essa consulta
		String prataFormoso = "";
		String bioma = "";
		String biomaMataAtlantica = "";
		String areaEmbargada = "";
//		String areaUsoRestrito = ""; Product Backlog Item 258946 - Ocultar consulta "Uso Restrito" da tela do empreendimento
		String zasDoisKm = "";
		String zasTresKm = "";
		String areaUsoRestritoPantanal = "";
		String iphan = "";

		DecimalFormat df = new DecimalFormat("0.0000");
		df.setRoundingMode( RoundingMode.HALF_EVEN);
		for (CruzamentoEmpreendimento cruzamentoEmpreendimento: cruzamentoEmpreendimentos) {

			if(cruzamentoEmpreendimento.getClasse() == null || (cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() != 1
					&& cruzamentoEmpreendimento.getClasse().getGrupo().getCodigo() != 3)){

				if(cruzamentoEmpreendimento.getDescricaoArea().equals("Terras Indígenas") &&
						cruzamentoEmpreendimento.getValorArea() > 0){
					terraIndigena = terraIndigena + cruzamentoEmpreendimento.getNomeArea()+
							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
				}

				if(cruzamentoEmpreendimento.getDescricaoArea().equals("Unidades de Conservação") &&
						cruzamentoEmpreendimento.getValorArea() > 0){
					ucs = ucs + cruzamentoEmpreendimento.getNomeArea()+
							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
				}

				if( (cruzamentoEmpreendimento.getDescricaoArea().equals("Bacia do Rio Formoso e Prata")
						|| cruzamentoEmpreendimento.getDescricaoArea().equals("Área de Uso Restrito - Decreto Normativo 15.661 de 04 de maio de 2021")
					) && cruzamentoEmpreendimento.getValorArea() > 0) {
					prataFormoso = prataFormoso + cruzamentoEmpreendimento.getNomeArea()+
							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
				}
//				if(cruzamentoEmpreendimento.getDescricaoArea().equals("Área do Entorno do Rio Taquari 0-3 km")
//						&& cruzamentoEmpreendimento.getValorArea() > 0) {
//					rioTaquari = rioTaquari + cruzamentoEmpreendimento.getNomeArea()+
//							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
//									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
//				}

				if(cruzamentoEmpreendimento.getDescricaoArea().equals("Biomas")
						&& cruzamentoEmpreendimento.getValorArea() > 0) {
					bioma = bioma + cruzamentoEmpreendimento.getNomeArea()+
							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
				}
				if(cruzamentoEmpreendimento.getDescricaoArea().equals("Bioma Mata Atlântica (Lei 11.428 de 12/2006)")
						&& cruzamentoEmpreendimento.getValorArea() > 0) {
					biomaMataAtlantica = biomaMataAtlantica + cruzamentoEmpreendimento.getNomeArea()+
							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
				}

				if(cruzamentoEmpreendimento.getDescricaoArea().equals("Zonas de Amortecimento")
						&& cruzamentoEmpreendimento.getValorArea() > 0) {
					zas = zas + cruzamentoEmpreendimento.getNomeArea()+
							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
				}

				if(cruzamentoEmpreendimento.getDescricaoArea().equals("ZAs (Resol. Conama 428 0-3km)")
						&& cruzamentoEmpreendimento.getValorArea() > 0) {
					zasTresKm = zasTresKm + cruzamentoEmpreendimento.getNomeArea()+
							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
				}

				if(cruzamentoEmpreendimento.getDescricaoArea().equals("ZAs (Resol. Conama 428 0-2km)")
						&& cruzamentoEmpreendimento.getValorArea() > 0) {
					zasDoisKm = zasDoisKm + cruzamentoEmpreendimento.getNomeArea()+
							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
				}
//				if(cruzamentoEmpreendimento.getDescricaoArea().equals("Uso Restrito")
//						&& cruzamentoEmpreendimento.getValorArea() > 0) {
//					areaUsoRestrito = areaUsoRestrito + cruzamentoEmpreendimento.getNomeArea()+
//							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
//									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
//				}
				if(cruzamentoEmpreendimento.getDescricaoArea().equals("Áreas Embargadas")
						&& cruzamentoEmpreendimento.getValorArea() > 0) {
					areaEmbargada = areaEmbargada + cruzamentoEmpreendimento.getNomeArea()+
							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
				}

				if(cruzamentoEmpreendimento.getDescricaoArea().equals("ÁREA DE USO RESTRITO DO PANTANAL")
						&& cruzamentoEmpreendimento.getValorArea() > 0) {
					areaUsoRestritoPantanal = areaUsoRestritoPantanal + ""+
							( "(" + df.format(cruzamentoEmpreendimento.getValorArea())+ " / "
									+df.format(cruzamentoEmpreendimento.getPorcentagemArea())+ "%" + ")" ) + ", ";
				}

				if(cruzamentoEmpreendimento.getDescricaoArea().equals("Iphan")
						&& cruzamentoEmpreendimento.getValorArea() >= 0) {
					iphan = iphan + cruzamentoEmpreendimento.getNomeArea()+ ", ";
				}
				if(cruzamentoEmpreendimento.getClasse() != null){
					cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
				}
			}
		}

		if(!terraIndigena.isEmpty()) {
			terraIndigena = terraIndigena
					.substring(0, terraIndigena.length() - 2);
			CruzamentoEmpreendimento cruzamentoEmpreendimentoI = new CruzamentoEmpreendimento(
					null, null, 0.0000d, 0.0000d, "Terras Indígenas", terraIndigena, false,
					0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoI );
		}else{
			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
					null,
					null, 0.0000d, 0.0000d,
					"Terras Indígenas", "---", false, 0.0000d, 0.0000d );
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
		}

		if(!ucs.isEmpty()) {
			ucs = ucs
					.substring(0, ucs.length() - 2);
			CruzamentoEmpreendimento cruzamentoEmpreendimentoU = new CruzamentoEmpreendimento(
					null, null,
					0.0000d,
					0.0000d,
					"Unidades de Conservação", ucs, false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoU );
		}else{
			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
					null,
					null, 0.0000d, 0.0000d,
					"Unidades de Conservação", "---", false, 0.0000d, 0.0000d );
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
		}

		if(!prataFormoso.isEmpty()) {
			prataFormoso = prataFormoso
					.substring(0, prataFormoso.length() - 2);
			CruzamentoEmpreendimento cruzamentoEmpreendimentoZ = new CruzamentoEmpreendimento(
					null, null, 0.0000d,
					0.0000d, "Área de Uso Restrito - Decreto Normativo 15.661 de 04 de maio de 2021",
					prataFormoso, false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoZ );
		}else{
			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
					null,
					null, 0.0000d, 0.0000d,
					"Área de Uso Restrito - Decreto Normativo 15.661 de 04 de maio de 2021", "---" ,false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
		}

//		if(!rioTaquari.isEmpty()) {
//			rioTaquari = rioTaquari
//					.substring(0, rioTaquari.length() - 2);
//			CruzamentoEmpreendimento cruzamentoEmpreendimentoZ = new CruzamentoEmpreendimento(
//					null, null, 0.0000d,
//					0.0000d, "Área do Entorno do Rio Taquari 0-3 km",
//					rioTaquari, false, 0.0000d, 0.0000d);
//			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoZ );
//		}else{
//			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
//					null,
//					null, 0.0000d, 0.0000d,
//					"Área do Entorno do Rio Taquari 0-3 km", "---" ,false, 0.0000d, 0.0000d);
//			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
//		}

		if(!bioma.isEmpty()) {
			bioma = bioma
					.substring(0, bioma.length() - 2);
			CruzamentoEmpreendimento cruzamentoEmpreendimentoZ = new CruzamentoEmpreendimento(
					null, null, 0.0000d,
					0.0000d, "Biomas",
					bioma, false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoZ );
		}else{
			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
					null,
					null, 0.0000d, 0.0000d,
					"Biomas", "---" ,false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
		}

		if(!biomaMataAtlantica.isEmpty()) {
			biomaMataAtlantica = biomaMataAtlantica
					.substring(0, biomaMataAtlantica.length() - 2);
			CruzamentoEmpreendimento cruzamentoEmpreendimentoZ = new CruzamentoEmpreendimento(
					null, null, 0.0000d,
					0.0000d, "Bioma Mata Atlântica (Lei 11.428 de 12/2006)",
					biomaMataAtlantica, false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoZ );
		}else{
			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
					null,
					null, 0.0000d, 0.0000d,
					"Bioma Mata Atlântica (Lei 11.428 de 12/2006)", "---" ,false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
		}

		if(!areaEmbargada.isEmpty()) {
			areaEmbargada = areaEmbargada
					.substring(0, areaEmbargada.length() - 2);
			CruzamentoEmpreendimento cruzamentoEmpreendimentoZ = new CruzamentoEmpreendimento(
					null, null, 0.0000d,
					0.0000d, "Áreas Embargadas",
					areaEmbargada, false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoZ );
		}else{
			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
					null,
					null, 0.0000d, 0.0000d,
					"Áreas Embargadas", "---" ,false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
		}

		if(!zas.isEmpty()) {
			zas = zas
					.substring(0, zas.length() - 2);
			CruzamentoEmpreendimento cruzamentoEmpreendimentoZ = new CruzamentoEmpreendimento(
					null, null, 0.0000d,
					0.0000d, "Zonas de Amortecimento",
					zas, false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoZ );
		}else{
			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
					null,
					null, 0.0000d, 0.0000d,
					"Zonas de Amortecimento", "---" ,false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
		}

		if(!zasDoisKm.isEmpty()) {
			zasDoisKm = zasDoisKm
					.substring(0, zasDoisKm.length() - 2);
			CruzamentoEmpreendimento cruzamentoEmpreendimentoZ = new CruzamentoEmpreendimento(
					null, null, 0.0000d,
					0.0000d, "ZAs (Resol. Conama 428 0-2km)",
					zasDoisKm, false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoZ );
		}else{
			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
					null,
					null, 0.0000d, 0.0000d,
					"ZAs (Resol. Conama 428 0-2km)", "---" ,false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
		}

		if(!zasTresKm.isEmpty()) {
			zasTresKm = zasTresKm
					.substring(0, zasTresKm.length() - 2);
			CruzamentoEmpreendimento cruzamentoEmpreendimentoZ = new CruzamentoEmpreendimento(
					null, null, 0.0000d,
					0.0000d, "ZAs (Resol. Conama 428 0-3km)",
					zasTresKm, false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoZ );
		}else{
			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
					null,
					null, 0.0000d, 0.0000d,
					"ZAs (Resol. Conama 428 0-3km)", "---" ,false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
		}

//		if(!areaUsoRestrito.isEmpty()) {
//			areaUsoRestrito = areaUsoRestrito
//					.substring(0, areaUsoRestrito.length() - 2);
//			CruzamentoEmpreendimento cruzamentoEmpreendimentoZ = new CruzamentoEmpreendimento(
//					null, null, 0.0000d,
//					0.0000d, "Uso Restrito",
//					areaUsoRestrito, false, 0.0000d, 0.0000d);
//			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoZ );
//		}else{
//			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
//					null,
//					null, 0.0000d, 0.0000d,
//					"Uso Restrito", "---" ,false, 0.0000d, 0.0000d);
//			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
//		}

		if(!areaUsoRestritoPantanal.isEmpty()) {
			areaUsoRestritoPantanal = areaUsoRestritoPantanal
					.substring(0, areaUsoRestritoPantanal.length() - 2);
			CruzamentoEmpreendimento cruzamentoEmpreendimentoZ = new CruzamentoEmpreendimento(
					null, null, 0.0000d,
					0.0000d, "Área de Uso Restrito do Pantanal",
					areaUsoRestritoPantanal, false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoZ );
		}else{
			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
					null,
					null, 0.0000d, 0.0000d,
					"Área de Uso Restrito do Pantanal", "---" ,false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
		}
		if(!iphan.isEmpty()) {
			iphan = iphan
					.substring(0, iphan.length() - 2);
			CruzamentoEmpreendimento cruzamentoEmpreendimentoZ = new CruzamentoEmpreendimento(
					null, null, 0.0000d,
					0.0000d, "IPHAN",
					iphan, false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimentoZ );
		}else{
			CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
					null,
					null, 0.0000d, 0.0000d,
					"IPHAN", "---" ,false, 0.0000d, 0.0000d);
			cruzamentoEmpreendimentoList.add( cruzamentoEmpreendimento );
		}
		return cruzamentoEmpreendimentoList;
	}

	public void setRelacao(Empreendimento empreendimento) {
		carEmpreendimento = empreendimento.getCar();
		empreendimentoImoveis = empreendimentoBO.getEmpreendimentoImoveis(empreendimento);
		processosEmpreendimento = processoEmpreendimentoBO.getProcessosVinculados(empreendimento);
		empreendimentoBacias = empreendimentoBO.getEmpreendimentoBacias(empreendimento);
		processosVinculados = processoEmpreendimentoBO.getProcessosVinculadosByCar(empreendimento);
		empreendimentoMunicipios = empreendimentoBO.getEmpreendimentoMunicipios(empreendimento);
		pessoaEmpreendimentos = empreendimentoBO.getPessoaEmpreendimentos(empreendimento);
	}

	public UploadedFile getShapeFileSHP() {
		return shapeFileSHP;
	}

	public void setShapeFileSHP(UploadedFile shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	public UploadedFile getShapeFileDBF() {
		return shapeFileDBF;
	}

	public void setShapeFileDBF(UploadedFile shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	public UploadedFile getShapeFileSHX() {
		return shapeFileSHX;
	}

	public void setShapeFileSHX(UploadedFile shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}

	public Pessoa primeiroRequerente(Empreendimento e) {
		Pessoa result = null;
		if (e != null) {
			List<Pessoa> pessoas = pessoaEmpreendimentoBO.findPrimeiroRequerenteByEmpreendimentoId(e.getId());
			if (pessoas.size() > 0) {
				result = pessoas.get(0);
			}
		}
		return result;
	}

	@Override
	public void loadList() {
		if (security.getProfile().equals(TipoPessoa.TECNICO)) {
			list = empreendimentoBO.findAll(Empreendimento.class, orderListBy);
		} else {
			list = empreendimentoBO.findAllByPessoa((Pessoa) pessoaLoggedIn);
		}
	}

	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<Empreendimento>() {
			/**
			 *
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public List<Empreendimento> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
				if (security.getProfile().equals(TipoPessoa.TECNICO)) {
					datasource = empreendimentoBO.findAll(Empreendimento.class, startingAt, maxPerPage, sortOrder.toString(), sortField);
					if (getRowCount() == 0) {
						setRowCount(empreendimentoBO.getRowCount(Empreendimento.class).intValue());
					}
				} else {
					datasource = empreendimentoBO.findAllByPessoa((Pessoa) pessoaLoggedIn, startingAt, maxPerPage);
					if (getRowCount() == 0) {
						setRowCount(empreendimentoBO.findAllByPessoa((Pessoa) pessoaLoggedIn).size());
					}
				}

				setPageSize(maxPerPage);

				return datasource;
			}
		};
	}

	@Override
	public String viewFilter() {
		if (!security.getProfile().equals(TipoPessoa.TECNICO)) {
			filters.put("pessoa", pessoaLoggedIn);
		}
		return super.viewFilter();
	}

	@Override
	public void clearFilters() {
		super.clearFilters();
		searchPessoaMB.setAutoCompleteSelected(null);
		searchPessoaMB.setPessoaFisica(null);
		searchPessoaMB.setPessoaJuridica(null);
		pesquisaCar = true;
		if (!security.getProfile().equals(TipoPessoa.TECNICO)) {
			filters.put("pessoa", pessoaLoggedIn);
		}
	}


	public boolean validatePessoaEmpreendimento() {
		validacaoUtil.assertRequired(pessoaEmpreendimento.getPessoa(), "Responsável - Preenchimento obrigatório");
		validacaoUtil.assertRequired(pessoaEmpreendimento.getPapel(), "Papel - Preenchimento obrigatório");
		if (!validacaoUtil.isValid()) return false;

		try {
			pessoaEmpreendimentos.add(pessoaEmpreendimento);
			pessoaEmpreendimento = new PessoaEmpreendimento();

			return true;
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return false;
	}

	public IPessoa getPessoaLoggedIn() {
		return pessoaLoggedIn;
	}

	public List<Empreendimento> listByRequerente(Pessoa req) {
		if (req == null) {
			return null;
		}
		return empreendimentoBO.findAllByRequerente(req);
	}

	public boolean isResponsal() {
		if (searchPessoaMB.getAutoCompleteSelected() != null)
			responsal = true;
		else
			responsal = false;
		return responsal;
	}

	public void setResponsal(boolean responsal) {
		this.responsal = responsal;
	}

	@Override
	public String search() {
		validaFiltroNomeImovelOuNumeroCar();
		if (searchPessoaMB.getAutoCompleteSelected() != null) {
			filters.put("pessoa", searchPessoaMB.getAutoCompleteSelected());
		}
		if (!filters.isEmpty()) {
			beginConversation();

			try {
				list = empreendimentoBO.findFiltered(Empreendimento.class, filters, orderListBy);
				if (FacesUtil.getFacesContext().getMessageList().size() != 0)
					return null;
			} catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}

	@Override
	public String lazySearch() {
		if (searchPessoaMB.getAutoCompleteSelected() != null) {
			filters.put("pessoa", searchPessoaMB.getAutoCompleteSelected());
		}
		return super.lazySearch();
	}

	@Override
	@SuppressWarnings({"unchecked", "rawtypes"})
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(Empreendimento.class, empreendimentoBO, filters);
		}
	}

	public void cleanURL(String shape) {
		if (shape.equals("shapeFileSHP")) {
			this.urlShapeFileSHP = "";
		} else if (shape.equals("shapeFileSHX")) {
			this.urlShapeFileSHX = "";
		} else {
			this.urlShapeFileDBF = "";
		}
	}

	public void removeFile() {
		if (urlShapeFileSHP != null) {
			if (!urlShapeFileSHP.equals(this.model.getShapeFileSHP())) {
				uploadUtil.remove(urlShapeFileSHP);
			}
		} else if (urlShapeFileSHX != null) {
			if (!urlShapeFileSHX.equals(this.model.getShapeFileSHX())) {
				uploadUtil.remove(urlShapeFileSHX);
			}
		} else if (urlShapeFileDBF != null) {
			if (!urlShapeFileDBF.equals(this.model.getShapeFileDBF())) {
				uploadUtil.remove(urlShapeFileDBF);
			}
		}
	}

	public void uploadShapeFile() throws Exception {

		List<RespostaConsultaWrapper> consultaWrappers = new ArrayList<>();
		List<Empreendimento> empreendimentos = new ArrayList<>();
		Geometry wktValida = null;

		validacaoUtil.assertRequired(shapeFileSHP, "Informe o arquivo no formato .shp");
		validacaoUtil.assertRequired(shapeFileSHX, "Informe o arquivo no formato .shx");
		validacaoUtil.assertRequired(shapeFileDBF, "Informe o arquivo no formato .dbf");
		validacaoUtil.assertRequired(this.projecao, "Informe a projeção");
		removeFile();

		handleUpload();
		String newFileName = String.valueOf(new Date().getTime());
		String[] atributos = {"shapeFileSHP", "shapeFileSHX", "shapeFileDBF"};
		for (int i = 0; i < atributos.length; i++) {
			String url = String.valueOf(PropertyUtils.getProperty(model, atributos[i]));
			File file = FileSystemUtil.getFileFromURL(url);
			String fileName = file.getName();
			String extension = fileName.substring(fileName.lastIndexOf("."), fileName.length());
			file.renameTo(new File(file.getParentFile(), newFileName + extension));
			file = new File(file.getParentFile(), newFileName + extension);
			String newURL = uploadUtil.getURLFromPath(file);
			if (atributos[i].equals("shapeFileSHP")) {
				this.urlShapeFileSHP = newURL;
			} else if (atributos[i].equals("shapeFileSHX")) {
				this.urlShapeFileSHX = newURL;
			} else {
				this.urlShapeFileDBF = newURL;
			}
			PropertyUtils.setProperty(model, atributos[i], newURL);
		}

		if(urlShapeFileSHP != null && !urlShapeFileSHP.substring(urlShapeFileSHP.lastIndexOf('.') + 1, urlShapeFileSHP.length()).equalsIgnoreCase("SHP")){
			facesUtil.addErrorMessage(null, "A extensão do Arquivo Shape SHP deve ser .shp");
			limparCamposGeoreferenciamento();
			return;
		}
		if(urlShapeFileSHX != null && !urlShapeFileSHX.substring(urlShapeFileSHX.lastIndexOf('.') + 1, urlShapeFileSHX.length()).equalsIgnoreCase("SHX")){
			facesUtil.addErrorMessage(null, "A extensão do Arquivo Shape SHX deve ser .shx");
			limparCamposGeoreferenciamento();
			return;
		}
		if(urlShapeFileDBF != null && !urlShapeFileDBF.substring(urlShapeFileDBF.lastIndexOf('.') + 1, urlShapeFileDBF.length()).equalsIgnoreCase("DBF")){
			facesUtil.addErrorMessage(null, "A extensão do Arquivo Shape DBF deve ser .dbf");
			limparCamposGeoreferenciamento();
			return;
		}

		Boolean tipo = validaTipoEmpreendimento(this.urlShapeFileSHP);

		if(!tipo) {
			limparCamposGeoreferenciamento();
			facesUtil.addErrorMessage(null, "Não é possível informar, no arquivo shape, nenhuma Classe diferente daquela selecionada no campo Tipo de Empreendimento/Atividade.");
			return;
		}

		wktValida = uniFeicoes();


		if (!validacaoUtil.isValid()) {
			return;
		}

		Empreendimento empreendimento = new Empreendimento( wktValida.toText(), projecao.getCodigo());
		empreendimentos.add(empreendimento);

		consultaWrappers = new MicroServiceGeoEmpreendimentoClient().validaGeo(empreendimentos);

		if (CollectionUtils.isNotEmpty(consultaWrappers)) {
			StringBuilder erros = new StringBuilder();

			for (RespostaConsultaWrapper consultaWrapper: consultaWrappers) {
				String erro = consultaWrapper.getErro();
				if (erro != null) {
					erros.append("Erro: ").append(erro + ".");
				}
			}
			if (erros.length() > 0) {
				this.facesUtil.addErrorMessage(null,erros.toString());
				return;
			}
		}
		try {
			this.model.setAreaInformada(empreendimentoBO.getAreaFromShape(wktValida,projecao.getWkt()));
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			limparCamposGeoreferenciamento();
			return;
		}

		this.addMunicipioFromShape(wktValida.toText(), this.projecao.getCodigo());
		shapeFoiProcessado = true;
	}

	public Geometry uniFeicoes(){
		Geometry wktValida = null;
		try {
			String[] wkt = null;
			if(urlShapeFileSHP != null) {
				wkt = new GeoUtil().shapeToWKT( urlShapeFileSHP, urlShapeFileSHX, urlShapeFileDBF );
			}else {
				wkt = new GeoUtil().shapeToWKT( model.getShapeFileSHP(), model.getShapeFileSHX(), model.getShapeFileDBF() );
			}
			for (int i = 0; i < wkt.length; i++) {
				if(i == 0){
					wktValida = new GeoUtil().getGeometry(wkt[i]);
				}else{
					wktValida = wktValida.union( new GeoUtil().getGeometry( wkt[i] ) );
				}
			}
		} catch (ParseException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} return wktValida;
	}

	private Boolean validaTipoEmpreendimento(String shapeFileSHP) throws SGIException, IOException {
		String classe;
		try {
			if (this.projecao == null || projecao.getWkt() == null) {
				throw new SGIErrorException(
						"A projeção não foi informada ou não possui uma definição associada.");
			}
			classe = empreendimentoBO.getClasseFromShape(shapeFileSHP);
			if(classe != null && model.getTipoEmpreendimento() != null) {
				if(!classe.equals(model.getTipoEmpreendimento().getItem())) {
					return false;
				}
			} else {
				limparCamposGeoreferenciamento();
				throw new SGIErrorException("Favor selecionar um tipo de empreendimento para o envio do shape.");
			}

		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			e.printStackTrace();
		}
		return true;
	}

	public void limparCamposGeoreferenciamento() {
		this.setUrlShapeFileSHP(null);
		this.setUrlShapeFileSHX(null);
		this.setUrlShapeFileDBF(null);
		this.setProjecao(null);
		this.model.setShapeFileSHP(null);
		this.model.setShapeFileSHX(null);
		this.model.setShapeFileDBF(null);
		this.model.setProjecao(null);
		this.model.setAreaInformada(null);
	}


	public void addMunicipioFromShape(String wktValida, String projecao) throws SGIException, IOException {
		try {
			List<Municipio> municipios = municipioBO.findListMunicipioFromGeo(wktValida, projecao);
			empreendimentoMunicipios = new ArrayList<EmpreendimentoMunicipio>();
			for (Municipio municipio : municipios) {
				EmpreendimentoMunicipio item = new EmpreendimentoMunicipio();
				item.setMunicipio(municipio);
				item.setEmpreendimento(model);
				if (!empreendimentoMunicipios.contains(item) && item.getMunicipio() != null) {
					empreendimentoMunicipios.add(item);
				}
			}
			setVerificaMunicipioDoShape(true);
			facesUtil.addInfoMessage(null, "Shapefile adicionado com sucesso!");
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		} catch (Exception e1) {
			this.facesUtil.addMessage( (SGIException) e1 );
		}
	}

	public Projecao getProjecao() {
		return projecao;
	}

	public void setProjecao(Projecao projecao) {
		this.projecao = projecao;
	}

	public String getUrlShapeFileSHP() {
		return urlShapeFileSHP;
	}

	public void setUrlShapeFileSHP(String urlShapeFileSHP) {
		this.urlShapeFileSHP = urlShapeFileSHP;
	}

	public String getUrlShapeFileDBF() {
		return urlShapeFileDBF;
	}

	public void setUrlShapeFileDBF(String urlShapeFileDBF) {
		this.urlShapeFileDBF = urlShapeFileDBF;
	}

	public String getUrlShapeFileSHX() {
		return urlShapeFileSHX;
	}

	public void setUrlShapeFileSHX(String urlShapeFileSHX) {
		this.urlShapeFileSHX = urlShapeFileSHX;
	}

	public boolean isNaoValidarEmpreendimentoRestricaoTerraIndigena() {
		return naoValidarEmpreendimentoRestricaoTerraIndigena;
	}

	public List<TipoEmpreendimento> getTiposEmpreendimentoList() {
		return tiposEmpreendimentoList;
	}

	public void setTiposEmpreendimentoList(List<TipoEmpreendimento> tiposEmpreendimentoList) {
		this.tiposEmpreendimentoList = tiposEmpreendimentoList;
	}

	public void setNaoValidarEmpreendimentoRestricaoTerraIndigena(boolean naoValidarEmpreendimentoRestricaoTerraIndigena) {
		this.naoValidarEmpreendimentoRestricaoTerraIndigena = naoValidarEmpreendimentoRestricaoTerraIndigena;
	}

	public String getNumeroCAR() {
		return numeroCAR;
	}

	public void setNumeroCAR(String numeroCAR) {
		this.numeroCAR = numeroCAR;
	}

	public void setImovel(Imovel imovel) {
		if (model.getCar() != null) {
			model.getCar().setImovel(imovel);
		}
	}

	public Imovel getImovel() {
		if (model != null && model.getCar() != null) {
			return model.getCar().getImovel();
		}
		return null;
	}

	public boolean hasAreas(GrupoAreaImovel grupoAreaImovel) {
		return getSomaDasAreas(grupoAreaImovel) > 0.0;
	}

	public Double getAreaTotalApp() {
		if (model.getCar() != null) {
			return this.model.getCar().getAreaTotalApp();
		}
		return 0D;
	}

	public void searchCAREmpreendimento() {
		String errorMessage = "O número de CAR digitado não existe ou está incompleto, certifique-se de que digitou todos os " +
				"Números e letras ou se este número pertence a um CAR ativo.";

		if(numeroCAR.trim().length() < 12){
			limparCarEmpreendimento();
			facesUtil.addErrorMessage(null, errorMessage);
			return;
		}

		carEmpreendimento = iCarBO.findByNumero(numeroCAR.toUpperCase().trim());
		if (carEmpreendimento != null) {
			if (Sets.asSet(SituacaoCar.INSCRITO, SituacaoCar.APROVADO, SituacaoCar.PENDENTE).contains(carEmpreendimento.getSituacaoCar())) {
				setupDadosCAREmpreendimento();
			} else {
				limparCarEmpreendimento();
				facesUtil.addErrorMessage(null, "Só é possível adicionar CARs nas situações Inscrito, Pendente ou Regular.");
			}
		} else {
			limparCarEmpreendimento();
			facesUtil.addErrorMessage(null, errorMessage);
		}
	}

	private void setupDadosCAREmpreendimento() {
		model.setCar(carEmpreendimento);
		atualizaProcessosVinculados();
	}

	public void limparCarEmpreendimento() {
		setNumeroCAR(null);
		setImovel(null);
		model.setCar(null);
		carEmpreendimento = null;
		limparProcessoVinculadosByCar();
	}

	public void limparProcessoVinculadosByCar() {
		processosEmpreendimento.clear();
		processosVinculados.clear();
		model.setPossuiProcessoForaDoSiriema(false);

	}

	public Double getAreaImovel(ClasseAreaImovel classe) {
		if (classe != null) {
			if (!areasImovel.containsKey(classe)) {
				Double area = areaImovelBO.getSomaAreaByCarEClasse(this.model.getCar(), EnumSet.of(classe));
				if (area != null && area > 0.0d) {
					areasImovel.put(classe, area);
				} else {
					return 0.0d;
				}
			}
			return areasImovel.get(classe);
		} else {
			return 0.0d;
		}
	}

	public Double getSomaDasAreas(GrupoAreaImovel grupoAreaImovel) {
		try {
			if (model.getCar() != null) {
				return areaImovelBO.getSomaAreaByCarEGrupo(model.getCar(), EnumSet.of(grupoAreaImovel));
			} else {
				double area = 0.0;
				for (Map.Entry<ClasseAreaImovel, Double> entry : areasImovel.entrySet()) {
					if (entry.getKey().getGrupo().equals(grupoAreaImovel)) {
						area += entry.getValue();
					}
				}
				return area;
			}
		} catch (Exception e) {
			facesUtil.addErrorMessage(null, e.getMessage());
			return null;
		}
	}

	public double getAreaBiomaMataAtlantica(ClasseAreaImovel classe) {
		try {
			return areaImovelBO.getAreaBiomaMataAtlantica(classe, model.getCar(), getMataAtlantica());
		} catch (SGIException e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, e.getMessage());
		}
		return 0.0;
	}

	public Bioma getMataAtlantica() {
		return new EmpreendimentoBiomaBO().getBiomaMataAtlantica();
	}

	public String getAreaUsoRestritoQueNaoPossuiClasse() {
		return AreaUsoRestritoQueNaoPossuiClasse.AREA_DE_USO_RESTRITO_DA_PLANICE_INUNDAVEL_DO_PANTANAL_EM_FRAGMENTO_DE_MATA_ATLANTICA.getDescricao();
	}

	public double descontarAreaDoBiomaMataAtlanticaNoBiomaPantanal() {
		return areaImovelBO.descontarAreaDoBiomaMataAtlanticaNoBiomaPantanal(areasImovel, model.getCar(), getMataAtlantica());
	}

	public Double getCalculoReservaLegal() {
		try {
			double somaARL = areaImovelBO.getSomaAreaByCarEClasse(model.getCar(), EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_AVERBADA));
			double aRLShapeSobreARLDocumento = model.getCar() == null || model.getCar().getSobreposicaoAreaImovel() == null ? 0.0 : model.getCar().getSobreposicaoAreaImovel().getARLShapeSobreARLDocumento();

			if (aRLShapeSobreARLDocumento > 0.0) {
				facesUtil.addInfoMessage(null, "Foi identificado que o seu shape está informando áreas de Reserva Legal aprovada que já constam no" +
						" banco de dados do SISAMA. Para garantirmos a consistência de dados, essas áreas foram substituídas pelas áreas recuperadas" +
						" automaticamente da nossa base de dados. Confirme as áreas de Reserva Legal recuperadas em Visualizar Mapa do Imóvel.");

				somaARL -= aRLShapeSobreARLDocumento;
			}
			return somaARL;
		} catch (SGIException e) {
			e.printStackTrace();
			facesUtil.addMessage(e);
		}
		return null;
	}

	public String getBiomasEmpreendimento(CAR car) {
		StringBuffer biomasEmpreendimento = new StringBuffer();
		List<ImovelBioma> listBiomas = null;

		if (getImovel() != null || car != null) {
			listBiomas = imovelBO.getImovelBiomas((car == null ? getImovel() : car.getImovel()));
			int index = listBiomas.size() - 1;
			for (int i = 0; i <= index; i++) {
				biomasEmpreendimento.append(listBiomas.get(i).getBioma().getDescricao());
				if (i < index) {
					biomasEmpreendimento.append(", ");
				}
			}
			if (biomasEmpreendimento.toString().isEmpty()) {
				return "--";
			} else {
				return biomasEmpreendimento.toString();
			}
		}
		return null;
	}

	public String getMunicipiosEmpreendimento() {
		StringBuffer municipiosEmpreendimento = new StringBuffer();

		List<ImovelMunicipio> listMuncipios = new ArrayList<ImovelMunicipio>();
		if (getImovel() != null) {
			listMuncipios = imovelBO.getImovelMunicipios(getImovel());
			int index = listMuncipios.size() - 1;
			for (int i = 0; i <= index; i++) {
				municipiosEmpreendimento.append(listMuncipios.get(i).getNomeEModulosFiscais());
				if (i < index) {
					municipiosEmpreendimento.append(", ");
				}
			}
			if (municipiosEmpreendimento.toString().isEmpty()) {
				return "--";
			} else {
				return municipiosEmpreendimento.toString();
			}
		}
		return null;
	}

	public String getUnidadesConservacaoEmpreendimento() {
		StringBuffer unidadesConservacao = new StringBuffer();

		List<ImovelUnidadeConservacao> listUnidadeConservacao = new ArrayList<>();

		if (getImovel() != null) {
			listUnidadeConservacao = imovelBO.findAllImovelUnidadeConservacaoByImovel(model.getCar().getImovel());
			int index = listUnidadeConservacao.size() - 1;
			for (int i = 0; i <= index; i++) {
				if (listUnidadeConservacao.get(i).getUnidadeConservacao() != null) {
					unidadesConservacao.append(listUnidadeConservacao.get(i).getNomeEArea());
					if (i < index) {
						unidadesConservacao.append(", ");
					}
				}
			}
			if (unidadesConservacao.toString().isEmpty()) {
				return "---";
			} else {
				return unidadesConservacao.toString();
			}
		}
		return null;
	}

	public Double getAreaPrpopostaReservaLegal() {
		try {
			Double areaRemanescente = 0.0d;
			Double areaRestauracao = 0.0d;
			if (model.getCar() != null) {
				areaRemanescente = areaImovelBO.getSomaAreaByCarEClasse(model.getCar(), EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA));
				areaRestauracao = areaImovelBO.getSomaAreaByCarEClasse(model.getCar(), EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR));
			} else {
				areaRemanescente = areasImovel.get(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA);
				areaRestauracao = areasImovel.get(ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR);
			}

			areaRemanescente = areaRemanescente != null ? areaRemanescente : 0.0;
			areaRestauracao = areaRestauracao != null ? areaRestauracao : 0.0;
			return (NumberUtil.format(areaRestauracao, 4) + NumberUtil.format(areaRemanescente, 4));
		} catch (SGIException e) {
			e.printStackTrace();
			facesUtil.addMessage(e);
		}
		return null;
	}

	public ProcessoEmpreendimento getProcessoEmpreendimento() {
		return processoEmpreendimento;
	}


	public void setProcessoEmpreendimento(ProcessoEmpreendimento processoEmpreendimento) {
		this.processoEmpreendimento = processoEmpreendimento;
	}

	public List<ProcessoEmpreendimento> getProcessosEmpreendimento() {

		return processosEmpreendimento;
	}

	public void setProcessosEmpreendimento(List<ProcessoEmpreendimento> processosEmpreendimento) {
		this.processosEmpreendimento = processosEmpreendimento;
	}

	public List<ProcessoEmpreendimento> getProcessosVinculados() {
		return processosVinculados;
	}

	public void setProcessosVinculados(List<ProcessoEmpreendimento> processosVinculados) {
		this.processosVinculados = processosVinculados;
	}

	public boolean isViewDetailPossuiProcessoForaDosiriema() {
		return viewDetailPossuiProcessoForaDosiriema;
	}

	public void setViewDetailPossuiProcessoForaDosiriema(boolean viewDetailPossuiProcessoForaDosiriema) {
		this.viewDetailPossuiProcessoForaDosiriema = viewDetailPossuiProcessoForaDosiriema;
	}

	public void addProcesso() {

		if (possuiNumeroProcessoPreenchido()) {
			facesUtil.addErrorMessage(null, "Preenchimento do número do processo é obrigatório");
			return;
		}

		if (verificaExisteNaLista(processoEmpreendimento, processosEmpreendimento)) {
			facesUtil.addErrorMessage(null, "Processo já se encontra associado. ");
			return;
		}
		try {
			adicionarProcesso(processoEmpreendimento.getNumeroProcesso());
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao salvar o processo.");
		}

	}

	private boolean possuiNumeroProcessoPreenchido() {
		return numeroProcessoNaoPreenchido();
	}

	public void adicionarProcesso(String numeroProcesso) {
		this.processoEmpreendimento = new ProcessoEmpreendimento(numeroProcesso);
		boolean existeNaLista = verificaExisteNaLista(this.processoEmpreendimento, this.processosEmpreendimento);
		if (!existeNaLista) {
			this.processosEmpreendimento.add(processoEmpreendimento);
		}

		this.processoEmpreendimento = new ProcessoEmpreendimento();
	}

	private boolean numeroProcessoNaoPreenchido() {
		return processoEmpreendimento.getNumeroProcesso() == null
				|| processoEmpreendimento.getNumeroProcesso().isEmpty();
	}

	private boolean verificaExisteNaLista(ProcessoEmpreendimento processoEmpreendimento, List<ProcessoEmpreendimento> processosEmpreendimento) {
		for (ProcessoEmpreendimento processos : processosEmpreendimento) {
			if (processoEmpreendimento.getNumeroProcesso().equals(processos.getNumeroProcesso())) {
				return true;
			}
		}
		return false;
	}


	public void removerProcesso(ProcessoEmpreendimento processoEmpreendimento) {
		processosEmpreendimento.remove(processoEmpreendimento);
	}

	private void  atualizaProcessosVinculados() {
		if (model.getCar() != null){
			processosVinculados = new ArrayList<>();
			processosVinculados = processoEmpreendimentoBO.findProcessosVinculadosByCar(model);
		}
	}

	public boolean isNecessitaShapeFile() {
		return necessitaShapeFile;
	}

	public void setNecessitaShapeFile(boolean necessitaShapeFile) {
		this.necessitaShapeFile = necessitaShapeFile;
	}

	public void verificaNecessidadeShapeByTipoEmpreendimento(SelectEvent event) {
		TipoEmpreendimento tipoEmpreendimento = (TipoEmpreendimento) event.getObject();
		if(tipoEmpreendimento.getShapefile()){
			this.setNecessitaShapeFile(true);
		} else {
			this.setNecessitaShapeFile(false);
		}
		limparCamposGeoreferenciamento();
	}

	public void viewDesenho() {
		if (model.getCar() != null) {
			redirectJsf("/mapa/draw/map.xhtml?"
					+ "&empreendimentoId=" + model.getId()
					+ "&munId=" + model.getEmpreendimentoMunicipios().get(0).getId()
					+ "&token=" + model.hashMD5()
					+ "&carId=" + model.getCar().getId());
		} else {
			redirectJsf("/mapa/draw/map.xhtml?"
					+ "&empreendimentoId=" + model.getId()
					+ "&munId=" + model.getEmpreendimentoMunicipios().get(0).getId()
					+ "&token=" + model.hashMD5()
					+ "&carId=" + null);
		}
	}

	public void redirectJsf(String page) {
		ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
		try {
			ec.redirect(ec.getRequestContextPath() + "/" + page);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void preRenderViewDesenho() {
		if (!FacesUtil.isPostback()) {
			Map<String, String> params = FacesUtil.getRequestParameterMap();
			if (!(params.containsKey("empreendimentoId") && params.containsKey("munId"))) {
				throw new IllegalArgumentException(
						"Não é possível carregar a visualização com os parâmetros informados.");
			}
		}
	}

	public void preRenderView() {
		if (!FacesUtil.isPostback()) {
			Map<String, String> params = FacesUtil.getRequestParameterMap();
			if (!params.containsKey("id")) {
				throw new IllegalArgumentException(
						"Favor selecionar um Empreendimento.");
			}
			else{
				setIdDetail( Integer.parseInt( params.get("id") ) );
			}
		}

	}



	public Boolean getContemCAR() {
		if(model.getCar() != null) {
			setContemCAR(Boolean.TRUE);
			return contemCAR;
		}
		return contemCAR;
	}

	public void setContemCAR(Boolean contemCAR) {
		this.contemCAR = contemCAR;
	}

	public Boolean getPesquisaCar() {
		return pesquisaCar;
	}

	public void setPesquisaCar(Boolean pesquisaCar) {
		this.pesquisaCar = pesquisaCar;
	}

	public String viewVersao() {
		endConversation();
		return "view_versao?faces-redirect=true";
	}

	public String viewEmpreendimento(boolean comCar) {
		endConversation();
		contemCAR = comCar;
		return viewNew();
	}

	public List<Imovel> getImoveisEmpreendimento() {
		return imoveisEmpreendimento;
	}

	public void setImoveisEmpreendimento(List<Imovel> imoveisEmpreendimento) {
		this.imoveisEmpreendimento = imoveisEmpreendimento;
	}

	public Pessoa getProprietarioSelecionado() {
		return proprietarioSelecionado;
	}

	public void setProprietarioSelecionado(Pessoa proprietarioSelecionado) {
		this.proprietarioSelecionado = proprietarioSelecionado;
		imoveisEmpreendimento = imovelBO.findAllByPessoaSemCARAndVersaoAtual(proprietarioSelecionado);
	}

	public Imovel getImovelDoProprietarioSelecionado() {
		return imovelDoProprietarioSelecionado;
	}

	public void setImovelDoProprietarioSelecionado(Imovel imovelDoProprietarioSelecionado) {
		this.imovelDoProprietarioSelecionado = imovelDoProprietarioSelecionado;
	}

	public void addImovelNoEmpreendimento(Imovel imovelDoProprietarioSelecionado){

		try {
			Geometry geoEmpreendimento = uniFeicoes();

			if (imovelDoProprietarioSelecionado == null) {
				facesUtil.addWarningMessage(null, "Favor selecionar um Imóvel.");
				return;
			}
			if (validaAddImovelAoEmpreendimento(imovelDoProprietarioSelecionado)) {
				if(geoEmpreendimento != null){
					model.setWkt(geoEmpreendimento.toString());
					model.setProjecao(projecao);
					empreendimentoBO.validaEmpreendimentoSobreImovel(model, imovelDoProprietarioSelecionado);
				}
				model.getEmpreendimentoImoveis().clear();

				empreendimentoImovel.setEmpreendimento(model);
				empreendimentoImovel.setImovel(imovelDoProprietarioSelecionado);

				model.getEmpreendimentoImoveis().add(empreendimentoImovel);
			}
			imoveisEmpreendimento.clear();
		}catch (SGIErrorException e) {
			this.facesUtil.addMessage(e);
		}
	}

	private boolean validaAddImovelAoEmpreendimento(Imovel imovelDoProprietarioSelecionado) {

		for (EmpreendimentoImovel ei: model.getEmpreendimentoImoveis()) {
			if(ei.getImovel().equals(empreendimentoImovel.getImovel())) {
				facesUtil.addWarningMessage(null, "O Imóvel selecionado já se encontra associado ao empreendimento. ");
				return false;
			}

			if (!model.getEmpreendimentoImoveis().isEmpty()) {
				facesUtil.addWarningMessage(null, "Não é possível adicionar mais de um imóvel ao empreendimento. ");
				return false;
			}
		}

		if (tipoDoEmpreendimentoRequerShape(model) && !empreendimentoTemShape(model)) {
			facesUtil.addErrorMessage(null, "Esse tipo de Empreendimento requer um ShapeFile, por favor informe o ShapeFile do Empreendimento.");
			return false;
		}

		if (imovelDoProprietarioSelecionado.getArquivoGeorreferenciamento() == null) {
			facesUtil.addErrorMessage(null, "Esse tipo de Empreendimento requer um ShapeFile, logo o Imóvel também requer um ShapeFile, " +
					"por favor informe o ShapeFile do Imóvel.");
			return false;
		}
		return true;
	}

	private boolean tipoDoEmpreendimentoRequerShape(Empreendimento model) {
		return model.getTipoEmpreendimento().getShapefile();
	}

	private boolean empreendimentoTemShape(Empreendimento model) {
		return model.getShapeFileSHP() != null && model.getShapeFileDBF() != null && model.getShapeFileSHX() != null;
	}

	public void validaPessoaSelecionada() {
		if (proprietarioSelecionado == null) {
			facesUtil.addWarningMessage(null, "Favor preencher o campo proprietário com o número de identificação");
		}
	}

	public void removerImovelDoEmpreendimento() {
		if(model.isPersistent() && !model.getEmpreendimentoImoveis().isEmpty()) {
			empreendimentoBO.deleteImovelEmpreendimento(model);
			model.getEmpreendimentoImoveis().clear();
			facesUtil.addInfoMessage(null, "Imóvel desvinculado com sucesso. ");
		} else {
			model.getEmpreendimentoImoveis().remove(empreendimentoImovel);
			model.getEmpreendimentoImoveis().clear();
			facesUtil.addInfoMessage(null, "Imóvel desvinculado com sucesso. ");
		}
		proprietarioSelecionado = null;
	}

	public void validaFiltroNomeImovelOuNumeroCar() {
		if (pesquisaCar) {
			if (filters.containsKey("imovel")) filters.remove("imovel");
		} else {
			if (filters.containsKey("car")) filters.remove("car");
		}
	}

	public Double convertValorDeficit(Double valor) {
		return this.empreendimentoBO.convertValorDeficit(valor);
	}

	public boolean isTocaAPPemAUCRecomposicao() {
		return tocaAPPemAUCRecomposicao;
	}

	public void setTocaAPPemAUCRecomposicao(boolean tocaAPPemAUCRecomposicao) {
		this.tocaAPPemAUCRecomposicao = tocaAPPemAUCRecomposicao;
	}

	public List<DeclividadeWrapper> getDeclividadeWrappers() {
		return declividadeWrappers;
	}

	public void setDeclividadeWrappers(List<DeclividadeWrapper> declividadeWrappers) {
		this.declividadeWrappers = declividadeWrappers;
	}
}
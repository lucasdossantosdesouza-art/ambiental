package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.domain.SituacaoProcesso;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import com.lowagie.text.pdf.codec.Base64;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.collections.CollectionUtils;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.util.*;

@Named
@ConversationScoped
public class OficioPendenciaLicenciamentoAmbientalMB extends BaseMB<OficioPendencia> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IOficioPendenciaBO oficioPendenciaBO;
	@EJB IProcessoAdministrativoBO processoAdministrativoBO;

	@Inject ProcessoBO processoBO;
    @Inject @PessoaLoggedIn
    IPessoa pessoa;

	@EJB
	LicenciamentoAmbientalBO licenciamentoAmbientalBO;

	@EJB
	IEtapaBO etapaBO;

	@Inject
	private CacheBO cacheBO;

	@EJB ISequenciaBO sequenciaBO;
	@EJB ITipoProcessoAdministrativoBO tipoProcessoAdministrativoBO;
	
	@EJB IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO; 
	
	@EJB ICentroInformacaoBO centroInformacaoBO;
	@EJB ISecretariaBO secretariaBO;
	@Inject SecurityMB securityMB;

	@Inject
	private PessoaProcessoBO pessoaProcessoBO;
	
	private ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
	private List<ProcessoAdministrativoPendencia> listPendencia = new ArrayList<>();
	
	private LicenciamentoAmbiental licenciamentoAmbiental;
	private String situacaoEncerramento;
	private String observacaoEncerramento;
	private String codeImpressao;
	
	private String justificativaDilacao;
	
	@Resource(lookup = "java:app/data/temp")
	private String pathTemp = null;

	private Integer id;

	@Override
	public void preRenderView() {
		Processo processo = processoBO.findById(Processo.class, getId());

		//Somente para processo já formado.
		if(processo.getDataFormacao() == null){
			facesUtil.addLegacyMessage("Não há Ofício de Pendências para este processo.", SGIException.Level.WARNING);
			FacesUtil.getNavigationHandler().performNavigation("/jsp/core/CloseWindow.jsp");
		}


		beginConversation();
		if((licenciamentoAmbiental = licenciamentoAmbientalBO.findByIdProcesso(getId())) == null){
			licenciamentoAmbiental = new LicenciamentoAmbiental();
			licenciamentoAmbiental.setProcesso(processoBO.findById(Processo.class,  getId()));
			licenciamentoAmbientalBO.save(licenciamentoAmbiental);
		}

		super.preRenderView();
	}
	
	@Override
	public String viewDefault() {
		return "/gpla/oficiopendencia/default?faces-redirect=true";
	}
	
	public String viewDefaultOutside() {
		list= null;
		return "/outside/oficiopendencia/default?faces-redirect=true";
	}
	
	@Override
	public String cancel() {
		return viewDefault();
	}
	
	@Override
	public String viewNew() {
		try {
			if(!processoAdministrativoBO.findOficioPendenciaByProcessoAdministrativoAndManySituacao(
					getLicenciamentoAmbiental(), EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.ENVIADO,
							SituacaoOficioPendencia.RESPONDIDO)).isEmpty()){
				facesUtil.addWarningMessage(null, "Não é possível criar um novo Ofício de Pendência, pois o Processo já possui um Ofício em aberto.");
				return null;
			}
			Integer numOficios = oficioPendenciaBO.findAllByProcessoAdministrativoDiferenteSituacao(getLicenciamentoAmbiental(), EnumSet.of(SituacaoOficioPendencia.CANCELADO)).size();
			
			if( numOficios >= getLicenciamentoAmbiental().getTipoProcesso().getLimiteOficio()){
				facesUtil.addWarningMessage(null, "Não é possível criar um novo Ofício de Pendência, pois o Processo já alcançou o limite de "+ getLicenciamentoAmbiental().getTipoProcesso().getLimiteOficio()+" ofícios enviados.");
				return null;
			}
			
			this.model = getModelInstance();
			this.model.setProcessoAdministrativo(getLicenciamentoAmbiental());
			this.listPendencia = new ArrayList<>();
			return "/gpla/oficiopendencia/new?faces-redirect=true";
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
	}
	
	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		if(!model.getSituacao().equals(SituacaoOficioPendencia.ABERTO)){
			this.facesUtil.addWarningMessage(null, "Somente é permitida a edição de Ofícios de Pendência com situação Aberto.");
			return null;
		}
		this.listPendencia = new ArrayList<>(getPendencias());
		beginConversation();
		return "/gpla/oficiopendencia/edit?faces-redirect=true";
	}

	
	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		return "/gpla/oficiopendencia/detail?faces-redirect=true";
	}

	public String viewDetailExterno() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		return "/gpla/oficiopendencia/simpleDetail.xhtml?faces-redirect=true";
	}
	
	@Override
	public List<OficioPendencia> getList() {
		list = oficioPendenciaBO.findAllByProcessoAdministrativo(getLicenciamentoAmbiental());
		return list;
	}

	public List<OficioPendencia> getListVisaoExterna() {
		if(CollectionUtils.isEmpty(list)) {
			list = oficioPendenciaBO.findAllByProcessoAdministrativoDiferenteSituacao(getLicenciamentoAmbiental(), EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.CANCELADO));
		}
		return list;
	}
	
	public void viewNewPendencia(){
		this.pendencia = new ProcessoAdministrativoPendencia();
	}
	
	@Override
	public String save() {	
		try {
			if(listPendencia.isEmpty()){
				this.facesUtil.addWarningMessage(null, "É necessário ao menos uma Pendência para salvar um Ofício de Pendência.");
				return null;
			}
			
			this.model = licenciamentoAmbientalBO.saveOficioPendenciaLicenciamentoAmbiental(getLicenciamentoAmbiental(), this.model, listPendencia, getTecnico());

			this.list = null;
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefault();
	}
	
	public String cancelarOficio(){
		try {
			if(!model.getSituacao().equals(SituacaoOficioPendencia.ABERTO)){
				this.facesUtil.addWarningMessage(null, "Somente é permitida o cancelamento de Ofícios de Pendência com situação Aberto.");
				return null;
			}
			this.model.setSituacao(SituacaoOficioPendencia.CANCELADO);
			model = oficioPendenciaBO.save(this.model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
		return viewDefault();
	}
	
	public void validaEncerrarOficio(){
		try {
			if(this.model == null){
				facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
				return;
			}
			
			if(!model.getSituacao().equals(SituacaoOficioPendencia.RESPONDIDO) 
					&& !model.getSituacao().equals(SituacaoOficioPendencia.NAO_ATENDIDO) 
					&& !model.getSituacao().equals(SituacaoOficioPendencia.RESOLVIDO)) {
				facesUtil.addWarningMessage(null, "Somente é permitido o encerramento de Ofícios de Pendência com situação Respondido.");
				return;
			}
			
			if(model.getSituacao().equals(SituacaoOficioPendencia.NAO_ATENDIDO) 
					|| model.getSituacao().equals(SituacaoOficioPendencia.RESOLVIDO)){
				this.situacaoEncerramento = this.model.getSituacao().toString();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public String encerrarOficio(){
		try {
			validacaoUtil.assertRequired(this.situacaoEncerramento, "Situação do Ofício de Pendência - Preenchimento Obrigatório.");
			if(situacaoEncerramento.equals("NAO_ATENDIDO")){
				validacaoUtil.assertRequired(observacaoEncerramento, "Observações - Preenchimento Obrigatório.");
			}

			if(etapaBO.findById(Etapa.class, 9).getNome().equals( ((LicenciamentoAmbiental)model.getProcessoAdministrativo()).getProcesso().getCaminho().getEtapa().getNome() ) ){
				facesUtil.addWarningMessage(null, "Não foi possível realizar esta operação. Processo já encontra-se arquivado.");
				return null;
			}
			if(!validacaoUtil.isValid()){
				return null;
			}
			this.model.setSituacao(SituacaoOficioPendencia.valueOf(situacaoEncerramento));
			this.model.setObservacaoEncerramento(observacaoEncerramento);
			model = licenciamentoAmbientalBO.encerrarOficioPendenciaLicenciamentoAmbiental(getLicenciamentoAmbiental(), this.model);

			FacesUtil.getFlash().setKeepMessages(true);
			if (oficioPendenciaBO.findAllByProcessoAdministrativoDiferenteSituacao(model.getProcessoAdministrativo(),
					EnumSet.of(SituacaoOficioPendencia.CANCELADO)).size() >= model.getProcessoAdministrativo().getTipoProcesso().getLimiteOficio()
					&& model.getSituacao().equals(SituacaoOficioPendencia.NAO_ATENDIDO)) {
				try {
					licenciamentoAmbientalBO.enviarEmailLicenciamentoAmbiental(getLicenciamentoAmbiental(), model);
				} catch (FalhaEnvioEmailException e) {
					e.printStackTrace();
					facesUtil.addWarningMessage(null, e.getMessage());
				}
			}

			if(model.getProcessoAdministrativo().getSituacaoProcesso().equals(SituacaoProcesso.CANCELADO)){
				licenciamentoAmbientalBO.arquivaLicenciamento(FacesUtil.getRemoteAddr(), model);
				facesUtil.addInfoMessage(null, "Pelo não cumprimento do último Ofício de Pendência, o processo "+ getLicenciamentoAmbiental().getNumero()+" foi arquivado.");
				return viewDefault();
			} else {
				situacaoEncerramento = new String();
				facesUtil.addInfoMessage(null, "O ofício foi encerrado com sucesso.");
				cacheBO.clearCache();
				return viewDefault();
			}

		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public void adicionarPendencia(){
		if(!validacaoUtil.assertRequired(pendencia.getDescricao(), "Pendência - Preenchimento Obrigatório.").isValid()){
			return;
		}

		pendencia.setOficio(this.model);
		listPendencia.add(pendencia);
		
		oficioPendenciaBO.setaERetornaOrdemMaxima(listPendencia);
		
		pendencia = new ProcessoAdministrativoPendencia();
		
		Collections.sort(listPendencia, new Comparator<ProcessoAdministrativoPendencia>() {
			public int compare(ProcessoAdministrativoPendencia o1, ProcessoAdministrativoPendencia o2) {
				return o1.getOrdem().compareTo(o2.getOrdem());
			}
		});
	}
	
	public void removerPendencia(ProcessoAdministrativoPendencia pendencia){
		listPendencia.remove(pendencia);
		if(!listPendencia.isEmpty()){
			oficioPendenciaBO.setaERetornaOrdemMaxima(listPendencia);
		}
	}
	
	public void imprimirOficio(OficioPendencia oficio){
		try {
			setModel(oficio);
			if(licenciamentoAmbiental == null) {
				setLicenciamentoAmbiental((LicenciamentoAmbiental) oficio.getProcessoAdministrativo());
			}
			this.listPendencia = new ArrayList<>(getPendencias());
			oficioPendenciaBO.setaERetornaOrdemMaxima(listPendencia);
			byte[] relatorio = buildRelatorio();
			if(relatorio != null){
				ReportUtil reportUtil = new ReportUtil();
				reportUtil.viewRelatorio("application/pdf", relatorio);
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		} 
	}

	public byte[] buildRelatorio(){
		ReportUtil reportUtil = new ReportUtil();
		try {
			Map<String, Object> params = new HashMap<String, Object>();
			
			HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
			String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
			params.put("IMAGE_DIR", imageDir);
			params.put("nomePessoa", getLicenciamentoAmbiental().getProcesso().getPessoa().getNomePessoa());
			params.put("responsavelOficio", model.getResponsavelCriacao() != null ? model.getResponsavelCriacao().getNomePessoa() : null);
			PessoaFisica gerente = centroInformacaoBO.findBySigla("GRF").getGerente();
			params.put("gestorGRF", gerente != null ? gerente.getNomePessoa() : null);
			params.put("dataEnvio", model.getDataEnvio());
			params.put("numeroOficio", model.getNumero());
			params.put("prazoOficio", model.getPrazo());
			params.put("prazoExtenso", model.getPrazo() != null ? new NumberUtil(model.getPrazo()).getNumeroExtenso() : null);
			params.put("listPendencias", listPendencia);
			params.put("secretaria", getSecretaria());

			JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(
					Arrays.asList(model.getProcessoAdministrativo()));

			String report = reportUtil.getCaminhoArquivo() + "/" + "oficioPendenciaLicenciamentoAmbiental.jasper";
			
			JasperPrint print = JasperFillManager.fillReport(report, params, dataSource);
			
			return JasperUtil.export(print);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		} catch (JRException e) {
			e.printStackTrace();
		}
		return null;
	}

	private String getSecretaria() {
		return secretariaBO.getSecretaria();
	}

	public String getRelatorio(){
		byte[] relatorio = buildRelatorio();
		if(relatorio != null){
			try {
				String nomeRelatorio;
				if(model.getNumero() != null){
					nomeRelatorio = "oficio"+model.getNumero().concat(".pdf");
				} else {
					nomeRelatorio = "oficio".concat(".pdf");
				}

				File caminho = new File(pathTemp, nomeRelatorio);
				if(!caminho.exists()){
					caminho.createNewFile();
				}else{
					caminho.delete();
				}
				FileOutputStream fos = new FileOutputStream(caminho);
				OutputStream stream = new BufferedOutputStream(fos);
				stream.write(relatorio);
				stream.close();
				return "/temp/".concat(nomeRelatorio);
			} catch (FileNotFoundException e) {
				e.printStackTrace();
				facesUtil.addErrorMessage(null, "Não foi possível gerar o arquivo de ofício.");
			} catch (IOException e) {
				e.printStackTrace();
				facesUtil.addErrorMessage(null, "Ocorreu um erro ao escrever dados no arquivo de ofício.");
			}
		}
		
		return null;
	}
	
	public String enviarOficio(){
		try {
			if(this.model == null){
				facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
				return null;
			}
			if(!model.getSituacao().equals(SituacaoOficioPendencia.ABERTO)){
				facesUtil.addWarningMessage(null, "Somente é permitido enviar Ofícios de Pendência com situação Aberto.");
				return null;
			}
			
			if(getPendencias().isEmpty()){
				facesUtil.addWarningMessage(null, "Somente é permitido enviar Ofícios de Pendência que possuam ao menos uma Pendência.");
				return null;
			}

			LicenciamentoAmbiental licenciamentoAmbiental = (LicenciamentoAmbiental) model.getProcessoAdministrativo();
			licenciamentoAmbiental.setBloqueadoEdicao(Boolean.FALSE);

			//regra especifica para o oficio de pendencia do licenciamento ambiental, antes o usuario externo precisava clicar no link do email para registrar o recebimento, agora é automático.
			model.setDataRecebimento(new Date());
			if(licenciamentoAmbiental.getProcesso().getEmpreendimento().getCar() != null
					&& licenciamentoAmbiental.getProcesso().getEmpreendimento().getCar().getBloqueadoEdicao() != null
					&& licenciamentoAmbiental.getProcesso().getEmpreendimento().getCar().getBloqueadoEdicao()){
				licenciamentoAmbiental.getProcesso().getEmpreendimento().getCar().setBloqueadoEdicao(false);
				licenciamentoAmbiental.getProcesso().getEmpreendimento().getCar().setOrigemBloqueio(null);
				licenciamentoAmbiental.getProcesso().getEmpreendimento().getCar().setTecnicoBloqueioEdicao(null);
				licenciamentoAmbiental.getProcesso().getEmpreendimento().getCar().setDataBloqueioEdicao(null);
			}

			model = oficioPendenciaBO.enviaOficio(model, licenciamentoAmbiental, getTecnico(),licenciamentoAmbiental.getProcesso().getEmpreendimento().getCar());



			Map<String, Object> map = montaMapOficio(this.model, getLicenciamentoAmbiental());

			List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes = new ArrayList<>();

			List<PessoaProcesso> pessoas = pessoaProcessoBO.findPessoaProcessoByProcesso(getLicenciamentoAmbiental().getProcesso());
			ProcessoAdministrativoParticipe processoAdministrativoParticipe = null;
			for (PessoaProcesso pessoaProcesso : pessoas){
				processoAdministrativoParticipe = new ProcessoAdministrativoParticipe();
				processoAdministrativoParticipe.setPessoa(pessoaProcesso.getPessoa());
				processoAdministrativoParticipes.add(processoAdministrativoParticipe);
			}
			oficioPendenciaBO.enviaEmailParticipes(processoAdministrativoParticipes, map, "ÓRGÃO AMBIENTAL - Licenciamento Ambiental", "gpla/templates/oficiopendencia.html");
			
			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addInfoMessage(null, "O Ofício de Pendência foi enviado e agora o processo "+ getLicenciamentoAmbiental().getNumero()+" está disponível para que o requerente faça as edições necessárias.");
			return viewDefault();
		}catch (FalhaEnvioEmailException e) {
			e.printStackTrace();
			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addWarningMessage(null, e.getMessage());
			facesUtil.addInfoMessage(null, "O Ofício de Pendência foi enviado e agora o processo "+ getLicenciamentoAmbiental().getNumero()+" está disponível para que o requerente faça as edições necessárias.");
			return viewDefault();
		}  catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}catch (Exception e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado. Favor contactar o administrador do sistema.");
			return null;
		}
	}
	
	public String salvarEEnviar(){
		try {
			String resultSave = this.save();
			if(resultSave == null){
				return null;
			}
			return enviarOficio();
		} catch (SGIException e) {
			facesUtil.addErrorMessage("", e.getMessage());
			return null;
		}
		
	}
	
	private Map<String, Object> montaMapOficio(OficioPendencia oficio, LicenciamentoAmbiental licenciamentoAmbiental){
		Map<String, Object> map = new HashMap<String, Object>();
		if(licenciamentoAmbiental.getProcesso().getEmpreendimento().getCar() != null) {
			map.put("IMOVEL.NOME", licenciamentoAmbiental.getProcesso().getEmpreendimento().getCar().getImovel().getNome());
		} else {
			map.put("IMOVEL.NOME", licenciamentoAmbiental.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel().getNome());
		}

		map.put("LICENCIAMENTOAMBIENTAL.NUMERO", licenciamentoAmbiental.getNumero());
		map.put("OFICIO.ID", oficio.getId().toString());
		map.put("OFICIO.CODE", encodeIdToStringBase64());
		return map;
	}
	
	public void validaImpressaoOficio(){
		String decode = new String(Base64.decode(codeImpressao));
		int separador = decode.indexOf("#");
		String numeroLicenciamentoAmbiental = decode.substring(0, separador);
		int idOficio = Integer.parseInt(decode.substring(separador+1, decode.length()));
		
		OficioPendencia oficio = oficioPendenciaBO.findById(OficioPendencia.class, idOficio);
		
		if(oficio.getDataRecebimento() == null) {
			oficio.setDataRecebimento(new Date());
			oficioPendenciaBO.atualizaDataVencimento(oficio, oficio.getProcessoAdministrativo().getTipoProcesso().getPrazo());
		}

		oficio = oficioPendenciaBO.save(oficio);

		setLicenciamentoAmbiental(licenciamentoAmbientalBO.findByNumero(numeroLicenciamentoAmbiental));

		imprimirOficio(oficio);
	}
	
	public String encodeIdToStringBase64(){
		String code = getLicenciamentoAmbiental().getNumero() + "#" + model.getId();
		return Base64.encodeBytes(code.getBytes());
	}
	
	public Integer getNumeroPendencia(OficioPendencia oficioPendencia){
		return listPendencia.size()+1;
	}

	public LicenciamentoAmbiental getLicenciamentoAmbiental(){
		if(licenciamentoAmbiental == null) {
			licenciamentoAmbiental = (LicenciamentoAmbiental) model.getProcessoAdministrativo();
		}
		return licenciamentoAmbiental;
	}
	
	public void setLicenciamentoAmbiental(LicenciamentoAmbiental licenciamentoAmbiental) {
		this.licenciamentoAmbiental = licenciamentoAmbiental;
	}
	
	public String getPrazo(){
		return getLicenciamentoAmbiental().getTipoProcesso().getPrazo().toString();
	}
	
	public List<ProcessoAdministrativoPendencia> getPendencias(){
		return oficioPendenciaBO.getListProcessoAdministrativoPendencia(model);
	}

	public ProcessoAdministrativoPendencia getPendencia() {
		return pendencia;
	}

	public void setPendencia(ProcessoAdministrativoPendencia pendencia) {
		this.pendencia = pendencia;
	}

	public List<ProcessoAdministrativoPendencia> getListPendencia() {
		return listPendencia;
	}

	public void setListPendencia(List<ProcessoAdministrativoPendencia> listPendencia) {
		this.listPendencia = listPendencia;
	}

	public String getSituacaoEncerramento() {
		return situacaoEncerramento;
	}

	public void setSituacaoEncerramento(String situacaoEncerramento) {
		this.situacaoEncerramento = situacaoEncerramento;
	}

	public String getCodeImpressao() {
		return codeImpressao;
	}

	public void setCodeImpressao(String codeImpressao) {
		this.codeImpressao = codeImpressao;
	}

	public String getObservacaoEncerramento() {
		return observacaoEncerramento;
	}

	public void setObservacaoEncerramento(String observacaoEncerramento) {
		this.observacaoEncerramento = observacaoEncerramento;
	}
	
	public void setupSave(){
		model = oficioPendenciaBO.setupOficioPendencia(model, getLicenciamentoAmbiental(), getTecnico());
	}

	private PessoaFisica getTecnico() {
		return (PessoaFisica)securityMB.getLoggedIn();
	}
	
	public void validaDilacao(OficioPendencia oficioPendencia){
		if(oficioPendencia.getPrazoProrrogavel() != null && !oficioPendencia.getPrazoProrrogavel()){
			facesUtil.addErrorMessage(null, "Esse Ofício de Pendência já teve seu prazo prorrogado, sendo assim essa ação não está mais disponível.");
			return;
		}
	}

	public void dilacaoPrazo() {
		setModel(model);
		if(justificativaDilacao == null || justificativaDilacao.trim().isEmpty()){
			facesUtil.addErrorMessage("confirMensagem", "Justificativa - Preenchimento Obrigatório.");
			return;
		}
		
		if(DateUtil.compare(model.getDataVencimento(), new Date()) < 0 || !model.getSituacao().equals(SituacaoOficioPendencia.ENVIADO)){
			facesUtil.addErrorMessage("confirMensagem", "Somente Ofícios de Pendência com situação igual a Enviado e que ainda não tenham o prazo de validade excedidos poderão ter seu prazo prorrogado.");
			return;
		}

		oficioPendenciaBO.geraDataVencimento(model, model.getProcessoAdministrativo().getTipoProcesso().getPrazo() * 2);
		model.setPrazoProrrogavel(Boolean.FALSE);
		model.setJustificativaDilacao(justificativaDilacao);
		
		model = oficioPendenciaBO.save(model);
		justificativaDilacao = null;
	}

	public String responderOficio() {
		try {
			if(this.model == null){
				facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
				return null;
			}
			if(!model.getSituacao().equals(SituacaoOficioPendencia.ENVIADO)){
				facesUtil.addWarningMessage(null, "Somente é permitido responder Ofícios de Pendência com situação Enviado.");
				return null;
			}

			licenciamentoAmbientalBO.responderOficioPendencia(model);

			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addInfoMessage(null, "O Ofício de Pendência foi respondido e agora o processo "+ getLicenciamentoAmbiental().getNumero()+" está disponível para a análise técnica.");

		}  catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}catch (Exception e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado. Favor contactar o administrador do sistema.");
			return null;
		}


		return viewDefaultOutside();
	}

	public String getJustificativaDilacao() {
		return justificativaDilacao;
	}

	public void setJustificativaDilacao(String justificativaDilacao) {
		this.justificativaDilacao = justificativaDilacao;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public boolean ehTecnicoResponsavelPeloProcesso() {
		Processo processo = processoBO.findById(Processo.class, getId());
		if (processo.getCaminho().getTecnico() != null) {
			if (!processo.getCaminho().getTecnico().equals((PessoaFisica)pessoa)){
				return false;
			} else {
				return  true;
			}
		}
		return false;
	}
}

package br.gov.ms.imasul.siriema.mb;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;

import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import com.lowagie.text.pdf.codec.Base64;

import br.gov.ms.imasul.siriema.bo.IAnaliseOutorgaBO;
import br.gov.ms.imasul.siriema.bo.ICentroInformacaoBO;
import br.gov.ms.imasul.siriema.bo.IOficioPendenciaBO;
import br.gov.ms.imasul.siriema.bo.IProcessoAdministrativoBO;
import br.gov.ms.imasul.siriema.bo.IProcessoAdministrativoPendenciaBO;
import br.gov.ms.imasul.siriema.bo.IProcessoOutorgaBO;
import br.gov.ms.imasul.siriema.bo.ISecretariaBO;
import br.gov.ms.imasul.siriema.bo.ISequenciaBO;
import br.gov.ms.imasul.siriema.bo.PapelBO;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.imasul.siriema.entity.OficioPendencia;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;


/**
 * 
 */
@Named
@ConversationScoped
public class OficioPendenciaOutorgaMB extends BaseMB<OficioPendencia> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IOficioPendenciaBO oficioPendenciaBO;
	@EJB IProcessoAdministrativoBO processoAdministrativoBO;
	@EJB ISequenciaBO sequenciaBO;
	@EJB IAnaliseOutorgaBO analiseOutorgaBO;
	@EJB IProcessoOutorgaBO processoOutorgaBO;
	@EJB ISecretariaBO secretariaBO;	
	
	@EJB IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO; 
	
	@EJB ICentroInformacaoBO centroInformacaoBO;
	@Inject AnaliseOutorgaMB analiseOutorgaMB;
	@Inject SecurityMB securityMB;
	@Inject PapelBO papelBO;
	
	private ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
	private List<ProcessoAdministrativoPendencia> listPendencia = new ArrayList<>();
	
	private Outorga outorga;
	private String situacaoEncerramento;
	private String observacaoEncerramento;
	private String codeImpressao;
	
	private String justificativaDilacao;
	
	@Resource(lookup = "java:app/data/temp")
	private String pathTemp = null;
	
	private Integer id;
	
	@Override
	public String viewDefault() {
		return "/outorga/oficiopendencia/default?faces-redirect=true";
	}
	
	public String viewAnalise() {
		return "/outorga/analise/analise?faces-redirect=true";
	}
	
	public String viewDefaultAnalise() {
		return "/outorga/analise/default?faces-redirect=true";
	}
	
	@Override
	public String cancel() {
		return viewDefault();
	}
	
	@Override
	public String viewNew() {
		if(!processoAdministrativoBO.findOficioPendenciaByProcessoAdministrativoAndManySituacao(
				getOutorga(), EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.ENVIADO, 
						SituacaoOficioPendencia.RESPONDIDO)).isEmpty()){
			facesUtil.addWarningMessage(null, "Não é possível criar um novo Ofício de Pendência, pois o Processo já possui um Ofício em aberto.");
			return null;
		}
		Integer numOficios = oficioPendenciaBO.findAllByProcessoAdministrativoDiferenteSituacao(getOutorga(), EnumSet.of(SituacaoOficioPendencia.CANCELADO)).size();
		if( numOficios >= getOutorga().getTipoProcesso().getLimiteOficio()){
			facesUtil.addWarningMessage(null, "Não é possível criar um novo Ofício de Pendência, pois o Processo já alcançou o limite de "+getOutorga().getTipoProcesso().getLimiteOficio()+" ofícios enviados.");
			return null;
		}
		
		this.model = getModelInstance();
		this.model.setProcessoAdministrativo(getOutorga());
		this.listPendencia = new ArrayList<>();
		return "/outorga/oficiopendencia/new?faces-redirect=true";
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
		return "/outorga/oficiopendencia/edit?faces-redirect=true";
	}

	
	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		return "/outorga/oficiopendencia/detail?faces-redirect=true";
	}
	
	@Override
	public List<OficioPendencia> getList() {
		list = oficioPendenciaBO.findAllByProcessoAdministrativo(getOutorga());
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
			
			this.model = analiseOutorgaBO.saveOficioPendenciaOutorga(getOutorga(), this.model, listPendencia, getTecnico());
			
			list = null;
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
			list = null;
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
			if(!validacaoUtil.isValid()){
				return null;
			}
			this.model.setSituacao(SituacaoOficioPendencia.valueOf(situacaoEncerramento));
			this.model.setObservacaoEncerramento(observacaoEncerramento);
			this.model.setDataEncerramento(new Date());
			model = analiseOutorgaBO.encerrarOficioPendenciaOutorga(getOutorga(), this.model);
			if (FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get("temMsgMailException") != null) {
				facesUtil.addWarningMessage(null,"Não foi possível enviar e-mail. Favor contactar o administrador do sistema.");
				FacesContext.getCurrentInstance().getExternalContext().getSessionMap().remove("temMsgMailException");
			}
			if(((Outorga)model.getProcessoAdministrativo()).getSituacaoOutorga().equals(SituacaoOutorga.CANCELADO)){
				FacesUtil.getFlash().setKeepMessages(true);
				facesUtil.addInfoMessage(null, "Pelo não cumprimento do último Ofício de Pendência, o "+getOutorga().getNumero()+" foi cancelado e removido da sua pauta de análise.");
				return viewDefaultAnalise();
			} else {
				situacaoEncerramento = new String();
				facesUtil.addInfoMessage(null, "O ofício foi encerrado com sucesso.");
				return viewDefault();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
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
	public void validaImpressaoOficio(){
		String decode = new String(Base64.decode(codeImpressao));
		int separador = decode.indexOf("#");
		String numero = decode.substring(0, separador);
		int idOficio = Integer.parseInt(decode.substring(separador+1, decode.length()));
		
		OficioPendencia oficio = oficioPendenciaBO.findById(OficioPendencia.class, idOficio);
		Outorga outorga = processoOutorgaBO.findByNumeroAndNotCanceladoOrRetificadoOrVencida(numero);
		if (outorga == null) {
			facesUtil.addErrorMessage(null, "Não foi possível validar a impressão do Oficio de Pendência " +
					"pois ele não está mais disponível ou não pertence a um processo ativo.");
			return;
		}
		if(oficio.getDataRecebimento() == null) {
			oficio.setDataRecebimento(new Date());
		}
		if (oficio.getDataVencimento() == null){
			oficioPendenciaBO.atualizaDataVencimento(oficio, oficio.getProcessoAdministrativo().getTipoProcesso().getPrazo());
		}
			oficio = oficioPendenciaBO.save(oficio);
			setOutorga(outorga);
			imprimirOficio(oficio);

	}
	
	public void imprimirOficio(OficioPendencia oficio){
		try {
			setModel(oficio);
			if(outorga == null){
				setOutorga((Outorga) oficio.getProcessoAdministrativo());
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
	
	public String getSecretaria(){
		return secretariaBO.getSecretaria();
	}
	
	public byte[] buildRelatorio(){
			ReportUtil reportUtil = new ReportUtil();
			try {
				Map<String, Object> params = new HashMap<String, Object>();
				ProcessoAdministrativoParticipe requerente = getRequerente();

				HttpServletRequest request = (HttpServletRequest) FacesContext
						.getCurrentInstance().getExternalContext().getRequest();
				String imageDir = request.getRequestURL().toString()
						.replace(request.getRequestURI(), "/resources/img");
				params.put("IMAGE_DIR", imageDir);
				params.put("responsavelOficio",
						model.getResponsavelCriacao() != null ? model
								.getResponsavelCriacao().getNomePessoa() : null);
				PessoaFisica gerente = centroInformacaoBO.findBySigla("GRH")
						.getGerente();
				params.put("gestorGRH",
						gerente != null ? gerente.getNomePessoa() : null);
				params.put("dataEnvio",
						model.getDataEnvio() != null ? model.getDataEnvio()
								: DateUtil.today());
				params.put("numeroOficio", model.getNumero());
				params.put("prazoOficio", model.getPrazo());
				params.put(
						"prazoExtenso",
						model.getPrazo() != null ? new NumberUtil(model
								.getPrazo()).getNumeroExtenso() : null);
				params.put("listPendencias", listPendencia);
				params.put("nomeTipoProcesso", model.getProcessoAdministrativo().getTipoProcesso()
						.getNome());
				params.put("pessoaNome", requerente.getPessoa().getNomePessoa());
				params.put("pessoaEndereco", requerente.getPessoa()
						.getEndereco());
				params.put("pessoaCep", requerente.getPessoa().getCep());
				params.put("pessoaTelefone", requerente.getPessoa()
						.getTelefone());
				params.put("secretaria", getSecretaria());
                
				JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(
						Arrays.asList(model.getProcessoAdministrativo()));

				String report = reportUtil.getCaminhoArquivo() + "/"
						+ "oficioPendenciaOutorga.jasper";

				JasperPrint print = JasperFillManager.fillReport(report,
						params, dataSource);

				return JasperUtil.export(print);
			} catch (SGIException e) {
				facesUtil.addMessage(e);
			} catch (JRException e) {
				e.printStackTrace();
			} catch (Exception e) {
				e.printStackTrace();
			}
		return null;
	}
	
	public ProcessoAdministrativoParticipe getRequerente(){
		for(ProcessoAdministrativoParticipe pap : processoAdministrativoBO.getProcessoAdministrativoParticipes(model.getProcessoAdministrativo())){
			if(pap.getPapel().equals(papelBO.getRequerente())){
				return pap;
			}
		}
		
		return null;
	}
	
	public String getRelatorio(){
			byte[] relatorio = buildRelatorio();
			if (relatorio != null) {
				try {
					String nomeRelatorio;
					if (model.getNumero() != null) {
						nomeRelatorio = "oficio"
								+ model.getNumero().concat(".pdf");
					} else {
						nomeRelatorio = "oficio".concat(".pdf");
					}
					File caminho = new File(pathTemp, nomeRelatorio);
					if (!caminho.exists()) {
						caminho.createNewFile();
					} else {
						caminho.delete();
					}
					FileOutputStream fos = new FileOutputStream(caminho);
					OutputStream stream = new BufferedOutputStream(fos);
					stream.write(relatorio);
					stream.close();
					return "/temp/".concat(nomeRelatorio);
				} catch (FileNotFoundException e) {
					e.printStackTrace();
					facesUtil.addErrorMessage(null,
							"Não foi possível gerar o arquivo de ofício.");
				} catch (IOException e) {
					e.printStackTrace();
					facesUtil
							.addErrorMessage(null,
									"Ocorreu um erro ao escrever dados no arquivo de ofício.");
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
			
			getOutorga().setSituacaoOutorga(SituacaoOutorga.PENDENTE);
			
			model = oficioPendenciaBO.enviaOficio(model, getOutorga(), getTecnico(), null);
			
			Map<String, Object> map = montaMapOficio(this.model, getOutorga());
			oficioPendenciaBO.enviaEmailParticipes(getOutorga().getProcessoAdministrativoParticipes(), map,
					"ÓRGÃO AMBIENTAL - OUTORGA","outorga/templates/oficiopendencia.html");
			
			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addInfoMessage(null, "O Ofício de Pendência foi enviado e agora o "+
					getOutorga().getNumero()+" encontra-se na situação Pendente e foi removido da sua pauta de análise.");
			return viewDefaultAnalise();
		} catch (FalhaEnvioEmailException e) {
			e.printStackTrace();
			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addWarningMessage(null, e.getMessage());
			facesUtil.addInfoMessage(null, "O Ofício de Pendência foi enviado e agora o "+
					getOutorga().getNumero()+" encontra-se na situação Pendente e foi removido da sua pauta de análise.");
			return viewDefaultAnalise();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}catch (Exception e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro inesperado. Favor contactar o administrador do sistema.");
			return null;
		}
	}

	private PessoaFisica getTecnico() {
		return (PessoaFisica)securityMB.getLoggedIn();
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
	private Map<String, Object> montaMapOficio(OficioPendencia oficio, Outorga outorga){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("OUTORGA.NUMERO", outorga.getNumero());
		map.put("OFICIO.ID", oficio.getId().toString());
		map.put("OFICIO.CODE", encodeIdToStringBase64());
		return map;
	}
	
	public String encodeIdToStringBase64(){
		String code = getOutorga().getNumero() + "#" + model.getId();
		return Base64.encodeBytes(code.getBytes());
	}
	
	public Integer getNumeroPendencia(OficioPendencia oficioPendencia){
		return listPendencia.size()+1;
	}
	
	public Outorga getOutorga(){
		setOutorga(analiseOutorgaMB.getModel());
		return outorga;
	}
	
	public void setOutorga(Outorga car) {
		this.outorga = car;
	}
	
	public String getPrazo(){
		return getOutorga().getTipoProcesso().getPrazo().toString();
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
		model = oficioPendenciaBO.setupOficioPendencia(model, getOutorga(), getTecnico());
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
		this.model = bo.findById(OficioPendencia.class, id);
	}
}
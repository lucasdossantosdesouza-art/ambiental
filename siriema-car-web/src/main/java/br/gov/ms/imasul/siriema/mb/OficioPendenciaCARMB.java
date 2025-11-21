
package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.OficioPendencia;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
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

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.util.*;

/**
 * 
 */
@Named
@ConversationScoped
public class OficioPendenciaCARMB extends BaseMB<OficioPendencia> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IOficioPendenciaBO oficioPendenciaBO;
	@EJB IProcessoAdministrativoBO processoAdministrativoBO;
	@EJB ISequenciaBO sequenciaBO;
	@EJB IAnaliseCarBO analiseCarBO;
	@EJB ICarBO carBO;
	@EJB ITipoProcessoAdministrativoBO tipoProcessoAdministrativoBO;
	
	@EJB IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO; 
	
	@EJB ICentroInformacaoBO centroInformacaoBO;
	@EJB ISecretariaBO secretariaBO;
	@Inject AnaliseCarMB analiseCarMB;
	@Inject SecurityMB securityMB;
	
	private ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
	private List<ProcessoAdministrativoPendencia> listPendencia = new ArrayList<>();
	
	private CAR car;
	private String situacaoEncerramento;
	private String observacaoEncerramento;
	private String codeImpressao;
	
	private String justificativaDilacao;
	
	@Resource(lookup = "java:app/data/temp")
	private String pathTemp = null;
	
	private Integer id;
	
	@Override
	public String viewDefault() {
		return "/car/oficiopendencia/default?faces-redirect=true";
	}
	
	public String viewAnalise() {
		return "/car/analise/analise?faces-redirect=true";
	}
	
	public String viewDefaultAnalise() {
		return "/car/analise/default?faces-redirect=true";
	}
	
	@Override
	public String cancel() {
		return viewDefault();
	}
	
	@Override
	public String viewNew() {
		try {
			if(!processoAdministrativoBO.findOficioPendenciaByProcessoAdministrativoAndManySituacao(
					getCAR(), EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.ENVIADO, 
							SituacaoOficioPendencia.RESPONDIDO)).isEmpty()){
				facesUtil.addWarningMessage(null, "Não é possível criar um novo Ofício de pendência, pois o Processo já possui um Ofício em aberto.");
				return null;
			}
			Integer numOficios = oficioPendenciaBO.findAllByProcessoAdministrativoDiferenteSituacao(getCAR(), EnumSet.of(SituacaoOficioPendencia.CANCELADO)).size();
			
			if( numOficios >= getCAR().getTipoProcesso().getLimiteOficio()){
				facesUtil.addWarningMessage(null, "Não é possível criar um novo Ofício de pendência, pois o Processo já alcaNãou o limite de "+getCAR().getTipoProcesso().getLimiteOficio()+" ofícios enviados.");
				return null;
			}
			
			this.model = getModelInstance();
			this.model.setProcessoAdministrativo(getCAR());
			this.listPendencia = new ArrayList<>();
			return "/car/oficiopendencia/new?faces-redirect=true";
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
			this.facesUtil.addWarningMessage(null, "Somente é permitida a edição de Ofícios de pendência com situação Aberto.");
			return null;
		}
		this.listPendencia = new ArrayList<>(getPendencias());
		beginConversation();
		return "/car/oficiopendencia/edit?faces-redirect=true";
	}

	
	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		return "/car/oficiopendencia/detail?faces-redirect=true";
	}
	
	@Override
	public List<OficioPendencia> getList() {
		list = oficioPendenciaBO.findAllByProcessoAdministrativo(getCAR());
		return list;
	}
	
	public void viewNewPendencia(){
		this.pendencia = new ProcessoAdministrativoPendencia();
	}
	
	@Override
	public String save() {	
		try {
			if(listPendencia.isEmpty()){
				this.facesUtil.addWarningMessage(null, "É necessário ao menos uma pendência para salvar um Ofício de pendência.");
				return null;
			}
			this.model = analiseCarBO.saveOficioPendenciaCAR(getCAR(), this.model, listPendencia, getTecnico());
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
				this.facesUtil.addWarningMessage(null, "Somente é permitida o cancelamento de Ofícios de pendência com situação Aberto.");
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
				facesUtil.addWarningMessage(null, "Somente é permitido o encerramento de Ofícios de pendência com situação Respondido.");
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
			validacaoUtil.assertRequired(this.situacaoEncerramento, "Situação do Ofício de pendência - Preenchimento obrigatório.");
			if(situacaoEncerramento.equals("NAO_ATENDIDO")){
				validacaoUtil.assertRequired(observacaoEncerramento, "Observações - Preenchimento obrigatório.");
			}
			if(!validacaoUtil.isValid()){
				return null;
			}
			this.model.setSituacao(SituacaoOficioPendencia.valueOf(situacaoEncerramento));
			this.model.setObservacaoEncerramento(observacaoEncerramento);
			this.model.setDataEncerramento(new Date());
			model = analiseCarBO.encerrarOficioPendenciaCAR(getCAR(), this.model);

			FacesUtil.getFlash().setKeepMessages(true);
			if (oficioPendenciaBO.findAllByProcessoAdministrativoDiferenteSituacao(model.getProcessoAdministrativo(),
					EnumSet.of(SituacaoOficioPendencia.CANCELADO)).size() >= model.getProcessoAdministrativo().getTipoProcesso().getLimiteOficio()
					&& model.getSituacao().equals(SituacaoOficioPendencia.NAO_ATENDIDO)) {
				try {
					analiseCarBO.enviaEmailParticipesCAR(model.getProcessoAdministrativo().getProcessoAdministrativoParticipes(),
							(CAR) model.getProcessoAdministrativo(), "car/templates/cancelamentocar.html");

				} catch (FalhaEnvioEmailException e) {
					e.printStackTrace();
					facesUtil.addWarningMessage(null, e.getMessage());
				}
			}

			if(((CAR)model.getProcessoAdministrativo()).getSituacaoCar().equals(SituacaoCar.CANCELADO)){
				facesUtil.addInfoMessage(null, "Pelo Não cumprimento do último Ofício de pendência, o "+getCAR().getNumero()+" foi cancelado e removido da sua pauta de análise.");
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
		if(!validacaoUtil.assertRequired(pendencia.getDescricao(), "pendência - Preenchimento obrigatório.").isValid()){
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
			if(car == null){
				setCar((CAR)oficio.getProcessoAdministrativo());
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
			params.put("nomePessoa", getCAR().getPessoaCadastrante().getNomePessoa());
			params.put("municipio", getCAR().getImovel().getMunicipio().getNome());
			params.put("responsavelOficio", model.getResponsavelCriacao() != null ? model.getResponsavelCriacao().getNomePessoa() : null);
			PessoaFisica gerente = centroInformacaoBO.findBySigla("COMRAR").getGerente();

			params.put("gestorGRF", gerente != null ? gerente.getNomePessoa() : null);
			params.put("dataEnvio", model.getDataEnvio());
			params.put("numeroOficio", model.getNumero());
			params.put("prazoOficio", model.getPrazo());
			params.put("prazoExtenso", model.getPrazo() != null ? new NumberUtil(model.getPrazo()).getNumeroExtenso() : null);
			params.put("listPendencias", listPendencia);
			params.put("secretaria", getSecretaria());

			JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(
					Arrays.asList(model.getProcessoAdministrativo()));

			String report = reportUtil.getCaminhoArquivo() + "/" + "oficioPendenciaCar.jasper";
			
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
				facesUtil.addWarningMessage(null, "Somente é permitido enviar Ofícios de pendência com situação Aberto.");
				return null;
			}
			
			if(getPendencias().isEmpty()){
				facesUtil.addWarningMessage(null, "Somente é permitido enviar Ofícios de pendência que possuam ao menos uma pendência.");
				return null;
			}

			CAR car = (CAR) model.getProcessoAdministrativo();
			car.setSituacaoCar(SituacaoCar.PENDENTE);
			car.setBloqueadoEdicao(Boolean.FALSE);

			model = oficioPendenciaBO.enviaOficio(model, car, getTecnico(), null);
			
			Map<String, Object> map = montaMapOficio(this.model, getCAR());
			oficioPendenciaBO.enviaEmailParticipes(getCAR().getProcessoAdministrativoParticipes(), map, "ÓRGÃO AMBIENTAL - CAR", "car/templates/oficiopendencia.html");
			
			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addInfoMessage(null, "O Ofício de pendência foi enviado e agora o "+getCAR().getNumero()+" encontra-se na situação Pendente e foi removido da sua pauta de análise.");
			return viewDefaultAnalise();
		}catch (FalhaEnvioEmailException e) {
			e.printStackTrace();
			FacesUtil.getFlash().setKeepMessages(true);
			facesUtil.addWarningMessage(null, e.getMessage());
			facesUtil.addInfoMessage(null, "O Ofício de pendência foi enviado e agora o "+getCAR().getNumero()+" encontra-se na situação Pendente e foi removido da sua pauta de análise.");
			return viewDefaultAnalise();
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
	
	private Map<String, Object> montaMapOficio(OficioPendencia oficio, CAR car){
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("IMOVEL.NOME", car.getImovel().getNome());
		map.put("CAR.NUMERO", car.getNumero());
		map.put("OFICIO.ID", oficio.getId().toString());
		map.put("OFICIO.CODE", encodeIdToStringBase64());
		return map;
	}
	
	public void validaImpressaoOficio(){
		String decode = new String(Base64.decode(codeImpressao));
		int separador = decode.indexOf("#");
		String numeroCar = decode.substring(0, separador);
		int idOficio = Integer.parseInt(decode.substring(separador+1, decode.length()));
		
		OficioPendencia oficio = oficioPendenciaBO.findById(OficioPendencia.class, idOficio);
		
		if(oficio.getDataRecebimento() == null) {
			oficio.setDataRecebimento(new Date());
			oficioPendenciaBO.atualizaDataVencimento(oficio, oficio.getProcessoAdministrativo().getTipoProcesso().getPrazo());
		}

		oficio = oficioPendenciaBO.save(oficio);
		
		CAR car = carBO.findByNumero(numeroCar);
		setCar(car);
		
		imprimirOficio(oficio);
	}
	
	public String encodeIdToStringBase64(){
		String code = getCAR().getNumero() + "#" + model.getId();
		return Base64.encodeBytes(code.getBytes());
	}
	
	public Integer getNumeroPendencia(OficioPendencia oficioPendencia){
		return listPendencia.size()+1;
	}

	public CAR getCAR(){
		if(car == null)
			setCar(analiseCarMB.getModel());
		return car;
	}
	
	public void setCar(CAR car) {
		this.car = car;
	}
	
	public String getPrazo(){
		return getCAR().getTipoProcesso().getPrazo().toString();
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
		model = oficioPendenciaBO.setupOficioPendencia(model, getCAR(), getTecnico());
	}

	private PessoaFisica getTecnico() {
		return (PessoaFisica)securityMB.getLoggedIn();
	}
	
	public void validaDilacao(OficioPendencia oficioPendencia){
		if(oficioPendencia.getPrazoProrrogavel() != null && !oficioPendencia.getPrazoProrrogavel()){
			facesUtil.addErrorMessage(null, "Esse Ofício de pendência já teve seu prazo prorrogado, sendo assim essa ação Não está mais disponível.");
			return;
		}
	}
	
	public void dilacaoPrazo() {
		try {
			setModel(model);

			if(justificativaDilacao == null || justificativaDilacao.trim().isEmpty()){
				facesUtil.addErrorMessage("confirMensagem", "Justificativa - Preenchimento obrigatório.");
				return;
			}

			if(DateUtil.compareDateOnly(model.getDataVencimento(), new Date()) < 0 || !model.getSituacao().equals(SituacaoOficioPendencia.ENVIADO)){
				facesUtil.addErrorMessage("confirMensagem", "Somente Ofícios de pendência com situação igual a Enviado e que ainda Não tenham o prazo de validade excedidos poderáo ter seu prazo prorrogado.");
				return;
			}

			oficioPendenciaBO.geraDataVencimento(model, model.getProcessoAdministrativo().getTipoProcesso().getPrazo() * 2);
			model.setPrazoProrrogavel(Boolean.FALSE);
			model.setJustificativaDilacao(justificativaDilacao);
		
			model = oficioPendenciaBO.save(model);
			justificativaDilacao = null;
		} catch(Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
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
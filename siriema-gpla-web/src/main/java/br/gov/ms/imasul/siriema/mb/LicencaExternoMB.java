package br.gov.ms.imasul.siriema.mb;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ILicencaBO;
import br.gov.ms.imasul.siriema.bo.ProcessoBO;
import br.gov.ms.imasul.siriema.bo.TipoProcessoTipoEmpreendimentoBO;
import br.gov.ms.imasul.siriema.consumer.ConsumerGeoService;
import br.gov.ms.imasul.siriema.consumer.ConsumerTransparenciaGPLA;
import br.gov.ms.imasul.siriema.domain.SituacaoLicenca;
import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.imasul.siriema.entity.Licenca;
import br.gov.ms.imasul.siriema.entity.PessoaProcesso;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.ShapeRenderUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.imasul.siriema.wrapper.DadosLicencaRelatorioWrapper;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

import com.lowagie.text.DocumentException;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;

import static br.gov.ms.imasul.siriema.domain.SituacaoLicenca.EMITIDA;

/**
 *
 */
@Named
@ConversationScoped
public class LicencaExternoMB extends BaseMB<Licenca> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Integer pessoaProcessoID;
	
	@Inject SecurityMB security;
	
	@EJB ILicencaBO licencaBO;
	
	@EJB IBaseBO<PessoaProcesso> pessoaProcessoBO;
	
	@Inject TipoProcessoTipoEmpreendimentoBO tipoProcessoTipoEmpreendimentoBO;

	@Inject
	ProcessoBO processoBO;

	@Inject
	private ConsumerGeoService consumerGeoService;
	
	@Resource(lookup = "java:app/data/temp")
	private String path = null;
	
	private byte[] pdf;
	
	private String caminhoRelatorio;

	private String comunicado;
	
	private boolean erroImpressao = false;

	@Inject
	ConsumerTransparenciaGPLA consumerTransparenciaGPLA;
	
	public Integer getPessoaProcessoID() {
		return pessoaProcessoID;
	}

	public void setPessoaProcessoID(Integer pessoaProcessoID) {
		this.pessoaProcessoID = pessoaProcessoID;
	}

	public void preRenderViewImprimir() {
		try {
			if (!FacesUtil.isPostback()) {
				if (pessoaProcessoID == null) {
					notificacaoLegado("Favor selecionar um item para essa operação.", Level.WARNING);
					return;
				}

				Processo processo = getProcesso();

				if (validaLicencasSuspensa()){
					notificacaoLegado("Licenças com situação atual Suspensa não podem ser impressas.", Level.WARNING);
					return;
				}

				licencaBO.validarSeEstaLicencaPodeSerImpressaEletronicamente(processo);

				Licenca licenca = processoBO.getUltimaLicenca(processo, EnumSet.of(EMITIDA));
				if (licenca != null && licencaBO.isLicencaManual(processo)) {
					if (licencaBO.deveImprimirLicencaAssinadaExterna(licenca)) {
						this.model = licenca;
						imprimirEmitida();
					}
				} if (licenca != null && licencaBO.isLicencaEspecial(processo)) {
					this.model = licenca;
					imprimirEmitida();
				} else{
					this.model = licencaBO.imprimirLicencaAutomatica(processo);
					beginConversation();
					imprimir();
					preencherComunicado();
				}
			}
		} catch (SGIException e) {
			e.printStackTrace();
			notificacaoLegado(e.getMessage(), Level.ERROR);
		}catch (Exception e) {
			e.printStackTrace();
			notificacaoLegado(e.getMessage(), Level.ERROR);
		}
	}

	private void preencherComunicado(){
		comunicado = "";
		if(SituacaoLicenca.RASCUNHO.equals(model.getSituacao())) {
			comunicado = "Caro Requerente, este é o Rascunho de como sua Licença será Emitida! Verifique todos os dados Impressos e caso estejam corretos, utilize a opção [Emitir Licença] para Emissão em Definitivo! Lembramos que após Emissão Definitiva o Processo não poderá ser mais Editado!";
			if(licencaBO.isento(getProcesso())) {
				return;
			}
			if(licencaBO.isPessoaNaturezaJuridica(getProcesso())){
				return;
			}
			if(!licencaBO.estaLicencaNaoEstaPaga(getProcesso())){
				return;
			}

			comunicado = "Caro Requerente, este é o Rascunho de como sua Licença será Emitida! Verifique todos os dados Impressos e caso estejam corretos, solicite o Boleto de Custas junto a Central de Atendimento! Após o Efetivo Pagamento do Boleto utilize a opção [Emitir Licença] para Emissão em Definitivo. Lembramos que após o Boleto ser Gerado não será mais Permitido Editar o Processo!";
		}
	}

	public boolean estaLicencaPodeSerImpressa(){
		return licencaBO.estaLicencaPodeSerImpressa(model, getProcesso());
	}

	private Processo getProcesso(){
		return pessoaProcessoBO.findById(PessoaProcesso.class, pessoaProcessoID).getProcesso();
	}

	private void imprimir() {

		if(model != null){
			switch (model.getSituacao()) {
			case RASCUNHO:
				imprimirRascunho();
				break;
			case EMITIDA:
				imprimirEmitida();
			default:
				break;
			}
		}
	}
	
	private void imprimirEmitida() {
		try {
			geraPdfBaseParaImpressao();
			pdfGenerate(pdf, getFileName("LICENCA_"));
		} catch (SGIException e) {
			e.printStackTrace();
			notificacaoLegado(e.getMessage(), Level.ERROR);
		}catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro durante a geração da Licença.");
		}
		
	}

	private void imprimirRascunho() {
		try {
			atualizaBlocosECondicionantes();
			geraPdfBaseParaImpressao();
			pdfGenerate(getPdfComMarca("/resources/img/watermark_rascunho.png"), getFileName("RASCUNHO_"));
		} catch (SGIException e) {
			notificacaoLegado(e.getMessage(), Level.ERROR);
		}catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar o recurso de marca d'água da licença.");
		}
	}

	private void pdfGenerate(byte[] pdf, String fileprefix)
			throws FileNotFoundException, IOException {
		
		String pdfName = fileprefix.concat(".pdf");
		
		buildCaminhoRelatorio(pdfName);
		FileOutputStream fileOutputStream = new FileOutputStream(new File(path, pdfName));
		OutputStream stream = new BufferedOutputStream(fileOutputStream);
		stream.write(pdf);
		stream.close();
	}

	private void buildCaminhoRelatorio(String pdfName) {
		caminhoRelatorio = "/temp/".concat(pdfName);
	}
	
	public void geraPdfBaseParaImpressao() throws Exception {
		Map<String, Object> params = new HashMap<String, Object>();
		if (model != null) {
			if (model.getId() == null) {
				throw new NullPointerException("O valor do id da licença é obrigatório.");
			} else {
				params.put("pkLicenca", model.getId().toString());
				params.put("usuarioImpressao", security.getLoggedIn() != null ? security.getLoggedIn().getNomePessoa() : null);
				params.put("SERVER_NAME", consumerTransparenciaGPLA.createServerName());

			}
		}

		byte[] pdfAssinado = licencaBO.getLicencaAssinada(model.getId());

		if(pdfAssinado != null){
			pdf = pdfAssinado;
		} else {
			byte[] documentoLicenca = JasperUtil.export(getRelatorio(), params);

			Empreendimento empreendimento = model.getProcesso().getEmpreendimento();
			if (empreendimento.possuiShapefile()) {
				try{
					byte[] documentoMapa = new ShapeRenderUtil().renderShapeToPDF(model);
					pdf = JasperUtil.merge(documentoLicenca, documentoMapa);
				}catch(Exception e){
					erroImpressao = true;
				}
			} else {
				pdf = documentoLicenca;
			}
		}
	}
	
	public void emitirLicenca(){
		try{
			model = licencaBO.emitirLicencaAutomatica(model);
            atualizaDadosLicencaGEOMS(model);
			imprimir();
			comunicado = "";
		}catch(SGIException e){
			e.printStackTrace();
			facesUtil.addMessage(e);
		}
	}
	
	private String getRelatorio() {
		String path = null;
		if ( ObjectUtil.allNotNull(this.model,this.model.getRelatorio()) ) {

			String uri = model.getRelatorio().getFileName();

			if( ObjectUtil.allNotNull(model.getProcesso(),model.getProcesso().getEmpreendimento(),model.getProcesso().getEmpreendimento().getCar()) ) {
				int indexStr = StringUtils.lastIndexOf(model.getRelatorio().getFileName(), ".");
				StringBuilder stringBuilder = new StringBuilder(model.getRelatorio().getFileName());
				uri = stringBuilder.insert(indexStr, "CAR").toString();
			}

			path = FacesUtil.getFacesContext().getExternalContext().getRealPath(uri);
		}
		return path;
	}

	private void notificacaoLegado(String message, Level level ) {
		facesUtil.addLegacyMessage(message, level);
		FacesUtil.getNavigationHandler().performNavigation("/jsp/core/CloseWindow.jsp");
	}

	public String getCaminhoRelatorio() {
		return caminhoRelatorio;
	}

	public void setCaminhoRelatorio(String caminhoRelatorio) {
		this.caminhoRelatorio = caminhoRelatorio;
	}
	
	private String getFileName(String prefix) {
		String numero = model.getProcesso().getNumero();
		numero = numero.replaceAll("/", "");
		String filePrefix = prefix.concat(numero);
		return filePrefix;
	}
	
	private byte[] getPdfComMarca(String arquivoWaterMark) throws IOException, DocumentException {
		return JasperUtil.watermark(pdf, FacesUtil.getRealPath(arquivoWaterMark));
	}

	private boolean validaLicencasSuspensa() {

		List<Licenca> licencas = licencaBO.findAllByPkProcesso(getProcesso().getPkProcesso());
		for (Licenca licencaSuspensa : licencas) {
			if (SituacaoLicenca.SUSPENSA.equals(licencaSuspensa.getSituacao())){
				return true;
			}
		}
		return false;
	}

	
	private void atualizaBlocosECondicionantes() {
		model = licencaBO.atualizaBlocosECondicionantes(model);
		atualizaDadosLicencaGEOMS(model);
	}

	public boolean isErroImpressao() {
		return erroImpressao;
	}

	public String getComunicado() {
		return comunicado;
	}

	public void setComunicado(String comunicado) {
		this.comunicado = comunicado;
	}

	private void atualizaDadosLicencaGEOMS(Licenca model) {
		if(model.getProcesso().getEmpreendimento().getCar() != null || licencaTemImovelVersao1(model)) {
			deleteDadosRelatorioGeoService(model.getPkLicenca());
			saveDadosRelatorioGeoService(model);
		}
	}

	private boolean licencaTemImovelVersao1(Licenca model) {
		// Imóveis na versao 0 não tem feições
		return (CollectionUtils.isNotEmpty(model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis())
				&& model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel().getVersao() == 1);
	}

	private void saveDadosRelatorioGeoService(Licenca licenca){
		Integer idCar = null;
		Integer idImovel = null;

		if(model.getProcesso().getEmpreendimento().getCar() != null){
			idCar = model.getProcesso().getEmpreendimento().getCar().getId();
		} else if(licencaTemImovelVersao1(model)){
			idImovel = licenca.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel().getId();
		}

		DadosLicencaRelatorioWrapper model = new DadosLicencaRelatorioWrapper(
				idCar, licenca.getPkLicenca(),
				licenca.getProcesso().getEmpreendimento().getPkEmpreendimento(), idImovel);

		consumerGeoService.saveDadosLicencaRelatorio(model);
	}

	private void deleteDadosRelatorioGeoService(Integer idLicenca){
		consumerGeoService.deleteDadosLicencaRelatorio(idLicenca);
	}
}
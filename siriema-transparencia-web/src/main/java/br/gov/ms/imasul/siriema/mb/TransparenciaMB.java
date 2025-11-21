package br.gov.ms.imasul.siriema.mb;

import java.io.FileInputStream;
import java.io.IOException;

import java.io.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;

import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.exception.ShapeFileNotRequiredException;
import br.gov.ms.imasul.siriema.util.*;
import org.apache.http.client.ClientProtocolException;

import com.google.gson.Gson;

import br.gov.ms.imasul.siriema.bo.ILicencaBO;
import br.gov.ms.imasul.siriema.bo.ISecretariaBO;
import br.gov.ms.imasul.siriema.domain.TipoDocumento;
import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.imasul.siriema.entity.Licenca;
import br.gov.ms.imasul.siriema.wrapper.CarPessoaWrapper;
import br.gov.ms.imasul.siriema.wrapper.CarWrapper;
import br.gov.ms.imasul.siriema.wrapper.LicencaWrapper;
import br.gov.ms.imasul.siriema.wrapper.ProcessoLicencaWrapper;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.primefaces.model.DefaultStreamedContent;

/**
 * 
 * @author dcsilva
 *
 */

@ManagedBean
@ViewScoped
public class TransparenciaMB extends BaseMB<LicencaWrapper> {

	private static final long serialVersionUID = 1L;

	private String numeroDocumento;

	private String nomeIdentificador;

	private String requerente;

	private TipoDocumento tipoDoc = TipoDocumento.CPF;

	private ProcessoLicencaWrapper processoLicencaWrapper;

	private LicencaWrapper licencaWrapper;

	private LicencaWrapper selectedLicenca;

	@Inject
	private ConsumerUtil<LicencaWrapper> consumerUtil;

	private ResourceBundle configUrl;

	private Licenca licenca;

	@EJB
	ISecretariaBO secretariaBO;

	@EJB
	ILicencaBO licencaBo;

	@EJB
	ICarBO carBO;

	private CarPessoaWrapper carPessoaWrapper;

	@Resource(lookup = "java:app/data/temp")
	private String pathTemp = null;

	private String urlLicencaAmbientalPessoaFisicaByCpf;
	private String urlLicencaAmbientalPessoaFisicaByNome;
	private String urlLicencaAmbientalPessoaJuridicaByCnpj;
	private String urlLicencaAmbientalPessoaJuridicaByNome;
	private String urlLicencaAmbientalPessoaFisicaByNomeAndCpf;
	private String urlLicencaAmbientalPessoaJuridicaByNomeAndCnpj;
	private String urlFindLicencaAmbientalById;
	private String urlCarByRazaoSocial;
	private String urlCarByNome;
	private String urlCarByNomeAndCpf;
	private String urlCarByRazaoSocialAndCnpj;
	private String urlCarByCnpj;
	private String urlCarByCpf;

	@Inject
	private FacesUtil facesUtil;

	public TransparenciaMB() {
		licencaWrapper = new LicencaWrapper();
	}

	@PostConstruct
	public void init() {
		consumerUtil.setClasse(LicencaWrapper.class);
		configUrl = consumerUtil.getConsumerBundle();
		urlLicencaAmbientalPessoaFisicaByCpf = configUrl.getString("urlLicencaAmbientalPessoaFisicaByCpf");
		urlLicencaAmbientalPessoaFisicaByNome = configUrl.getString("urlLicencaAmbientalPessoaFisicaByNome");
		urlLicencaAmbientalPessoaJuridicaByCnpj = configUrl.getString("urlLicencaAmbientalPessoaJuridicaByCnpj");
		urlLicencaAmbientalPessoaJuridicaByNome = configUrl.getString("urlLicencaAmbientalPessoaJuridicaByNome");
		urlLicencaAmbientalPessoaFisicaByNomeAndCpf = configUrl
				.getString("urlLicencaAmbientalPessoaFisicaByNomeAndCpf");
		urlLicencaAmbientalPessoaJuridicaByNomeAndCnpj = configUrl
				.getString("urlLicencaAmbientalPessoaJuridicaByNomeAndCnpj");
		urlFindLicencaAmbientalById = configUrl.getString("urlFindLicencaAmbientalById");
		urlCarByRazaoSocial = configUrl.getString("urlCarByRazaoSocial");
		urlCarByNome = configUrl.getString("urlCarByNome");
		urlCarByNomeAndCpf = configUrl.getString("urlCarByNomeAndCpf");
		urlCarByRazaoSocialAndCnpj = configUrl.getString("urlCarByRazaoSocialAndCnpj");
		urlCarByCnpj = configUrl.getString("urlCarByCnpj");
		urlCarByCpf = configUrl.getString("urlCarByCpf");
	}

	private boolean isHostServiceDev() {
		String hostDev = consumerUtil.getConsumerBundle().getString("hostMicroservicoDev");
		if (hostDev == null || hostDev.isEmpty())
			return false;
		return true;
	}

	public String createLinkTransparencia(String url) {
		if (isHostServiceDev())
			return getHostService() + "/" + url.replaceAll("api/transparencia/","").trim();
		return getHostService() + "/" + url.trim();
	}

	private String getHostService() {
		if (isHostServiceDev())
			return consumerUtil.getConsumerBundle().getString("hostMicroservicoDev");
		else
			return consumerUtil.getConsumerBundle().getString("hostMicroservico");
	}

	public void findAllDadosAmbientaisByPessoa() throws ClientProtocolException, IOException {
		if (!validaCamposConsulta()) {
			return;
		}
		Map<String, String> jsonMap = buildRequestTransparenciaService(tipoDoc, numeroDocumento, nomeIdentificador);

		this.processoLicencaWrapper = deserializeJsonLicencaAmbiental(jsonMap.get("licenca"));
		this.carPessoaWrapper = deserializeJsonCarRegular(jsonMap.get("car"));
	}

	public boolean renderRequerente() {
		if (processoLicencaWrapper != null && processoLicencaWrapper.getLicencas() != null
				&& processoLicencaWrapper.getLicencas().size() > 0) {
			return true;
		} else
			return false;
	}

	private Map<String, String> buildRequestTransparenciaService(TipoDocumento tipoDocumento, String numeroDocumento,
			String nomeIdentificador) {

		String jsonCarRegular = "";
		String jsonLicenca = "";
		Map<String, String> jsonMap = new HashMap<>();

		if(numeroDocumento == null && nomeIdentificador != null && !nomeIdentificador.trim().isEmpty()){
			jsonLicenca = executeRequest(buildUrlByNome(urlLicencaAmbientalPessoaJuridicaByNome, nomeIdentificador));
			jsonCarRegular = executeRequest(buildUrlByNome(urlCarByRazaoSocial, nomeIdentificador));

			if(jsonLicenca == null || jsonLicenca.replace("{\"licencaWrappers\":[]}","").trim().isEmpty()){
				jsonLicenca = executeRequest(buildUrlByNome(urlLicencaAmbientalPessoaFisicaByNome, nomeIdentificador));
				jsonCarRegular = executeRequest(buildUrlByNome(urlCarByNome, nomeIdentificador));
			}

		} else if (tipoDocumento.equals(TipoDocumento.CPF)) {
			if (numeroDocumento != null && nomeIdentificador == null) {
				jsonLicenca = executeRequest(
						buildUrlByNumeroDocumento(urlLicencaAmbientalPessoaFisicaByCpf, numeroDocumento));

				jsonCarRegular = executeRequest(buildUrlByNumeroDocumento(urlCarByCpf, numeroDocumento));
			} else if (nomeIdentificador != null && numeroDocumento == null) {
				jsonLicenca = executeRequest(buildUrlByNome(urlLicencaAmbientalPessoaFisicaByNome, nomeIdentificador));

				jsonCarRegular = executeRequest(buildUrlByNome(urlCarByNome, nomeIdentificador));
			} else if (nomeIdentificador != null && numeroDocumento != null) {
				jsonLicenca = executeRequest(buildUrlByNomeAndCpf(urlLicencaAmbientalPessoaFisicaByNomeAndCpf,
						nomeIdentificador, numeroDocumento));

				jsonCarRegular = executeRequest(
						buildUrlByNomeAndCpf(urlCarByNomeAndCpf, nomeIdentificador, numeroDocumento));
			}
		} else if (tipoDocumento.equals(TipoDocumento.CNPJ)) {
			if (numeroDocumento != null && nomeIdentificador == null) {
				jsonLicenca = executeRequest(
						buildUrlByNumeroDocumento(urlLicencaAmbientalPessoaJuridicaByCnpj, numeroDocumento));

				jsonCarRegular = executeRequest(buildUrlByNumeroDocumento(urlCarByCnpj, numeroDocumento));
			} else if (nomeIdentificador != null && numeroDocumento == null) {
				jsonLicenca = executeRequest(
						buildUrlByNome(urlLicencaAmbientalPessoaJuridicaByNome, nomeIdentificador));

				jsonCarRegular = executeRequest(buildUrlByNome(urlCarByRazaoSocial, nomeIdentificador));
			} else if (nomeIdentificador != null && numeroDocumento != null) {
				jsonLicenca = executeRequest(buildUrlByRazaoSocicalAndCnpj(
						urlLicencaAmbientalPessoaJuridicaByNomeAndCnpj, nomeIdentificador, numeroDocumento));

				jsonCarRegular = executeRequest(
						buildUrlByRazaoSocicalAndCnpj(urlCarByRazaoSocialAndCnpj, nomeIdentificador, numeroDocumento));
			}
		}
		jsonMap.put("licenca", jsonLicenca);
		jsonMap.put("car", jsonCarRegular);
		return jsonMap;
	}

	private String executeRequest(String url) {
		try {
			return new HttpUtil().executeHttpPost(createLinkTransparencia(url));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}

	public void imprimirLicenca(LicencaWrapper licencaWrapper) throws ClientProtocolException, IOException {
		this.licenca = licencaBo.findLicencaByCodigoSeguranca(licencaWrapper.getCodigoSeguranca());
		try {
			byte[] pdf = geraImpressao(licenca);
			String fileprefix = "LICENCA_" + licenca.getNumeracaoAnual().replace("/", "");
			ReportUtil.view(fileprefix, pdf);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public DefaultStreamedContent downloadShapeImovel(LicencaWrapper licencaWrapper){
		try {
			verificaSeLicencaPossuiShapeFile(licencaWrapper);
			this.licenca = licencaBo.findLicencaByCodigoSeguranca(licencaWrapper.getCodigoSeguranca());
			ShapeImovelUtil shapeImovelUtil = new ShapeImovelUtil();
			shapeImovelUtil.zipShape(licenca, pathTemp);
			return new DefaultStreamedContent(new FileInputStream(
					shapeImovelUtil.getZip()), "application/zip",
					shapeImovelUtil.getZipName());
		}catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro na geração do arqivo .zip. Tente novamente ou entre em contato com nosso suporte.");
			return null;
		} catch (ShapeFileNotRequiredException e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, e.getMessage());
			return null;
		}
	}

	public void updateSelectedItem(LicencaWrapper licensa) {
		this.licencaWrapper = licensa;
	}

	private String buildRequestFindLicencaById(String id) {

		try {
			return new HttpUtil().executeHttpPost(createLinkTransparencia(urlFindLicencaAmbientalById + id));
		} catch (IOException e) {

			e.printStackTrace();
		}
		return null;
	}

	private ProcessoLicencaWrapper deserializeJsonLicencaAmbiental(String json) {

		Gson geson = new Gson();
		ProcessoLicencaWrapper processoLicenca = geson.fromJson(json, ProcessoLicencaWrapper.class);
		return processoLicenca;
	}

	private CarPessoaWrapper deserializeJsonCarRegular(String json) {

		Gson geson = new Gson();
		CarPessoaWrapper carPessoaWrapper = geson.fromJson(json, CarPessoaWrapper.class);
		return carPessoaWrapper;
	}

	private Licenca getLicencaById(String id) {

		String json = buildRequestFindLicencaById(id);

		return deserializeJsonLicencaEntity(json);
	}

	private Licenca deserializeJsonLicencaEntity(String json) {

		Gson gson = new Gson();
		Licenca licenca = gson.fromJson(json, Licenca.class);
		return licenca;
	}

	public void imprimirCertificadoRegularidadeCar(CarWrapper carWrapper) throws ClientProtocolException, IOException {

		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection();
		try {
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("id", Integer.parseInt(carWrapper.getIdCar()));

			HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext()
					.getRequest();
			String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
			params.put("IMAGE_DIR", imageDir);
			String port = String.valueOf(request.getServerPort());
			String serverName = request.getScheme() + "://" + request.getServerName();
			params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));
			params.put("POSSUI_PRADA", carWrapper.isPossuiPrada());
			params.put("POSSUI_AREA_CRAE", carWrapper.isPossuiTcrae());
			params.put("POSSUI_ALTERNATIVA_COTAS", carWrapper.isPossuiAlternativaCompensacaoCotas());
			params.put("POSSUI_ALTERNATIVA_DOACAO", carWrapper.isPossuiAlternativaCompensacaoDoacao());
			params.put("secretaria", secretariaBO.getSecretaria());

			String report = reportUtil.getCaminhoArquivo() + "/" + "certificadoRegularidadeCARMS.jasper";
			JasperPrint print = JasperFillManager.fillReport(report, params, conn);
			reportUtil.viewRelatorio("application/pdf", print);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		} catch (JRException e) {
			e.printStackTrace();
		} finally {
			try {
				conn.close();
			} catch (SQLException e) {
				facesUtil.addErrorMessage(null, e.getMessage());
			}
		}
	}

	public void clearNumeroDoc() {
		numeroDocumento = null;
	}

	public boolean validaCamposConsulta() {

	    if(nomeIdentificador == null || nomeIdentificador.trim().isEmpty()) {
            if (numeroDocumento == null || numeroDocumento.isEmpty()) {
                facesUtil.addErrorMessage(null, "O campo " + this.tipoDoc.name() + " é obrigatório.");
                return false;
            }
        }
		return true;
	}

	private String buildUrlByNome(String url, String nome) {

		return url + nome.replace(" ", "%20");
	}

	private String buildUrlByNumeroDocumento(String url, String numeroDocumento) {

		return url + numeroDocumento;
	}

	private String buildUrlByNomeAndCpf(String url, String nome, String cpf) {

		return (url + nome + "?cpf=" + cpf).replace(" ", "%20");
	}

	private String buildUrlByRazaoSocicalAndCnpj(String url, String razaoSicial, String cnpj) {

		return (url + razaoSicial + "?cnpj=" + cnpj).replace(" ", "%20");
	}

	public ProcessoLicencaWrapper getProcessoLicencaWrapper() {

		return processoLicencaWrapper;
	}

	public void setProcessoLicencaWrapper(ProcessoLicencaWrapper processoLicencaWrapper) {

		this.processoLicencaWrapper = processoLicencaWrapper;
	}

	public CarPessoaWrapper getCarPessoaWrapper() {
		return carPessoaWrapper;
	}

	public void setCarPessoaWrapper(CarPessoaWrapper carPessoaWrapper) {
		this.carPessoaWrapper = carPessoaWrapper;
	}

	public List<TipoDocumento> getTiposDocumento() {
		return new ArrayList<TipoDocumento>(Arrays.asList(TipoDocumento.values()));
	}

	public String getNomeIdentificador() {

		return nomeIdentificador;
	}

	public void setNomeIdentificador(String nomeIdentificador) {

		this.nomeIdentificador = nomeIdentificador;
	}

	public String getNumeroDocumento() {

		return numeroDocumento;
	}

	public void setNumeroDocumento(String numeroDocumento) {

		this.numeroDocumento = numeroDocumento;
	}

	public String getRequerente() {

		return requerente;
	}

	public void setRequerente(String requerente) {

		this.requerente = requerente;
	}

	public TipoDocumento getTipoDoc() {

		return tipoDoc;
	}

	public void setTipoDoc(TipoDocumento tipoDoc) {

		this.tipoDoc = tipoDoc;
	}

	private byte[] geraImpressao(Licenca licenca) throws Exception {
		Map<String, Object> params = new HashMap<String, Object>();

		params.put("pkLicenca", licenca.getPkLicenca().toString());

		byte[] documentoLicenca = JasperUtil.export(getCaminhoRelatorio(licenca), params);
		System.out.println("### DOcumento licenca: " + documentoLicenca);
		Empreendimento empreendimento = licenca.getProcesso().getEmpreendimento();
		if (empreendimento.possuiShapefile()) {
			byte[] documentoMapa = new ShapeRenderUtil().renderShapeToPDF(licenca);
			return JasperUtil.merge(documentoLicenca, documentoMapa);
		} else {
			return documentoLicenca;
		}
	}

	private String getCaminhoRelatorio(Licenca licenca) {
		String path = null;
		String uri = licenca.getRelatorio().getFileName();
		path = FacesUtil.getFacesContext().getExternalContext().getRealPath(ReportsUtil.getRelatorioLicenca(licenca,uri));

		return path;
	}

	public LicencaWrapper getSelectedLicenca() {
		return selectedLicenca;
	}

	public void setSelectedLicenca(LicencaWrapper selectedLicenca) {
		this.selectedLicenca = selectedLicenca;
	}

	public LicencaWrapper getLicencaWrapper() {
		return licencaWrapper;
	}

	public void setLicencaWrapper(LicencaWrapper licencaWrapper) {
		this.licencaWrapper = licencaWrapper;
	}

	public DefaultStreamedContent getMapaCompletoDoImovel(CarWrapper carWrapper){
		CAR car = carBO.findById(CAR.class, Integer.parseInt(carWrapper.getIdCar()));
		try {
			CAR2ShapeFileUtil car2ShapeFileUtil = new CAR2ShapeFileUtil(car, pathTemp);
			return new DefaultStreamedContent(new FileInputStream(
					car2ShapeFileUtil.getZipFile()), "application/zip",
					car2ShapeFileUtil.getZipName());
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro na geração do arquivo .zip. Tente novamente ou entre em contato com nosso suporte.");
			return null;
		}
	}

	private void verificaSeLicencaPossuiShapeFile(LicencaWrapper licencaWrapper) throws ShapeFileNotRequiredException {
		if(!licencaWrapper.getPossueShapeFile()){
			throw new ShapeFileNotRequiredException("Autorização não possui mapa do empreendimento, pois a atividade é isenta " +
					"de apresentação de arquivo shape.");
		}
	}

}

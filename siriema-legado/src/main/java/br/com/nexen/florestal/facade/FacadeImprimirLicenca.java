package br.com.nexen.florestal.facade;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

import org.apache.axis.utils.StringUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.bo.LicencaBO;
import br.com.nexen.florestal.model.Caminho;
import br.com.nexen.florestal.model.CartorioImovel;
import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Licenca.Situacao;
import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.TipoProcesso.Cobranca;
import br.com.nexen.florestal.model.TipoProcesso.EmissaoLicenca;
import br.com.nexen.florestal.util.ShapeRender;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Report;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.ReportUtil;
import br.com.nexen.xfweb.util.XContext;

import com.lowagie.text.DocumentException;
import com.lowagie.text.Image;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfCopyFields;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.PdfStamper;

public class FacadeImprimirLicenca extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger
			.getLogger(FacadeImprimirLicenca.class);

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		try {
			Licenca licenca = getLicenca(facadeContext);

			if (licenca == null) {
				// nao tem licenca sai pra mostrar mensagem.
				return;
			}

			Report report = licenca.getRelatorio();

			String reportPath = ReportUtil.getReportURLWithoutContext(report);

			reportPath = reportPath + "&pkLicenca_on=" + licenca.getPkLicenca();

			if (!licenca.getSituacao().equals(Licenca.Situacao.Emitida) && !licenca.getSituacao().equals(Licenca.Situacao.Rascunho)) {
				FacadeUtil.sendMessage(facadeContext, "A licença precisa estar com a situação de emitida para sua impressão.");
			} else if (!verificaConclusaoProcesso(licenca.getProcesso().getCaminho())) {
				FacadeUtil.sendMessage(facadeContext, "O processo precisa ser concluído para a impressão da licença.");
			} else if (licenca.getDataExpedicao() == null) {
				facadeContext.getRequest().setXDestiny("florestal/Licenca/Imprimir.jsp?OId="+ licenca.getPkLicenca());
			} else {

				byte[] licencaPDF = this.buildReport(facadeContext, report,
						licenca);
				byte[] pdf = null;
				if (licenca.getProcesso().getEmpreendimento().getShapeFileSHP() != null) {
					byte[] mapa = new ShapeRender().renderShapeToPDF(licenca);
					pdf = mergePDF(licencaPDF, mapa);
					// boletos
				} else {
					pdf = licencaPDF;
				}
				if(licenca.getSituacao().equals(Situacao.Rascunho)){
					ByteArrayOutputStream result = new ByteArrayOutputStream();
					PdfReader PDFMarcaDagua = new PdfReader(pdf);
					int numPaginas = PDFMarcaDagua.getNumberOfPages();
					PdfStamper stamp = new PdfStamper(PDFMarcaDagua, result);
					
					PdfContentByte adicionaMarcaDagua = null;
					int i = 0;
					while (i < numPaginas) {
			            i++;
			            adicionaMarcaDagua = stamp.getUnderContent(i);
			            Image image = Image.getInstance("mark_rascunho.png");
			            image.setAbsolutePosition(1, 1);
			            adicionaMarcaDagua.addImage(image);
		            }
					stamp.close();
					facadeContext.getResponse().setContentType("application/pdf");
					// Escreve o pdf na saida
					facadeContext.getResponse().getOutputStream().write(result.toByteArray());
					facadeContext.getResponse().getOutputStream().flush();
				} else {
					facadeContext.getResponse().setContentType("application/pdf");
					// Escreve o pdf na saida
					facadeContext.getResponse().getOutputStream().write(pdf);
					facadeContext.getResponse().getOutputStream().flush();
				}
			}
		} catch (Throwable e) {
			logger.error("Ocorreu um erro na impressão da licença.", e);
			throw new FacadeErrorException(
					"Ocorreu um erro na impressão da sua licença, favor contactar o nosso suporte.");
		}

	}

	private boolean verificaConclusaoProcesso(Caminho caminho) {
		if (caminho.getEtapa().getTipo().equals(Etapa.CONCLUIDO)
				|| caminho.getEtapa().getTipo().equals(Etapa.UNICA)) {
			return true;
		} else if (caminho.getCaminhoAnterior() == null) {
			return false;
		} else {
			return verificaConclusaoProcesso(caminho.getCaminhoAnterior());
		}
	}

	private Licenca getLicenca(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException {
		Licenca licenca = null;
		if (facadeContext.getAttribute("licenca") == null) {
			if (facadeContext.getRequest().getParameter("externo") == null) {
				// impressao a partir da tela de detalhes de processo
				licenca = Licenca.findByPrimaryKey(facadeContext.getRequest().getXOId(), facadeContext.getEntityManager());
				return licenca;
			} else {
				// Impressao automatica de licencas
				return dealAutomatic(facadeContext);
			}
		} else {
			// impressao a partir da validacao de codigo de seguranca do site
			return (Licenca) facadeContext.getAttribute("licenca");
		}
	}

	private String validarProcessoParaImpressao(PessoaProcesso pessoaProcesso) {
		EmissaoLicenca emissaoLicenca = pessoaProcesso.getProcesso()
				.getTipoProcesso().getEmissaoLicenca();
		boolean naoEstaPago = emissaoLicenca != null;
		naoEstaPago = naoEstaPago
				&& emissaoLicenca.equals(EmissaoLicenca.Automatico);
		naoEstaPago = naoEstaPago
				&& pessoaProcesso.getProcesso().getStatusPagamento() == null;
		if (pessoaProcesso.getProcesso().getStatusPagamento() != null) {
			naoEstaPago = naoEstaPago
					|| pessoaProcesso.getProcesso().getStatusPagamento()
							.equals(Processo.StatusPagamento.Em_Aberto);
		}
		naoEstaPago = naoEstaPago
				&& pessoaProcesso.getProcesso().getTipoProcesso().getCobranca()
						.equals(Cobranca.Emissao_Boleto);
		if (emissaoLicenca == null
				|| emissaoLicenca.equals(EmissaoLicenca.Manual)) {
			return "Essa licença não pode ser impressa eletrônicamente, favor entrar em contato com a central de atendimento do imasul.";
		} else if (naoEstaPago) {
			return "Esse processo requer o pagamento das suas custas para a sua impressão, esse pagamento ainda não foi identificado. Caso já tenha realizado o pagamento favor tentar novamente em algumas horas.";
		}
		
		List<Imovel> imoveis = pessoaProcesso.getProcesso().getEmpreendimento().getListImoveis();
		for (Imovel imovel : imoveis) {
			if(imovel.getOutrosDadosPosse()==null && CartorioImovel.findByImovel(imovel.getPkImovel()).isEmpty()){
				return "Essa licença não pode ser impressa pois um ou mais imóveis associado a ela não possui dados cartoriais.";
			}
		}
		
		return "";
	}

	private Licenca findLicencaByProcesso(PessoaProcesso pessoaProcesso) {
		List<Licenca> licencas = Licenca.findAllByProcesso(pessoaProcesso
				.getProcesso());
		if (!licencas.isEmpty()) {
			return licencas.iterator().next();
		}
		return null;
	}

	private Licenca dealAutomatic(XFacadeContext facadeContext)
			throws FacadeErrorException {
		PessoaProcesso pessoaProcesso = PessoaProcesso
				.findByPrimaryKey(facadeContext.getRequest().getXOId());
		String msg = validarProcessoParaImpressao(pessoaProcesso);
		if (!StringUtils.isEmpty(msg)) {
			FacadeUtil.sendMessage(facadeContext, msg);
			return null;
		}
		Licenca licenca = findLicencaByProcesso(pessoaProcesso);
		if (licenca == null) {
			LicencaBO licencaBO = new LicencaBO(facadeContext);
			licenca = licencaBO.criarLicencaAutomatica(pessoaProcesso
					.getProcesso());
			// precisa commitar para permitir a geracao do relatorio
			facadeContext.getEntityManager().getTransaction().commit();
			facadeContext.getEntityManager().getTransaction().begin();
			return licenca;

		}

		return licenca;
	}

	private byte[] buildReport(XFacadeContext facadeContext, Report report,
			Licenca licenca) throws FacadeErrorException {
		Connection conn = null;
		JasperPrint jasperPrint = null;
		try {

			Context ctx = new InitialContext();

			DataSource ds = (DataSource) ctx.lookup("java:app/jdbc/siriema");
			
			String fileName = report.getFileName();

			InputStream reportFile = facadeContext.getRequest()
					.getHttpRequest().getServletContext()
					.getResourceAsStream(fileName);

			conn = ds.getConnection();
			Map<String, Object> repFields = new HashMap<String, Object>();

			URL url = null;
			try {
				url = XContext.getServletContext().getResource(
						fileName.substring(0, fileName.lastIndexOf("/")));
			} catch (MalformedURLException e) {
				e.printStackTrace();
			}
			repFields.put("REPORT_PATH", url.toString());

			// seta o locale dos relatorios
			Locale locale = new Locale("pt", "BR");
			repFields.put(JRParameter.REPORT_LOCALE, locale);

			repFields.put("pkLicenca", licenca.getPkLicenca().toString());
			jasperPrint = JasperFillManager.fillReport(reportFile, repFields,
					conn);
			byte[] tmpByte = JasperExportManager.exportReportToPdf(jasperPrint);

			return tmpByte;
		} catch (JRException e) {
			logger.error("Ocorreu um erro na geração do relatório.", e);
			throw new FacadeErrorException(
					"Ocorreu um erro inesperado na geração do mapa. Favor contactar o suporte.");
		} catch (NamingException e) {

			logger.error("Ocorreu um erro na geração do relatório.", e);
			throw new FacadeErrorException(
					"Ocorreu um erro inesperado na geração do mapa. Favor contactar o suporte.");

		} catch (SQLException e) {
			logger.error("Ocorreu um erro ao criar a conexão.", e);
			throw new FacadeErrorException(
					"Ocorreu um erro inesperado na geração da licença. Favor contactar o suporte.");
		} finally {
			try {
				if (conn != null && !conn.isClosed()) {
					conn.close();
				}
			} catch (SQLException e) {
				logger.error("Ocorreu um erro ao fechar a conexão, a conexão continua aberta e pode prejudicar o funcionamento do sistema.", e);
				throw new FacadeErrorException(
						"Ocorreu um erro inesperado na geração da licença. Favor contactar o suporte.");
			}
		}

	}

	private byte[] mergePDF(byte[] page1, byte[] page2)
			throws FacadeErrorException {
		ByteArrayOutputStream result = null;
		try {
			PdfReader r1 = new PdfReader(page1);
			PdfReader r2 = new PdfReader(page2);
			result = new ByteArrayOutputStream();
			PdfCopyFields copy = new PdfCopyFields(result);
			copy.addDocument(r1);
			copy.addDocument(r2);
			copy.close();
			return result.toByteArray();
		} catch (IOException e) {
			logger.error(
					"Ocorreu um erro de I/O na união da Licença com o Mapa.", e);
			throw new FacadeErrorException(
					"Ocorreu um erro não esperado na impressão da sua licença, favor contactar o nosso suporte.");
		} catch (DocumentException e) {
			logger.error(
					"Ocorreu um erro de Documento na união da Licença com o Mapa.",
					e);
			throw new FacadeErrorException(
					"Ocorreu um erro não esperado na impressão da sua licença, favor contactar o nosso suporte.");
		}
	}
}

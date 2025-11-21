package br.gov.ms.sgi.crud.view.util;

import java.sql.Connection;
import java.sql.SQLException;

import javax.faces.context.FacesContext;
import javax.inject.Named;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRRtfExporter;

import org.apache.log4j.Logger;

import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

@Named
public class ReportUtil {

	private static final Logger logger = Logger.getLogger(ReportUtil.class);

	private static final String PREFIX = "/reports/";
	
	@SuppressWarnings("unused")
	private static final String SUFFIX = ".jasper";
	
//	@Resource(lookup="java:app/jdbc/siriema")
 	private DataSource ds;

 	public ReportUtil() {
		try {
			Context ctx = new InitialContext();
			this.ds = (DataSource) ctx.lookup("java:app/jdbc/siriema");
		} catch (NamingException e) {
			e.printStackTrace();
		}
 	}
 	
	/**
	 * @return the ds
	 */
	public DataSource getDs() {
		return ds;
	}

	public Connection getConnection() throws SGIException {
		try {
			return this.ds.getConnection();
		} catch (SQLException e) {
			throw new SGIErrorException("Não foi possível recuperar a conexão."+e.getMessage());
		}
	}
	
	public String getCaminhoArquivo() {
		
		return FacesUtil.getFacesContext().getExternalContext().getRealPath(PREFIX);
	}
	
	public String getCaminho(String path) {
		
		return FacesUtil.getFacesContext().getExternalContext().getRealPath(path);
	}
	
	public void imprimeRelatorio(String type, String nome, JasperPrint jasperPrint) {
		JRExporter exporter = null;
		HttpServletResponse response = FacesUtil.getHttpServletResponse();
		FacesContext fContext = FacesUtil.getFacesContext();
		try {
			response.setContentType(type);
			if ("application/pdf".equals(type)) {
				response.setHeader("Content-Disposition", "attachment;filename=\"" + nome + ".pdf" + "\";");
				exporter = new JRPdfExporter();
				exporter.setParameter(JRExporterParameter.JASPER_PRINT,
						jasperPrint);
				exporter.setParameter(JRExporterParameter.OUTPUT_STREAM,
						response.getOutputStream());
			}
		} catch (Exception e) {
			logger.error("Erro ao gerar o relatório.");
		}

		try {
			exporter.exportReport();
		} catch (Exception e) {
			logger.error("Erro de impressão.");
			e.printStackTrace();
		}
		fContext.responseComplete();
	}
	
	public void viewRelatorio(String type, JasperPrint jasperPrint) {
		JRExporter exporter = null;
		HttpServletResponse response = FacesUtil.getHttpServletResponse();
		FacesContext fContext = FacesContext.getCurrentInstance();
		try {
			response.setContentType(type);
			if ("application/pdf".equals(type)) {
				exporter = new JRPdfExporter();
				exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
				exporter.setParameter(JRExporterParameter.OUTPUT_STREAM,response.getOutputStream());
			}
		} catch (Exception e) {
			logger.error("Erro ao gerar o relatório.");
		}

		try {
			exporter.exportReport();
		} catch (Exception e) {
			logger.error("Erro de impressão.");
			e.printStackTrace();
		}
		fContext.responseComplete();
	}
	
	public void viewRelatorioRtf(String type, JasperPrint jasperPrint, String nameFile) {
		JRRtfExporter exporter = null;
		HttpServletResponse response = FacesUtil.getHttpServletResponse();
		FacesContext fContext = FacesContext.getCurrentInstance();
		try {
			response.setContentType(type);
			response.setHeader("Content-disposition","inline; filename=" + nameFile + ".rtf");

			exporter = new JRRtfExporter();
			exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
			exporter.setParameter(JRExporterParameter.OUTPUT_STREAM,response.getOutputStream());
		} catch (Exception e) {
			logger.error("Erro ao gerar o relatório.");
		}

		try {
			exporter.exportReport();
		} catch (Exception e) {
			logger.error("Erro de impressão.");
			e.printStackTrace();
		}
		fContext.responseComplete();
	}
	
	public void imprimeRelatorio(String type, String fileName, byte[] bytes) {
		HttpServletResponse response = FacesUtil.getHttpServletResponse();
		FacesContext fContext = FacesContext.getCurrentInstance();
		try {
			response.setContentType(type);
			if ("application/pdf".equals(type)) {
				response.setHeader("Content-Disposition", "attachment;filename=\"" + fileName + ".pdf" + "\";");
				response.getOutputStream().write(bytes);
				response.getOutputStream().close();
			}
		} catch (Exception e) {
			logger.error("Erro ao gerar o relatório.");
		}
		fContext.responseComplete();
	}
	
	public void viewRelatorio(String type, byte[] bytes) {
		HttpServletResponse response = FacesUtil.getHttpServletResponse();
		FacesContext fContext = FacesContext.getCurrentInstance();
		try {
			response.setContentType(type);
			if ("application/pdf".equals(type)) {
				response.getOutputStream().write(bytes);
				response.getOutputStream().close();
			}
		} catch (Exception e) {
			logger.error("Erro ao gerar o relatório.");
		}
		fContext.responseComplete();
	}
	
	
	public static void view(String fileprefix, byte[] bytes) {
		HttpServletResponse response = FacesUtil.getHttpServletResponse();
		String filename = (fileprefix != null
							? fileprefix
								: Long.toHexString(System.currentTimeMillis()))  + ".pdf";
		try {
			response.setContentType("application/pdf");
			response.setHeader("Content-Disposition", "attachment;filename=\"" + filename + "\";");
			response.getOutputStream().write(bytes);
			response.getOutputStream().close();
		} catch (Exception e) {
			logger.error("Erro ao gerar o relatório.");
		}
		FacesUtil.getFacesContext().responseComplete();
	}
	
}

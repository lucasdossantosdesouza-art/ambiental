package br.gov.ms.imasul.siriema.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

import org.apache.log4j.Logger;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfCopyFields;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.PdfStamper;

@SuppressWarnings("unused")
public class JasperUtil implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getRootLogger();
	
	private static final String CONN = "java:app/jdbc/siriema";
	
	public static final String PREFIX = "/reports/";
	
	private static final String SUFFIX = ".jasper";
	
	public JasperUtil() {
	}
	
	public static Connection getConnection() {
		try {
			Context ctx = new InitialContext();
			DataSource ds = (DataSource) ctx.lookup(CONN);
			return ds.getConnection();
		} catch (NamingException e) {
			log.error("Recurso não encontrado [" + CONN + "].", e);
		} catch (SQLException e) {
			log.error("Erro de conexão utilizando o recurso [" + CONN + "].", e);
		}
		return null;
	}
	
	public static JasperPrint generate(String filepath, Map<String, Object> params) throws FileNotFoundException {
		Connection conn = null;
		JasperPrint report = null;
		
		File sourceFile = new File(filepath);
		if (!sourceFile.exists()) {
			throw new FileNotFoundException("O arquivo [" + filepath + "] não foi encontrado.");
		} else {
			params.put("REPORT_PATH", sourceFile.getParent());
		}
		
		try {
			conn = getConnection();
			report = JasperFillManager.fillReport(filepath, params, conn);
		} catch (JRException e) {
			log.error("Erro ao gerar o relatório [" + filepath + "].", e);
		}catch(Exception e) {
			e.printStackTrace();
			log.error("Erro ao gerar o relatório [" + filepath + "].", e);
		}finally
		 {
			try {
				if (!conn.isClosed()) {
					conn.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
				log.error("Erro de conexão utilizando o recurso [" + CONN + "].", e);
			}catch (Exception e){
				e.printStackTrace();
				log.error(e);
			}
		}
		return report;
	}
	
	public static byte[] export(JasperPrint report) {
		try {
			return JasperExportManager.exportReportToPdf(report);
		} catch (JRException e) {
			log.error("Erro ao gerar o relatório [" + report.getName() + "].", e);
		}
		return null;
	}
	
	public static byte[] export(String filepath, Map<String, Object> params) throws FileNotFoundException {
		JasperPrint report = generate(filepath, params);
		return export(report);
	}
	
	public static byte[] merge(byte[] document1, byte[] document2) {
		ByteArrayOutputStream result = null;
		try {
			PdfReader r1 = new PdfReader(document1);
			PdfReader r2 = new PdfReader(document2);
			result = new ByteArrayOutputStream();
			PdfCopyFields copy = new PdfCopyFields(result);
			copy.addDocument(r1);
			copy.addDocument(r2);
			copy.close();
			return result.toByteArray();
		} catch (Exception e) {
			log.error(e);
			return null;
		}
	}
	
	public static byte[] watermark(byte[] pdf, String imagePath) throws IOException, DocumentException {
		File imageFile = new File(imagePath);
		if (!imageFile.exists()) {
			throw new FileNotFoundException("O arquivo [" + imagePath + "] não foi encontrado.");
		}
		
		ByteArrayOutputStream result = new ByteArrayOutputStream();
		PdfReader reader = new PdfReader(pdf);
		int pageNumber = reader.getNumberOfPages();
		PdfStamper stamp = new PdfStamper(reader, result);

		PdfContentByte content = null;
		int i = 0;
		while (i < pageNumber) {
			i++;
			Document document = new Document(PageSize.A4, 0, 0, 0, 0);
			content = stamp.getUnderContent(i);
			Image image = Image.getInstance(imagePath);
			image.scaleToFit(document.getPageSize().getWidth(), document.getPageSize().getHeight());
			image.setAlignment(Image.MIDDLE);
			image.setAbsolutePosition(0, 0);
			content.addImage(image);
		}
		stamp.close();
		return result.toByteArray();
	}

	public static byte[] mergeAll(List<byte[]> documents) {
		ByteArrayOutputStream result;
		try {
			result = new ByteArrayOutputStream();
			PdfCopyFields copy = new PdfCopyFields(result);
			for (byte[] document: documents) {
				PdfReader pdfReader = new PdfReader(document);
				copy.addDocument(pdfReader);
				pdfReader.close();
			}
			copy.close();
			return result.toByteArray();
		} catch (Exception e) {
			log.error(e);
			return null;
		}
	}
	
}

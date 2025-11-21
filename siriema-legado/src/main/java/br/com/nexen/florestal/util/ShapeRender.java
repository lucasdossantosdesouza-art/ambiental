package br.com.nexen.florestal.util;

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.xfweb.util.XContext;
import com.lowagie.text.*;
import com.lowagie.text.pdf.ColumnText;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;
import org.apache.log4j.Logger;
import org.geotools.data.FileDataStore;
import org.opengis.geometry.MismatchedDimensionException;

import java.awt.Graphics2D;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;

public class ShapeRender {

	private static final Logger logger = Logger.getLogger(ShapeRender.class);

	private static final String LOGO_IMASUL = "/jsp/florestal/Reports/imgs/logo.png";

	public byte[] renderShapeToPDF(Licenca licenca) {

		// Novo codigo
		SISLAMapUtil mapUtil = new SISLAMapUtil();
		byte[] map = mapUtil.getMap(licenca.getProcesso().getEmpreendimento());
		byte[] legenda = mapUtil.getLegenda(licenca.getProcesso().getEmpreendimento());

		PdfWriter writer = null;
		ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
		FileDataStore store = null;
		Document document = new Document();

		Graphics2D graphics = null;
		byte[] result = null;
		try {

			writer = PdfWriter.getInstance(document, byteOut);
			document.open();

			addTitle(document, writer, licenca);

			Image image = Image.getInstance(map);
			image.setAbsolutePosition(10, 300);
			logger.debug("DOC PAGE LARGURA: " + document.getPageSize().getWidth());
			logger.debug("DOC PAGE ALTURA: " + document.getPageSize().getHeight());
			document.add(image);

			Image image2 = Image.getInstance(legenda);
			image2.scalePercent(100);
			//garante que a legenda nao estoure a pagina
			scaleLegenda(image2);
			image2.setAbsolutePosition(10, 300-image2.getScaledHeight());
			document.add(image2);
			logger.debug("BASE DA IMAGEM PRINCIPAL"+(300-image2.getScaledHeight()));

		} catch (MismatchedDimensionException e) {
			logger.error("Ocorreu um erro de dimensão da imagem.",e);
		} catch (DocumentException e) {
			logger.error("Ocorreu um erro inesperado no documento.",e);
		} catch (MalformedURLException e) {
			logger.error("URL do SISLA mal formatada.",e);
		} catch (IOException e) {
			logger.error("Ocorreu um erro inesperado de entrada e saída.",e);
		} finally {
			// cleanup
			if (graphics != null)
				graphics.dispose();
			if (document != null)
				document.close();
			if (writer != null)
				writer.close();
			if (store != null)
				store.dispose();

			// pega o pdf em formato de um array de bytes
			result = byteOut.toByteArray();
			try {
				byteOut.close();
			} catch (IOException e) {
				logger.error("Ocorreu um erro inesperado de entrada e saída.",e);
			}
		}
		return result;
	}

	private void addTitle(Document doc, PdfWriter writer, Licenca licenca) {
		PdfContentByte canvas = writer.getDirectContentUnder();
		Rectangle pageSize = writer.getPageSize();
		PdfContentByte cb = writer.getDirectContent();

		// fontes
		Font H1 = new Font(Font.HELVETICA, 12, Font.BOLD);
		Font H3 = new Font(Font.TIMES_ROMAN, 8);
		Font text = new Font(Font.HELVETICA, 10, Font.BOLD);

		// titulo do anexo
		Phrase title = new Phrase("ANEXO I - MAPA DO EMPREENDIMENTO", H1);
		ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, title, 300, pageSize.getTop() - 71, 0);

		// titulo do governo
		Phrase tituloGoverno = new Phrase("", H3);
		ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, tituloGoverno, 300, pageSize.getTop() - 40, 0);

		// titulo semac
		//Phrase tituloSemac = new Phrase("SECRETARIA DE ESTADO DE MEIO AMBIENTE E DESENVOLVIMENTO ECONÔMICO - SEMADE", H3);
		//ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, tituloSemac, 294, pageSize.getTop() - 48, 0);

		// titulo imasul
		Phrase tituloIMASUL = new Phrase("ÓRGÃO AMBIENTAL", H3);
		ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, tituloIMASUL, 300, pageSize.getTop() - 56, 0);

		// retangulo maior do titulo
		cb.rectangle(pageSize.getLeft() + 5, pageSize.getTop() - 90, pageSize.getWidth() - 20, 60);
		cb.stroke();

		// retangulo menor da esquerda
		cb.rectangle(pageSize.getLeft() + 5, pageSize.getTop() - 90, 80, 60);
		cb.stroke();

		// retangulo do numero da licenca
		cb.rectangle(pageSize.getLeft() + 5, pageSize.getTop() - 110, 100, 15);
		cb.stroke();

		// texto do nome da licenca
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy");
		String ano = simpleDateFormat.format(licenca.getDataExpedicao());

		String sigla = licenca.getProcesso().getTipoProcesso().getSigla();

		Phrase numeroAA = new Phrase(sigla + " Nº: " + licenca.getNumero() + "/" + ano, text);
		ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, numeroAA, 52, pageSize.getTop() - 108, 0);

		// texto do numero do processo
		Phrase numeroProcesso = new Phrase("Processo Nº: " + licenca.getNumeroProcesso(), text);
		ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, numeroProcesso, pageSize.getWidth() - 85, pageSize.getTop() - 108, 0);
		cb.rectangle(pageSize.getWidth() - 150, pageSize.getTop() - 110, 135, 15);
		cb.stroke();

		try {
			URL logoImasul = XContext.getServletContext().getResource(LOGO_IMASUL);
			logger.debug(logoImasul);
			Image image = Image.getInstance(logoImasul);
			image.scaleAbsolute(66, 43);
			image.setAbsolutePosition(pageSize.getLeft() + 12, pageSize.getTop() - 82);
			cb.addImage(image);

		} catch (BadElementException e) {
			logger.error("Elemento inválido para o documento PDF.",e);
		} catch (MalformedURLException e) {
			logger.error("URL mal formatada.",e);
		} catch (IOException e) {
			logger.error("Erro inesperado de entrada e saída.",e);
		} catch (DocumentException e) {
			logger.error("Erro inesperado no documento.",e);
		}

	}

	
	private void scaleLegenda(Image legenda){
		int scaleFactor = 0;
		// checa se a legenda vai sair da pagina sendo que 300 é a base da 
		while((300-legenda.getScaledHeight())<0){
			scaleFactor+=5;
			legenda.scalePercent(100-scaleFactor);
		}
		
	}
}

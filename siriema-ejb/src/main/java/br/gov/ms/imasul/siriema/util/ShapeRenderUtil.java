package br.gov.ms.imasul.siriema.util;

import br.gov.ms.imasul.siriema.entity.Licenca;
import br.gov.ms.imasul.siriema.service.EflorestalService;
import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.pdf.ColumnText;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;
import org.apache.commons.collections.CollectionUtils;
import org.apache.log4j.Logger;
import org.geotools.data.FileDataStore;
import org.opengis.geometry.MismatchedDimensionException;
import sun.misc.BASE64Decoder;

import javax.imageio.ImageIO;
import javax.xml.bind.DatatypeConverter;
import java.awt.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.List;

public class ShapeRenderUtil {

	private static final Logger logger = Logger.getLogger(ShapeRenderUtil.class);

	private static final String LOGO_IMAGE = "/assets/img/logo.png";

	final EflorestalService eflorestalService = new EflorestalService();

	public byte[] renderShapeToPDF(Licenca licenca) throws IOException {
		Integer idImovel = 0;
		Integer idCar = 0;
		Integer idEmpreendimento = licenca.getProcesso().getEmpreendimento().getPkEmpreendimento();
		Integer idLicenca = licenca.getPkLicenca();
		Object[]  map = null;
		byte[] legenda = null;
		String nomeFazenda = "";

		//o processo ambiental tem feições?
		if(licenca !=null && licenca.getProcesso() != null &&
				licenca.getProcesso().getEmpreendimento() != null &&
				(licenca.getProcesso().getEmpreendimento().getCar() != null) || licencaTemImovelVersao1(licenca)) {
			if(licencaTemImovelVersao1(licenca)){
				idImovel = licenca.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel().getId();
				nomeFazenda = licenca.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel().getNome();
			}else{
				idCar = licenca.getProcesso().getEmpreendimento().getCar().getId();
				nomeFazenda = licenca.getProcesso().getEmpreendimento().getCar().getImovel().getNome();
			}
			map = eflorestalService.geraImagemMapaLicenca(idLicenca,idCar,idImovel, idEmpreendimento);
			//legenda = mapUtil.getLegenda(licenca);
		}else{
			map = eflorestalService.geraImagemMapaLicenca(idLicenca,idCar,idImovel, idEmpreendimento);
			//legenda = mapUtil.getLegenda(licenca.getProcesso().getEmpreendimento());
		}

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
			Integer i = 0;
			float absolutPathy = 0;
			float absolutPathyLegend = 0;

			Font H2 = null;

			PdfContentByte canvas = writer.getDirectContentUnder();
			for (Object mapItem : map) {
				if((i+1) == map.length) {
					Image image = Image.getInstance(DatatypeConverter.parseBase64Binary(mapItem.toString()));
					image.scaleToFit(520, 470);
					image.setAbsolutePosition(57, 260);
					document.add(image);

				}else if((i+1) == (map.length-1)){
					Image image = Image.getInstance(DatatypeConverter.parseBase64Binary(mapItem.toString()));
					image.scalePercent(65);
					scaleLegenda(image);
					image.setAbsolutePosition(360, absolutPathyLegend - 15);
					document.add(image);
				}
				else {

					Image image2 = Image.getInstance(DatatypeConverter.parseBase64Binary(mapItem.toString()));

					H2 = new Font(Font.HELVETICA, 10);
					Phrase legendaTexto = new Phrase("Legenda", H2);
					absolutPathyLegend = (275 - image2.getScaledHeight());
					ColumnText.showTextAligned(canvas, Element.ALIGN_LEFT, legendaTexto, 57, absolutPathyLegend, 0);

					if(i == 0) {
						image2.scalePercent(55);
						scaleLegenda(image2);
						absolutPathy = (265 - image2.getScaledHeight()) -10;
						image2.setAbsolutePosition(57, (266 - image2.getScaledHeight()) -20);
					}else {
						if (i == 1){
							absolutPathy = absolutPathy - 24;
						}else{
							absolutPathy = absolutPathy - 15;
						}
						image2.scalePercent(55);
						scaleLegenda(image2);
						image2.setAbsolutePosition(57 ,  absolutPathy);
					}
					document.add(image2);
				}
				i++;
			}
			H2 = new Font(Font.HELVETICA, 6, Font.BOLD);
			String nomeEmp = licenca.getProcesso().getEmpreendimento().getNomeTipoEmpreendimento();

			if(nomeFazenda.length() > 50){
                nomeFazenda = nomeFazenda.substring(0,50);
            }

			String nomeEmpreendimento = nomeEmp + " NO IMÓVEL "+ nomeFazenda;


			Phrase rodapeNomeEmpreendimento = new Phrase(nomeEmpreendimento, H2);
			ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, rodapeNomeEmpreendimento, 290, absolutPathy -10, 0);

			H2 = new Font(Font.HELVETICA, 8, Font.NORMAL);

			Phrase rodape1 = new Phrase("Mapa representado no Sistema de Coordenadas Geográficas", H2);
			ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, rodape1, 290, (absolutPathy -10 -15), 0);

			Phrase rodap2 = new Phrase("Datum: Sirgas 2000", H2);
			ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, rodap2, 290, (absolutPathy -10 -15 -15), 0);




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

	private boolean licencaTemImovelVersao1(Licenca model) {
		return model != null &&
				model.getProcesso() != null &&
				model.getProcesso().getEmpreendimento() != null &&
				CollectionUtils.isNotEmpty(model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis())
				&& model.getProcesso().getEmpreendimento().getEmpreendimentoImoveis().get(0).getImovel().getVersao() == 1;
	}

	private void addTitle(Document doc, PdfWriter writer, Licenca licenca) {
		PdfContentByte canvas = writer.getDirectContentUnder();
		com.lowagie.text.Rectangle pageSize = writer.getPageSize();
		PdfContentByte cb = writer.getDirectContent();

		// fontes
		Font H1 = new Font(Font.HELVETICA, 12, Font.BOLD);
		Font H3 = new Font(Font.TIMES_ROMAN, 8);
		Font text = new Font(Font.HELVETICA, 10, Font.BOLD);

		// titulo do anexo
		Phrase title = new Phrase("REPRESENTAÇÃO ÁREA DA LICENÇA", H1);
		ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, title, 300, pageSize.getTop() - 78, 0);

		// titulo do governo
		Phrase tituloGoverno = new Phrase("", H3);
		ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, tituloGoverno, 300, pageSize.getTop() - 40, 0);

		// titulo semac
		//Phrase tituloSemagro = new Phrase("SECRETARIA DE ESTADO DE MEIO AMBIENTE, DESENVOLVIMENTO ECONÔMICO, ", H3);
		//ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, tituloSemagro, 294, pageSize.getTop() - 48, 0);

		Phrase tituloSemagroContinuacao = new Phrase("PRODUÇÃO E AGRICULTURA FAMILIAR-SEMAGRO", H3);
		ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, tituloSemagroContinuacao, 294, pageSize.getTop() - 56, 0);

		// titulo imasul
		Phrase tituloIMASUL = new Phrase("ÓRGÃO AMBIENTAL", H3);
		ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, tituloIMASUL, 300, pageSize.getTop() - 64, 0);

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
		String ano = (licenca.getDataExpedicao() != null ? simpleDateFormat.format(licenca.getDataExpedicao()) : "0000");

		String sigla = licenca.getProcesso().getTipoProcesso().getSigla();
		Phrase numeroAA = new Phrase(licenca.getNumero() == null ? (sigla + " Nº: ") : (sigla + " Nº: " + licenca.getNumero() + "/" + ano), text);
		ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, numeroAA, 52, pageSize.getTop() - 108, 0);

		// texto do numero do processo
		Phrase numeroProcesso = new Phrase("Processo Nº: " + licenca.getNumeroProcesso(), text);
		ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, numeroProcesso, pageSize.getWidth() - 85, pageSize.getTop() - 108, 0);
		cb.rectangle(pageSize.getWidth() - 150, pageSize.getTop() - 110, 135, 15);
		cb.stroke();

		try {
			URL logoImage = getLogoPath();
			logger.debug(logoImage);
			Image image = Image.getInstance(logoImage);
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

	private URL getLogoPath() {
		return this.getClass().getResource(LOGO_IMAGE);
	}
}

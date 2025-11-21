package br.com.nexen.florestal.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Empreendimento;
import br.com.nexen.xfweb.util.XContext;

public class SISLAMapUtil {

	private static final String URL_MAP_SISLA = XContext.getServletContext().getInitParameter("sisla.properties.URL")+"/sisla/ferramentas_sisla/webservices/gera_imagem_empreendimento.php?id=";

	private static final Logger logger = Logger.getLogger(SISLAMapUtil.class);

	private byte[] mapa;
	private byte[] legenda;
	private boolean loaded = false;
	
	public SISLAMapUtil() {
 	}

	private byte[] loadMap(Empreendimento empreendimento) {
		byte[] zipFile = null;
		byte[] map = null;
		byte[] buffer = new byte[4096];
		ZipInputStream zis = null;
		File tmp = null;
		try {

			String stringUrl = URL_MAP_SISLA + empreendimento.getPkEmpreendimento();

			logger.debug(stringUrl);

			// Encapsula a URL num objeto java.net.URL
			URL url = new URL(stringUrl);

			// Cria streams de leitura (este metodo ja faz a conexao)...
			InputStream is = url.openStream();

			// ... e de escrita.
			ByteArrayOutputStream fos = new ByteArrayOutputStream();

			// Le e grava byte a byte. Voce pode (e deve) usar buffers para
			// melhor performance (BufferedReader).
			int numBytes;
			while ((numBytes = is.read(buffer, 0, buffer.length)) != -1) {
				fos.write(buffer, 0, numBytes);
			}
			zipFile = fos.toByteArray();
			// Nao se esqueca de sempre fechar as streams apos seu uso!
			is.close();
			fos.close();

//			String zipStr = new String(zipFile);
//			if(zipStr.charAt(0)=='\n'){
//				zipStr = zipStr.substring(1);
//			}
//			zipFile = zipStr.getBytes();
			tmp = new File(XContext.getXContext().getEnv("UPLOAD_DIR")+File.separator+"emp_" + empreendimento.getPkEmpreendimento() + ".zip");
			
			if (tmp.exists()) {
				tmp.delete();
			}

			FileOutputStream fosTmp = new FileOutputStream(tmp);
			fosTmp.write(zipFile);
			fosTmp.close();
			// apos criar o arquivo fisico, retorna referencia para o mesmo
			zis = new ZipInputStream(new FileInputStream(tmp));
			
			
			ZipEntry ze;
			buffer = new byte[4096];
			while ((ze = zis.getNextEntry()) != null) {
				fos = new ByteArrayOutputStream();
				logger.debug("Extracting: " + ze);
				numBytes = 0;
				
				while ((numBytes = zis.read(buffer, 0, buffer.length)) != -1)
					fos.write(buffer, 0, numBytes);
				if (ze.getName().equalsIgnoreCase("mapa.png")) {
					mapa = fos.toByteArray();
				} else {
					legenda = fos.toByteArray();
				}
				fos.close();
			}
			map = fos.toByteArray();
			zis.close();
		} catch (IOException e) {
			logger.error("Ocorreu um erro de I/O", e);
		} catch (Exception e) {
			logger.error("Ocorreu um erro inesperado.", e);
		} finally{
			if(tmp!=null && tmp.exists()){
				tmp.delete();
			}
		}
		// informa que ja carregou
		this.loaded=true;
		
		return map;
	}

	public byte[] getMap(Empreendimento empreendimento) {
		if(!loaded){
			this.loadMap(empreendimento);
		}
		return mapa;
	}

	public byte[] getLegenda(Empreendimento empreendimento) {
		if(!loaded){
			this.loadMap(empreendimento);
		}
		return legenda;
	}
}

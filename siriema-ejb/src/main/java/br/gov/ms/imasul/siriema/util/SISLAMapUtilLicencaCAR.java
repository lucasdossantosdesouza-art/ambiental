package br.gov.ms.imasul.siriema.util;

import br.gov.ms.imasul.siriema.entity.Licenca;
import org.apache.log4j.Logger;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.io.*;
import java.net.URL;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class SISLAMapUtilLicencaCAR implements ISISLAMapUtil<Licenca> {

	private static final Logger logger = Logger.getLogger(SISLAMapUtilLicencaCAR.class);

	private byte[] mapa;
	private byte[] legenda;
	private boolean loaded = false;
	private String uploadPath;
	private String sislaURL;

	public SISLAMapUtilLicencaCAR() {
		try {
			Context ctx = new InitialContext();
			this.uploadPath = (String) ctx.lookup("java:app/data/uploads");
			this.sislaURL = (String) ctx.lookup("java:app/sisla/URL");
		} catch (NamingException e) {
			e.printStackTrace();
		}
	}

	@Override
	public byte[] loadMap(Licenca Licenca) {
		byte[] zipFile = null;
		byte[] map = null;
		byte[] buffer = new byte[4096];
		ZipInputStream zis = null;
		File tmp = null;
		try {
			// Encapsula a URL num objeto java.net.URL
			URL url = new URL(getServicoMapa(Licenca));

			// Cria streams de leitura (este metodo ja faz a conexao)...
			InputStream is = new BufferedInputStream(url.openStream());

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

			//apagar este comentario: estava com emp ao inves de lic. verificar se não vai ocorrer erro.
			tmp = new File(uploadPath+File.separator+"lic_" + Licenca.getPkLicenca() + ".zip");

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

	@Override
	public byte[] getMap(Licenca Licenca) {
		if(!loaded){
			this.loadMap(Licenca);
		}
		if(mapa == null){
			mapa = new byte[]{};
		}
		return mapa;
	}

	@Override
	public byte[] getLegenda(Licenca licenca) {
		if(!loaded){
			this.loadMap(licenca);
		}
		if(legenda == null){
			legenda = new byte[]{};
		}
		return legenda;
	}

	@Override
	public String getServicoMapa(Licenca licenca) {
		String url = String.format("%s/sisla/ferramentas_sisla/webservices/gera_imagem_licenca.php?id=%d", sislaURL, licenca.getId());
		logger.debug("Serviço de mapa de Licenca em [" + url + "]");
		return url;
	}
}

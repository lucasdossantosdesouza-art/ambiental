package br.gov.ms.imasul.siriema.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.log4j.Logger;

public class ZipUtil {

	private ZipInputStream zis = null;

	private String tempDir = System.getProperty("java.io.tmpdir");

	private static final Logger logger = Logger.getLogger(ZipUtil.class);

	public ZipUtil() {
	}

	public ZipUtil(String tmpDir) {
		this.tempDir = tmpDir;
	}

	public String extract(File zipFile) throws IOException {
		return extract(zipFile, new Date().getTime(), false);
	}


	public String extract(File zipFile, boolean flat) throws IOException{
		return extract(zipFile, new Date().getTime(), flat);
	}
	
	private String extract(File zipFile, long miliseconds, boolean flat) throws IOException {

		// testa se o cabecalho do arquivo corresponde ao cabecalho de um .zip valido.
		RandomAccessFile raf = new RandomAccessFile(zipFile, "r");  
        long n = raf.readInt();  
        raf.close();  
        if (n != 0x504B0304){
            throw new IOException("O Arquivo não é um arquivo ZIP válido."); 
        }
        
        
		zis = new ZipInputStream(new FileInputStream(zipFile), Charset.forName("ISO-8859-1"));
		ZipEntry ze;
		byte[] buffer = new byte[4096];
		FileOutputStream fos = null;
		String tmpDirName = tempDir +File.separator+ "siriema" + File.separator + miliseconds + File.separator;
		File tmpDirFile = new File(tmpDirName);
		if (!tmpDirFile.exists()) {
			FileUtils.forceMkdir(tmpDirFile);
		}
		int numBytes;

		while ((ze = zis.getNextEntry()) != null) {
			File target = null;
			if(flat){
				target = new File(tmpDirFile,FilenameUtils.getName(ze.getName()));
			} else {
				target = new File(tmpDirFile,ze.getName());
				File destinationParent = target.getParentFile();
				destinationParent.mkdirs();
			}
			
			if (!ze.isDirectory()) {
				fos = new FileOutputStream(target);
				logger.debug("Extracting: " + ze);
				numBytes = 0;

				while ((numBytes = zis.read(buffer, 0, buffer.length)) != -1) {
					fos.write(buffer, 0, numBytes);
				}
				fos.close();
			}
			if(ze.getName().endsWith(".zip")){
				this.extract(target, miliseconds, flat);
			}
		}
		return tmpDirName;
	}
	
	
}

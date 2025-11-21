package br.gov.ms.imasul.siriema.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.Serializable;

import javax.inject.Named;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.apache.log4j.Logger;

/**
 * Classe criada para agregar funcoes utilitarias de sistema de arquivo, como a
 * traducao de uma path relativa para uma path real.
 * 
 * @author Ronaldo Florence
 * 
 */

@Named
public class FileSystemUtil implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final static Logger log = Logger.getRootLogger();
	
	private final static String UPLOAD_ROOT;

	static {
		String uploadRoot = null;
		Context ctx;
		try {
			ctx = new InitialContext();
			uploadRoot = (String) new InitialContext().lookup("java:app/data/root");
		} catch (NamingException e) {
			log.warn("Failed to find the resource [java:app/data/root]", e);
		}

		UPLOAD_ROOT = uploadRoot;
	}

	public static File getFileFromURL(String url) throws FileNotFoundException {
		File file = new File(UPLOAD_ROOT + url);
		if (!file.exists()) {
			throw new FileNotFoundException("O arquivo [" + file.getPath()
					+ "] não foi encontrado no armazenamento local.");
		}
		return file;
	}

}

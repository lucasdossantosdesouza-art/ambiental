package br.gov.ms.imasul.siriema.mb;

import java.io.Serializable;

import javax.inject.Inject;
import javax.inject.Named;

import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.bo.CacheBO;

@Named
public class CacheMB implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getRootLogger();

	@Inject CacheBO cache;

	public String clearCache() {
		try {
			cache.clearCache();
			return "O Cache foi limpo com sucesso.";
		} catch (Throwable t) {
			logger.error("Ocorreu um erro ao limpar o cache", t);
			return "Não foi possível limpar o cache";
		}
	}
}

package br.gov.ms.sgi.crud.view.mb;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

import javax.inject.Inject;
import javax.inject.Named;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.log4j.Logger;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.UploadedFile;

import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.util.UploadUtil;

@Named
public class UploadMB implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 2L;

	private static final Logger log = Logger.getLogger(UploadMB.class);

	@Inject
	private UploadUtil uploadUtil;

	public void doUpload(Object bean, Object entidade) throws SGIException {
		Field[] fields = bean.getClass().getDeclaredFields();
		try {
			transverseFields(fields, bean, entidade);
		} catch (IllegalAccessException e) {
			log.error("Ocorreu um erro no upload de arquivo.", e);
			throw new SGIErrorException("UploadMB não realizado.");
		} catch (InvocationTargetException e) {
			log.error("Ocorreu um erro no upload de arquivo.", e);
			throw new SGIErrorException("UploadMB não realizado.");
		} catch (NoSuchMethodException e) {
			log.error("Ocorreu um erro no upload de arquivo.", e);
			throw new SGIErrorException("UploadMB não realizado.");
		}
	}

	private void transverseFields(Field[] fields, Object bean, Object entidade)
			throws SGIException, IllegalAccessException,
			InvocationTargetException, NoSuchMethodException {
		for (Field field : fields) {
			processUploadField(field, bean, entidade);
		}
	}

	private void processUploadField(Field field, Object bean, Object entidade)
			throws SGIException, IllegalAccessException,
			InvocationTargetException, NoSuchMethodException {
		if (field.getType().equals(UploadedFile.class)
				&& PropertyUtils.getProperty(bean, field.getName()) != null) {
			String path = saveFile(field.getName(), bean, entidade);
			PropertyUtils.setSimpleProperty(entidade, field.getName(), path);
		}
	}

	private String saveFile(String fieldName, Object bean, Object entidade)
			throws SGIException, IllegalAccessException,
			InvocationTargetException, NoSuchMethodException {
		UploadedFile file = getUploadedFileField(bean, fieldName);
		if (file != null && !file.getFileName().equals("")) {
			String path = uploadUtil.save(file);
			return path;
		}
		return (String) PropertyUtils.getProperty(entidade, fieldName);
	}

	private UploadedFile getUploadedFileField(Object bean, String fieldName)
			throws IllegalAccessException, InvocationTargetException,
			NoSuchMethodException {
		return (UploadedFile) PropertyUtils.getProperty(bean, fieldName);
	}

	public void removeFile(Object entidade, Object bean, String fieldName) throws SGIException {
		if(entidade == null){
			removeFile(bean, fieldName);
		}else{
			try {
				String nomeArquivo = ((String) PropertyUtils.getProperty(entidade, fieldName));
				if (uploadUtil.remove(nomeArquivo)) {
					PropertyUtils.setProperty(bean, fieldName, null);
					PropertyUtils.setProperty(entidade, fieldName, null);
				}
			} catch (IllegalAccessException e) {
				log.error("Ocorreu um erro de permissão de acesso nos métodos Get/Set do Bean.",e);
				throw new SGIErrorException("Não foi possível remover seu arquivo, favor contactar o nosso suporte.");
			} catch (InvocationTargetException e) {
				log.error("O Bean alvo do Upload está nulo.", e);
				throw new SGIErrorException("Não foi possível remover seu arquivo, favor contactar o nosso suporte.");
			} catch (NoSuchMethodException e) {
				log.error("O método Get/Set do Bean alvo não existe.", e);
				throw new SGIErrorException("Não foi possível remover seu arquivo, favor contactar o nosso suporte.");
			}
		}
	}

	public void removeFile(Object bean, String fieldName) throws SGIException {
		try {
			if (uploadUtil.remove(fieldName + "")) {
				PropertyUtils.setProperty(bean, fieldName, null);
			}
		} catch (IllegalAccessException e) {
			log.error("Ocorreu um erro de permissão de acesso nos métodos Get/Set do Bean.",e);
			throw new SGIErrorException("Não foi possível remover seu arquivo, favor contactar o nosso suporte.");
		} catch (InvocationTargetException e) {
			log.error("O Bean alvo do Upload está nulo.", e);
			throw new SGIErrorException("Não foi possível remover seu arquivo, favor contactar o nosso suporte.");
		} catch (NoSuchMethodException e) {
			log.error("O método Get/Set do Bean alvo não existe.", e);
			throw new SGIErrorException("Não foi possível remover seu arquivo, favor contactar o nosso suporte.");
		}
	}

	public void removeFile(String path) throws SGIException {
		uploadUtil.remove(path);
	}

	public String doUpload(FileUploadEvent event) throws SGIException {
		return uploadUtil.save(event.getFile());
	}
	
	public String doUploadWithReplace(FileUploadEvent event, String oldFile) throws SGIException {
		return uploadUtil.save(event.getFile(), oldFile);
	}

	public String doUploadWithReplace(FileUploadEvent event, String oldFile, boolean removeOldFile) throws SGIException {
		return uploadUtil.save(event.getFile(), oldFile, removeOldFile);
	}

	public String getAbsolutePath(String URL) {
		return uploadUtil.fileFromURLPath(URL).getAbsolutePath();
	}
}

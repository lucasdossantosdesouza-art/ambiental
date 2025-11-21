package br.gov.ms.sgi.crud.view.util;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Calendar;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.inject.Named;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItem;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.log4j.Logger;
import org.primefaces.model.DefaultUploadedFile;
import org.primefaces.model.NativeUploadedFile;
import org.primefaces.model.UploadedFile;

import br.com.nexen.xfweb.util.AsciiUtils;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

@Named
public class UploadUtil implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private static final Logger logger = Logger.getLogger(UploadUtil.class);

	private File uploadDir;

	@Resource(lookup = "java:app/data/uploads")
	private String path = null;

	@Resource(lookup = "java:app/data/temp")
	private String tmpPath = null;

	@Resource(lookup = "java:app/data/uploadURLPath")
	private String uploadURLPath = null;

	@Resource(lookup = "java:app/data/root")
	private String dataPath = null;

	public UploadUtil() throws SGIException {

	}

	@PostConstruct
	protected void init() {
		this.uploadDir = new File(path);
		if (!this.uploadDir.exists()) {
			try {
				FileUtils.forceMkdir(this.uploadDir);
			} catch (IOException e) {
				logger.error("Ocorreu um erro de I/O ao tentar criar o diretório de upload.", e);
			}
		}
	}

	public String save(UploadedFile upload) throws SGIException {
		if (upload != null && !upload.getFileName().equals("")) {
			try {
				String fileName = upload.getFileName();
				fileName = FilenameUtils.getName(fileName);
				fileName = fileName.replace(".PDF", ".pdf");
				File dir = new File(uploadDir,
									hashDir(fileName));
				File file = create(fileName, dir);
				write(upload.getContents(), file);
				return getURLFromPath(file);
			} catch (IOException e) {
				logger.error("Ocorreu um erro ao salvar o arquivo.", e);
				throw new SGIErrorException("Ocorreu um erro ao salvar o arquivo.");
			}
		} else {
			return "";
		}
	}

	public String save(String fileName, byte[] contents) throws SGIException {
		if (fileName != null && !fileName.trim().isEmpty()) {
			try {
				fileName = FilenameUtils.getName(fileName);
				File dir = new File(uploadDir,
						hashDir(fileName));
				File file = create(fileName, dir);
				write(contents, file);
				return getURLFromPath(file);
			} catch (IOException e) {
				logger.error("Ocorreu um erro ao salvar o arquivo.", e);
				throw new SGIErrorException("Ocorreu um erro ao salvar o arquivo.");
			}
		} else {
			return "";
		}
	}

	public String saveTempFile(String fileName, byte[] contents) throws SGIException {
		this.uploadDir = new File(tmpPath);
		logger.info(this.uploadDir);
		createDir(this.uploadDir);
        if (fileName != null && !fileName.trim().isEmpty()) {
            try {
                fileName = FilenameUtils.getName(fileName);
                File dir = new File(uploadDir,
                        hashDir(fileName));
				createDir(dir);
                File newFile = new File(dir, fileName);
                write(contents, newFile);
                return newFile.getPath();
            } catch (IOException e) {
                logger.error("Ocorreu um erro ao salvar o arquivo.", e);
                throw new SGIErrorException("Ocorreu um erro ao salvar o arquivo.");
            }
        } else {
            return "";
        }
	}

	private void createDir(File dir) {
		if (!dir.exists()) {
			try {
				FileUtils.forceMkdir(dir);
			} catch (IOException e) {
				logger.error("Ocorreu um erro de I/O ao tentar criar o diretório de upload.", e);
			}
		}
	}

	public String save(File file) throws SGIException {
		if (file != null && !file.getName().equals("")) {
			try {
				String fileName = file.getName();
				fileName = FilenameUtils.getName(fileName);
				File dir = new File(uploadDir,
						hashDir(fileName));
				File newFile = create(fileName, dir);
				write(transformFileToContent(file), newFile);
				return getURLFromPath(newFile);
			} catch (IOException e) {
				logger.error("Ocorreu um erro ao salvar o arquivo.", e);
				throw new SGIErrorException("Ocorreu um erro ao salvar o arquivo.");
			}
		} else {
			return "";
		}
	}

	private byte[] transformFileToContent(File file) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		FileInputStream in = new FileInputStream(file);
		int b;
		while((b = in.read())>-1){
			out.write(b);
		}
		out.close();
		in.close();
		byte[] array = out.toByteArray();
		return array;
	}

	public String save(UploadedFile upload, String toBeReplaced, boolean removeOldFile) throws SGIException {
		String uploaded = save(upload);
		if (removeOldFile)
			remove(toBeReplaced);
		return uploaded;
	}

	public String save(UploadedFile upload, String toBeReplaced) throws SGIException {
		return save(upload, toBeReplaced, true);
	}

	private void write(byte[] content, File file) throws IOException {
		FileOutputStream fileOutputStream;
		FileChannel fileChannel;
		fileOutputStream = new FileOutputStream(file);
		fileChannel = fileOutputStream.getChannel();
		ByteBuffer byteBuffer = ByteBuffer.allocateDirect(content.length);
		byteBuffer.put(content, 0, content.length);
		byteBuffer.rewind();
		fileChannel.write(byteBuffer);
		fileChannel.close();
		fileOutputStream.close();
	}

	public boolean remove(String URL) {
		File toDelete = this.fileFromURLPath(URL);

		if (toDelete != null && toDelete.exists()) {
			return toDelete.delete();
		} else {
			logger.warn("Arquivo ["+ this.fileFromURLPath(URL) +"] não encontrado para exclusão.");
			return true;
		}
	}

	private File create(String fileNameParam, File dir) throws IOException {

		// Pega somente o nome do arquivo para suportar o IE que traz o nome completo
		String filename = fileNameParam
			.substring(fileNameParam.lastIndexOf('/') + 1)
			.substring(fileNameParam.lastIndexOf('\\') + 1);
		
        String prefix = filename;
        String suffix = "";
        
        if (filename.contains(".")) {
            prefix = filename.substring(0, filename.lastIndexOf('.'));
            suffix = filename.substring(filename.lastIndexOf('.'));
        }
        
        // Remove acentos e caracteres inválidos, acrescenta hex do timestamp
		prefix = AsciiUtils.removeAccents(prefix + "_" + Long.toHexString(System.currentTimeMillis()))
					.replace(" ", "_").replaceAll("[^\\w]", "");

		if (!dir.exists()) {
			try {
				FileUtils.forceMkdir(dir);
			} catch (IOException e) {
				logger.error("Ocorreu um erro de I/O ao tentar criar o diretório de upload.", e);
			}
		}
		
		File newFile = new File(dir, prefix + suffix);
		if (newFile.exists()) {
			newFile = override(newFile);
		}
		else {
			newFile.createNewFile();
		}

		logger.debug("Upload Path: "+newFile);
		logger.debug("Upload URL: "+getURLFromPath(newFile));

		return newFile;
	}


	public static String hashDir(String fileName) {
		Calendar cal = Calendar.getInstance();
		int firstDir = cal.get(Calendar.YEAR);
		int secondDir = cal.get(Calendar.MONTH) + 1;
		int thirdDir = cal.get(Calendar.WEEK_OF_MONTH);
		int fourthDir = cal.get(Calendar.DAY_OF_WEEK);

		StringBuilder path = new StringBuilder();
		path.append(firstDir);
		path.append(File.separator);
		path.append(secondDir);
		path.append(File.separator);
		path.append(thirdDir);
		path.append(File.separator);
		path.append(fourthDir);
		path.append(File.separator);

		return path.toString();
	}
	/**
	 * Verifica se um arquivo com o mesmo nome ja existe, caso existe coloca um
	 * _ no final do nome e adiciona um contador. Por exemplo: imagem.jpg =>
	 * imagem_1.jpg
	 *
	 * @param file
	 * @throws IOException
	 */
	private File override(File file) throws IOException {
		int i = 0;
		String originalName = file.getAbsolutePath();
		while (file.exists()) {
			String newName = FilenameUtils.removeExtension(originalName) + "_"
					+ String.valueOf(i) + "."
					+ FilenameUtils.getExtension(file.getName());
			file = new File(newName);
			i++;
		}
		if (!file.exists()) {
			file.createNewFile();
		}
		return file;
	}

	/**
	 * acha o arquivo no sistema de arquivos do S.O. usando por base a URL
	 * passada
	 *
	 * @param
	 * @return
	 */
	public File fileFromURLPath(String URL) {
		return new File(getPathWithoutURL(URL));
	}

	/**
	 * Precisa tirar o caminho relativo (ex: /data/uploads) do caminho fisico do
	 * arquivo.
	 *
	 * @param
	 * @return
	 */
	private String getPathWithoutURL(String URL) {
		return this.path + URL.replaceAll(this.uploadURLPath,"");
	}

	/**
	 * Precisa tirar o caminho relativo (ex: /data/uploads) do caminho fisico do
	 * arquivo.
	 *
	 * @param
	 * @return
	 */
	public String getURLFromPath(File file) {
		String url = this.uploadURLPath + "/" + file.getAbsolutePath().replace(this.uploadDir.getAbsolutePath(), "").replace(File.separator, "/");
		url = url.replaceAll("//", "/");
		return url;
	}

	public File getUploadDir() {
		return uploadDir;
	}

	public String getDataPath() {
		return dataPath;
	}
}

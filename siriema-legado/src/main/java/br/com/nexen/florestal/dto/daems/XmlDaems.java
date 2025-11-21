package br.com.nexen.florestal.dto.daems;
import java.io.Serializable;

public class XmlDaems implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8288564975381778851L;
	
	private String version;
	
	private String encoding;

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getEncoding() {
		return encoding;
	}

	public void setEncoding(String encoding) {
		this.encoding = encoding;
	}

}
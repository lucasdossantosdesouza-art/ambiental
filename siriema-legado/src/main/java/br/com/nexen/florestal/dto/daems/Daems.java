package br.com.nexen.florestal.dto.daems;
import java.io.Serializable;

public class Daems implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6653837061063136713L;
	
	private String xmlns;
	
	private InfoDaems infodaems;

	public String getXmlns() {
		return xmlns;
	}

	public void setXmlns(String xmlns) {
		this.xmlns = xmlns;
	}

	public InfoDaems getInfodaems() {
		return infodaems;
	}

	public void setInfodaems(InfoDaems infodaems) {
		this.infodaems = infodaems;
	}
}
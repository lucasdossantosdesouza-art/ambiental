package br.com.nexen.florestal.dto.daems;
import java.io.Serializable;

public class WsDaemsProc implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3564602197501676735L;

	private String xmlns;
	
	private String versao;
	
	private Daems daems;

	public String getXmlns() {
		return xmlns;
	}

	public void setXmlns(String xmlns) {
		this.xmlns = xmlns;
	}

	public String getVersao() {
		return versao;
	}

	public void setVersao(String versao) {
		this.versao = versao;
	}

	public Daems getDaems() {
		return daems;
	}

	public void setDaems(Daems daems) {
		this.daems = daems;
	}
}
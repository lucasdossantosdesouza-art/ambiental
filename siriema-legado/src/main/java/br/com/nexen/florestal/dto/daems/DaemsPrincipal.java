package br.com.nexen.florestal.dto.daems;
import java.io.Serializable;


public class DaemsPrincipal implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6653837061063136713L;
	
	private XmlDaems xml;
	
	private WsDaemsProc wsDaemsProc;

	public XmlDaems getXml() {
		return xml;
	}

	public void setXml(XmlDaems xml) {
		this.xml = xml;
	}

	public WsDaemsProc getWsDaemsProc() {
		return wsDaemsProc;
	}

	public void setWsDaemsProc(WsDaemsProc wsDaemsProc) {
		this.wsDaemsProc = wsDaemsProc;
	}
}
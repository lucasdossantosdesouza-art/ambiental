package br.com.nexen.florestal.dto.daems;
import java.io.Serializable;
import java.util.List;


public class HistoricoDaems implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7479795663051683505L;
	
	private List<String> historico;

	public List<String> getHistorico() {
		return historico;
	}

	public void setHistorico(List<String> historico) {
		this.historico = historico;
	}
}
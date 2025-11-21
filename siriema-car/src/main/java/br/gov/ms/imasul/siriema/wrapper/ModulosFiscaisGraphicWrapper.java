package br.gov.ms.imasul.siriema.wrapper;

import java.io.Serializable;

public class ModulosFiscaisGraphicWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Integer ateQuatro;
	
	private Integer maiorQueQuatroAteQuinze;
	
	private Integer maiorQueQuinze;
	
	

	public ModulosFiscaisGraphicWrapper(Integer resultado,
			Integer resultado2, Integer resultado3) {
		super();
		this.ateQuatro = resultado;
		this.maiorQueQuatroAteQuinze = resultado2;
		this.maiorQueQuinze = resultado3;
	}
	
	public ModulosFiscaisGraphicWrapper() {
	}
	
	public Integer getAteQuatro() {
		return ateQuatro;
	}

	public void setAteQuatro(Integer ateQuatro) {
		this.ateQuatro = ateQuatro;
	}

	public Integer getMaiorQueQuatroAteQuinze() {
		return maiorQueQuatroAteQuinze;
	}

	public void setMaiorQueQuatroAteQuinze(Integer maiorQueQuatroAteQuinze) {
		this.maiorQueQuatroAteQuinze = maiorQueQuatroAteQuinze;
	}

	public Integer getMaiorQueQuinze() {
		return maiorQueQuinze;
	}

	public void setMaiorQueQuinze(Integer maiorQueQuinze) {
		this.maiorQueQuinze = maiorQueQuinze;
	}
}

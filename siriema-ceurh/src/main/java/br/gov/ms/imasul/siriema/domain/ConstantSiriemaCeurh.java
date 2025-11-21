package br.gov.ms.imasul.siriema.domain;
import br.com.nexen.xfweb.util.XContext;


public final class ConstantSiriemaCeurh {
	/**
	 * Criar nessa classe atributos de valores constantes do sistema
	 * utilizar no nome do atributo letras em maiusculo 
	 * Ex: private static final VAR_NOME = VALOR
	 * Chamada do atributo na classe
	 * Ex:
	 * 
	 */
	
	private  ConstantSiriemaCeurh() {}
	
	public static final double VAZAO_INSIGUINIFICANTE = new Double(XContext.VariableModule.getVariableByName("VAZAO.INSIGUINIFICANTE.CEURH"));
	
	

}

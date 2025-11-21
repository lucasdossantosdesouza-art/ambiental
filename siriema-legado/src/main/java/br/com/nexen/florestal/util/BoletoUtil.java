package br.com.nexen.florestal.util;

import org.apache.commons.lang.StringUtils;

public class BoletoUtil {

	
	public String geraCodigoImpressaoBB(String valor, String dataVencimento, String pkCTE){

		String codigo = getCodigoBB(valor,dataVencimento,pkCTE);
		
		/**
		* Calcula o digito verificador para cada grupo de 11
		*/
		String digito1 = caculaDigitoGrupo(codigo.substring(0,10));
		String digito2 = caculaDigitoGrupo(codigo.substring(11,21));
		String digito3 = caculaDigitoGrupo(codigo.substring(22,32));
		String digito4 = caculaDigitoGrupo(codigo.substring(33,43));
		
		codigo = codigo.substring(0,10)+digito1+
				 codigo.substring(11,21)+digito2+
				 codigo.substring(22,32)+digito3+
				 codigo.substring(33,43)+digito4;
		return codigo;
	}

	public String getCodigoBB(String valor, String dataVencimento, String pkCTE){
		String codigo = "856";
		
		if(!StringUtils.isEmpty(valor)){
			codigo += StringUtils.right("00000000000"+valor,11);
		} else {
		    codigo += "00000000000";
		}
		codigo += valor;
		//Codigo de identificacao da instituicao
		codigo += "0169";
		//data no formato AAAAMMDD
		if(!StringUtils.isEmpty(dataVencimento)){
			codigo += dataVencimento;
		} else {
			//ZERA A DATA DE VENCIMENTO
		    codigo += "00000000";
		}
		//pk do CTE (para no retorno sabermos qual foi pago...
		if(!StringUtils.isEmpty(pkCTE)){
			codigo += StringUtils.right("00000000000000000"+pkCTE,17);
		} else {
			//ZERA A PK
		    codigo += "00000000000000000";
		}
		return codigo;
		
	}
	
	public String getCodigoBarraBB(String valor, String dataVencimento, String pkCTE){
		String codigo = getCodigoBB(valor,dataVencimento,pkCTE);
		
		
		return codigo;
	}
	
	/**
	 * 
	 * @param codigo
	 * @return
	 */
	private String caculaDigitoGrupo(String codigo){
		if(codigo.length()!=11){
			//excessao... nao pode
		}
		int multiplicador = 2;
		int codigoFinal = 0;
		for(int i = 0; i<11;i++){
			int actNum = Integer.parseInt(""+codigo.charAt(i));
			actNum = actNum*multiplicador;
			codigoFinal = codigoFinal + actNum;
			multiplicador = (multiplicador==2)?1:2;
		}
		codigoFinal = 10 -(codigoFinal%10);
		return String.valueOf(codigoFinal);
	}
}

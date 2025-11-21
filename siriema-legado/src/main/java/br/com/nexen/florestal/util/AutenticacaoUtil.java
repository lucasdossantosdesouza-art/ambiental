package br.com.nexen.florestal.util;

import br.com.nexen.xfweb.util.TextRandom;

/**
 * Essa classe é um utilitário para geração de códigos para autenticação de documentos.<br>
 * 
 * @author Isis do Val
 */

public class AutenticacaoUtil {

	private static int getDigitoRandom() {
		int y = 0 + (int) (Math.random() * 9);
		return y;
	}
	
	public static String gerarCodigoSeguranca() throws Exception {
	    String codigo = null;
	    try {
	      /**
	       * Gera array com GUID de 16 posições
	       */
	      String guid = null;

	      TextRandom randPassowrd = new TextRandom(15, // tamanho
	                                               false, // permite duplicar caracteres
	                                               false, // permite misturar maiusculas e minúsculas
	                                               TextRandom.IS_ALPHANUM);
	      guid = randPassowrd.getNewPassword();
	      String[] digito = guid.split("");

	      /**
	       * Função de Validação
	       */
	      int X = getDigitoRandom();
	      int Y = getDigitoRandom();
	      int K = getDigitoRandom();
	      int Z = getDigitoRandom();
	      int R = Math.abs( (X - Y * K) + Z);

	      /**
	       * Modifica posições chave
	       */
	      digito[0] = String.valueOf(X); // 1º
	      digito[4] = String.valueOf(Y); // 5º
	      digito[7] = String.valueOf(K); // 8º
	      digito[11] = String.valueOf(Z); // 12º
	      digito[15] = String.valueOf(R).substring(0, 1); // 16ª

	      codigo = "";
	      for (int i = 0; i < digito.length; i++) {
	        codigo += digito[i];
	      }
	      return codigo;
	    }
	    catch (Exception ex) {
	      throw ex;
	    }
	  }
}

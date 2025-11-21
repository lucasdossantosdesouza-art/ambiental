package br.gov.ms.imasul.siriema.util;


public class AcentoUtil {

	
	public static String RemoveAcento(String stringAcentuada){

		String caracterOrdinal1 = new Character((char)186).toString();
		String caracterOrdinal2 = new Character((char)170).toString();
		String[] acentos = { "[àáâãä]", "[èéêë]", "[ìíîï]", "[òóôõö]",
				"[ùúûü]", "[ÀÁÂÃÄ]", "[ÈÉÊË]", "[ÌÍÎ]", "[ÒÓÔÕÖ]",
				"[ÙÚÛÜ]", "ç", "Ç", "ñ", "Ñ", caracterOrdinal1, caracterOrdinal2 };
		String[] semAcentos = { "a", "e", "i", "o", "u", "A", "E", "I",
				"O", "U", "c", "C", "n", "N", "", "" };

		String stringSemAcento = stringAcentuada;

		for (int i = 0; i < semAcentos.length; i++) {
			stringSemAcento = stringSemAcento.replaceAll(acentos[i], semAcentos[i]);
		}
			
		return stringSemAcento;
	}
	
}

package br.gov.ms.sgi.crud.constraint;

import br.gov.ms.sgi.crud.annotation.CPF;

public class CPFConstraint extends BaseConstraint<CPF, String> {
	
	private static final String REGEX_NAO_DIGITOS = "\\D+";
	private static final int TAMANHO_CPF = 11;

	/**
	 * Valida o CPF conforme algoritmo de validação da receita pelo dígito verificador
	 * @param cnpj para validação
	 * @return true para CPF's válidos
	 */
	@Override
	public boolean validate(String cpf) {
		if (cpf != null && !cpf.isEmpty()) {
			/*
			 * No caso do CPF, o DV módulo 11 corresponde ao resto da divisão por 11
			 * do somatório da multiplicação de cada algarismo da base
			 * respectivamente por 9, 8, 7, 6, 5, 4, 3, 2, 1 e 0, a partir da
			 * unidade. O resto 10 é considerado 0. Veja, abaixo, exemplo de cálculo
			 * de DV módulo 11 para o CPF nº 280012389:
			 * 
			 * 2 8 0 0 1 2 3 8 9
			 * x x x x x x x x x 
			 * 1 2 3 4 5 6 7 8 9
			 * ------------------------- 
			 * 2+16+0+0+5+12+21+64+81 = 201÷11 = 18, com resto 3
			 * 
			 * 2 8 0 0 1 2 3 8 9 3
			 * x x x x x x x x x x
			 * 0 1 2 3 4 5 6 7 8 9
			 * ----------------------------
			 * 0+8+0+0+4+10+18+56+72+27 = 195÷11 = 17, com resto 8
			 * 
			 * Portanto, CPF+DV = 280012389-38
			 * 
			 */
			
			cpf = cpf.replaceAll(REGEX_NAO_DIGITOS, "");
			char[] charArray = cpf.toCharArray();
			
			if (charArray.length != TAMANHO_CPF) {
				return false;
			}
			
			if (cpf.replace(cpf.substring(0,1), "").length() == 0) {
				return false;
			}
			
			for (int base = 9; base < TAMANHO_CPF ; base++ ) {
				int soma = 0;
				for (int pos = 0; pos < base; pos++) {
					soma += (10 - (base - pos)) * Character.getNumericValue(charArray[pos]);
				}
				
				int dv = (soma % TAMANHO_CPF == 10) ? 0 : soma % TAMANHO_CPF;
				if (dv != Character.getNumericValue(charArray[base])) {
					return false;
				}
			}
			
			return true;
		}
		
		return false;
	}

}
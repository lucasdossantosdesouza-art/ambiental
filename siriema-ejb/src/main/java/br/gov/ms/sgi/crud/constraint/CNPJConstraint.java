package br.gov.ms.sgi.crud.constraint;

import br.gov.ms.sgi.crud.annotation.CNPJ;

public class CNPJConstraint extends BaseConstraint<CNPJ, String> {
	
	private static final String REGEX = "[^\\d+]";

	/**
	 * Valida o CNPJ conforme algoritmo de validação da receita pelo dígito verificador
	 * @param cnpj para validação
	 * @return true para CNPJ's válidos
	 */
	@Override
	public boolean validate(String cnpj) {
		if (cnpj != null && !cnpj.isEmpty()) {
			cnpj = cnpj.replaceAll(REGEX,"");
			
			if (cnpj.length() != 14) {
				return false;
			}
			
			String cnpj_calc = cnpj.substring(0, 12);
			char[] chr_cnpj = cnpj.toCharArray();
			int soma = 0, dig;
			
			//Primeira parte
			for (int i = 0; i < 4; i++)
				if (chr_cnpj[i] - 48 >= 0 && chr_cnpj[i] - 48 <= 9)
					soma += (chr_cnpj[i] - 48) * (6 - (i + 1));
			for (int i = 0; i < 8; i++)
				if (chr_cnpj[i + 4] - 48 >= 0 && chr_cnpj[i + 4] - 48 <= 9)
					soma += (chr_cnpj[i + 4] - 48) * (10 - (i + 1));
			dig = 11 - (soma % 11);
			cnpj_calc += (dig == 10 || dig == 11) ? "0" : Integer.toString(dig);
			
			//Segunda parte
			soma = 0;
			for (int i = 0; i < 5; i++)
				if (chr_cnpj[i] - 48 >= 0 && chr_cnpj[i] - 48 <= 9)
					soma += (chr_cnpj[i] - 48) * (7 - (i + 1));
			for (int i = 0; i < 8; i++)
				if (chr_cnpj[i + 5] - 48 >= 0 && chr_cnpj[i + 5] - 48 <= 9)
					soma += (chr_cnpj[i + 5] - 48) * (10 - (i + 1));
			dig = 11 - (soma % 11);
			cnpj_calc += (dig == 10 || dig == 11) ? "0" : Integer.toString(dig);
			
			return cnpj.equals(cnpj_calc);
		} 
		
		return false;
	}

}

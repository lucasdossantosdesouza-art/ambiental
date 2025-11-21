package br.com.nexen.florestal.util;

import org.apache.log4j.Logger;


public class ValidaCpfCnpjUtil {
	
	private static Logger logger = Logger.getLogger(ValidaCpfCnpjUtil.class);
	public static boolean validaCpf(String numeroCpf) {
		if (!numeroCpf.substring(0, 1).equals("")) {
			try {
				int d1, d2;
				int digito1, digito2, resto;
				int digitoCPF;
				String nDigResult;
				numeroCpf = numeroCpf.replace('.', ' ');
				numeroCpf = numeroCpf.replace('-', ' ');
				numeroCpf = numeroCpf.replaceAll(" ", "");
				d1 = d2 = 0;
				digito1 = digito2 = resto = 0;

				for (int nCount = 1; nCount < numeroCpf.length() - 1; nCount++) {
					digitoCPF = Integer.valueOf(
							numeroCpf.substring(nCount - 1, nCount)).intValue();

					// multiplique a ultima casa por 2 a seguinte por 3 a
					// seguinte por 4 e assim por diante.
					d1 = d1 + (11 - nCount) * digitoCPF;

					// para o segundo digito repita o procedimento incluindo o
					// primeiro digito calculado no passo anterior.
					d2 = d2 + (12 - nCount) * digitoCPF;
				}
				;

				// Primeiro resto da divisão por 11.
				resto = (d1 % 11);

				// Se o resultado for 0 ou 1 o digito é 0 caso contrário o
				// digito é 11 menos o resultado anterior.
				if (resto < 2)
					digito1 = 0;
				else
					digito1 = 11 - resto;

				d2 += 2 * digito1;

				// Segundo resto da divisão por 11.
				resto = (d2 % 11);

				// Se o resultado for 0 ou 1 o digito é 0 caso contrário o
				// digito é 11 menos o resultado anterior.
				if (resto < 2)
					digito2 = 0;
				else
					digito2 = 11 - resto;

				// Digito verificador do CPF que está sendo validado.
				String nDigVerific = numeroCpf.substring(
						numeroCpf.length() - 2, numeroCpf.length());

				// Concatenando o primeiro resto com o segundo.
				nDigResult = String.valueOf(digito1) + String.valueOf(digito2);

				// comparar o digito verificador do cpf com o primeiro resto + o
				// segundo resto.
				return nDigVerific.equals(nDigResult);
			} catch (Exception e) {
				logger.error("ERRO AO VALIDAR O CPF: " + numeroCpf);
				return false;
			}
		} else
			return false;
	}

	public static boolean validaCnpj(String numeroCnpj) {
		if (!numeroCnpj.substring(0, 1).equals("")) {
			try {
				numeroCnpj = numeroCnpj.replace('.', ' ');
				numeroCnpj = numeroCnpj.replace('/', ' ');
				numeroCnpj = numeroCnpj.replace('-', ' ');
				numeroCnpj = numeroCnpj.replaceAll(" ", "");
				int soma = 0, dig;
				String cnpj_calc = numeroCnpj.substring(0, 12);

				if (numeroCnpj.length() != 14)
					return false;
				char[] chr_cnpj = numeroCnpj.toCharArray();
				/* Primeira parte */
				for (int i = 0; i < 4; i++)
					if (chr_cnpj[i] - 48 >= 0 && chr_cnpj[i] - 48 <= 9)
						soma += (chr_cnpj[i] - 48) * (6 - (i + 1));
				for (int i = 0; i < 8; i++)
					if (chr_cnpj[i + 4] - 48 >= 0 && chr_cnpj[i + 4] - 48 <= 9)
						soma += (chr_cnpj[i + 4] - 48) * (10 - (i + 1));
				dig = 11 - (soma % 11);
				cnpj_calc += (dig == 10 || dig == 11) ? "0" : Integer
						.toString(dig);
				/* Segunda parte */
				soma = 0;
				for (int i = 0; i < 5; i++)
					if (chr_cnpj[i] - 48 >= 0 && chr_cnpj[i] - 48 <= 9)
						soma += (chr_cnpj[i] - 48) * (7 - (i + 1));
				for (int i = 0; i < 8; i++)
					if (chr_cnpj[i + 5] - 48 >= 0 && chr_cnpj[i + 5] - 48 <= 9)
						soma += (chr_cnpj[i + 5] - 48) * (10 - (i + 1));
				dig = 11 - (soma % 11);
				cnpj_calc += (dig == 10 || dig == 11) ? "0" : Integer
						.toString(dig);
				return numeroCnpj.equals(cnpj_calc);
			} catch (Exception e) {
				logger.error("ERRO AO VALIDAR O CNPJ: " + numeroCnpj);
				return false;
			}
		} else
			return false;

	}

	public static String removeMascara(String numeroCpfCnpj) {
		String CpfCnpj = numeroCpfCnpj.replace(".", "");
		CpfCnpj = CpfCnpj.replace("/", "");
		CpfCnpj = CpfCnpj.replace("-", "");
		return CpfCnpj;
	}

	public static String adicionaMascaraCpf(String numeroCpf) {
		String cpf = "";
		if (numeroCpf.length() == 11) {
			cpf = numeroCpf.substring(0, 3) + "." + numeroCpf.substring(3, 6)
					+ "." + numeroCpf.substring(6, 9) + "-"
					+ numeroCpf.substring(9, numeroCpf.length());
		}
		return cpf;
	}

	public static String adicionaMascaraCnpj(String numeroCnpj) {
		String cnpj = "";
		if (numeroCnpj.length() == 14) {
			cnpj = numeroCnpj.substring(0, 2) + "."
					+ numeroCnpj.substring(2, 5) + "."
					+ numeroCnpj.substring(5, 8) + "/"
					+ numeroCnpj.substring(8, 12) + "-"
					+ numeroCnpj.substring(12, numeroCnpj.length());
		}
		return cnpj;
	}
	
	public static String adicionaMascaraCpfCnpj(String numeroCpfCnpj) {
		numeroCpfCnpj = removeMascara(numeroCpfCnpj);
		if (numeroCpfCnpj.length() == 11) {
			numeroCpfCnpj = adicionaMascaraCpf(numeroCpfCnpj);
		}else if (numeroCpfCnpj.length() == 14){
			numeroCpfCnpj = adicionaMascaraCnpj(numeroCpfCnpj);
		}
		return numeroCpfCnpj;
	}
}

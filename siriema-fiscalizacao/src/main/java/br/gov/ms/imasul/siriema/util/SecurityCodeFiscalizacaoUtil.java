package br.gov.ms.imasul.siriema.util;


import java.util.Random;

public class SecurityCodeFiscalizacaoUtil {
	public static String geraCodigoSeguranca(String numero) {
		Random random = new Random();

		String numeroFormatado = removeIniciaisEBarraDoNumero(numero);

		String codigo = String.valueOf(System.currentTimeMillis());
		while (codigo.length() != 16) {
			codigo = codigo + Integer.toString(random. nextInt(9));
		}

		codigo = codigo.substring(numeroFormatado.toString().length(), codigo.length());
		codigo = codigo + numeroFormatado;
		return codigo;
	}

	public static String removeIniciaisEBarraDoNumero(String numero) {
		return numero.substring(2).replace("/", "");
	}
}

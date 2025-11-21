package br.gov.ms.imasul.siriema.util;

public class SecurityCodeUtil {
	public String geraCodigoSeguranca(Integer idModel) {
		Integer id = idModel;

		String codigo = String.valueOf(System.currentTimeMillis());
		while (codigo.length() != 16) {
			codigo = codigo + "0";
		}

		codigo = codigo.substring(id.toString().length(), codigo.length());
		codigo = codigo + id;
		return codigo;
	}
}

package br.gov.ms.imasul.siriema.util;

import br.gov.ms.imasul.siriema.domain.TipoRelatorio;
import org.apache.commons.lang.StringUtils;

import java.util.*;

public class SecurityCodeCarUtil {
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

	public String geraCodigoDeSegurancaRelatorio(String s, TipoRelatorio tipoRelatorio) {


		String codigo = tipoRelatorio.getSiglaRelatorio() + s;
		codigo += String.valueOf(Long.toOctalString(System.currentTimeMillis()));
		if (codigo.length() >= 20) {
			codigo = codigo.substring(0, 20);
		} else {
			codigo = StringUtils.rightPad(codigo, 20, "0");
		}
		List<String> letters = Arrays.asList(codigo.split(""));
		Collections.shuffle(letters);
		StringBuilder t = new StringBuilder(codigo.length());
		for (String k : letters) {
			t.append(k);
		}
		return t.toString();
	}
}

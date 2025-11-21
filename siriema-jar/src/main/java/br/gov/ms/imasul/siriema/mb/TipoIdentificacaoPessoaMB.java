
package br.gov.ms.imasul.siriema.mb;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

import javax.inject.Named;

import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.sgi.crud.view.mb.BaseEnumMB;

/**
 *
 */
@Named("tipoIdentificacaoPessoaMB")
public class TipoIdentificacaoPessoaMB extends BaseEnumMB<TipoIdentificacaoPessoa> {

	private static final long serialVersionUID = 1L;

	public List<TipoIdentificacaoPessoa> findAllIdentificacao(String identificacao) {
		List<TipoIdentificacaoPessoa> listaCompleta = Arrays.asList(this.getList());
		List<TipoIdentificacaoPessoa> lista = new ArrayList<TipoIdentificacaoPessoa>();

		if (identificacao.equals("pessoaFisica")) {
			for (int i = 0; i < listaCompleta.size(); i++) {
				if (!listaCompleta.get(i).getValor().equals("CNPJ") && !listaCompleta.get(i).getValor().equals("Identificação Estrangeira")) {
					lista.add(listaCompleta.get(i));
				}
			}
		} else if (identificacao.equals("pessoaJuridica")) {
			for (int i = 0; i < listaCompleta.size(); i++) {
				if (!listaCompleta.get(i).getValor().equals("CPF") && !listaCompleta.get(i).getValor().equals("Passaporte")) {
					lista.add(listaCompleta.get(i));
				}
			}
		}
		return lista;
	}
}
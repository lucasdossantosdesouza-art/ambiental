package br.com.nexen.florestal.bo;

import br.com.nexen.florestal.model.*;

import java.io.Serializable;
import java.util.List;



public class ImovelBO implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public String podeEditar(Integer pkImovel) {
		Imovel imovel = Imovel.findByPrimaryKey(pkImovel);

		List<Empreendimento> empreendimentos = Empreendimento
				.findAllByImovel(imovel);
		for (Empreendimento empreendimento : empreendimentos) {
			List<Processo> processos = Processo
					.findByEmpreendimento(empreendimento);
			if (processos != null && !processos.isEmpty()) {
				for (Processo processo : processos) {
					if (processo.getDataFormacao() != null && !PendenciaProcesso.temPendencia(processo.getPkProcesso(),false, 0)) {
						return "O imóvel não possui processo(s) com pendência(s) aberta(s).";
					}
					List<Licenca> licencas = Licenca
							.findAllByProcesso(processo);
					if (licencas != null && !licencas.isEmpty()) {
						boolean licencaAtiva = false;
						for (Licenca licenca : licencas) {
							licencaAtiva = licencaAtiva
									|| licenca.getSituacao().equals(
									Licenca.Situacao.Emitida);
						}
						if (licencaAtiva) {
							return "O imóvel não pode ser alterado pois já possui uma licença ou informativo impresso. Para realizar alterações favor entrar em contato com o nosso suporte.";
						}
					}
				}
			}
		}
		return null;
	}
}

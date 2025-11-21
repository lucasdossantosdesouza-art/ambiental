package br.com.nexen.florestal.bo;

import java.io.Serializable;
import java.util.List;

import br.com.nexen.florestal.model.*;

public class EmpreendimentoBO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public String podeEditar(Integer pkEmpreendimento){
		Empreendimento empreendimento = Empreendimento.findByPrimaryKey(pkEmpreendimento);
		
		List<Processo> processos = Processo
				.findByEmpreendimento(empreendimento);
		if (processos != null && !processos.isEmpty()) {
			for (Processo processo : processos) {
				// O processo pode ser alterado sempre que houver uma
				// pendencia em aberto
				if (PendenciaProcesso.temPendencia(processo.getPkProcesso(),  SituacaoOficioPendencia.ENVIADO)) {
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
							return "O empreendimento não pode ser alterado pois já possui uma licença ou informativo impresso. Para realizar alterações favor entrar em contato com o nosso suporte.";
						}
					}
				}

			}
		}
		return null;
	}
	
}

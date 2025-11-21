package br.com.nexen.florestal.facade.load;

import java.util.List;

import br.com.nexen.florestal.model.*;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;

public class LoadEmpreendimento extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession()
				.getAttribute("FLORESTAL.PESSOA");
		Integer pkEmpreendimento = facadeContext.getRequest().getXOId();
		Empreendimento empreendimento = Empreendimento
				.findByPrimaryKey(pkEmpreendimento);
		if (pessoa != null) {
			PessoaEmpreendimento pessoaEmpreendimento = PessoaEmpreendimento
					.findByPessoaEmpreendimento(pessoa, empreendimento);
			if (pessoaEmpreendimento != null) {
				if (!pessoaEmpreendimento.getPapel().getNome()
						.equals(Papel.REQUERENTE)
						&& !pessoaEmpreendimento.getPapel().getNome()
								.equals(Papel.RESPONSAVEL_TECNICO)) {
					FacadeUtil
							.sendMessage(facadeContext,
									"Apenas o Requerente ou Responsável Técnico podem alterar um empreendimento.");
				}
			}
		}
		if (!pessoa.getTipo().equals(Pessoa.TECNICO)) {

			List<Processo> processos = Processo
					.findByEmpreendimento(empreendimento);
			if (processos != null && !processos.isEmpty()) {
				for (Processo processo : processos) {
					// O processo pode ser alterado sempre que houver uma
					// pendencia em aberto
					boolean temPendencia =  PendenciaProcesso.temPendencia(processo.getPkProcesso(), 0);
					if (!temPendencia) {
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
								FacadeUtil
										.sendMessage(
												facadeContext,
												"O empreendimento não pode ser alterado pois já possui uma licença ou informativo impresso. Para realizar alterações favor entrar em contato com ÓRGÃO AMBIENTAL.");
								return;
							}
						}
					}

				}
			}
		}
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		List<PessoaEmpreendimento> responsaveis = PessoaEmpreendimento
				.findByEmpreendimento(empreendimento.getPkEmpreendimento());
		session.put("listPessoaEmpreendimento", responsaveis);

		facadeContext.getRequest().setXDestiny(
				facadeContext.getRequest().getXDestiny() + "?ModId="
						+ facadeContext.getRequest().getXModId());
	}

}

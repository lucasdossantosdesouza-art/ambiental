package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeValidaRequerente extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		String cpf = facadeContext.getRequest().getParameter("cpf_requerente");
		String cnpj = facadeContext.getRequest().getParameter("cnpj_requerente");
		String passaporte = facadeContext.getRequest().getParameter("requerente_passaporte");
		String idEstrangeira = facadeContext.getRequest().getParameter("requerente_id");
		String requerente = facadeContext.getFields().get("requerente").toString();
		PessoaFisica pessoaFisica = null;
		PessoaJuridica pessoaJuridica = null;
		if ((cpf != null && !cpf.equals(""))
				|| (passaporte != null && !passaporte.equals(""))) {
			if (cpf != null && !cpf.equals("")) {
				pessoaFisica = PessoaFisica.findByIdentificacao(cpf);
			} else if (passaporte != null && !passaporte.equals("")) {
				pessoaFisica = PessoaFisica.findByIdentificacao(passaporte);
			}
			if (pessoaFisica != null) {
				if (pessoaFisica.getCpf() != null
						&& !pessoaFisica.getCpf().equals("")) {
					facadeContext.getRequest().setXDestiny("externo/RequisitarProcessos/combo-requerente.jsp?texto="
									+ pessoaFisica.getCpf()
									+ " - "
									+ pessoaFisica.getNome()
									+ "&fkPessoa="
									+ pessoaFisica.getPkPessoa()
									+ "&tipo=0&tipoIdentificacao=0&requerente="
									+ requerente);
				}
				if (pessoaFisica.getPassaporte() != null
						&& !pessoaFisica.getPassaporte().equals("")) {
					facadeContext.getRequest().setXDestiny("externo/RequisitarProcessos/combo-requerente.jsp?texto="
									+ pessoaFisica.getPassaporte()
									+ " - "
									+ pessoaFisica.getNome()
									+ "&fkPessoa="
									+ pessoaFisica.getPkPessoa()
									+ "&tipo=0&tipoIdentificacao=2&requerente="
									+ requerente);
				}

			} else {
				if (cpf != null && !cpf.equals("")) {
					throw new FacadeInfoException(
							"A Pessoa Física de CPF nº "
									+ cpf
									+ " não foi encontrada. "
									+ "Favor solicitar seu cadastro no site: www.imasul.ms.gov.br");
				}
				if (passaporte != null && !passaporte.equals("")) {
					throw new FacadeInfoException(
							"A Pessoa Física de PASSAPORTE nº "
									+ passaporte
									+ " não foi encontrada. "
									+ "Favor solicitar seu cadastro no site: www.imasul.ms.gov.br");
				}
			}

		} else if ((cnpj != null && !cnpj.equals(""))
				|| (idEstrangeira != null && !idEstrangeira.equals(""))) {
			if (cnpj != null && !cnpj.equals("")) {
				pessoaJuridica = PessoaJuridica.findByIdentificacao(cnpj);
			} else if (idEstrangeira != null && !idEstrangeira.equals("")) {
				pessoaJuridica = PessoaJuridica
						.findByIdentificacao(idEstrangeira);
			}
			if (pessoaJuridica != null) {
				if (pessoaJuridica.getCnpj() != null
						&& !pessoaJuridica.getCnpj().equals("")) {
					facadeContext.getRequest().setXDestiny("externo/RequisitarProcessos/combo-requerente.jsp?texto="
									+ pessoaJuridica.getCnpj()
									+ " - "
									+ pessoaJuridica.getRazaoSocial()
									+ "&fkPessoa="
									+ pessoaJuridica.getPkPessoa()
									+ "&tipo=1&tipoIdentificacao=1&requerente="
									+ requerente);
				}
				if (pessoaJuridica.getIdentificacaoEstrangeira() != null
						&& !pessoaJuridica.getIdentificacaoEstrangeira()
								.equals("")) {
					facadeContext.getRequest().setXDestiny("externo/RequisitarProcessos/combo-requerente.jsp?texto="
									+ pessoaJuridica
											.getIdentificacaoEstrangeira()
									+ " - "
									+ pessoaJuridica.getRazaoSocial()
									+ "&fkPessoa="
									+ pessoaJuridica.getPkPessoa()
									+ "&tipo=1&tipoIdentificacao=3&requerente="
									+ requerente);
				}
			} else {
				if (cnpj != null && !cnpj.equals("")) {
					throw new FacadeInfoException(
							"A Pessoa Jurídica de CNPJ nº "
									+ cnpj
									+ " não foi encontrada. "
									+ "Favor solicitar seu cadastro no site: www.imasul.ms.gov.br");
				}
				if (idEstrangeira != null && !idEstrangeira.equals("")) {
					throw new FacadeInfoException(
							"A Pessoa Jurídica de ID ESTRANGEIRA nº "
									+ idEstrangeira
									+ " não foi encontrada. "
									+ "Favor solicitar seu cadastro no site: www.imasul.ms.gov.br");
				}
			}
		}
	}
}
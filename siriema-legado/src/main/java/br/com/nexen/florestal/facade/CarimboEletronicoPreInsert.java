package br.com.nexen.florestal.facade;

import java.util.Date;
import java.util.List;

import br.com.nexen.florestal.model.DocumentoProducao;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class CarimboEletronicoPreInsert extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext

	) throws FacadeInfoException, FacadeException, FacadeWarnException {

		/**
		 * Facade que valida o RAF e procura os documentos de produção e
		 * reposição do remetente e destinatario
		 * 
		 */

		String remetenteTipoIdentificador = "";
		String destinatarioTipoIdentificador = "";
		String remeteteCPFCNPJ;
		String destinatarioCPFCNPJ;
		Pessoa remetente = null;
		Pessoa destinatario = null;

		// Se essa condição é satisfeita, o usuário é um remetente

		if (facadeContext.getFields().get("remetenteCPFCNPJ") == null) {

			// verifica qual tipo de documento foi informado

			Object remetenteCPF = facadeContext.getFields().get("remetenteCPF");

			if (remetenteCPF != null
					&& !remetenteCPF.toString().equalsIgnoreCase("")) {

				remetente = Pessoa.getPessoaByIdentificacao(remetenteCPF.toString());
				remetenteTipoIdentificador = "CPF";
				remeteteCPFCNPJ = remetenteCPF.toString();
			} else {

				Object remetenteCNPJ = facadeContext.getFields().get(
						"remetenteCNPJ");

				remetente = Pessoa.getPessoaByIdentificacao(remetenteCNPJ.toString());
				remetenteTipoIdentificador = "CNPJ";
				remeteteCPFCNPJ = remetenteCNPJ.toString();
			}
		} else {

			Object remetenteCPFCNPJ = facadeContext.getFields().get(
					"remetenteCPFCNPJ");

			remetente = Pessoa.getPessoaByIdentificacao(remetenteCPFCNPJ.toString());
			remeteteCPFCNPJ = remetenteCPFCNPJ.toString();
			if (remetente instanceof PessoaFisica) {
				remetenteTipoIdentificador = "CPF";
			} else {
				remetenteTipoIdentificador = "CNPJ";

			}
		}
		if (remetente == null) {
			throw new FacadeInfoException(
					"Não foi possivel encontrar um remetente com o "
							+ remetenteTipoIdentificador + " número "
							+ remeteteCPFCNPJ + ".");
		}

		if (facadeContext.getFields().get("destinatarioCPF") != null
				&& !facadeContext.getFields().get("destinatarioCPF").toString()
						.equalsIgnoreCase("")) {
			destinatario = Pessoa.getPessoaByIdentificacao(facadeContext.getFields()
					.get("destinatarioCPF").toString());
			destinatarioTipoIdentificador = "CPF";
			destinatarioCPFCNPJ = facadeContext.getFields().get(
					"destinatarioCPF").toString();
		} else {
			destinatario = Pessoa.getPessoaByIdentificacao(facadeContext.getFields()
					.get("destinatarioCNPJ").toString());
			destinatarioTipoIdentificador = "CNPJ";
			destinatarioCPFCNPJ = facadeContext.getFields().get(
					"destinatarioCNPJ").toString();
		}

		if (destinatario == null) {
			throw new FacadeInfoException(
					"Não foi possivel encontrar um destinatário com o "
							+ destinatarioTipoIdentificador + " número "
							+ destinatarioCPFCNPJ + ".");
		}

		if (!validaEntidade(remetente)) {
			throw new FacadeInfoException(
					"O CAF do REMETENTE encontra-se em situação irregular."
							+ " Favor completar seu cadastro no AMBIENTAL para emitir o seu DOF-MS.");
		}

		if (!validaEntidade(destinatario)) {
			throw new FacadeInfoException(
					"O CAF do DESTINATÁRIO encontra-se em situação irregular."
							+ " Favor completar seu cadastro no AMBIENTAL para emitir o seu DOF-MS");
		}

		if(remetente.getStatus().equals(Pessoa.SUSPENSA)){
			throw new FacadeInfoException("O Remetente encontra-se suspenso.");
		}
		
		if(destinatario.getStatus().equals(Pessoa.SUSPENSA)){
			throw new FacadeInfoException("O Destinatário encontra-se suspenso.");
		}
		
		List<DocumentoProducao> documentosProducao = DocumentoProducao.findByEntidade(remetente);
		
		facadeContext.getRequest().getHttpRequest().setAttribute("remetenteDoc", remeteteCPFCNPJ);
		facadeContext.getRequest().getHttpRequest().setAttribute("remetenteDocTipo", remetenteTipoIdentificador);
		facadeContext.getRequest().getHttpRequest().setAttribute("fkRemetente", remetente.getPkPessoa());
		facadeContext.getRequest().getHttpRequest().setAttribute("destinatarioDoc", destinatarioCPFCNPJ);
		facadeContext.getRequest().getHttpRequest().setAttribute("destinatarioDocTipo", destinatarioTipoIdentificador);
		facadeContext.getRequest().getHttpRequest().setAttribute("fkDestinatario", destinatario.getPkPessoa());
		facadeContext.getRequest().getHttpRequest().setAttribute("ModId", facadeContext.getRequest().getXModId());
		facadeContext.getRequest().getHttpRequest().setAttribute("remetente", remetente);
		facadeContext.getRequest().getHttpRequest().setAttribute("destinatario", destinatario);
		facadeContext.getRequest().getHttpRequest().setAttribute("documentosProducao", documentosProducao);
		
//		facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
	}

	/**
	 * Valida o RAF de uma entidade, em relacao a sua data de validade
	 * 
	 * @param entidade
	 *            Entidade
	 * @throws FacadeInfoException
	 */

	private boolean validaEntidade(Pessoa entidade) throws FacadeException {

		if (entidade != null && entidade.getCaf()!=null) {
			if (entidade.getCaf().getDataValidade() == null) {
				return false;
			} else {
				Date dataAtual = new Date();

				Date dataValidade = entidade.getCaf().getDataValidade();
				if (dataAtual.after(dataValidade)) {
					return false;
				} else {
					return true;
				}

			}
		}
		return false;
	}

}

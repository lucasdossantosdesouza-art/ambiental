package br.com.nexen.florestal.facade.insert;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;

import br.com.nexen.florestal.model.CTEDocumento;
import br.com.nexen.florestal.model.CTEDocumentoRequisitado;
import br.com.nexen.florestal.model.Cte;
import br.com.nexen.florestal.model.Documento;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.DateUtil;
import br.com.nexen.xfweb.util.XContext;

public class FacadeSolicitaCTE extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Cte cte = new Cte();

	/**
	 * Verifica se a pessoa já possui CTE.
	 */
	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException,
			FacadeWarnException {

		XContext.logger.debug("Entrou no beforeExecute ... ");
//		Integer fkPessoa = new Integer(facadeContext.getFields().get("fkPessoa").toString());

//		Cte cte = (Cte)
		//Criteria criteriaCte = new Criteria();
		//criteriaCte.addEqualTo("fkPessoa", fkPessoa);

		if (cte != null) {
			XContext.logger.debug("Você já possui um número de CTE!");
			throw new FacadeWarnException("Você já possui um número de CTE!");
		}
		XContext.logger.debug("Saiu do beforeExecute ... ");
	}

	/**
	 * Atualiza o endereço, o porte e as atividades da pessoa, o numero do CTF,
	 * atribui a data de registro do CTE como a data atual, o status como
	 * PENDENTE, se a é participante do Simples Nacional (no caso de empresa), e
	 * seta a pessoa solicitante.
	 */
	public void execute(XFacadeContext facadeContext
			)
			throws FacadeWarnException, FacadeErrorException, FacadeException {

		XContext.logger.debug("Entrou no execute ... ");
		Pessoa pessoa = Pessoa.findPessoaByPrimaryKey(new Integer(facadeContext.getFields().get(
				"fkPessoa").toString()));
		Cte cte = new Cte();

		String numeroCpfCnpj = facadeContext.getFields().get("numeroCpfCnpj").toString();
		XContext.logger.debug("Numero do CPF/CNPJ: " + numeroCpfCnpj);
		try {
			SimpleDateFormat dfDate = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			Date dataRegistro = dfDate.parse(DateUtil.getCurrentDateTime());
			cte.setDataRegistro(dataRegistro);
			XContext.logger.debug("Data: " + dfDate.format(dataRegistro));

			// Seta o status do CTE como Pendente
			cte.setStatus(new Integer(Cte.PENDENTE));
			XContext.logger.debug("Status: " + new Integer(Cte.PENDENTE));

			// Associa o CTE à pessoa
			cte.setPessoa(pessoa);

			facadeContext.getEntityManager().persist(cte);
			facadeContext.getEntityManager().flush();

			if (pessoa.getTipo().intValue() == Pessoa.JURIDICA) {
//				PessoaJuridica pessoaJuridica = PessoaJuridica.findByPrimaryKey(pessoa.getPkPessoa(), broker);
				PessoaJuridica pessoaJuridica = (PessoaJuridica) PessoaJuridica.findByPrimaryKey(pessoa.getPkPessoa());

				// Seta o valor de Simples Nacional
				if (facadeContext.getFields().get("simplesNacional") != null
						&& !"".equals(facadeContext.getFields().get("simplesNacional").toString())) {
					pessoaJuridica.setSimplesNacional(new Integer(facadeContext.getFields().get(
							"simplesNacional").toString()));
				}
				facadeContext.getEntityManager().persist(pessoaJuridica);
			}

			// Atualiza os dados da pessoa através do WebService
			XContext.logger.debug("Vai atualizar os dados no IBAMA... ");
//			XWebServiceIBAMAUtil.atualizaDados(numeroCpfCnpj, facadeContext.getEntityManager());
			facadeContext.getRequest().getSession(true).setAttribute("cte", cte);
			XContext.logger.debug("Atualizou os dados com o IBAMA...");
			this.cte = cte;
			facadeContext.getRequest().setXDestiny("externo/CTE/SolicitacaoDone.jsp");
		} catch (ParseException ex) {
			throw new FacadeErrorException(
					"Erro de formatação na data de registro do CTE!"
							+ "\nProcure o administrador do sistema.");
		} catch (Exception ex) {
			throw new FacadeException("Não foi possível conectar com o IBAMA");
		}
		XContext.logger.debug("Saiu do execute ... ");
	} 

	/**
	 * Cria uma lista com os documentos exigidos como PENDENTE para posterior
	 * verificação
	 */
	public void afterExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException,
			FacadeWarnException {

		XContext.logger.debug("Entrou no afterExecute ... ");
		Cte cte = this.cte;

		/**
		 * Gerando os documentos requisitados pelo CTE como PENDENTES
		 */
		Iterator<CTEDocumentoRequisitado> iDocumentosRequisitados = CTEDocumentoRequisitado.findAll();
		while (iDocumentosRequisitados.hasNext()) {
			CTEDocumentoRequisitado documentoRequisitado = (CTEDocumentoRequisitado) iDocumentosRequisitados
					.next();
			if ((cte.getPessoa().getTipo().equals(Pessoa.FISICA) && documentoRequisitado
					.getDocumento().getRequeridoPF().equals(Documento.SIM))
					|| (cte.getPessoa().getTipo().equals(Pessoa.JURIDICA) && documentoRequisitado
							.getDocumento().getRequeridoPJ().equals(
									Documento.SIM))) {
				CTEDocumento documento = new CTEDocumento();
				documento.setCte(cte);
				documento.setDocumento(documentoRequisitado.getDocumento());
				documento.setStatus(CTEDocumento.PENDENTE);
				facadeContext.getEntityManager().persist(documento);
			}
		}

		XContext.logger.debug("Saiu do afterExecute ... ");
	}
}

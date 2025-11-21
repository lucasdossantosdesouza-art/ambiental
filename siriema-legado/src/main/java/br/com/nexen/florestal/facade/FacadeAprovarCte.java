package br.com.nexen.florestal.facade;

import java.util.Calendar;
import java.util.Date;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.florestal.model.PagamentoCTE;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.util.AutenticacaoUtil;
import br.com.nexen.florestal.util.CalendarioUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeAprovarCte extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// private static final Logger logger =
	// Logger.getLogger(FacadeAprovarCte.class);

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeWarnException,
			FacadeErrorException, FacadeException {

		/**
		 * Aprova o CTE - Atualiza o status do CTE para Ativo.
		 */
		Date dataRegistro = new Date();

		Integer pkCte = new Integer(facadeContext.getFields().get("pkCte").toString());
		Cte cte = Cte.findByPrimaryKey(pkCte);
		cte = facadeContext.getEntityManager().merge(cte);
		cte.setStatus(new Integer(Cte.ATIVO));
		cte.setDataUltimaRevalidacao(dataRegistro);
		Date date = Cte.getDataRevalidacao(cte.getDataRegistro());
		cte.setDataValidade(date);
		facadeContext.getRequest().getSession().setAttribute("cte", cte);

		try {
			cte.setCodigoSeguranca(AutenticacaoUtil.gerarCodigoSeguranca());
		} catch (Exception ex) {
			throw new FacadeException("Não foi possível gerar código de segurança, tente novamente.", ex);
		}

		Pessoa pessoa = Pessoa.findPessoaByPrimaryKey(cte.getPessoa().getPkPessoa());
		// Caf caf = pessoa.getCaf();
		// if (caf != null) {
		// pessoa.setNumeroIMASUL(caf.getNumero());
		// } else {
		// pessoa.setNumeroIMASUL(Caf.getNextCAF());
		// }
		pessoa = facadeContext.getEntityManager().merge(pessoa);

	}

	/**
	 * Cria o primeiro pagamento, caso haja, e envia um e-mail para o usuario
	 * avisando qual o seu numerÓRGÃO AMBIENTAL
	 */
	@Override
	public void afterExecute(XFacadeContext facadeContext) throws FacadeWarnException,
			FacadeInfoException, FacadeErrorException {

		Cte cte = (Cte) facadeContext.getRequest().getSession().getAttribute("cte");

		/**
		 * Gerando o primeiro pagamento
		 */
		Pessoa pessoa = cte.getPessoa();
		Date dataAtual = new Date();
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(dataAtual);
		int ano = calendar.get(Calendar.YEAR);
		int trimestre = CalendarioUtil.getTrimestreMes(calendar.get(Calendar.MONTH));

		if (pessoa.getTipo().equals(Pessoa.FISICA)) {
			PagamentoCTE pagamentoCTE = new PagamentoCTE(cte, ano, trimestre);
			if (pagamentoCTE.verificaNaoCadastramento()) {
				facadeContext.getEntityManager().persist(pagamentoCTE);
			}
		} else if (pessoa.getTipo().equals(Pessoa.JURIDICA)) {
			PagamentoCTE pagamentoCTE = new PagamentoCTE(cte, ano, trimestre);
			facadeContext.getEntityManager().persist(pagamentoCTE);
		}

		// /**
		// * Envia e-mail para o usuário
		// */
		// try {
		// XSendMail mail = new XSendMail();
		// // Variáveis do template
		// String template =
		// XContext.VariableModule.getVariableByName("FLORESTAL.TEMPLATE.CTE");
		// // recuperando JSP que será utilizado no template do email
		// String messageTemplate;
		//
		// messageTemplate = XMail.generateTemplate(template, XMail.FILE);
		//
		// Map<String, Object> map = new HashMap<String, Object>();
		//
		// map.put("PESSOA.NAME", cte.getPessoa().getNomePessoa());
		//
		// map.put("SERVER.HOST",
		// XContext.VariableModule.getVariableByName("SERVER.HOST"));
		// map.put("CTE.NUMERO", cte.getPessoa().getNumeroIMASUL());
		// map.put("CTE.DATAREGISTRO", cte.getDataRegistro());
		// map.put("CTE.DATAVALIDADE", cte.getDataValidade());
		// // Prepara o texto e template do e-mail
		// String messageBody = XMail.transformMailTemplate(messageTemplate,
		// map);
		//
		// mail.addEmail(cte.getPessoa().getEmail());
		// mail.setSubject("SEMA - Número do CTE no Sistema Florestal");
		// mail.setMessage(messageBody);
		// mail.send(); // dispara o e-mail
		// } catch (XMailException ex) {
		// throw new FacadeErrorException(ex.getMessage());
		// } catch (HTTPException e) {
		// logger.error(
		// "Ocorreu um erro na requisição da página de template. Código da requisição: "
		// + e.getHttpErrorCode(), e);
		// FacadeUtil
		// .sendMessage(facadeContext,
		// "Não foi possível enviar o e-mail de aprovação do CTE. Favor contactar o administrador do sistema.");
		// }

	}
}

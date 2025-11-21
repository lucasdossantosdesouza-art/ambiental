package br.com.nexen.florestal.facade.insert;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Estado;
import br.com.nexen.florestal.model.Municipio;
import br.com.nexen.florestal.model.NaturezaJuridica;
import br.com.nexen.florestal.model.Pais;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.florestal.model.PessoaRamoAtividade;
import br.com.nexen.florestal.model.RamoAtividade;
import br.com.nexen.florestal.model.RelacaoPessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.exception.HTTPException;
import br.com.nexen.xfweb.exception.XMailException;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.mail.XSendMail;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.DateUtil;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.XContext;

public class FacadeInsertPessoaJuridica extends FacadeInsertUser {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger
			.getLogger(FacadeInsertPessoaJuridica.class);

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		/***********************************************************************
		 * VERIFICA, CASO A PESSOA TENHA ESCOLHIDO EMPRESA NACIONAL, SE O PAÍS
		 * ESCOLHIDO FOI BRASIL
		 **********************************************************************/

		facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);

		if ((facadeContext.getFields().get("cnpj") != null)
				&& (!facadeContext.getFields().get("cnpj").equals(""))) {
			if (!facadeContext.getFields().get("nacionalidade").toString()
					.equalsIgnoreCase("BRASILEIRA")) {
				throw new FacadeWarnException(
						"Caso escolha Empresa Nacional, a nacionalidade escolhida deve ser BRASILEIRA.");
			}
		}

		/** VERIFICA SE O CPF DE UM REPRESENTANTE LEGAL É IGUAL AO CPF DO OUTRO* */

		Integer fkRepresentanteLegal;
		Integer fkRepresentanteLegal2;
		// Integer fkProcurador;

		if ((facadeContext.getFields().get("representanteLegal.pkPessoa") != null)
				&& (!facadeContext.getFields().get(
						"representanteLegal.pkPessoa").equals(""))
				&& (facadeContext.getFields().get(
						"representanteLegal2.pkPessoa") != null)
				&& (!facadeContext.getFields().get(
						"representanteLegal2.pkPessoa").equals(""))) {

			fkRepresentanteLegal = new Integer(facadeContext.getFields().get(
					"representanteLegal.pkPessoa").toString());
			fkRepresentanteLegal2 = new Integer(facadeContext.getFields().get(
					"representanteLegal2.pkPessoa").toString());

			if ((PessoaFisica.findByPrimaryKey(fkRepresentanteLegal).getCpf() != null)
					&& (PessoaFisica.findByPrimaryKey(fkRepresentanteLegal2)
							.getCpf() != null)) {
				if (PessoaFisica.findByPrimaryKey(fkRepresentanteLegal)
						.getCpf().equals(
								PessoaFisica.findByPrimaryKey(
										fkRepresentanteLegal2).getCpf())) {
					throw new FacadeWarnException(
							"Não é possível cadastrar o mesmo Representante Legal para uma empresa.");
				}
			} else if ((PessoaFisica.findByPrimaryKey(fkRepresentanteLegal)
					.getPassaporte() != null)
					&& (PessoaFisica.findByPrimaryKey(fkRepresentanteLegal2)
							.getPassaporte() != null)) {
				if (PessoaFisica.findByPrimaryKey(fkRepresentanteLegal)
						.getPassaporte().equals(
								PessoaFisica.findByPrimaryKey(
										fkRepresentanteLegal2).getPassaporte())) {
					throw new FacadeWarnException(
							"Não é possível cadastrar o mesmo Representante Legal para uma empresa.");
				}
			}
		}

		/** VALIDA A DATA INICIO ATIVIDADE* */
		try {
			if (facadeContext.getFields().containsKey("dataInicioAtividade")
					&& !facadeContext.getFields().get("dataInicioAtividade").toString()
							.equalsIgnoreCase("")) {
				SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				Date dataInicioAtividade = dateFormat.parse(facadeContext
						.getFields().get("dataInicioAtividade").toString());
				if (dataInicioAtividade.after(dateFormat.parse(DateUtil
						.getCurrentDateTime()))) {
					throw new FacadeWarnException(
							"A Data Inicio Atividade informada não é válida.");
				}
			}
		} catch (NumberFormatException e) {
			logger.error("Ocorreu um erro no periodo informado.", e);
			throw new FacadeInfoException("O período informado não é válido.");
		} catch (ParseException e) {
			logger.error("Ocorreu um erro no parsing do periodo.", e);
			throw new FacadeInfoException("O período informado não é válido.");
		}

		PessoaJuridica pessoaJuridica = null;
		if (facadeContext.getFields().containsKey("cnpj")) {
			pessoaJuridica = PessoaJuridica.findByIdentificacao(facadeContext
					.getFields().get("cnpj").toString());

			if (pessoaJuridica != null) {
				throw new FacadeInfoException(
						"O CNPJ informado já está cadastrado.");
			}
		} else if (facadeContext.getFields().containsKey(
				"identificacaoEstrangeira")) {
			StringBuilder qryPJ = new StringBuilder();
			qryPJ.append("select obj from PessoaJuridica obj ");
			qryPJ
					.append("where obj.identificacaoEstrangeira = :identificacaoEstrangeira ");
			qryPJ
					.append("and obj.tipoIdentificacaoEstrangeira = :tipoIdentificacaoEstrangeira ");
			Map<String, Object> parametros = new HashMap<String, Object>();
			parametros.put("identificacaoEstrangeira", facadeContext
					.getFields().get("identificacaoEstrangeira").toString());
			parametros
					.put("tipoIdentificacaoEstrangeira", facadeContext
							.getFields().get("tipoIdentificacaoEstrangeira")
							.toString());

			pessoaJuridica = (PessoaJuridica) QueryUtil.getSingleResult(qryPJ
					.toString(), parametros);

			if (pessoaJuridica != null) {
				throw new FacadeInfoException(
						"A Identificacao Estrangeira informada já está cadastrado.");
			}
		} else {
			throw new FacadeInfoException(
					"É necessário informar o CNPJ ou Identificação Estrangeira da pessoa.");
		}

		String[] ramos = facadeContext.getRequest().getParameterValues(
				"ramoAtividade");

		if (ramos == null || "".equals(ramos)) {
			throw new FacadeInfoException(
					"Informe pelo menos um Ramo de Atividade.");
		}

		pessoaJuridica = new PessoaJuridica();

		if (facadeContext.getFields().containsKey("razaoSocial")
				&& !facadeContext.getFields().get("razaoSocial").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setRazaoSocial(facadeContext.getFields().get(
					"razaoSocial").toString());
		}

		if (facadeContext.getFields().containsKey("nomeFantasia")
				&& !facadeContext.getFields().get("nomeFantasia").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setNomeFantasia(facadeContext.getFields().get(
					"nomeFantasia").toString());
		}

		if (facadeContext.getFields().containsKey("cnpj")
				&& !facadeContext.getFields().get("cnpj").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setCnpj(facadeContext.getFields().get("cnpj")
					.toString());
		}

		if (facadeContext.getFields().containsKey("inscricaoEstadual")
				&& !facadeContext.getFields().get("inscricaoEstadual")
						.toString().equalsIgnoreCase("")) {
			pessoaJuridica.setInscricaoEstadual(facadeContext.getFields().get(
					"inscricaoEstadual").toString());
		}

		if (facadeContext.getFields().containsKey("ufInscricaoEstadual")
				&& !facadeContext.getFields().get("ufInscricaoEstadual")
						.toString().equalsIgnoreCase("")) {
			pessoaJuridica.setUfInscricaoEstadual(Estado.findByUF(facadeContext
					.getFields().get("ufInscricaoEstadual").toString()));
		}

		if (facadeContext.getFields().containsKey("inscricaoMunicipal")
				&& !facadeContext.getFields().get("inscricaoMunicipal")
						.toString().equalsIgnoreCase("")) {
			pessoaJuridica.setInscricaoMunicipal(facadeContext.getFields().get(
					"inscricaoMunicipal").toString());
		}

		if (facadeContext.getFields().containsKey(
				"naturezaJuridica.pkNaturezaJuridica")
				&& !facadeContext.getFields().get(
						"naturezaJuridica.pkNaturezaJuridica").toString()
						.equalsIgnoreCase("")) {
			NaturezaJuridica naturezaJuridica = NaturezaJuridica
					.findByPrimaryKey(new Integer(facadeContext.getFields()
							.get("naturezaJuridica.pkNaturezaJuridica")
							.toString()));
			naturezaJuridica = facadeContext.getEntityManager().merge(
					naturezaJuridica);
			pessoaJuridica.setNaturezaJuridica(naturezaJuridica);
		}

		if (facadeContext.getFields().containsKey("nacionalidade")
				&& !facadeContext.getFields().get("nacionalidade").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setNacionalidade(facadeContext.getFields().get(
					"nacionalidade").toString());
		}

		if (facadeContext.getFields().containsKey("identificacaoEstrangeira")
				&& !facadeContext.getFields().get("identificacaoEstrangeira")
						.toString().equalsIgnoreCase("")) {
			pessoaJuridica.setIdentificacaoEstrangeira(facadeContext
					.getFields().get("identificacaoEstrangeira").toString());
		}

		if (facadeContext.getFields().containsKey(
				"tipoIdentificacaoEstrangeira")
				&& !facadeContext.getFields().get(
						"tipoIdentificacaoEstrangeira").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica
					.setTipoIdentificacaoEstrangeira(facadeContext.getFields()
							.get("tipoIdentificacaoEstrangeira").toString());
		}

		if (facadeContext.getFields().containsKey("telefone")
				&& !facadeContext.getFields().get("telefone").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setTelefone(facadeContext.getFields()
					.get("telefone").toString());
		}

		if (facadeContext.getFields().containsKey("telefoneAlternativo1")
				&& !facadeContext.getFields().get("telefoneAlternativo1")
						.toString().equalsIgnoreCase("")) {
			pessoaJuridica.setTelefoneAlternativo1(facadeContext.getFields()
					.get("telefoneAlternativo1").toString());
		}

		if (facadeContext.getFields().containsKey("telefoneAlternativo2")
				&& !facadeContext.getFields().get("telefoneAlternativo2")
						.toString().equalsIgnoreCase("")) {
			pessoaJuridica.setTelefoneAlternativo2(facadeContext.getFields()
					.get("telefoneAlternativo2").toString());
		}

		if (facadeContext.getFields().containsKey("email")
				&& !facadeContext.getFields().get("email").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setEmail(facadeContext.getFields().get("email")
					.toString());
		}

		if (facadeContext.getFields().containsKey("emailAlternativo")
				&& !facadeContext.getFields().get("emailAlternativo")
						.toString().equalsIgnoreCase("")) {
			pessoaJuridica.setEmailAlternativo(facadeContext.getFields().get(
					"emailAlternativo").toString());
		}

		if (facadeContext.getFields().containsKey("fax")
				&& !facadeContext.getFields().get("fax").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setFax(facadeContext.getFields().get("fax")
					.toString());
		}

		if (facadeContext.getFields().containsKey("faxAlternativo")
				&& !facadeContext.getFields().get("faxAlternativo").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setFaxAlternativo(facadeContext.getFields().get(
					"faxAlternativo").toString());
		}

		if (facadeContext.getFields().containsKey("dataInicioAtividade")
				&& !facadeContext.getFields().get("dataInicioAtividade")
						.toString().equalsIgnoreCase("")) {
			try {
				pessoaJuridica.setDataInicioAtividade(new SimpleDateFormat(
						"dd/MM/yyyy").parse(facadeContext.getFields().get(
						"dataInicioAtividade").toString()));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}

		if (facadeContext.getFields().containsKey("complemento")
				&& !facadeContext.getFields().get("complemento").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setComplemento(facadeContext.getFields().get(
					"complemento").toString());
		}

		if (facadeContext.getFields().containsKey("endereco")
				&& !facadeContext.getFields().get("endereco").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setEndereco(facadeContext.getFields().get("endereco")
					.toString());
		}

		/**
		 * Seta os valores de pais/estado/municipio.
		 */
		Integer fkPais = new Integer(facadeContext.getFields().get(
				"pais.pkPais").toString());

		if (facadeContext.getFields().containsKey("pais.pkPais")
				&& !facadeContext.getFields().get("pais.pkPais").toString()
						.equalsIgnoreCase("")) {
			Pais pais = Pais.findByPrimaryKey(fkPais);
			pais = facadeContext.getEntityManager().merge(pais);
			pessoaJuridica.setPais(pais);

			if (Pais.findByPrimaryKey(fkPais).getNome().toUpperCase().equals(
					"BRASIL")) {
				if (facadeContext.getFields().containsKey("estado.pkEstado")
						&& !facadeContext.getFields().get("estado.pkEstado")
								.toString().equalsIgnoreCase("")) {
					Estado estado = Estado.findByPrimaryKey(new Integer(
							facadeContext.getFields().get("estado.pkEstado")
									.toString()));
					estado = facadeContext.getEntityManager().merge(estado);
					pessoaJuridica.setEstado(estado);
				}

				if (facadeContext.getFields().containsKey(
						"municipio.pkMunicipio")
						&& !facadeContext.getFields().get(
								"municipio.pkMunicipio").toString()
								.equalsIgnoreCase("")) {
					Municipio municipio = Municipio
							.findByPrimaryKey(new Integer(facadeContext
									.getFields().get("municipio.pkMunicipio")
									.toString()));
					municipio = facadeContext.getEntityManager().merge(
							municipio);
					pessoaJuridica.setMunicipio(municipio);
				}
			} else {
				if (facadeContext.getFields().containsKey("provincia")
						&& !facadeContext.getFields().get("provincia")
								.toString().equalsIgnoreCase("")) {
					pessoaJuridica.setProvincia(facadeContext.getFields().get(
							"provincia").toString());
				}

				if (facadeContext.getFields().containsKey("cidade")
						&& !facadeContext.getFields().get("cidade").toString()
								.equalsIgnoreCase("")) {
					pessoaJuridica.setCidade(facadeContext.getFields().get(
							"cidade").toString());
				}
			}

		}

		if (facadeContext.getFields().containsKey("cep")
				&& !facadeContext.getFields().get("cep").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setCep(facadeContext.getFields().get("cep")
					.toString());
		}

		if (facadeContext.getFields().containsKey("status")
				&& !facadeContext.getFields().get("status").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setStatus(new Integer(facadeContext.getFields().get(
					"status").toString()));
		}

		if (facadeContext.getFields().containsKey("tipo")
				&& !facadeContext.getFields().get("tipo").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setTipo(new Integer(facadeContext.getFields().get(
					"tipo").toString()));
		}

		pessoaJuridica.setDataCadastro(new Date());

		facadeContext.getEntityManager().persist(pessoaJuridica);
		facadeContext.getEntityManager().flush();
		pessoaJuridica.setPkPessoa(pessoaJuridica.getPkPessoa());
		facadeContext.setAttribute("pessoa", pessoaJuridica);

		facadeContext.getRequest().setXOId(pessoaJuridica.getPkPessoa());

		if (facadeContext.getFields()
				.containsKey("representanteLegal.pkPessoa")
				&& !facadeContext.getFields()
						.get("representanteLegal.pkPessoa").toString()
						.equalsIgnoreCase("")) {
			RelacaoPessoa relacao = new RelacaoPessoa();
			relacao.setRepresentado(pessoaJuridica);
			Pessoa representante = Pessoa.findPessoaByPrimaryKey(new Integer(
					facadeContext.getFields()
							.get("representanteLegal.pkPessoa").toString()));
			representante = facadeContext.getEntityManager().merge(
					representante);
			relacao.setRepresentante(representante);
			relacao.setTipoRelacao(new Integer(
					RelacaoPessoa.REPRESENTANTE_LEGAL));
			facadeContext.getEntityManager().persist(relacao);
		} 

		if (facadeContext.getFields().containsKey(
				"representanteLegal2.pkPessoa")
				&& !facadeContext.getFields().get(
						"representanteLegal2.pkPessoa").toString()
						.equalsIgnoreCase("")) {
			RelacaoPessoa relacao2 = new RelacaoPessoa();
			relacao2.setRepresentado(pessoaJuridica);
			Pessoa representante2 = Pessoa.findPessoaByPrimaryKey(new Integer(
					facadeContext.getFields().get(
							"representanteLegal2.pkPessoa").toString()));
			representante2 = facadeContext.getEntityManager().merge(
					representante2);

			relacao2.setRepresentante(representante2);
			relacao2.setTipoRelacao(new Integer(
					RelacaoPessoa.REPRESENTANTE_LEGAL));
			facadeContext.getEntityManager().persist(relacao2);
		}

		/**
		 * Envia e-mail para a grf
		 */
		try {
			XSendMail mail = new XSendMail();
			// Variáveis do template
			String template = facadeContext.getRequest().getContextPath()
					+ "/"
					+ XContext.VariableModule
							.getVariableByName("FLORESTAL.TEMPLATE.GRF");
			// recuperando JSP que será utilizado no template do email
			String messageTemplate = XMail.generateTemplate(template,
					XMail.FILE);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("PESSOA.NAME", pessoaJuridica.getRazaoSocial());
			map.put("SERVER.HOST", XContext.VariableModule
					.getVariableByName("SERVER.HOST"));
			map.put("PESSOA.ID", pessoaJuridica.getCnpjIdEstrangeira());
			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,
					map);

			mail.addEmail(XContext.VariableModule
					.getVariableByName("FLORESTAL.EMAIL.GRF"));
			mail.setSubject("ÓRGÃO AMBIENTAL - Novo Cadastro no Sistema Florestal");
			mail.setMessage(messageBody);
			mail.send(); // dispara o e-mail

		} catch (XMailException ex) {
			if (facadeContext.getRequest().getXOrigin().contains("/main/")) {
				/** Se for cadastro externo * */
				facadeContext.getRequest().setXDestiny(
						"main/pessoafisica/doneEmail.jsp");
			} else {
				FacadeUtil
						.sendMessage(
								facadeContext,
								"Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio "
										+ "da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha.");
			}
			logger.error("ERRO" + ex.getMessage(), ex);

		} catch (HTTPException e) {
			if (facadeContext.getRequest().getXOrigin().contains("/main/")) {
				/** Se for cadastro externo * */
				facadeContext.getRequest().setXDestiny(
						"main/pessoafisica/doneEmail.jsp");
			} else {
				FacadeUtil
						.sendMessage(
								facadeContext,
								"Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio "
										+ "da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha.");
			}
			logger.error("ERRO" + e.getMessage(), e);

		}

		/** ESTABELECE O RELACIONAMENTO ENTRE PESSOA E RAMO DE ATIVIDADE * */

		if (ramos != null) {
			for (int i = 0; i < ramos.length; i++) {
				Integer fkRamoAtividade = new Integer(ramos[i]);
				PessoaRamoAtividade pessoaRamoAtividade = new PessoaRamoAtividade();
				pessoaRamoAtividade.setPessoa(pessoaJuridica);
				RamoAtividade ramoAtividade = RamoAtividade
						.findByPrimaryKey(fkRamoAtividade);
				ramoAtividade = facadeContext.getEntityManager().merge(
						ramoAtividade);
				pessoaRamoAtividade.setRamoAtividade(ramoAtividade);
				facadeContext.getEntityManager().persist(pessoaRamoAtividade);
			}
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * br.com.nexen.florestal.facade.FacadeInsertUser#afterExecute(br.com.nexen
	 * .xfweb.facade.XFacadeContext)
	 */
	@Override
	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		super.afterExecute(facadeContext);
		facadeContext.getRequest().setRedirectType(XRequest.DISPATCH);
		facadeContext.getRequest().getHttpRequest().setAttribute("login",
				facadeContext.getAttribute("login"));
		facadeContext.getRequest().getHttpRequest().setAttribute("senha",
				facadeContext.getAttribute("senha"));
	}
}

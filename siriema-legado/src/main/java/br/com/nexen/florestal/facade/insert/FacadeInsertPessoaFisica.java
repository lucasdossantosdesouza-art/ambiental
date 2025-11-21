package br.com.nexen.florestal.facade.insert;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.ConselhoProfissional;
import br.com.nexen.florestal.model.Estado;
import br.com.nexen.florestal.model.Municipio;
import br.com.nexen.florestal.model.Pais;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaRamoAtividade;
import br.com.nexen.florestal.model.RamoAtividade;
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
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.XContext;

public class FacadeInsertPessoaFisica extends FacadeInsertUser {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger( FacadeInsertPessoaFisica.class );

	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		/** VERIFICA SE O CPF/PASSAPORTE JÁ ESTÁ CADASTRADO NO SISTEMA * */
		PessoaFisica pessoaFisica = null;
		SimpleDateFormat dateFormat = new SimpleDateFormat( "dd/MM/yyyy" );
		facadeContext.getRequest().setRedirectType( XRequest.DISPATCH );

		if ( facadeContext.getFields().containsKey( "cpf" )
				&& !facadeContext.getFields().get( "cpf" ).equals( "" ) ) {
			pessoaFisica =
					PessoaFisica.findByIdentificacao( facadeContext.getFields().get( "cpf" ).toString() );

			if ( pessoaFisica != null ) {
				throw new FacadeInfoException( "O CPF informado já está cadastrado." );
			}
		} else if ( facadeContext.getFields().containsKey( "passaporte" )
				&& !facadeContext.getFields().get( "passaporte" ).equals( "" ) ) {
			pessoaFisica =
					PessoaFisica.findByIdentificacao( facadeContext.getFields().get( "passaporte" ).toString() );

			if ( pessoaFisica != null ) {
				throw new FacadeInfoException( "O passaporte informado já está cadastrado." );
			}
		} else {
			throw new FacadeInfoException( "É necessário informar o CPF ou número do Passaporte da pessoa." );
		}

		/** VALIDA A DATA DE NASCIMENTO* */
		try {
			if ( facadeContext.getFields().containsKey( "dataNascimento" )
					&& !facadeContext.getFields().get( "dataNascimento" ).toString().equalsIgnoreCase( "" ) ) {
				Date dataNascimento =
						dateFormat.parse( facadeContext.getFields().get( "dataNascimento" ).toString() );
				if ( dataNascimento.after( new Date() ) ) {
					throw new FacadeWarnException( "A Data de Nascimento informada não é válida." );
				}
			}
		} catch ( ParseException e ) {
			e.printStackTrace();
			throw new FacadeInfoException( "A Data de Nascimento informada não é válida." );
		}

		pessoaFisica = new PessoaFisica();

		if ( facadeContext.getFields().containsKey( "nome" )
				&& !facadeContext.getFields().get( "nome" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setNome( facadeContext.getFields().get( "nome" ).toString() );
		} else {
			throw new FacadeInfoException( "É necessário informar o nome." );
		}

		if ( facadeContext.getFields().containsKey( "cpf" )
				&& !facadeContext.getFields().get( "cpf" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setCpf( facadeContext.getFields().get( "cpf" ).toString() );
		}

		if ( facadeContext.getFields().containsKey( "passaporte" )
				&& !facadeContext.getFields().get( "passaporte" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setPassaporte( facadeContext.getFields().get( "passaporte" ).toString() );
		}

		if ( facadeContext.getFields().containsKey( "dataPassaporte" )
				&& !facadeContext.getFields().get( "dataPassaporte" ).toString().equalsIgnoreCase( "" ) ) {
			try {
				pessoaFisica.setDataPassaporte( dateFormat.parse( facadeContext.getFields().get( "dataPassaporte" ).toString() ) );
			} catch ( ParseException e ) {
				logger.error( "Ocorreu um erro no parsing da data do passaporte.", e );
			}
		}

		/**
		 * Caso a pessoa tenha informado o RG, verifica se a pessoa informou o
		 * orgaoEmissor e o estadoEmissor
		 */
		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "rg" ).toString() ) ) {
			pessoaFisica.setRg( facadeContext.getFields().get( "rg" ).toString() );
			if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "orgaoEmissor" ).toString() ) ) {
				pessoaFisica.setOrgaoEmissor( facadeContext.getFields().get( "orgaoEmissor" ).toString() );
			} else {
				throw new FacadeInfoException( "Informe o órgão emissor do RG." );
			}
			if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "estadoEmissor.pkEstado" ).toString() ) ) {
				pessoaFisica.setEstadoEmissor( Estado.findByPrimaryKey( new Integer( facadeContext.getFields().get( "estadoEmissor.pkEstado" ).toString() ), facadeContext.getEntityManager() ) );
			} else {
				throw new FacadeInfoException( "Informe o estado emissor do RG." );
			}
		}

		/**
		 * Caso a pessoa tenha informado o numero do Conselho Profissional, verifica se a pessoa informou o
		 * Conselho Profissional
		 */
		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "numeroConselhoProfissional" ).toString() ) ) {
			pessoaFisica.setNumeroConselhoProfissional( facadeContext.getFields().get( "numeroConselhoProfissional" ).toString() );
			if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "conselhoProfissional.pkConselhoProfissional" ).toString() ) ) {
				pessoaFisica.setConselhoProfissional( ConselhoProfissional.findByPrimaryKey( new Integer( facadeContext.getFields().get( "conselhoProfissional.pkConselhoProfissional" ).toString() ) ) );
			} else {
				throw new FacadeInfoException( "Informe o Conselho Profissional." );
			}
			if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "estadoEmissorConselhoProfissional.pkEstado" ).toString() ) ) {
				pessoaFisica.setEstadoEmissorConselhoProfissional( Estado.findByPrimaryKey( new Integer( facadeContext.getFields().get( "estadoEmissorConselhoProfissional.pkEstado" ).toString() ), facadeContext.getEntityManager() ) );
			}
		}

		/**
		 * Verifica se a pessoa selecionou pelo menos um ramo de atividade
		 */
		String[] ramos = facadeContext.getRequest().getParameterValues( "ramoAtividade" );

		if ( ramos == null || "".equals( ramos ) ) {
			throw new FacadeInfoException( "Informe pelo menos um Ramo de Atividade." );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "profissao" ).toString() ) ) {
			pessoaFisica.setProfissao( facadeContext.getFields().get( "profissao" ).toString() );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "sexo" ).toString() ) ) {
			pessoaFisica.setSexo( new Integer( facadeContext.getFields().get( "sexo" ).toString() ) );
		} else {
			throw new FacadeInfoException( "É necessário informar o sexo." );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "estadoCivil" ).toString() ) ) {
			pessoaFisica.setEstadoCivil( new Integer( facadeContext.getFields().get( "estadoCivil" ).toString() ) );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "dataNascimento" ).toString() ) ) {
			try {
				pessoaFisica.setDataNascimento( new SimpleDateFormat( "dd/MM/yyyy" ).parse( facadeContext.getFields().get( "dataNascimento" ).toString() ) );
			} catch ( ParseException e ) {
				e.printStackTrace();
			}
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "naturalidade" ).toString() ) ) {
			pessoaFisica.setNaturalidade( facadeContext.getFields().get( "naturalidade" ).toString() );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "nacionalidade" ).toString() ) ) {
			pessoaFisica.setNacionalidade( facadeContext.getFields().get( "nacionalidade" ).toString() );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "telefone" ).toString() ) ) {
			pessoaFisica.setTelefone( facadeContext.getFields().get( "telefone" ).toString() );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "telefoneAlternativo1" ).toString() ) ) {
			pessoaFisica.setTelefoneAlternativo1( facadeContext.getFields().get( "telefoneAlternativo1" ).toString() );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "telefoneAlternativo2" ).toString() ) ) {
			pessoaFisica.setTelefoneAlternativo2( facadeContext.getFields().get( "telefoneAlternativo2" ).toString() );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "email" ).toString() ) ) {
			pessoaFisica.setEmail( facadeContext.getFields().get( "email" ).toString() );
		} else {
			throw new FacadeInfoException( "É necessário informar o e-mail." );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "emailAlternativo" ).toString() ) ) {
			pessoaFisica.setEmailAlternativo( facadeContext.getFields().get( "emailAlternativo" ).toString() );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "fax" ).toString() ) ) {
			pessoaFisica.setFax( facadeContext.getFields().get( "fax" ).toString() );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "faxAlternativo" ).toString() ) ) {
			pessoaFisica.setFaxAlternativo( facadeContext.getFields().get( "faxAlternativo" ).toString() );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "complemento" ).toString() ) ) {
			pessoaFisica.setComplemento( facadeContext.getFields().get( "complemento" ).toString() );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "endereco" ).toString() ) ) {
			pessoaFisica.setEndereco( facadeContext.getFields().get( "endereco" ).toString() );
		} else {
			throw new FacadeInfoException( "É necessário informar o endereço." );
		}

		if ( StringUtils.isNotEmpty( facadeContext.getFields().get( "pais.pkPais" ).toString() ) ) {
			Integer fkPais = new Integer( facadeContext.getFields().get( "pais.pkPais" ).toString() );
			Pais pais = Pais.findByPrimaryKey( fkPais );
			pais = facadeContext.getEntityManager().merge( pais );
			pessoaFisica.setPais( pais );

			if ( Pais.findByPrimaryKey( fkPais ).getNome().toUpperCase().equals( "BRASIL" ) ) {
				if ( facadeContext.getFields().containsKey( "estado.pkEstado" )
						&& !facadeContext.getFields().get( "estado.pkEstado" ).toString().equalsIgnoreCase( "" ) ) {
					Estado estado =
							Estado.findByPrimaryKey( new Integer( facadeContext.getFields().get( "estado.pkEstado" ).toString() ), facadeContext.getEntityManager() );
					pessoaFisica.setEstado( estado );
				} else {
					throw new FacadeInfoException( "É necessário informar o estado." );
				}

				if ( facadeContext.getFields().containsKey( "municipio.pkMunicipio" )
						&& !facadeContext.getFields().get( "municipio.pkMunicipio" ).toString().equalsIgnoreCase( "" ) ) {
					Municipio municipio =
							Municipio.findByPrimaryKey( new Integer( facadeContext.getFields().get( "municipio.pkMunicipio" ).toString() ) );
					municipio = facadeContext.getEntityManager().merge( municipio );
					pessoaFisica.setMunicipio( municipio );
				} else {
					throw new FacadeInfoException( "É necessário informar a cidade." );
				}
			} else {
				if ( facadeContext.getFields().containsKey( "provincia" )
						&& !facadeContext.getFields().get( "provincia" ).toString().equalsIgnoreCase( "" ) ) {
					pessoaFisica.setProvincia( facadeContext.getFields().get( "provincia" ).toString() );
				} else {
					throw new FacadeInfoException( "É necessário informar a província." );
				}

				if ( facadeContext.getFields().containsKey( "cidade" )
						&& !facadeContext.getFields().get( "cidade" ).toString().equalsIgnoreCase( "" ) ) {
					pessoaFisica.setCidade( facadeContext.getFields().get( "cidade" ).toString() );
				} else {
					throw new FacadeInfoException( "É necessário informar a cidade." );
				}
			}
		} else {
			throw new FacadeInfoException( "É necessário informar o país." );
		}

		if ( facadeContext.getFields().containsKey( "cep" )
				&& !facadeContext.getFields().get( "cep" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setCep( facadeContext.getFields().get( "cep" ).toString() );
		}

		if ( facadeContext.getFields().containsKey( "status" )
				&& !facadeContext.getFields().get( "status" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setStatus( new Integer( facadeContext.getFields().get( "status" ).toString() ) );
		} else {
			/** Ainda não tem CAF * */
			pessoaFisica.setStatus( new Integer( Pessoa.PENDENTE ) );
		}

		if ( facadeContext.getFields().containsKey( "tipo" )
				&& !facadeContext.getFields().get( "tipo" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setTipo( new Integer( facadeContext.getFields().get( "tipo" ).toString() ) );
		} else {
			pessoaFisica.setTipo( Pessoa.FISICA );
		}

		/** DATA DE CADASTRO = DATA ATUAL * */
		pessoaFisica.setDataCadastro( new Date() );

		facadeContext.getEntityManager().persist( pessoaFisica );
		facadeContext.getEntityManager().flush();

		/**
		 * JOGA PESSOAFISICA NA SESSION PARA SER RECUPERADA PELO
		 * FACADEINSERTUSER *
		 */
		facadeContext.setAttribute( "pessoa", pessoaFisica );

		/** ESTABELECE O RELACIONAMENTO ENTRE PESSOA E RAMO DE ATIVIDADE * */

		if ( ramos != null ) {
			for ( int i = 0; i < ramos.length; i++ ) {
				Integer fkRamoAtividade = new Integer( ramos[i] );
				PessoaRamoAtividade pessoaRamoAtividade = new PessoaRamoAtividade();
				pessoaRamoAtividade.setPessoa( pessoaFisica );
				RamoAtividade ramoAtividade =
						(RamoAtividade) RamoAtividade.findByPrimaryKey( fkRamoAtividade );
				ramoAtividade = facadeContext.getEntityManager().merge( ramoAtividade );
				pessoaRamoAtividade.setRamoAtividade( ramoAtividade );
				facadeContext.getEntityManager().persist( pessoaRamoAtividade );
			}
		}

		/**
		 * Seta o representante legal inserido (principal ou secundário) na
		 * session para ser recuperado no cadastro de pessoa juridica
		 */
		if ( facadeContext.getRequest().getXOrigin().contains( "novoRepresentante" ) ) {
			logger.debug( "*** Adicionando o representante legal na session ***" );
			if ( facadeContext.getRequest().getXOrigin().contains( "cpfRepresentante2" ) ) {
				facadeContext.getRequest().getSession().setAttribute( "cpfRepresentante2", pessoaFisica );
			} else {
				facadeContext.getRequest().getSession().setAttribute( "cpfRepresentante", pessoaFisica );
			}
		}

		/**
		 * Envia e-mail para a grf
		 */
		 /* try {
			XSendMail mail = new XSendMail();
			// Variáveis do template
			String template =
					facadeContext.getRequest().getContextPath() + "/"
							+ XContext.VariableModule.getVariableByName( "FLORESTAL.TEMPLATE.GRF" );
			// recuperando JSP que será utilizado no template do email
			String messageTemplate = XMail.generateTemplate( template, XMail.FILE );

			Map<String, Object> map = new HashMap<String, Object>();
			map.put( "PESSOA.NAME", pessoaFisica.getNome() );
			map.put( "SERVER.HOST", XContext.VariableModule.getVariableByName( "SERVER.HOST" ) );
			map.put( "PESSOA.ID", pessoaFisica.getNumCpfPassaporte() );
			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate( messageTemplate, map );

			mail.addEmail( XContext.VariableModule.getVariableByName( "FLORESTAL.EMAIL.GRF" ) );
			mail.setSubject( "ÓRGÃO AMBIENTAL - Novo Cadastro no Sistema Florestal" );
			mail.setMessage( messageBody );

			/**
			 * BLoqueio do envio de email. - sprint 10 - em 08/04/2025.
			 */
			/*
			mail.send(); // dispara o e-mail
			*/

			/*if ( facadeContext.getRequest().getXOrigin().contains( "/main/" ) ) {
				/** Se for cadastro externo * */
				/*facadeContext.getRequest().setXDestiny( "main/pessoafisica/done.jsp" );
			}

		} catch ( XMailException ex ) {
			if ( facadeContext.getRequest().getXOrigin().contains( "/main/" ) ) {
				/** Se for cadastro externo * */
				/*facadeContext.getRequest().setXDestiny( "main/pessoafisica/doneEmail.jsp" );
			} else {
				FacadeUtil.sendMessage( facadeContext, "Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio "
						+ "da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha." );
			}
			logger.error( "ERRO" + ex.getMessage(), ex );
		} catch ( HTTPException ex ) {
			if ( facadeContext.getRequest().getXOrigin().contains( "/main/" ) ) {
				/** Se for cadastro externo * */
				/*acadeContext.getRequest().setXDestiny( "main/pessoafisica/doneEmail.jsp" );
			} else {
				FacadeUtil.sendMessage( facadeContext, "Seu cadastro foi efetuado com sucesso, porém, houve um problema no envio "
						+ "da senha por e-mail. Favor contactar ÓRGÃO AMBIENTAL para o reenvio da senha." );
			}
			logger.error( "ERRO" + ex.getMessage(), ex );
		}*/
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * br.com.nexen.florestal.facade.FacadeInsertUser#afterExecute(br.com.nexen
	 * .xfweb.facade.XFacadeContext)
	 */
	@Override
	public void afterExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		super.afterExecute( facadeContext );
		facadeContext.getRequest().setRedirectType( XRequest.DISPATCH );
		facadeContext.getRequest().getHttpRequest().setAttribute( "login", facadeContext.getAttribute( "login" ) );
		facadeContext.getRequest().getHttpRequest().setAttribute( "senha", facadeContext.getAttribute( "senha" ) );
		// facadeContext.getRequest().getHttpRequest().getSession().setAttribute("login",
		// facadeContext.getAttribute("login"));
		// facadeContext.getRequest().getHttpRequest().getSession().setAttribute("senha",
		// facadeContext.getAttribute("senha"));
	}
}

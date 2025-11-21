package br.com.nexen.florestal.facade;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.ConselhoProfissional;
import br.com.nexen.florestal.model.Estado;
import br.com.nexen.florestal.model.Municipio;
import br.com.nexen.florestal.model.Pais;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaRamoAtividade;
import br.com.nexen.florestal.model.RamoAtividade;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.util.QueryUtil;

public class FacadeUpdatePessoaFisica extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger( FacadeUpdatePessoaFisica.class );

	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeInfoException {

		PessoaFisica pessoaFisica = PessoaFisica.findByPrimaryKey( facadeContext.getRequest().getXOId() );
		User user = User.findByPrimaryKey( pessoaFisica.getUser().getPkUser() );
		SimpleDateFormat format = new SimpleDateFormat( "dd/MM/yyyy" );

		/** VERIFICA SE O CPF/PASSAPORTE JÁ ESTÁ CADASTRADO NO SISTEMA * */
		if ( facadeContext.getFields().containsKey( "cpf" )
				&& !facadeContext.getFields().get( "cpf" ).equals( "" ) ) {
			StringBuilder qry = new StringBuilder();
			qry.append( "select obj from PessoaFisica obj " );
			qry.append( "where obj.cpf = :cpf " );
			qry.append( "and obj.pkPessoa <> :pkPessoaFisica" );
			Map<String, Object> parametros = new HashMap<String, Object>();
			parametros.put( "cpf", facadeContext.getFields().get( "cpf" ).toString() );
			parametros.put( "pkPessoaFisica", facadeContext.getRequest().getXOId() );

			PessoaFisica pessoaFisicaAuxiliar =
					(PessoaFisica) QueryUtil.getSingleResult( qry.toString(), parametros );
			if ( pessoaFisicaAuxiliar != null
					&& pessoaFisicaAuxiliar.getCpf().equals( facadeContext.getFields().get( "cpf" ).toString() ) ) {
				throw new FacadeInfoException( "O CPF informado já está cadastrado." );
			}
		} else if ( facadeContext.getFields().containsKey( "passaporte" )
				&& !facadeContext.getFields().get( "passaporte" ).equals( "" ) ) {

			StringBuilder qry = new StringBuilder();
			qry.append( "select obj from PessoaFisica obj " );
			qry.append( "where obj.passaporte = :passaporte " );
			qry.append( "and obj.pkPessoa <> :pkPessoaFisica" );
			Map<String, Object> parametros = new HashMap<String, Object>();
			parametros.put( "passaporte", facadeContext.getFields().get( "passaporte" ).toString() );
			parametros.put( "pkPessoaFisica", facadeContext.getRequest().getXOId() );

			PessoaFisica pessoaFisicaAuxiliar =
					(PessoaFisica) QueryUtil.getSingleResult( qry.toString(), parametros );
			if ( pessoaFisicaAuxiliar != null
					&& pessoaFisicaAuxiliar.getPassaporte().equals( facadeContext.getFields().get( "passaporte" ).toString() ) ) {
				throw new FacadeInfoException( "O número do passaporte informado já está cadastrado." );
			}
		} else {
			throw new FacadeInfoException( "É necessário informar o CPF ou número do Passaporte da pessoa." );
		}

		/**
		 * Verifica se a pessoa selecionou pelo menos um Ramo de Atividade
		 */
		String[] ramos = facadeContext.getRequest().getParameterValues( "ramoAtividade" );

		if ( ramos == null || "".equals( ramos ) ) {
			throw new FacadeInfoException( "Informe pelo menos um Ramo de Atividade." );
		}

		if ( facadeContext.getFields().containsKey( "nome" )
				&& !facadeContext.getFields().get( "nome" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setNome( facadeContext.getFields().get( "nome" ).toString() );
			if ( user != null ) {
				user.setName( facadeContext.getFields().get( "nome" ).toString() );
			}
		} else {
			throw new FacadeInfoException( "É necessário informar o nome." );
		}

		if ( facadeContext.getFields().containsKey( "cpf" )
				&& !facadeContext.getFields().get( "cpf" ).toString().equalsIgnoreCase( "" ) ) {

			pessoaFisica.setCpf( facadeContext.getFields().get( "cpf" ).toString() );
			if ( user != null ) {
				String login = facadeContext.getFields().get( "cpf" ).toString();

				/** Elimina os pontos do número* */
				StringTokenizer sTLogin = new StringTokenizer( login, "." );
				String t = "";
				while ( sTLogin.hasMoreTokens() ) {
					t += sTLogin.nextToken();
				}
				login = t;

				/** Elimina os traços do número* */
				sTLogin = new StringTokenizer( login, "-" );
				t = "";
				while ( sTLogin.hasMoreTokens() ) {
					t += sTLogin.nextToken();
				}
				login = t;
				user.setLogin( login );
			}
		} // else {
		// throw new FacadeInfoException("É necessário informar o cpf.");
		// }

		if ( facadeContext.getFields().containsKey( "passaporte" )
				&& !facadeContext.getFields().get( "passaporte" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setPassaporte( facadeContext.getFields().get( "passaporte" ).toString() );
			if ( user != null ) {
				user.setLogin( facadeContext.getFields().get( "passaporte" ).toString() );
			}
		}

		if ( facadeContext.getFields().containsKey( "dataPassaporte" )
				&& !facadeContext.getFields().get( "dataPassaporte" ).toString().equalsIgnoreCase( "" ) ) {
			try {
				pessoaFisica.setDataPassaporte( format.parse( facadeContext.getFields().get( "dataPassaporte" ).toString() ) );
			} catch ( ParseException e ) {
				logger.error( "Ocorreu um erro no parse da data do passaporte.", e );
			}
		}

		if ( facadeContext.getFields().containsKey( "rg" ) ) {
			pessoaFisica.setRg( facadeContext.getFields().get( "rg" ).toString() );

		}
		if ( facadeContext.getFields().containsKey( "orgaoEmissor" ) ) {
			pessoaFisica.setOrgaoEmissor( facadeContext.getFields().get( "orgaoEmissor" ).toString() );
		}
		if ( facadeContext.getFields().containsKey( "estadoEmissor.pkEstado" ) ) {
			if ( !facadeContext.getFields().get( "estadoEmissor.pkEstado" ).toString().equalsIgnoreCase( "" ) ) {
				pessoaFisica.setEstadoEmissor( Estado.findByPrimaryKey( new Integer( facadeContext.getFields().get( "estadoEmissor.pkEstado" ).toString() ) ) );
			} else {
				pessoaFisica.setEstadoEmissor( null );
			}
		}

		if ( facadeContext.getFields().containsKey( "numeroConselhoProfissional" ) ) {
			pessoaFisica.setNumeroConselhoProfissional( facadeContext.getFields().get( "numeroConselhoProfissional" ).toString() );
		}
		if ( facadeContext.getFields().containsKey( "conselhoProfissional.pkConselhoProfissional" ) ) {
			if ( !facadeContext.getFields().get( "conselhoProfissional.pkConselhoProfissional" ).toString().equalsIgnoreCase( "" ) ) {
				pessoaFisica.setConselhoProfissional( ConselhoProfissional.findByPrimaryKey( new Integer( facadeContext.getFields().get( "conselhoProfissional.pkConselhoProfissional" ).toString() ) ) );
			} else {
				pessoaFisica.setConselhoProfissional( null );
			}
		}
		if ( facadeContext.getFields().containsKey( "estadoEmissorConselhoProfissional.pkEstado" ) ) {
			if ( !facadeContext.getFields().get( "estadoEmissorConselhoProfissional.pkEstado" ).toString().equalsIgnoreCase( "" ) ) {
				pessoaFisica.setEstadoEmissorConselhoProfissional( Estado.findByPrimaryKey( new Integer( facadeContext.getFields().get( "estadoEmissorConselhoProfissional.pkEstado" ).toString() ) ) );
			} else {
				pessoaFisica.setEstadoEmissorConselhoProfissional( null );
			}
		}

		if ( facadeContext.getFields().containsKey( "profissao" )
				&& !facadeContext.getFields().get( "profissao" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setProfissao( facadeContext.getFields().get("profissao").toString() );
		} else {
			throw new FacadeInfoException( "É necessário informar a profissão." );
		}

		if ( facadeContext.getFields().containsKey( "sexo" )
				&& !facadeContext.getFields().get( "sexo" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setSexo( new Integer( facadeContext.getFields().get( "sexo" ).toString() ) );
		} else {
			throw new FacadeInfoException( "É necessário informar o sexo." );
		}

		if ( facadeContext.getFields().containsKey( "estadoCivil" )
				&& !facadeContext.getFields().get( "estadoCivil" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setEstadoCivil( new Integer( facadeContext.getFields().get( "estadoCivil" ).toString() ) );
		} else {
			pessoaFisica.setEstadoCivil( null );
		}

		if ( facadeContext.getFields().containsKey( "dataNascimento" )
				&& !facadeContext.getFields().get( "dataNascimento" ).toString().equalsIgnoreCase( "" ) ) {
			try {
				pessoaFisica.setDataNascimento( format.parse( facadeContext.getFields().get( "dataNascimento" ).toString() ) );
			} catch ( ParseException e ) {
				logger.error( "Ocorreu um erro no parse da data de nascimento", e );
			}
		} else {
			pessoaFisica.setDataNascimento( null );
		}

		if ( facadeContext.getFields().containsKey( "naturalidade" )
				&& !facadeContext.getFields().get( "naturalidade" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setNaturalidade( facadeContext.getFields().get( "naturalidade" ).toString() );
		} else {
			pessoaFisica.setNaturalidade( null );
		}

		if ( facadeContext.getFields().containsKey( "nacionalidade" )
				&& !facadeContext.getFields().get( "nacionalidade" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setNacionalidade( facadeContext.getFields().get( "nacionalidade" ).toString() );
		} else {
			pessoaFisica.setNacionalidade( null );
		}

		if ( facadeContext.getFields().containsKey( "telefone" )
				&& !facadeContext.getFields().get( "telefone" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setTelefone( facadeContext.getFields().get( "telefone" ).toString() );
		} else {
			pessoaFisica.setTelefone( null );
		}

		if ( facadeContext.getFields().containsKey( "telefoneAlternativo1" )
				&& !facadeContext.getFields().get( "telefoneAlternativo1" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setTelefoneAlternativo1( facadeContext.getFields().get( "telefoneAlternativo1" ).toString() );
		}

		if ( facadeContext.getFields().containsKey( "telefoneAlternativo2" )
				&& !facadeContext.getFields().get( "telefoneAlternativo2" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setTelefoneAlternativo2( facadeContext.getFields().get( "telefoneAlternativo2" ).toString() );
		}

		if ( facadeContext.getFields().containsKey( "email" )
				&& !facadeContext.getFields().get( "email" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setEmail( facadeContext.getFields().get( "email" ).toString() );
			if ( user != null ) {
				user.setEmail( facadeContext.getFields().get( "email" ).toString() );
			}
		} else {
			throw new FacadeInfoException( "É necessário informar o e-mail." );
		}

		if ( facadeContext.getFields().containsKey( "emailAlternativo" )
				&& !facadeContext.getFields().get( "emailAlternativo" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setEmailAlternativo( facadeContext.getFields().get( "emailAlternativo" ).toString() );
		}

		if ( facadeContext.getFields().containsKey( "fax" )
				&& !facadeContext.getFields().get( "fax" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setFax( facadeContext.getFields().get( "fax" ).toString() );
		}

		if ( facadeContext.getFields().containsKey( "faxAlternativo" )
				&& !facadeContext.getFields().get( "faxAlternativo" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setFaxAlternativo( facadeContext.getFields().get( "faxAlternativo" ).toString() );
		}

		if ( facadeContext.getFields().containsKey( "complemento" )
				&& !facadeContext.getFields().get( "complemento" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setComplemento( facadeContext.getFields().get( "complemento" ).toString() );
		}

		if ( facadeContext.getFields().containsKey( "endereco" )
				&& !facadeContext.getFields().get( "endereco" ).toString().equalsIgnoreCase( "" ) ) {
			pessoaFisica.setEndereco( facadeContext.getFields().get( "endereco" ).toString() );
		} else {
			throw new FacadeInfoException( "É necessário informar o endereço." );
		}

		Integer fkPais = new Integer( facadeContext.getFields().get( "pais.pkPais" ).toString() );
		if ( facadeContext.getFields().containsKey( "pais.pkPais" )
				&& !facadeContext.getFields().get( "pais.pkPais" ).toString().equalsIgnoreCase( "" ) ) {
			Pais pais = Pais.findByPrimaryKey( fkPais, facadeContext.getEntityManager() );
			pessoaFisica.setPais( pais );

			if ( pais.getNome().toUpperCase().equals( "BRASIL" ) ) {
				if ( facadeContext.getFields().containsKey( "estado.pkEstado" )
						&& !facadeContext.getFields().get( "estado.pkEstado" ).toString().equalsIgnoreCase( "" ) ) {
					pessoaFisica.setEstado( Estado.findByPrimaryKey( new Integer( facadeContext.getFields().get( "estado.pkEstado" ).toString() ), facadeContext.getEntityManager() ) );
				} else {
					throw new FacadeInfoException( "É necessário informar o estado." );
				}

				if ( facadeContext.getFields().containsKey( "municipio.pkMunicipio" )
						&& !facadeContext.getFields().get( "municipio.pkMunicipio" ).toString().equalsIgnoreCase( "" ) ) {
					pessoaFisica.setMunicipio( Municipio.findByPrimaryKey( new Integer( facadeContext.getFields().get( "municipio.pkMunicipio" ).toString() ), facadeContext.getEntityManager() ) );
				} else {
					throw new FacadeInfoException( "É necessário informar o município." );
				}
				pessoaFisica.setProvincia( null );
				pessoaFisica.setCidade( null );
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
				pessoaFisica.setEstado( null );
				pessoaFisica.setMunicipio( null );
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
		}

		if ( facadeContext.getFields().containsKey( "dataCadastro" )
				&& !facadeContext.getFields().get( "dataCadastro" ).toString().equalsIgnoreCase( "" ) ) {
			try {
				pessoaFisica.setDataCadastro( format.parse( facadeContext.getFields().get( "dataCadastro" ).toString() ) );
			} catch ( ParseException e ) {
				logger.error( "Ocorreu um erro no parse da data de cadastro", e );
			}
		}
		pessoaFisica = facadeContext.getEntityManager().merge( pessoaFisica );
		user = facadeContext.getEntityManager().merge( user );
		facadeContext.getEntityManager().persist( pessoaFisica );
		facadeContext.getEntityManager().persist( user );

		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE PESSOA E RAMO DE ATIVIDADE
		 */
		String qry = "delete from PessoaRamoAtividade obj where obj.pessoa.pkPessoa = :fkPessoa";
		facadeContext.getEntityManager().createQuery( qry ).setParameter( "fkPessoa", pessoaFisica.getPkPessoa() ).executeUpdate();

		if ( ramos != null ) {
			for ( int i = 0; i < ramos.length; i++ ) {
				Integer fkRamoAtividade = new Integer( ramos[i] );
				PessoaRamoAtividade pessoaRamoAtividade = new PessoaRamoAtividade();
				pessoaRamoAtividade.setPessoa( pessoaFisica );
				RamoAtividade ramoAtividade = RamoAtividade.findByPrimaryKey( fkRamoAtividade );
				ramoAtividade = facadeContext.getEntityManager().merge( ramoAtividade );
				pessoaRamoAtividade.setRamoAtividade( ramoAtividade );
				facadeContext.getEntityManager().persist( pessoaRamoAtividade );
			}
		}
	}

}

package br.com.nexen.florestal.bo;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.apache.commons.beanutils.MethodUtils;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.BlocoDetalhamento;
import br.com.nexen.florestal.model.Empreendimento;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.XFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.Validator;
import br.com.nexen.xfweb.util.XContext;

/**
 * Classe de regra de negócios para Bloco de Detalhamento
 * 
 * @author Daniel Pires Martins
 * @since 20/07/2011
 */
public class BlocoDetalhamentoBO {

	private static Logger logger = Logger.getLogger( BlocoDetalhamentoBO.class );

	public static final String PERSISTED_MODEL = "PERSISTED_MODEL";

	private final XFacadeContext facadeContext;

	/**
	 * Método construtor
	 * 
	 * @param facadeContext
	 */
	public BlocoDetalhamentoBO( XFacadeContext facadeContext ) {
		this.facadeContext = facadeContext;
	}

	/**
	 * Método para remover os blocos de detalhamentos antigos
	 * 
	 * @param processo
	 * @throws FacadeErrorException
	 * @throws FacadeWarnException
	 * @throws FacadeInfoException
	 * @throws FacadeException
	 */
	@SuppressWarnings( "unchecked" )
	public void removerBlocosDetalhamentoAntigos( Processo processo ) throws FacadeErrorException, FacadeWarnException, FacadeInfoException, FacadeException {
		SessionCollectionUtil session = new SessionCollectionUtil( this.facadeContext );
		/**
		 * Pega os blocos antigos de detalhe desse processo
		 */
		List<BlocoDetalhamento> blocos = (List<BlocoDetalhamento>) session.get( "blocosAntigos" );
		if ( blocos != null ) {
			/**
			 * Remove os blocos de detalhamento
			 */
			for ( BlocoDetalhamento blocoDetalhamento : blocos ) {
				Object detalhamento = this.carregarBlocoDetalhamento( blocoDetalhamento, processo );

				this.chamarFacadeDelete( blocoDetalhamento, detalhamento );

				if ( detalhamento != null ) {
					this.facadeContext.getEntityManager().remove( detalhamento );
				}
			}
		}
	}

	/**
	 * Método para remover os blocos de detalhamentos
	 * 
	 * @param processo
	 * @throws FacadeErrorException
	 * @throws FacadeWarnException
	 * @throws FacadeInfoException
	 * @throws FacadeException
	 */
	public void removerBlocosDetalhamento( Processo processo ) throws FacadeErrorException, FacadeWarnException, FacadeInfoException, FacadeException {
		/**
		 * Pega os blocos de detalhe desse processo
		 */
		List<BlocoDetalhamento> blocos =
				BlocoDetalhamento.findPorTipoEmpreendimentoTipoProcesso( processo.getTipoProcesso(), processo.getEmpreendimento().getTipoEmpreendimento() );
		/**
		 * Remove os blocos de detalhamento
		 */
		for ( BlocoDetalhamento blocoDetalhamento : blocos ) {
			Object detalhamento = this.carregarBlocoDetalhamento( blocoDetalhamento, processo );

			this.chamarFacadeDelete( blocoDetalhamento, detalhamento );

			if ( detalhamento != null ) {
				this.facadeContext.getEntityManager().remove( detalhamento );
			}
		}
	}

	/**
	 * Método para recuperar o obejto do bloco de detalhamento
	 * 
	 * @param blocoDetalhamento
	 * @param processo
	 * @param listaObjetos
	 * @return
	 */
	public Object carregarBlocoDetalhamento( BlocoDetalhamento blocoDetalhamento, Processo processo, Map<String, Object> listaObjetos ) {
		String className = XContext.getXContext().lookupModelClass( blocoDetalhamento.getModel() );
		try {

			Class<?> cls = Class.forName( className );

			Object model = null;
			Map<String, Object> map = new HashMap<String, Object>( 1 );
			map.put( "processo.pkProcesso", processo.getPkProcesso() );
			model = QueryUtil.find( cls, map, this.facadeContext.getEntityManager() );
			if ( model == null ) {
				model = cls.newInstance();
			} else {
				listaObjetos.put( blocoDetalhamento.getModel(), model );
			}
			return model;
		} catch ( IllegalArgumentException e ) {
			logger.error( "Erro ao passar parâmentro para receuprar informações, contate o administrador! "
					+ e.getMessage() );
		} catch ( SecurityException e ) {
			logger.error( "Erro de segurança, contate o administrador! " + e.getMessage() );
		} catch ( ClassNotFoundException e ) {
			logger.error( "Erro, classe não encontrada, contate o administrador! " + e.getMessage() );
		} catch ( IllegalAccessException e ) {
			logger.error( "Erro ao acessar método, contate o administrador! " + e.getMessage() );
		} catch ( InstantiationException e ) {
			logger.error( "Erro ao instanciar o objeto do tipo da classe esperada!" + e.getMessage() );
		}
		return null;
	}

	/**
	 * Método para recuperar o bloco de detalhamento
	 * 
	 * @param blocoDetalhamento
	 * @param processo
	 * @return
	 */
	public Object carregarBlocoDetalhamento( BlocoDetalhamento blocoDetalhamento, Processo processo ) {
		String className = XContext.getXContext().lookupModelClass( blocoDetalhamento.getModel() );
		try {

			Class<?> cls = Class.forName( className );
			Object bean =
					MethodUtils.invokeExactStaticMethod( cls, "findByProcesso", new Object[] { processo,
							this.facadeContext.getEntityManager() }, new Class[] { Processo.class,
							EntityManager.class } );
			return bean;
		} catch ( IllegalArgumentException e ) {
			logger.error( "Erro ao passar parâmetro para receuprar informações, contate o administrador! "
					+ e.getMessage() );
		} catch ( SecurityException e ) {
			logger.error( "Erro de segurança, contate o administrador! " + e.getMessage() );
		} catch ( ClassNotFoundException e ) {
			logger.error( "Erro, classe não encontrada, contate o administrador! " + e.getMessage() );
		} catch ( IllegalAccessException e ) {
			logger.error( "Erro ao acessar método, contate o administrador! " + e.getMessage() );
		} catch ( InvocationTargetException e ) {
			logger.error( "Erro ao invocar método, contate o administrador! " + e.getMessage() );
		} catch ( NoSuchMethodException e ) {
			logger.error( "Erro, método não encontrado, contate o administrador! " + e.getMessage() );
		}
		return null;
	}

	/**
	 * Método para recuperar a lista de blocos de detalhamento pelo processo
	 * 
	 * @param processo
	 * @return
	 */
	public Map<String, Object> carregarBlocoDetalhamento( Processo processo ) {
		Empreendimento empreendimento = processo.getEmpreendimento();
		String className = null;
		Class<?> cls = null;
		Object bean = null;
		Map<String, Object> mapObjects = new HashMap<String, Object>();

		List<BlocoDetalhamento> blocos =
				BlocoDetalhamento.findPorTipoEmpreendimentoTipoProcesso( processo.getTipoProcesso(), empreendimento.getTipoEmpreendimento() );

		try {
			for ( BlocoDetalhamento blocoDetalhamento : blocos ) {
				// Recupera o caminho completo da árvore da classe
				className = XContext.getXContext().lookupModelClass( blocoDetalhamento.getModel() );

				// Recupera o nome da classe
				cls = Class.forName( className );

				// Recupera o bloco de detalhemtno pelo processo que eh passado como parâmetro
				bean =
						MethodUtils.invokeExactStaticMethod( cls, "findByProcesso", new Object[] { processo,
								this.facadeContext.getEntityManager() }, new Class[] { Processo.class,
								EntityManager.class } );
				mapObjects.put( blocoDetalhamento.getModel(), bean );
			}
			return mapObjects;
		} catch ( IllegalArgumentException e ) {
			logger.error( "Erro ao passar parâmetro para receuprar informações, contate o administrador! "
					+ e.getMessage() );
		} catch ( SecurityException e ) {
			logger.error( "Erro de segurança, contate o administrador! " + e.getMessage() );
		} catch ( ClassNotFoundException e ) {
			logger.error( "Erro, classe não encontrada, contate o administrador! " + e.getMessage() );
		} catch ( IllegalAccessException e ) {
			logger.error( "Erro ao acessar método, contate o administrador! " + e.getMessage() );
		} catch ( InvocationTargetException e ) {
			logger.error( "Erro ao invocar método, contate o administrador! " + e.getMessage() );
		} catch ( NoSuchMethodException e ) {
			logger.error( "Erro, método não encontrado, contate o administrador! " + e.getMessage() );
		}
		return null;
	}

	/**
	 * Método para acessar o facade do bloco de detalhamento
	 * 
	 * @param blocoDetalhamento
	 * @throws FacadeErrorException
	 * @throws FacadeWarnException
	 * @throws FacadeInfoException
	 * @throws FacadeException
	 */
	@SuppressWarnings( "unchecked" )
	public void chamarFacadeLoad( BlocoDetalhamento blocoDetalhamento ) throws FacadeErrorException, FacadeWarnException, FacadeInfoException, FacadeException {
		String loadFacade = "";
		try {

			loadFacade = blocoDetalhamento.getLoadFacade();
			if ( StringUtils.isNotEmpty( loadFacade ) ) {
				Class<XFacade> clsLoadFacade =
						(Class<XFacade>) Class.forName( XContext.getXContext().getFacade( loadFacade ) );
				XFacade facade = clsLoadFacade.newInstance();
				facade.beforeExecute( facadeContext );
				facade.execute( facadeContext );
				facade.afterExecute( facadeContext );
			}

		} catch ( InstantiationException e ) {
			logger.error( "Ocorreu um erro de instanciação no facade [" + loadFacade + "].", e );
		} catch ( IllegalAccessException e ) {
			logger.error( "O construtor da classe [" + XContext.getXContext().getFacade( loadFacade )
					+ "] está definido como privado ou a classe não possui um construtor sem paramêtros.", e );
		} catch ( ClassNotFoundException e ) {
			logger.error( "A classe [" + XContext.getXContext().getFacade( loadFacade )
					+ "] não foi encontrada.", e );
		}
	}

	/**
	 * Método para acessar o facade de exclusão do bloco de detalhamento
	 * 
	 * @param blocoDetalhamento
	 * @param detalhamento
	 * @throws FacadeErrorException
	 * @throws FacadeWarnException
	 * @throws FacadeInfoException
	 * @throws FacadeException
	 */
	@SuppressWarnings( "unchecked" )
	private void chamarFacadeDelete( BlocoDetalhamento blocoDetalhamento, Object detalhamento ) throws FacadeErrorException, FacadeWarnException, FacadeInfoException, FacadeException {
		String loadFacade = "";
		/**
		 * Coloca a entidade do bloco a disposicao do facade delete
		 */
		this.facadeContext.setAttribute( PERSISTED_MODEL, detalhamento );

		try {

			loadFacade = blocoDetalhamento.getDeleteFacade();
			if ( StringUtils.isNotEmpty( loadFacade ) ) {
				Class<XFacade> clsLoadFacade =
						(Class<XFacade>) Class.forName( XContext.getXContext().getFacade( loadFacade ) );
				XFacade facade = clsLoadFacade.newInstance();
				facade.beforeExecute( this.facadeContext );
				facade.execute( this.facadeContext );
				facade.afterExecute( this.facadeContext );
			}

		} catch ( InstantiationException e ) {
			logger.error( "Ocorreu um erro de instanciação no facade [" + loadFacade + "].", e );
		} catch ( IllegalAccessException e ) {
			logger.error( "O construtor da classe [" + XContext.getXContext().getFacade( loadFacade )
					+ "] está definido como privado ou a classe não possui um construtor sem paramêtros.", e );
		} catch ( ClassNotFoundException e ) {
			logger.error( "A classe [" + XContext.getXContext().getFacade( loadFacade )
					+ "] não foi encontrada.", e );
		}
	}

	/**
	 * Método para salvar o bloco de detalhamento. É necesssário informar o processo para recuperar a lista de
	 * blocos de detalhamentos e passar o contexto para que a rotina possa recuperar a lista de campos.
	 * 
	 * @param pkProcesso
	 * @param facadeContext
	 * @throws FacadeErrorException
	 * @throws FacadeInfoException
	 */
	public void saveOrUpdate( Processo processo, XFacadeContext facadeContext ) throws FacadeErrorException, FacadeInfoException {

		Validator.assertNotNull( processo, "Processo não encontrado." );

		Validator.assertNotNull( facadeContext, "Contexto obrigatório!" );

		this.persistirBlocosDetalhamento( processo, facadeContext.getFields() );
	}

	/**
	 * Método para salvar o bloco de detalhamento
	 * 
	 * @param processo
	 * @throws FacadeErrorException
	 */
	@SuppressWarnings( { "unchecked", "null" } )
	private void persistirBlocosDetalhamento( Processo processo, Map<String, Object> blocosDetalhamento ) throws FacadeErrorException {
		Empreendimento empreendimento = processo.getEmpreendimento();

		List<BlocoDetalhamento> blocos =
				BlocoDetalhamento.findPorTipoEmpreendimentoTipoProcesso( processo.getTipoProcesso(), empreendimento.getTipoEmpreendimento() );
		Iterator<BlocoDetalhamento> iBlocos = blocos.iterator();
		try {
			while ( iBlocos.hasNext() ) {
				BlocoDetalhamento blocoDetalhamento = iBlocos.next();
				/** RECUPERA A CLASSE MODEL */
				String modelName = blocoDetalhamento.getModel();

				/**
				 * RECUPERA O FACADE
				 */
				String facadeName = blocoDetalhamento.getPersistFacade();
				boolean facadeExists = facadeName != null && !facadeName.equals( "" );
				XFacade facade = null;
				if ( facadeExists ) {
					/** Faz um lookup no contexto para pegar a classe do model */
					String facadeClass = XContext.getXContext().getFacade( facadeName );

					/**
					 * Instacia o facade
					 */
					Class<XFacade> clsFacade = (Class<XFacade>) Class.forName( facadeClass );
					facade = clsFacade.newInstance();
				}

				/** Faz um lookup no contexto para pegar a classe do model */
				String modelClass = XContext.getXContext().lookupModelClass( modelName );

				logger.debug( "MODEL(Insert): " + modelName + " [" + modelClass + "]" );

				/** Instancia o model e pega seus métodos declarados */
				Class<?> cls = Class.forName( modelClass );

				Object model = null;
				Map<String, Object> map = new HashMap<String, Object>( 1 );
				map.put( "processo.pkProcesso", processo.getPkProcesso() );
				model = QueryUtil.find( cls, map, this.facadeContext.getEntityManager() );
				if ( model == null ) {
					model = cls.newInstance();
				}

				String field = "";
				Object value = null;
				String[] values = null;
				Collection<Object> params = new ArrayList<Object>( 10 );

				for ( Iterator<String> iter = blocosDetalhamento.keySet().iterator(); iter.hasNext(); ) {
					field = iter.next();
					if ( field.startsWith( modelName + "_" ) ) {
						field = field.split( "_" )[1];

						String fieldName = FacadeUtil.getFirstField( field );
						Field clsField = cls.getDeclaredField( fieldName );

						/** Caso NAO seja uma coleção */
						if ( !clsField.isAnnotationPresent( OneToMany.class )
								&& !clsField.isAnnotationPresent( ManyToOne.class ) ) {
							if ( blocosDetalhamento.get( field ) != null
									&& clsField.isAnnotationPresent( Temporal.class ) ) {
								if ( clsField.getAnnotation( Temporal.class ).value().equals( TemporalType.TIMESTAMP ) ) {
									SimpleDateFormat format = new SimpleDateFormat( "dd/MM/yyyy HH:mm" );
									if ( blocosDetalhamento.get( field ).toString().length() == 10 ) {
										String tmp = blocosDetalhamento.get( field ).toString();
										tmp = tmp + " 00:00";
										value = format.parse( tmp );
									} else {
										value = format.parse( blocosDetalhamento.get( field ).toString() );
									}
								}
							} else {
								// Pega o valor do campo passado no form
								value =
										FacadeUtil.getRealValue( blocosDetalhamento.get( modelName + "_"
												+ field ), clsField.getType() );
							}
						} else if ( clsField.isAnnotationPresent( OneToMany.class ) ) {

							// Caso seja uma coleção pega o tipo do campo
							OneToMany oneToMany = clsField.getAnnotation( OneToMany.class );

							Class<?> itemType = oneToMany.targetEntity();
							logger.debug( "QTD de parametros: " + values.length );
							for ( int i = 0; i < values.length; i++ ) {
								if ( !values[i].equals( "" ) ) {
									value = facadeContext.getEntityManager().find( itemType, values[i] );
									params.add( value );
								}
							}
						} else if ( clsField.isAnnotationPresent( ManyToOne.class ) ) {
							ManyToOne manyToOne = clsField.getAnnotation( ManyToOne.class );
							Class<?> targetEntity = manyToOne.targetEntity();
							Field clsPkField = FacadeUtil.getLastField( targetEntity, field );

							/**
							 * Pega a fk pela PK passada
							 */
							value =
									FacadeUtil.getRealValue( blocosDetalhamento.get( modelName + "_" + field ), clsPkField.getType() );

							/**
							 * Transforma a fk em um objeto da classe
							 */
							if ( value != null ) {
								value = facadeContext.getEntityManager().find( targetEntity, value );
							}
						}

						/**
						 * Torna a primeira letra do campo maiscula para seguir
						 * o padrao javabean
						 */
						PropertyUtils.setSimpleProperty( model, fieldName, value );
					}
				}

				/**
				 * Seta o processo relacionado ao bloco de detalhamento
				 */
				PropertyUtils.setSimpleProperty( model, "processo", processo );
				facadeContext.getEntityManager().persist( model );

				if ( facadeExists ) {
					/**
					 * Executa o facade do Bloco de detalhamento
					 */
					facadeContext.setAttribute( ProcessoBO.PERSISTED_MODEL, model );
					facade.beforeExecute( facadeContext );
					facade.execute( facadeContext );
					facade.afterExecute( facadeContext );
				}
			}
		} catch ( InvocationTargetException e ) {
			logger.error( "Ocorreu uma exceção no objeto alvo da invocação", e );
			throw new FacadeErrorException( "Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema." );
		} catch ( IllegalArgumentException e ) {
			logger.error( "Ocorreu uma exceção na invocação, os argumentos passados são inválidos.", e );
			throw new FacadeErrorException( "Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema." );
		} catch ( SecurityException e ) {
			logger.error( "Ocorreu uma exceção de segurança.", e );
			throw new FacadeErrorException( "Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema." );
		} catch ( NoSuchMethodException e ) {
			logger.error( "O metódo invocado não existe.", e );
			throw new FacadeErrorException( "Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema." );
		} catch ( IllegalAccessException e ) {
			logger.error( "O metódo acessado não é público.", e );
			throw new FacadeErrorException( "Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema." );
		} catch ( InstantiationException e ) {
			logger.error( "Ocorreu uma exceção de instanciação.", e );
			throw new FacadeErrorException( "Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema." );
		} catch ( ClassNotFoundException e ) {
			logger.error( "A classe não foi encontrada.", e );
			throw new FacadeErrorException( "Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema." );
		} catch ( NoSuchFieldException e ) {
			logger.error( "O campo procurado não existe.", e );
			throw new FacadeErrorException( "Ocorreu um exceção na fábrica de models" );
		} catch ( FacadeInfoException e ) {
			logger.error( e.getMessage(), e );
			throw new FacadeErrorException( e.getMessage() );
		} catch ( Exception e ) {
			logger.error( "Ocorreu um ExceptionError - Verifique.", e );
			throw new FacadeErrorException( "Ocorreu um erro na requisição do processo! Verifique os dados digitados! Se persistir o erro, por favor contacte um administrador do sistema." );
		}
	}
}
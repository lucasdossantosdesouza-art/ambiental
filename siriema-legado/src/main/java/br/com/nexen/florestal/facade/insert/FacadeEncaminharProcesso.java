package br.com.nexen.florestal.facade.insert;

import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;

import br.com.nexen.florestal.model.*;
import br.com.nexen.xfweb.servlet.XRequest;
import org.apache.commons.lang.StringUtils;

import br.com.nexen.florestal.model.Caminho.StatusEncaminhamento;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.User;

import javax.ejb.EJB;

public class FacadeEncaminharProcesso extends EmptyFacade {

	/*
	 * (non-Javadoc)
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade
	 * .XFacadeContext)
	 */

	// @Override
	// public void beforeExecute(XFacadeContext facadeContext)
	// throws FacadeException, FacadeErrorException, FacadeWarnException,
	// FacadeInfoException {
	// try {
	// validarDadosObrigatorios(facadeContext);
	// } catch (FacadeWarnException e) {
	// montaCombosAjax(facadeContext);
	// e.setRedirectType(FacadeException.DISPATCH);
	// throw e;
	// }
	//
	// super.beforeExecute(facadeContext);
	// }

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Override
	public void afterExecute(XFacadeContext facadeContext) throws FacadeException {
		Integer pkProcesso = Integer.valueOf( facadeContext.getFields().get( "pkProcesso" ).toString() );
		facadeContext.getRequest().setRedirectType( XRequest.REDIRECT);
		facadeContext.getRequest().setXDestiny(facadeContext.getRequest().getContextPath()+
				"../gpla/laudotecnico/default.xhtml?processo="
				+pkProcesso+"&concluir=1&OId="+facadeContext.getRequest().getXOId());
	}

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Integer pkProcesso = Integer.valueOf( facadeContext.getFields().get( "pkProcesso" ).toString() );
		Processo processo = Processo.findByPrimaryKey( pkProcesso );

		Integer pkEtapa = Integer.valueOf( facadeContext.getFields().get( "etapa.pkEtapa" ).toString() );
		Etapa etapa = Etapa.findByPrimaryKey( pkEtapa );

		User user = facadeContext.getRequest().getLoginUser();
		Pessoa pessoa = Pessoa.findByUser( user.getPkUser() );
		Integer usuarioAtual = pessoa.getPkPessoa();

		List<Notificacao> despachosCriados = Notificacao.findAllByProcessoAndStatusNotificacao(pkProcesso,
				EnumSet.of(Notificacao.StatusNotificacao.CRIADO));

		List<ParecerProcesso> pareceresCriados = ParecerProcesso.findAllByProcessoAndStatus(pkProcesso,
				ParecerProcesso.CRIADO);

		PessoaFisica tecnico = new PessoaFisica();
		// super.execute(facadeContext);
		// }

		/**
		 * Valida se todos os dados obrigatórios estão preenchidos
		 * 
		 * @param facadeContext
		 * @throws FacadeWarnException
		 */
		// private void validarDadosObrigatorios(XFacadeContext facadeContext)
		// throws FacadeWarnException {

		/**
		 * Verifica se foi preenchido os atributos para o Novo Encaminhamento
		 */

		try {
			if ( facadeContext.getFields().get( "comentario" ) == null
					|| facadeContext.getFields().get( "comentario" ).toString().equalsIgnoreCase( "" ) ) {
				throw new FacadeWarnException( "Informe o Parecer de Encaminhamento" );
			}
		} catch ( FacadeWarnException e ) {
			montaCombosAjax( facadeContext );
			e.setRedirectType( FacadeException.DISPATCH );
			throw e;
		}

		try {
			if ( facadeContext.getFields().get( "publico" ) == null
					|| facadeContext.getFields().get( "publico" ).toString().equalsIgnoreCase( "" ) ) {
				throw new FacadeWarnException( "Informe se o Parecer será Público" );
			}
		} catch ( FacadeWarnException e ) {
			montaCombosAjax( facadeContext );
			e.setRedirectType( FacadeException.DISPATCH );
			throw e;
		}

		/*
		 * Retirado a Verificação de Processo Formado, pois agora
		 * é permitido encaminhar o processo mesmo que ele não esteja FORMADO
		 */

		/**
		 * 
		 * Verifica se o Processo Já Foi Formado
		 * 
		 */
		/*
		 * try {
		 * if (processo.getNumero().contains("PRE")) {
		 * throw new FacadeWarnException(
		 * "Processo Não Foi Formado! Para Encaminhar o Processo, o Mesmo Deve Estar Formado!");
		 * }
		 * } catch (FacadeWarnException e) {
		 * montaCombosAjax(facadeContext);
		 * e.setRedirectType(FacadeException.DISPATCH);
		 * throw e;
		 * }
		 */

		/**
		 * 
		 * Verifica se o Processo Tem como Responsável um Tecnico ou
		 * CentroInformação. Se for CentroInformação, então o Processo não pode
		 * ser ENCAMINHADO e sim RETIDO
		 * 
		 */
		try {
			if ( null == processo.getCaminho().getTecnico() ) {
				throw new FacadeWarnException( "Processo Não Pode Ser Encaminhado, Somente Pode Ser Retido, Pois o Responsável Pelo Mesmo é o Centro de Informação" );
			}
		} catch ( FacadeWarnException e ) {
			montaCombosAjax( facadeContext );
			e.setRedirectType( FacadeException.DISPATCH );
			throw e;
		}

		/**
		 * 
		 * Só Encaminha o Processo Se o Usuário Logado for o Responsável pelo
		 * Processo
		 * 
		 */

		Integer tecnicoAtual = processo.getCaminho().getTecnico().getPkPessoa();

		try {
			if ( !tecnicoAtual.equals( usuarioAtual ) ) {
				throw new FacadeWarnException( "Você Não Pode Encaminhar o Processo, pois não é o Usuário Responsável" );
			}
		} catch ( FacadeWarnException e ) {
			montaCombosAjax( facadeContext );
			e.setRedirectType( FacadeException.DISPATCH );
			throw e;
		}

		/**
		 * 
		 * Faz o Encaminhamento do Processo Conforme o Atributo PESSOAL da
		 * Próxima Etapa (ENCAMINHAMENTO OBRIGATORIO P/UM RESPONS., OPCIONAL ou
		 * CENTROINFORMAÇÃO) e Se foi Preenchido o Atributo Responsável Conforme
		 * as Obrigatoriedades do Atributo PESSOAL
		 * 
		 */

		boolean salvarTecnico = false;
		boolean salvarCentroInformacao = false;

		if ( etapa.getPessoal() == 1 ) { // ENCAMINHAMENTO OBRIGATÓRIO
			try {
				if ( facadeContext.getFields().get( "tecnico" ) == null
						|| facadeContext.getFields().get( "tecnico" ).toString().equalsIgnoreCase( "" ) ) {
					throw new FacadeWarnException( "Esta Etapa Exige um Usuário Responsável" );
				} else {
					salvarTecnico = true;
				}
			} catch ( FacadeWarnException e ) {
				montaCombosAjax( facadeContext );
				e.setRedirectType( FacadeException.DISPATCH );
				throw e;
			}

		} else if ( etapa.getPessoal() == 2 ) { // ENCAMINHAMENTO OPCIONAL
			if ( facadeContext.getFields().get( "tecnico" ) == null
					|| facadeContext.getFields().get( "tecnico" ).toString().equalsIgnoreCase( "" ) ) {
				salvarCentroInformacao = true;
			} else {
				salvarTecnico = true;
			}
		} else {// ENCAMINHAMENTO PARA O CENTRO DE INFORMAÇÃO (PESSOAL=0)
			salvarCentroInformacao = true;
		}

		if ( salvarTecnico ) {
			Integer pkPessoa = Integer.valueOf( facadeContext.getFields().get( "tecnico" ).toString() );
			tecnico = PessoaFisica.findByPrimaryKey( pkPessoa );
		}

		/**
		 * Só Encaminha o Processo para a Etapa do Tipo "3 - ARQUIVAMENTO" Se o
		 * mesmo não contenha nenhuma Pendencia com Status em "0 - ABERTA"
		 */

		if ( etapa.getTipo() == 3 ) { // ARQUIVAMENTO
			try {
				if (PendenciaProcesso.temPendencia( processo.getPkProcesso(), 0)) {
					throw new FacadeWarnException( "Você não Pode Fazer esse Encaminhamento, pois o Processo Apresenta Pendências" );
				}
			} catch ( FacadeWarnException e ) {
				montaCombosAjax( facadeContext );
				e.setRedirectType( FacadeException.DISPATCH );
				throw e;
			}

		}

		Integer pkCentroInformacao =
				Integer.valueOf( facadeContext.getFields().get( "centroInformacao.pkCentroInformacao" ).toString() );
		CentroInformacao centroInformacao = CentroInformacao.findByPrimaryKey( pkCentroInformacao );
		// }

		/**
		 * Verifica se o Encaminhando Atual Ainda não foi Aceito pelo Destinatário.
		 * Caso essa situação seja confirmada, o Encaminhamento Anterior Deverá ser Cancelado para que um novo
		 * Encaminhamento (Caminho) seja Realizado
		 */

		Caminho caminhoAtual;

		caminhoAtual =
				Caminho.findByProcessoEncaminhamentoPendente( processo.getPkProcesso(), Caminho.StatusEncaminhamento.PENDENTE );

		try {
			if ( caminhoAtual != null ) {
				throw new FacadeWarnException( "Você não Pode Fazer esse Encaminhamento, pois o mesmo já foi Encaminhado e está Pendente de Aceitação! Para Realizar o Encaminhamento Desejado, Favor CANCELAR o Encaminhamento Anterior através da opção CANCELAR ENCAMINHAMENTO" );
			}
		} catch ( FacadeWarnException e ) {
			montaCombosAjax( facadeContext );
			e.setRedirectType( FacadeException.DISPATCH );
			throw e;
		}

		/**
		 * Salva o novo caminho
		 */

		Date novaData = new Date();
		Caminho caminho = new Caminho();
		Caminho caminhoAnterior = processo.getCaminho();

		caminho.setHost( facadeContext.getRequest().getRemoteAddr() );
		caminho.setComentario( facadeContext.getFields().get( "comentario" ).toString() );
		caminho.setPublico( Integer.valueOf( facadeContext.getFields().get( "publico" ).toString() ) );
		caminho.setProcesso( processo );
		caminho.setEtapa( etapa );
		caminho.setDataEntrada( novaData );
		caminho.setCaminhoAnterior( processo.getCaminho() );
		caminho.setStatusEncaminhamento( StatusEncaminhamento.ACEITO );
		caminho.setParecerRecusa("ACEITO Automaticamente.");

		if ( salvarTecnico ) {
			caminho.setTecnico( tecnico );
		}
		if ( salvarCentroInformacao ) {
			caminho.setCentroInformacao( centroInformacao );
		}
		caminho = facadeContext.getEntityManager().merge( caminho );
		facadeContext.getEntityManager().persist( caminho );

		/**
		 * Atualiza A Data do caminho Anterior
		 */
		caminhoAnterior.setDataSaida( novaData );
		caminhoAnterior = facadeContext.getEntityManager().merge( caminhoAnterior );
		facadeContext.getEntityManager().persist( caminhoAnterior );

		if (despachosCriados != null && !despachosCriados.isEmpty()) {
			for (Notificacao despacho : despachosCriados) {
				despacho.setStatusNotificacao(Notificacao.StatusNotificacao.CONCLUIDO);
				facadeContext.getEntityManager().merge(despacho);
			}
		}

		if (pareceresCriados != null && !pareceresCriados.isEmpty()) {
			for (ParecerProcesso parecerProcesso: pareceresCriados) {
				parecerProcesso.setStatusParecer(ParecerProcesso.CONCLUIDO);
				facadeContext.getEntityManager().merge(parecerProcesso);
			}
		}

		// Retirado a Atualização do atributo caminho da Classe Processo,
		// pois agora o caminho do Processo só será
		// atualizado quando da ACEITAÇÃO do Processo (see:CaminhoUpdate)
		/**
		 * Atualiza o processo
		 */
		/*
		 * processo.setCaminho( caminho );
		 * processo = facadeContext.getEntityManager().merge( processo );
		 * facadeContext.getEntityManager().persist( processo );
		 */
		processo.setCaminho( caminho );
		processo = facadeContext.getEntityManager().merge( processo );
		facadeContext.getEntityManager().persist( processo );


	}

	/**
	 * Monta os combos ajax conforme estão selecionados
	 * 
	 * @param facadeContext
	 */
	protected void montaCombosAjax( XFacadeContext facadeContext ) {
		if ( facadeContext.getFields().get( "etapa.pkEtapa" ) != null ) {
			if ( StringUtils.isNotEmpty( (String) facadeContext.getFields().get( "etapa.pkEtapa" ) ) ) {
				facadeContext.getFields().put( "etapa.pkEtapa_on", "" );
				Integer pkEtapa = Integer.valueOf( (String) facadeContext.getFields().get( "etapa.pkEtapa" ) );

				List<EtapaCentroInformacao> lista =
						EtapaCentroInformacao.findEtapaCentroInformacaoByEtapa( pkEtapa );
				List<CentroInformacao> centroInformacoes = new ArrayList<CentroInformacao>();
				for ( EtapaCentroInformacao item : lista ) {
					centroInformacoes.add( item.getCentroInformacao() );
				}

				facadeContext.getRequest().getHttpRequest().setAttribute( "centroInformacoes", centroInformacoes );

			}
		}
		if ( facadeContext.getFields().get( "tecnico" ) != null ) {
			Integer pkCentroInformacao =
					Integer.valueOf( (String) facadeContext.getFields().get( "centroInformacao.pkCentroInformacao" ) );

			List<PessoaFisica> tecnicos = PessoaFisica.findTecnicoByCentroInformacao( pkCentroInformacao );

			facadeContext.getRequest().getHttpRequest().setAttribute( "tecnicos", tecnicos );

		}

	}

}

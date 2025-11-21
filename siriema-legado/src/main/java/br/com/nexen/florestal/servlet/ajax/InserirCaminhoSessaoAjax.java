/**
 * 
 */
package br.com.nexen.florestal.servlet.ajax;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.nexen.florestal.model.*;
import net.sourceforge.ajaxtags.servlets.BaseAjaxServlet;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para inserir o caminho na sessão
 * 
 * Parâmetros: pkProcesso, pkEtapa, pkCentroInformacao, pkTecnico, parecer, publico
 * 
 * @author Daniel Pires Martins
 * @since 05/08/2011
 */
public class InserirCaminhoSessaoAjax extends BaseAjaxServlet {
	private Integer pkProcesso;
	private Integer pkEtapa;
	private Etapa etapa;
	private Integer pkCentroInformacao;
	private Integer pkTecnico;
	private String parecer;
	private Integer publico;

	private static final long serialVersionUID = 7867563403081664856L;

	/**
	 * Método de validação dos campos do formulário
	 * 
	 * @param request
	 * @param response
	 * @throws Exception
	 */
	@SuppressWarnings( "unchecked" )
	private void isValid( HttpServletRequest request, HttpServletResponse response ) throws Exception {
		SessionCollectionUtil session = new SessionCollectionUtil( request.getSession() );
		List<Caminho> listCaminho = null;
		
		request.setCharacterEncoding("iso-8859-1");  

		try {
			Validator.assertRequired( request.getParameter( "pkProcesso" ), "Processo obrigatório." );
			this.pkProcesso = Integer.valueOf( request.getParameter( "pkProcesso" ).toString() );

			Validator.assertRequired( request.getParameter( "pkEtapa" ), "Etapa obrigatória." );
			this.pkEtapa = Integer.valueOf( request.getParameter( "pkEtapa" ).toString() );
			this.etapa = Etapa.findByPrimaryKey( pkEtapa );
			Validator.assertNotNull( etapa, "Etapa não encontrada." );

			Validator.assertRequired( request.getParameter( "pkCentroInformacao" ), "Centro de informação obrigatório." );
			this.pkCentroInformacao =
					Integer.valueOf( request.getParameter( "pkCentroInformacao" ).toString() );

			// Encaminhamento obrigatório para o técnico
			if ( etapa.getPessoal() == Etapa.ENCAMINHAMENTO_OBRIGATORIO ) {
				Validator.assertRequired( request.getParameter( "pkTecnico" ), "Técnico obrigatório." );
				this.pkTecnico = Integer.valueOf( request.getParameter( "pkTecnico" ).toString() );
			}

			this.parecer =
					( request.getParameter( "parecer" ) != null ? request.getParameter( "parecer" ).toString() : "" );
			this.publico =
					Integer.valueOf( request.getParameter( "publico" ) != null ? request.getParameter( "publico" ).toString() : "0" );

		} catch ( Exception e ) {
			throw new Exception( e );
		}

		Processo processo = Processo.findByPrimaryKey( this.pkProcesso );

		/**
		 * Verifica se o Encaminhando Atual Ainda não foi Aceito pelo Destinatário.
		 * Caso essa situação seja confirmada, o Encaminhamento Anterior Deverá ser Cancelado para que
		 * um novo Encaminhamento (Caminho) seja Realizado
		 */
		if ( null != ( Caminho.findByProcessoEncaminhamentoPendente( this.pkProcesso, Caminho.StatusEncaminhamento.PENDENTE ) ) ) {
			throw new Exception( "Você não Pode Fazer esse Encaminhamento, pois o mesmo já foi Encaminhado e está Pendente de Aceitação! Para Realizar o Encaminhamento Desejado, Favor CANCELAR o Encaminhamento Anterior através da opção CANCELAR ENCAMINHAMENTO" );
		}

		/**
		 * Verifica se o Processo Tem como Responsável um Tecnico ou
		 * CentroInformação. Se for CentroInformação, então o Processo não pode
		 * ser ENCAMINHADO e sim RETIDO
		 */

		if ( null == processo.getCaminho().getTecnico() ) {
			throw new Exception( "Processo Não Pode Ser Encaminhado, Somente Pode Ser Retido, Pois o Responsável Pelo Mesmo é o Centro de Informação" );
		}

		/**
		 * Só Encaminha o Processo Se o Usuário Logado for o Responsável pelo
		 * Processo
		 */

		Integer usuarioAtual =
				Integer.valueOf( request.getSession().getAttribute( "pkTecnicoSessao" ).toString() );

		Integer tecnicoAtual = processo.getCaminho().getTecnico().getPkPessoa();

		if ( !tecnicoAtual.equals( usuarioAtual ) ) {
			throw new Exception( "Você Não Pode Encaminhar o Processo, pois não é o Usuário Responsável" );
		}

		/**
		 * Só Encaminha o Processo para a Etapa do Tipo "3 - ARQUIVAMENTO" Se o
		 * mesmo não contenha nenhuma Pendencia com Status em "0 - ABERTA"
		 */

		if ( etapa.getTipo() == 3 ) { // ARQUIVAMENTO
			if (PendenciaProcesso.temPendencia( this.pkProcesso, 0)) {
				throw new Exception( "Você não Pode Fazer esse Encaminhamento, pois o Processo Apresenta Pendências" );
			}
		}

		listCaminho = (List<Caminho>) session.get( "listCaminho" );
		if ( listCaminho != null ) {
			for ( Caminho caminho : listCaminho ) {
				if ( caminho.getProcesso().getPkProcesso().equals( this.pkProcesso ) ) {
					throw new Exception( "Processo já incluído." );
				}
			}
		}
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * net.sourceforge.ajaxtags.servlets.BaseAjaxXmlAction#getXmlContent(javax.servlet.http.HttpServletRequest
	 * , javax.servlet.http.HttpServletResponse)
	 */
	@SuppressWarnings( "unchecked" )
	@Override
	public String getXmlContent( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException {
		SessionCollectionUtil session = new SessionCollectionUtil( request.getSession() );
		List<Caminho> listCaminho = null;

		try {
			this.isValid( request, response );
		} catch ( Exception e ) {
			return e.getMessage();
		}

		Processo processo = Processo.findByPrimaryKey( pkProcesso );
		
		Caminho caminho = new Caminho();
		caminho.setComentario( parecer );
		caminho.setDataEntrada( new Date() );
		caminho.setEtapa( Etapa.findByPrimaryKey( this.pkEtapa ) );
		caminho.setHost( request.getLocalAddr() );
		caminho.setProcesso( Processo.findByPrimaryKey( this.pkProcesso ) );
		caminho.setPublico( publico );
		caminho.setCaminhoAnterior( processo.getCaminho() );
		caminho.setStatusEncaminhamento( Caminho.StatusEncaminhamento.ACEITO );
		caminho.setParecerRecusa("ACEITO Automaticamente.");

		boolean salvarTecnico = false;
		boolean salvarCentroInformacao = false;

		if ( this.etapa.getPessoal() == Etapa.ENCAMINHAMENTO_OBRIGATORIO ) {
			salvarTecnico = true;
		} else if ( this.etapa.getPessoal() == Etapa.ENCAMINHAMENTO_OPCIONAL ) {
			if ( request.getParameter( "pkTecnico" ) == null
					|| request.getParameter( "pkTecnico" ).toString().equalsIgnoreCase( "" ) ) {
				salvarCentroInformacao = true;
			} else {
				salvarTecnico = true;
			}
		} else {// ENCAMINHAMENTO PARA O CENTRO DE INFORMAÇÃO (PESSOAL=0)
			salvarCentroInformacao = true;
		}

		if ( salvarTecnico ) {
			this.pkTecnico = Integer.valueOf( request.getParameter( "pkTecnico" ).toString() );
			caminho.setTecnico( PessoaFisica.findByPrimaryKey( this.pkTecnico ) );
		}

		if ( salvarCentroInformacao ) {
			caminho.setCentroInformacao( CentroInformacao.findByPrimaryKey( this.pkCentroInformacao ) );
		}

		if ( session.get( "listCaminho" ) != null ) {
			listCaminho = (List<Caminho>) session.get( "listCaminho" );
			listCaminho.add( caminho );
		} else {
			listCaminho = new ArrayList<Caminho>();
			listCaminho.add( caminho );
		}
		session.put( "listCaminho", listCaminho );

		return "";
	}
}
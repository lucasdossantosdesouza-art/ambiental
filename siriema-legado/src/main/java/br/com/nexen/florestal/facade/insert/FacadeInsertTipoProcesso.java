package br.com.nexen.florestal.facade.insert;

import java.util.List;
import java.util.ListIterator;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.CondicionanteGeral;
import br.com.nexen.florestal.model.Documento;
import br.com.nexen.florestal.model.ProcessoEmpreendimentoDetalhamento;
import br.com.nexen.florestal.model.ReferenciaLegal;
import br.com.nexen.florestal.model.TipoProcesso;
import br.com.nexen.florestal.model.TipoProcessoDocumento;
import br.com.nexen.florestal.model.TipoProcessoReferenciaLegal;
import br.com.nexen.florestal.model.TipoProcessoReport;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimento;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimentoCondicionanteGeral;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimentoDocumento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.FacadeInsertUniqueName;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Report;

public class FacadeInsertTipoProcesso extends FacadeInsertUniqueName {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger( FacadeInsertTipoProcesso.class );

	@Override
	@SuppressWarnings( "unchecked" )
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeInfoException, FacadeErrorException, FacadeException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext.getRequest().getSession() );

		/**
		 * VALIDAR O RELACIONAMENTO ENTRE TIPO DE PROCESSO TIPO DE EMPREENDIMENTO E DOCUMENTO
		 */
		List<TipoProcessoTipoEmpreendimento> tiposEmpreendimento =
				(List<TipoProcessoTipoEmpreendimento>) facadeContext.getRequest().getSession( true ).getAttribute( "tiposEmpreendimento" );

		if ( tiposEmpreendimento == null ) {
			throw new FacadeInfoException( "O Tipo de Processo deve possuir pelo menos um Tipo de Empreendimento." );
		}

		/**
		 * VALIDAR O RELACIONAMENTO ENTRE TIPO DE PROCESSO E DOCUMENTO
		 */
		List<TipoProcessoDocumento> listTipoProcessoDocumento =
				(List<TipoProcessoDocumento>) session.get( "listTipoProcessoDocumento" );
		if ( listTipoProcessoDocumento == null || listTipoProcessoDocumento.size() == 0 ) {
			throw new FacadeInfoException( "É necessário incluir ao menos 1 documento." );
		}
	}

	@Override
	@SuppressWarnings( "unchecked" )
	public void afterExecute( XFacadeContext facadeContext ) throws FacadeInfoException, FacadeErrorException, FacadeException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext.getRequest().getSession() );

		TipoProcesso tipoProcesso = (TipoProcesso) facadeContext.getAttribute( FacadeInsert.PERSISTED_MODEL );

		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO
		 * E OS DOCUMENTOS
		 */

		List<TipoProcessoDocumento> listTipoProcessoDocumento =
				(List<TipoProcessoDocumento>) session.get( "listTipoProcessoDocumento" );
		for ( TipoProcessoDocumento tipoProcessoDocumento : listTipoProcessoDocumento ) {
			logger.debug( "Documento = " + tipoProcessoDocumento.getDocumento() );
			tipoProcessoDocumento.setTipoProcesso( tipoProcesso );
			tipoProcessoDocumento.setDocumento( facadeContext.getEntityManager().merge( tipoProcessoDocumento.getDocumento() ) );
			facadeContext.getEntityManager().persist( tipoProcessoDocumento );
		}

		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO
		 * E AS REFERENCIAS LEGAIS
		 */

		String[] referencias = facadeContext.getRequest().getParameterValues( "referenciaLegal" );

		if ( referencias != null ) {
			for ( int i = 0; i < referencias.length; i++ ) {
				Integer fkReferenciaLegal = new Integer( referencias[i] );
				TipoProcessoReferenciaLegal tipoProcessoReferenciaLegal = new TipoProcessoReferenciaLegal();
				tipoProcessoReferenciaLegal.setTipoProcesso( tipoProcesso );
				ReferenciaLegal referenciaLegal = ReferenciaLegal.findByPrimaryKey( fkReferenciaLegal );
				tipoProcessoReferenciaLegal.setReferenciaLegal( referenciaLegal );
				facadeContext.getEntityManager().persist( tipoProcessoReferenciaLegal );
			}
		}

		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO E O TIPO DE EMPREENDIMENTO
		 * E SEUS BLOCOS DE DETALHAMENTO
		 */

		List<TipoProcessoTipoEmpreendimento> tiposEmpreendimento =
				(List<TipoProcessoTipoEmpreendimento>) facadeContext.getRequest().getSession( true ).getAttribute( "tiposEmpreendimento" );

		if ( tiposEmpreendimento == null ) {
			throw new FacadeInfoException( "O Tipo de Processo deve possuir pelo menos um Tipo de Empreendimento." );
		}

		for ( ListIterator<TipoProcessoTipoEmpreendimento> iter = tiposEmpreendimento.listIterator(); iter.hasNext(); ) {
			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento = iter.next();
			tipoProcessoTipoEmpreendimento.setTipoProcesso( tipoProcesso );
			facadeContext.getEntityManager().persist( tipoProcessoTipoEmpreendimento );

			List<ProcessoEmpreendimentoDetalhamento> processosEmpreendimentoDetalhamento =
					(List<ProcessoEmpreendimentoDetalhamento>) facadeContext.getRequest().getSession( true ).getAttribute( "processosEmpreendimentoDetalhamento" );
			for ( ListIterator<ProcessoEmpreendimentoDetalhamento> iProcessosEmpreendimentoDetalhamento =
					processosEmpreendimentoDetalhamento.listIterator(); iProcessosEmpreendimentoDetalhamento.hasNext(); ) {
				ProcessoEmpreendimentoDetalhamento processoEmpreendimentoDetalhamento =
						iProcessosEmpreendimentoDetalhamento.next();

				if ( processoEmpreendimentoDetalhamento.getTipoProcessoTipoEmpreendimento().getTipoEmpreendimento().equals( tipoProcessoTipoEmpreendimento.getTipoEmpreendimento() ) ) {
					processoEmpreendimentoDetalhamento.setTipoProcessoTipoEmpreendimento( tipoProcessoTipoEmpreendimento );
					facadeContext.getEntityManager().persist( processoEmpreendimentoDetalhamento );
				}
			}

		}

		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO E O TIPO DE EMPREENDIMENTO
		 * E SEUS DOCUMENTOS
		 */
		List<TipoProcessoTipoEmpreendimento> listTipoProcessoTipoEmpreendimento =
				(List<TipoProcessoTipoEmpreendimento>) facadeContext.getRequest().getSession( true ).getAttribute( "tiposEmpreendimento" );

		for ( ListIterator<TipoProcessoTipoEmpreendimento> iter =
				listTipoProcessoTipoEmpreendimento.listIterator(); iter.hasNext(); ) {
			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento = iter.next();

			List<Documento> listDocumentoTipoEmpreendimento =
					(List<Documento>) facadeContext.getRequest().getSession( true ).getAttribute( "listDocumentoTipoEmpreendimento" );
			for ( ListIterator<Documento> iterListDocumentoTipoEmpreendimento =
					listDocumentoTipoEmpreendimento.listIterator(); iterListDocumentoTipoEmpreendimento.hasNext(); ) {
				Documento documento = iterListDocumentoTipoEmpreendimento.next();
				TipoProcessoTipoEmpreendimentoDocumento tipoProcessoTipoEmpreendimentoDocumento =
						new TipoProcessoTipoEmpreendimentoDocumento();
				if ( documento != null ) {
					tipoProcessoTipoEmpreendimentoDocumento.setTipoProcesso( tipoProcesso );
					tipoProcessoTipoEmpreendimentoDocumento.setTipoEmpreendimento( tipoProcessoTipoEmpreendimento.getTipoEmpreendimento() );
					tipoProcessoTipoEmpreendimentoDocumento.setDocumento( documento );
					facadeContext.getEntityManager().persist( tipoProcessoTipoEmpreendimentoDocumento );
				}
			}
		}

		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO E O TIPO DE EMPREENDIMENTO E AS
		 * CONDICIONANTES GERAIS
		 */
		List<TipoProcessoTipoEmpreendimento> listTipoProcessoTipoEmpreendimentoCondicionanteGeral =
				(List<TipoProcessoTipoEmpreendimento>) facadeContext.getRequest().getSession( true ).getAttribute( "tiposEmpreendimento" );

		for ( ListIterator<TipoProcessoTipoEmpreendimento> iterator =
				listTipoProcessoTipoEmpreendimentoCondicionanteGeral.listIterator(); iterator.hasNext(); ) {
			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento = iterator.next();

			List<CondicionanteGeral> listCondicionanteGeral =
					(List<CondicionanteGeral>) facadeContext.getRequest().getSession( true ).getAttribute( "condicionanteGeral" );

			if ( listCondicionanteGeral != null && listCondicionanteGeral.size() > 0 ) {
				for ( CondicionanteGeral condicionanteGeral : listCondicionanteGeral ) {
					TipoProcessoTipoEmpreendimentoCondicionanteGeral tipoEmpreendimentoCondicionanteGeral =
							new TipoProcessoTipoEmpreendimentoCondicionanteGeral();
					tipoEmpreendimentoCondicionanteGeral.setTipoEmpreendimento( tipoProcessoTipoEmpreendimento.getTipoEmpreendimento() );
					tipoEmpreendimentoCondicionanteGeral.setTipoProcesso( tipoProcessoTipoEmpreendimento.getTipoProcesso() );
					tipoEmpreendimentoCondicionanteGeral.setCondicionanteGeral( condicionanteGeral );
					facadeContext.getEntityManager().persist( tipoEmpreendimentoCondicionanteGeral );
				}
			}

		}

		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO
		 * E OS RELATORIOS
		 */

		String[] relatorios = facadeContext.getRequest().getParameterValues( "relatorios" );

		if ( relatorios != null ) {
			for ( int i = 0; i < relatorios.length; i++ ) {
				Integer fkRelatorio = new Integer( relatorios[i] );
				TipoProcessoReport tipoProcessoReport = new TipoProcessoReport();
				tipoProcessoReport.setTipoProcesso( tipoProcesso );
				Report report = Report.findByPrimaryKey( fkRelatorio );
				report = facadeContext.getEntityManager().merge( report );
				tipoProcessoReport.setReport( report );
				facadeContext.getEntityManager().persist( tipoProcessoReport );
			}
		}

	}
}

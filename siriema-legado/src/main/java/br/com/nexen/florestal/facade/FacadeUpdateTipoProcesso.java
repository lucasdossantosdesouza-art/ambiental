package br.com.nexen.florestal.facade;

import java.util.Iterator;
import java.util.List;
import javax.persistence.Query;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.ReferenciaLegal;
import br.com.nexen.florestal.model.TipoProcesso;
import br.com.nexen.florestal.model.TipoProcessoDocumento;
import br.com.nexen.florestal.model.TipoProcessoReferenciaLegal;
import br.com.nexen.florestal.model.TipoProcessoReport;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.FacadeUpdateUniqueName;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Report;

public class FacadeUpdateTipoProcesso extends FacadeUpdateUniqueName {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger( FacadeUpdateTipoProcesso.class );

	/*
	 * (non-Javadoc)
	 * @see
	 * br.com.nexen.xfweb.facade.FacadeUpdateUniqueName#beforeExecute(br.com.nexen.xfweb.facade.XFacadeContext
	 * )
	 */
	@SuppressWarnings( "unchecked" )
	@Override
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext.getRequest().getSession() );
		List<TipoProcessoDocumento> listTipoProcessoDocumento =
				(List<TipoProcessoDocumento>) session.get( "listTipoProcessoDocumento" );
		if ( listTipoProcessoDocumento == null || listTipoProcessoDocumento.size() == 0 ) {
			throw new FacadeInfoException( "É necessário ao menos 1 documento." );
		}
	}

	@Override
	@SuppressWarnings( "unchecked" )
	public void afterExecute( XFacadeContext facadeContext ) throws FacadeInfoException, FacadeErrorException, FacadeException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext.getRequest().getSession() );

		TipoProcesso tipoProcesso = (TipoProcesso) facadeContext.getAttribute( FacadeUpdate.PERSISTED_MODEL );

		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO E OS DOCUMENTOS
		 */

		/**
		 * Exclui todos os documentos cadastrados anteriormente
		 */
		String qry = "Delete From TipoProcessoDocumento Where tipoProcesso.pkTipoProcesso = :fkTipoProcesso";
		Query query = facadeContext.getEntityManager().createQuery( qry );
		query.setParameter( "fkTipoProcesso", tipoProcesso.getPkTipoProcesso() );
		query.executeUpdate();

		/**
		 * Adiciona os documentos selecionados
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
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO E AS REFERENCIAS
		 * LEGAIS
		 */

		/**
		 * Exclui todas as referencias legais cadastradas anteriormente
		 */
		qry = "Delete From TipoProcessoReferenciaLegal Where tipoProcesso.pkTipoProcesso = :fkTipoProcesso";
		query = facadeContext.getEntityManager().createQuery( qry );
		query.setParameter( "fkTipoProcesso", tipoProcesso.getPkTipoProcesso() );
		query.executeUpdate();

		/**
		 * Adiciona os documentos selecionados
		 */

		String[] referencias = facadeContext.getRequest().getParameterValues( "referenciaLegal" );

		if ( referencias != null ) {
			for ( int i = 0; i < referencias.length; i++ ) {
				Integer fkReferenciaLegal = new Integer( referencias[i] );
				TipoProcessoReferenciaLegal tipoProcessoReferenciaLegal = new TipoProcessoReferenciaLegal();
				tipoProcessoReferenciaLegal.setTipoProcesso( tipoProcesso );
				ReferenciaLegal referenciaLegal = ReferenciaLegal.findByPrimaryKey( fkReferenciaLegal );
				tipoProcessoReferenciaLegal.setReferenciaLegal( referenciaLegal );
				tipoProcessoReferenciaLegal =
						facadeContext.getEntityManager().merge( tipoProcessoReferenciaLegal );
				facadeContext.getEntityManager().persist( tipoProcessoReferenciaLegal );
			}
		}

		/**
		 * Verifica se o tipo de processo possui pelo menos um tipo de
		 * empreendimento
		 */
		List<TipoProcessoTipoEmpreendimento> tiposEmpreendimento =
				(List<TipoProcessoTipoEmpreendimento>) facadeContext.getRequest().getSession( true ).getAttribute( "tiposEmpreendimento" );

		if ( tiposEmpreendimento.isEmpty() ) {
			throw new FacadeInfoException( "O Tipo de Processo deve possuir pelo menos um Tipo de Empreendimento." );
		}

		/**
		 * Exclui todos os blocos de detalhamento
		 */
//		Iterator<TipoProcessoTipoEmpreendimento> iTipoEmpreendimento =
//				TipoProcessoTipoEmpreendimento.findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso( tipoProcesso.getPkTipoProcesso(), facadeContext.getEntityManager() );
//
//		while ( iTipoEmpreendimento.hasNext() ) {
//			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento = iTipoEmpreendimento.next();
//
//			String qryProcessoEmpreendimentoDetalhamento =
//					"Delete From ProcessoEmpreendimentoDetalhamento Where tipoProcessoTipoEmpreendimento.pkTipoProcessoTipoEmpreendimento = :fkTipoProcessoTipoEmpreendimento";
//			Query queryProcessoEmpreendimentoDetalhamento =
//					facadeContext.getEntityManager().createQuery( qryProcessoEmpreendimentoDetalhamento );
//			queryProcessoEmpreendimentoDetalhamento.setParameter( "fkTipoProcessoTipoEmpreendimento", tipoProcessoTipoEmpreendimento.getPkTipoProcessoTipoEmpreendimento() );
//			queryProcessoEmpreendimentoDetalhamento.executeUpdate();
//			
//			qryProcessoEmpreendimentoDetalhamento = "Delete From TipoProcessoTipoEmpreendimentoDocumento " +
//					" Where tipoProcesso.pkTipoProcesso = :fkTipoProcesso" +
//					"   and tipoEmpreendimento.pkTipoEmpreendimento = :fkTipoEmpreendimento";
//			queryProcessoEmpreendimentoDetalhamento = facadeContext
//					.getEntityManager().createQuery(
//							qryProcessoEmpreendimentoDetalhamento);
//			queryProcessoEmpreendimentoDetalhamento.setParameter(
//					"fkTipoProcesso",
//					tipoProcessoTipoEmpreendimento
//							.getTipoProcesso().getPkTipoProcesso());
//			queryProcessoEmpreendimentoDetalhamento.setParameter(
//					"fkTipoEmpreendimento",
//					tipoProcessoTipoEmpreendimento.getTipoEmpreendimento()
//							.getPkTipoEmpreendimento());
//
//			queryProcessoEmpreendimentoDetalhamento.executeUpdate();
//		}

		/**
		 * Exclui todos os tipos de empreendimento
		 */
//		qry =
//				"Delete From TipoProcessoTipoEmpreendimento Where tipoProcesso.pkTipoProcesso = :fkTipoProcesso";
//		query = facadeContext.getEntityManager().createQuery( qry );
//		query.setParameter( "fkTipoProcesso", tipoProcesso.getPkTipoProcesso() );
//		query.executeUpdate();
//
		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO E O TIPO DE
		 * EMPREENDIMENTO E SEUS BLOCOS DE DETALHAMENTO
		 */
//		for ( ListIterator<TipoProcessoTipoEmpreendimento> iter = tiposEmpreendimento.listIterator(); iter.hasNext(); ) {
//			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento = iter.next();
//			tipoProcessoTipoEmpreendimento.setTipoProcesso( tipoProcesso );
//			facadeContext.getEntityManager().persist( tipoProcessoTipoEmpreendimento );
//
//			List<ProcessoEmpreendimentoDetalhamento> processosEmpreendimentoDetalhamento =
//					(List<ProcessoEmpreendimentoDetalhamento>) facadeContext.getRequest().getSession( true ).getAttribute( "processosEmpreendimentoDetalhamento" );
//			for ( ListIterator<ProcessoEmpreendimentoDetalhamento> iProcessosEmpreendimentoDetalhamento =
//					processosEmpreendimentoDetalhamento.listIterator(); iProcessosEmpreendimentoDetalhamento.hasNext(); ) {
//				ProcessoEmpreendimentoDetalhamento processoEmpreendimentoDetalhamento =
//						iProcessosEmpreendimentoDetalhamento.next();
//
//				if ( processoEmpreendimentoDetalhamento.getTipoProcessoTipoEmpreendimento().getTipoEmpreendimento().getPkTipoEmpreendimento().equals( tipoProcessoTipoEmpreendimento.getTipoEmpreendimento().getPkTipoEmpreendimento() ) ) {
//					processoEmpreendimentoDetalhamento.setTipoProcessoTipoEmpreendimento( tipoProcessoTipoEmpreendimento );
//					facadeContext.getEntityManager().persist( processoEmpreendimentoDetalhamento );
//				}
//			}
//		}

		/**
		 * Exclui todos as relatórios associados ao tipo de processo
		 */
		List<TipoProcessoReport> listTipoProcessoReport =
				TipoProcessoReport.findAllByTipoProcesso( tipoProcesso.getPkTipoProcesso(), facadeContext.getEntityManager() );
		if ( listTipoProcessoReport != null && listTipoProcessoReport.size() > 0 ) {
			for ( TipoProcessoReport tipoProcessoReport : listTipoProcessoReport ) {
				TipoProcessoReport tipoProcessoReportRemove =
						TipoProcessoReport.findByPrimaryKey( tipoProcessoReport.getPkTipoProcessoReport() );
				tipoProcessoReportRemove = facadeContext.getEntityManager().merge( tipoProcessoReportRemove );
				facadeContext.getEntityManager().remove( tipoProcessoReportRemove );
			}
		}

		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO E OS RELATORIOS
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


		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO E O TIPO DE
		 * EMPREENDIMENTO E SEUS DOCUMENTOS
		 */
//		List<TipoProcessoTipoEmpreendimento> listTipoProcessoTipoEmpreendimento =
//				(List<TipoProcessoTipoEmpreendimento>) facadeContext.getRequest().getSession( true ).getAttribute( "tiposEmpreendimento" );
//
//		for ( ListIterator<TipoProcessoTipoEmpreendimento> iter =
//				listTipoProcessoTipoEmpreendimento.listIterator(); iter.hasNext(); ) {
//			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento = iter.next();
//
//			List<Documento> listDocumentoTipoEmpreendimento =
//					(List<Documento>) facadeContext.getRequest().getSession( true ).getAttribute( "listDocumentoTipoEmpreendimento" );
//			if ( listDocumentoTipoEmpreendimento != null && !listDocumentoTipoEmpreendimento.isEmpty() ) {
//				for ( ListIterator<Documento> iterListDocumentoTipoEmpreendimento =
//						listDocumentoTipoEmpreendimento.listIterator(); iterListDocumentoTipoEmpreendimento.hasNext(); ) {
//					Documento documento = iterListDocumentoTipoEmpreendimento.next();
//					TipoProcessoTipoEmpreendimentoDocumento tipoProcessoTipoEmpreendimentoDocumento =
//							new TipoProcessoTipoEmpreendimentoDocumento();
//					if ( documento != null ) {
//						tipoProcessoTipoEmpreendimentoDocumento.setTipoProcesso( tipoProcesso );
//						tipoProcessoTipoEmpreendimentoDocumento.setTipoEmpreendimento( tipoProcessoTipoEmpreendimento.getTipoEmpreendimento() );
//						tipoProcessoTipoEmpreendimentoDocumento.setDocumento( documento );
//						facadeContext.getEntityManager().persist( tipoProcessoTipoEmpreendimentoDocumento );
//					}
//				}
//			}
//		}
//
		/**
		 * Exclui todas as condicionantes gerais associadas a uma tipo de processo
		 */
		Iterator<TipoProcessoTipoEmpreendimento> iTipoProcessoTipoEmpreendimento =
				TipoProcessoTipoEmpreendimento.findAllTipoProcessoTipoEmpreendimentoByFkTipoProcesso( tipoProcesso.getPkTipoProcesso(), facadeContext.getEntityManager() );

		while ( iTipoProcessoTipoEmpreendimento.hasNext() ) {
			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento =
					iTipoProcessoTipoEmpreendimento.next();

			String qryTipoProcessoTipoEmpreendimentoCondicionanteGeral =
					"Delete From TipoProcessoTipoEmpreendimentoCondicionanteGeral tipoProc Where tipoProc.tipoProcesso.pkTipoProcesso = :fkTipoProcesso";
			Query queryProcessoEmpreendimentoDetalhamento =
					facadeContext.getEntityManager().createQuery( qryTipoProcessoTipoEmpreendimentoCondicionanteGeral );
			queryProcessoEmpreendimentoDetalhamento.setParameter( "fkTipoProcesso", tipoProcessoTipoEmpreendimento.getTipoProcesso().getPkTipoProcesso() );
			queryProcessoEmpreendimentoDetalhamento.executeUpdate();
		}

		/**
		 * ESTABELECE O RELACIONAMENTO ENTRE O TIPO DE PROCESSO E O TIPO DE EMPREENDIMENTO E AS
		 * CONDICIONANTES GERAIS
		 */
//		List<TipoProcessoTipoEmpreendimento> listTipoProcessoTipoEmpreendimentoCondicionanteGeral =
//				(List<TipoProcessoTipoEmpreendimento>) facadeContext.getRequest().getSession( true ).getAttribute( "tiposEmpreendimento" );
//
//		for ( ListIterator<TipoProcessoTipoEmpreendimento> iterator =
//				listTipoProcessoTipoEmpreendimentoCondicionanteGeral.listIterator(); iterator.hasNext(); ) {
//			TipoProcessoTipoEmpreendimento tipoProcessoTipoEmpreendimento = iterator.next();
//
//			List<CondicionanteGeral> listCondicionanteGeral =
//					(List<CondicionanteGeral>) facadeContext.getRequest().getSession( true ).getAttribute( "condicionanteGeral" );
//
//			if ( listCondicionanteGeral != null && listCondicionanteGeral.size() > 0 ) {
//				for ( CondicionanteGeral condicionanteGeral : listCondicionanteGeral ) {
//					TipoProcessoTipoEmpreendimentoCondicionanteGeral tipoEmpreendimentoCondicionanteGeral =
//							new TipoProcessoTipoEmpreendimentoCondicionanteGeral();
//					tipoEmpreendimentoCondicionanteGeral.setTipoEmpreendimento( tipoProcessoTipoEmpreendimento.getTipoEmpreendimento() );
//					tipoEmpreendimentoCondicionanteGeral.setTipoProcesso( tipoProcessoTipoEmpreendimento.getTipoProcesso() );
//					tipoEmpreendimentoCondicionanteGeral.setCondicionanteGeral( condicionanteGeral );
//					facadeContext.getEntityManager().persist( tipoEmpreendimentoCondicionanteGeral );
//				}
//			}
//		}

	}
}

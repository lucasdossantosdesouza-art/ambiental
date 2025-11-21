package br.com.nexen.florestal.facade.insert;

import java.util.Date;

import br.com.nexen.florestal.model.Caminho;
import br.com.nexen.florestal.model.Caminho.StatusEncaminhamento;
import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Report;
import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.util.ReportUtil;

/**
 * 
 * @author Elben Nabhan Benetti
 * 
 */
public class FacadeFormarProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		User user = facadeContext.getRequest().getLoginUser();
		PessoaFisica tecnico = (PessoaFisica) PessoaFisica.findByUser( user.getPkUser() );
		if ( tecnico == null ) {
			throw new FacadeWarnException( "Apenas técnicos podem formar processos." );
		}

		super.beforeExecute( facadeContext );
	}

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#afterExecute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void afterExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Integer pkProcesso = Integer.valueOf( facadeContext.getFields().get( "pkProcesso" ).toString() );

		if ( pkProcesso == null ) {
			throw new FacadeInfoException( "Problema ao recuperar o processo, contate o administrador!" );
		}

		Integer pkEtapa = Integer.valueOf( facadeContext.getFields().get( "pkEtapa" ).toString() );
		if ( pkEtapa == null || pkEtapa <= 0 ) {
			throw new FacadeInfoException( "Informe a etapa!" );
		}

		String spi = facadeContext.getFields().get( "spi" ).toString();
		if ( spi == null || spi == "" ) {
			throw new FacadeInfoException( "Informe o número SPI!" );
		}

		User user = facadeContext.getRequest().getLoginUser();
		if ( user == null || !user.equals( user ) ) {
			throw new FacadeInfoException( "Problema ao recuperar usuário, contate o administrador!" );
		}

		Pessoa pessoa = Pessoa.findByUser( user.getPkUser() );
		if ( pessoa == null || !pessoa.equals( pessoa ) ) {
			throw new FacadeInfoException( "Problema ao recuperar a pessoa, contate o administrador!" );
		}

	}

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Integer pkProcesso = Integer.valueOf( facadeContext.getFields().get( "pkProcesso" ).toString() );
		Processo processo = Processo.findByPrimaryKey( pkProcesso );

		if ( processo.getCaminho().getEtapa().getTipo() != Etapa.PRE_PROCESSO ) {
			throw new FacadeInfoException( "Processo Já Formado!" );
		}

		// if (!processo.getNumero().contains("PRE")) {
		// throw new FacadeInfoException("Processo Já Formado!");
		// }

		/**
		 * Verifica se o Processo está Pendente de Aceitação de um Encaminhamento
		 * Caso esteja Pendente, não permite Formar o Processo antes de o mesmo ser Aceito e/ou Cancelado
		 */

		Caminho caminhoAtual =
				Caminho.findByProcessoEncaminhamentoPendente( processo.getPkProcesso(), Caminho.StatusEncaminhamento.PENDENTE );

		if ( caminhoAtual != null ) {
			throw new FacadeWarnException( "Você não Pode Formar esse Processo, pois o mesmo foi Encaminhado e está Pendente de Aceitação! Para Formá-lo, Favor CANCELAR o Encaminhamento Anterior através da opção CANCELAR ENCAMINHAMENTO" );
		}

		Integer pkEtapa = Integer.valueOf( facadeContext.getFields().get( "pkEtapa" ).toString() );
		String spi = facadeContext.getFields().get( "spi" ).toString();
		Etapa etapa = Etapa.findByPrimaryKey( pkEtapa );

		User user = facadeContext.getRequest().getLoginUser();
		PessoaFisica tecnico = (PessoaFisica) PessoaFisica.findByUser( user.getPkUser() );
		tecnico = facadeContext.getEntityManager().merge( tecnico );

		/**
		 * Salva o novo caminho
		 */
		Caminho caminho = new Caminho();
		caminho.setHost( facadeContext.getRequest().getRemoteAddr() );
		caminho.setComentario( "Processo formado." );
		caminho.setPublico( 1 );
		caminho.setTecnico( tecnico );
		caminho.setProcesso( processo );
		caminho.setEtapa( etapa );
		caminho.setDataEntrada( new Date() );
		caminho.setStatusEncaminhamento( StatusEncaminhamento.ACEITO );
		caminho.setCaminhoAnterior( processo.getCaminho() );
		caminho = facadeContext.getEntityManager().merge( caminho );
		facadeContext.getEntityManager().persist( caminho );

		/**
		 * Atualiza o caminho anterior
		 */
		Caminho caminhoAnterior = processo.getCaminho();
		caminhoAnterior.setDataSaida( new Date() );
		caminhoAnterior = facadeContext.getEntityManager().merge( caminhoAnterior );
		facadeContext.getEntityManager().persist( caminhoAnterior );

		/**
		 * Atualiza o processo
		 */
		processo.setCaminho( caminho );
		processo.setNumero( processo.getNumero().replace( "PRE", "" ) );
		processo.setSpi( spi );
		processo.setDataFormacao( new Date() );
		processo = facadeContext.getEntityManager().merge( processo );
		facadeContext.getEntityManager().persist( processo );

		/**
		 * Imprime a Etiqueta da Capa do Processo
		 */

		Report report = Report.findByName( "Etiqueta" );
		String reportPath = ReportUtil.getReportURLWithoutContext( report );

		reportPath = reportPath + "&pkProcesso=" + processo.getPkProcesso();
		facadeContext.getRequest().setXDestiny( reportPath );

	}
}

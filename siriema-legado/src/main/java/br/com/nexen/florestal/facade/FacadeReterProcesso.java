package br.com.nexen.florestal.facade;

import java.util.Date;

import br.com.nexen.florestal.model.*;
import br.com.nexen.florestal.model.Caminho.StatusEncaminhamento;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.User;

/**
 * 
 * @author Elben Nabhan Benetti
 * 
 */
public class FacadeReterProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade
	 * .XFacadeContext)
	 */
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException {

		User user = facadeContext.getRequest().getLoginUser();
		PessoaFisica tecnico = (PessoaFisica) PessoaFisica.findByUser( user.getPkUser() );
		if ( tecnico == null ) {
			throw new FacadeWarnException( "Apenas técnicos podem Reter processos." );
		}

		super.beforeExecute( facadeContext );
	}

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException {

		Integer pkProcesso = Integer.valueOf( facadeContext.getFields().get( "pkProcesso" ).toString() );
		Processo processo = Processo.findByPrimaryKey( pkProcesso );

		User userLogado = facadeContext.getRequest().getLoginUser();
		PessoaFisica pessoaLogada = (PessoaFisica) PessoaFisica.findByUser( userLogado.getPkUser() );

		validaRetencao(facadeContext, processo, pessoaLogada);

		/**
		 * Verifica se o Encaminhando Anterior Ainda não foi Aceito pelo Destinatário.
		 * Caso essa situação seja confirmada, o Encaminhamento Anterior Deverá ser Cancelado
		 * para que seja Realizada uma Retenção do Processo
		 */

		Caminho caminhoAtual;

		caminhoAtual =
				Caminho.findByProcessoEncaminhamentoPendente( processo.getPkProcesso(), Caminho.StatusEncaminhamento.PENDENTE );


			if ( caminhoAtual != null && !PendenciaProcesso.temPendencia(processo.getPkProcesso(), SituacaoOficioPendencia.RESPONDIDO)) {
				throw new FacadeWarnException( "Você não Pode Reter o Processo, pois o mesmo está Pendente de Aceitação por um Técnico e/ou Centro Informação! Para Realizar a Retenção Desejada, Favor CANCELAR o Encaminhamento Anterior através da opção CANCELAR ENCAMINHAMENTO" );
		}

		/**
		 * Salva o novo caminho
		 */

		Caminho caminho = new Caminho();
		Caminho caminhoAnterior = processo.getCaminho();

		caminho.setHost( facadeContext.getRequest().getRemoteAddr() );
		caminho.setComentario( facadeContext.getFields().get( "comentario" ).toString() );
		caminho.setPublico( Integer.valueOf( facadeContext.getFields().get( "publico" ).toString() ) );
		caminho.setTecnico( pessoaLogada );
		caminho.setProcesso( processo );
		caminho.setEtapa( processo.getCaminho().getEtapa() );
		caminho.setDataEntrada( new Date() );
		caminho.setDataRetencao( new Date() );
		caminho.setStatusEncaminhamento( StatusEncaminhamento.ACEITO );
		if (caminhoAtual != null){
			caminho.setCaminhoAnterior(caminhoAtual);
		}else{
			caminho.setCaminhoAnterior(caminhoAnterior);
		}

		facadeContext.getEntityManager().persist( caminho );

		/**
		 * Atualiza A Data do caminho Anterior
		 */
		caminhoAnterior.setDataSaida( new Date() );
		caminhoAnterior = facadeContext.getEntityManager().merge( caminhoAnterior );
		facadeContext.getEntityManager().merge( caminhoAnterior );

		/**
		 * Atualiza o status do caminho atual
		 */

		if (caminhoAtual != null){
			caminhoAtual.setDataSaida(new Date());
			caminhoAtual.setStatusEncaminhamento(StatusEncaminhamento.ACEITO);
			facadeContext.getEntityManager().merge( caminhoAtual );
		}

		/**
		 * Atualiza o processo
		 */
		processo.setCaminho( caminho );
		facadeContext.getEntityManager().merge( processo );

	}

	private void validaRetencao(XFacadeContext facadeContext, Processo processo, PessoaFisica pessoaLogada) throws FacadeWarnException, FacadeInfoException {
		if ( facadeContext.getFields().get( "comentario" ) == null
				|| facadeContext.getFields().get( "comentario" ).toString().equalsIgnoreCase( "" ) ) {
			throw new FacadeWarnException( "Informe o Parecer da Retenção do Processo" );
		}

		if ( facadeContext.getFields().get( "publico" ) == null
				|| facadeContext.getFields().get( "publico" ).toString().equalsIgnoreCase( "" ) ) {
			throw new FacadeWarnException( "Informe se o Parecer será Público" );
		}

		if (processo.getDataFormacao() == null) {
			throw new FacadeWarnException( "Não é possível reter um processo que ainda não foi formalizado" );
		}

		if (Processo.StatusProcesso.Inativo.equals(processo.getStatusProcesso())) {
			throw new FacadeWarnException( "Não é possível reter um processo que esteja inativo" );
		}

		if (processo.getCaminho().getTecnico() == null) {
			return;
		}

		if (verificarSeTecnicoDoProcessoFoiDestituido(processo.getCaminho().getTecnico())) {
			return;
		}

		if ( pessoaLogada != null && processo.getCaminho().getTecnico() != null ) {
			Integer tecnicoAtual = processo.getCaminho().getTecnico().getPkPessoa();
			Integer tecnicoLogado = pessoaLogada.getPkPessoa();
			if ( tecnicoAtual.equals( tecnicoLogado ) ) {
				throw new FacadeInfoException( pessoaLogada.getNome()
						+ " - Você já é o responsável pelo processo!" );
			}
		}
	}

	private boolean verificarSeTecnicoDoProcessoFoiDestituido(PessoaFisica pessoaFisica) {
		return pessoaFisica.getPropriedadesTecnico() == null || pessoaFisica.getPropriedadesTecnico().getCentroInformacao() == null;
	}

	private boolean podeReter( CentroInformacao pessoa, CentroInformacao processo ) {
		if ( pessoa.getPkCentroInformacao().equals( processo.getPkCentroInformacao() ) ) {
			return true;
		} else if ( processo.getCentroInformacao().getPkCentroInformacao().equals( processo.getPkCentroInformacao() ) ) {
			return false;
		} else {
			return podeReter( pessoa, processo.getCentroInformacao() );
		}
	}
}

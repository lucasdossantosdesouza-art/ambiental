package br.com.nexen.florestal.facade.insert;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;

import br.com.nexen.florestal.model.AtividadeIsentas;
import br.com.nexen.florestal.model.DeclaracaoAtividadeIsentas;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Sequence;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.SecurityUtil;
import br.com.nexen.xfweb.util.XContext;

public class FacadeGerarDeclaracaoAtividadeIsentas extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		AtividadeIsentas atividadeIsentas;

		if ( facadeContext.getRequest().getParameter( "searchAtividadeIsentas" ) != null
				&& !facadeContext.getRequest().getParameter( "searchAtividadeIsentas" ).equals( "" ) ) {
			atividadeIsentas =
					AtividadeIsentas.findByPrimaryKey( new Integer( facadeContext.getRequest().getParameter( "searchAtividadeIsentas" ).toString() ) );
		} else {
			throw new FacadeInfoException( "Atividade Isenta, Preenchimento obrigatório!" );
		}

		/**
		 * Verifica se a declaracao é uma folha, apenas folhas podem ser selecionadas.
		 */
		List<AtividadeIsentas> subs =atividadeIsentas.getSub(); 
		if(subs!=null && !subs.isEmpty()){
			throw new FacadeInfoException("Favor selecionar uma atividade e não um grupo de atividades.");
		}
		
		Pessoa pessoa =
				(Pessoa) facadeContext.getRequest().getSession( true ).getAttribute( "FLORESTAL.PESSOA" );

		/**
		 * Cria a Declaração Ambiental de Atividade Isenta de Licenciamento Ambiental
		 */
		DeclaracaoAtividadeIsentas declaracaoAtividadeIsentas = new DeclaracaoAtividadeIsentas();
		String idTipoLicenca =
				XContext.VariableModule.getVariableByName( "FLORESTAL.X_SEQ_NAME.DECLARACAO_ATIVIDADE_ISENTAS" );

		EntityManager broker = facadeContext.getEntityManager();
		Integer numeroLicenca =
				Integer.valueOf( Sequence.getSequence( "Licenca_" + idTipoLicenca, "numero", broker ).getNextValueWithoutYear( broker ).toString() );
		declaracaoAtividadeIsentas.setNumero( numeroLicenca.toString() );
		declaracaoAtividadeIsentas.setPessoa( pessoa );
		declaracaoAtividadeIsentas.setStatus( DeclaracaoAtividadeIsentas.EMITIDO );
		declaracaoAtividadeIsentas.setAtividadeIsentas( atividadeIsentas );
		declaracaoAtividadeIsentas.setDataDeclaracao( new Date() );
		declaracaoAtividadeIsentas.setCodigoSeguranca(SecurityUtil.generateSecurityStamp());
		facadeContext.getEntityManager().persist( declaracaoAtividadeIsentas );
		facadeContext.getEntityManager().flush();

		facadeContext.getRequest().setXDestiny( "externo/DeclaracaoAtividadeIsentas/GeracaoDone.jsp?OId="
				+ declaracaoAtividadeIsentas.getPkDeclaracaoAtividadeIsentas() );
		facadeContext.getRequest().setRedirectType( XRequest.REDIRECT );
	}
}

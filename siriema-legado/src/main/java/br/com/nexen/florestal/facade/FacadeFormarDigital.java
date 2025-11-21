/**
 * 
 */
package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.*;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

public class FacadeFormarDigital extends EmptyFacade {

	 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@SuppressWarnings("unused")
	private static final Logger logger = Logger.getLogger(FacadeFormarDigital.class);



	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		PessoaProcesso pessoaProcesso = null;
		Integer oId = facadeContext.getRequest().getXOId();

		if ( oId == null || oId == 0 ) {
			FacadeUtil.sendMessage(facadeContext, "Favor selecionar um item para esta operação.");
			return;
		}

		pessoaProcesso = PessoaProcesso.findByPrimaryKey( oId );

		if(pessoaProcesso==null){
			FacadeUtil.sendMessage(facadeContext, "O processo para esta pessoa não existe.");
			return;
		}

		Processo processo = Processo.findByPrimaryKey( pessoaProcesso.getProcesso().getPkProcesso() );

		if ( processo.getCaminho().getEtapa().getTipo() != Etapa.PRE_PROCESSO ) {
			FacadeUtil.sendMessage(facadeContext, "Processo já Formado!");
			return;
		}

		String msgErro = "";
		boolean contemUmErro = false;

		if(!Processo.StatusProcesso.Ativo.equals(processo.getStatusProcesso())) {
			msgErro += "Somente processos ativos podem ser formados.";
			contemUmErro=true;
		}

		if(Processo.StatusPagamento.Em_Aberto.equals(processo.getStatusPagamento())){
			msgErro += (contemUmErro?"<br>":StringUtils.EMPTY) + "Somente processos pagos ou isentos podem ser formados.";
			contemUmErro=true;
		}

		if(PendenciaProcesso.temPendencia(processo.getPkProcesso(), 0)){
			msgErro += (contemUmErro?"<br>" : StringUtils.EMPTY) + "O processo não pode ser formado pois existem pendências em aberto.";
		}

		if (StringUtils.isNotEmpty(msgErro)) {
			FacadeUtil.sendMessage(facadeContext, msgErro);
			return;
		}

	}
	
}

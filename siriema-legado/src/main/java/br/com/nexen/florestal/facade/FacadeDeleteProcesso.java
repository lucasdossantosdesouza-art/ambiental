package br.com.nexen.florestal.facade;

import java.util.List;

import br.com.nexen.florestal.model.Caminho;
import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.Processo.StatusProcesso;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * 
 * @author Marcelo C.Souza
 * 
 */
public class FacadeDeleteProcesso extends EmptyFacade {


	private static final long serialVersionUID = 1L;

	private static final String ETAPA_UNICA = "Etapa Única";

	/*
	 * (non-Javadoc)
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade
	 * .XFacadeContext)
	 */

	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Integer pkProcesso = Integer.valueOf( facadeContext.getFields().get( "pkProcesso" ).toString() );
		Processo processo = Processo.findByPrimaryKey( pkProcesso );
		List<Caminho> listCaminhos = Caminho.getCaminhosByProcesso( processo.getPkProcesso() );

		if (isProcessoTipoEtapaUnica(processo)){
			if (temLicencaEmitida(processo)) {
				throw new FacadeInfoException("Processo não pode ser Excluído pois tem uma licença com a Situação Emitida!");
			}
		} else
			if (processo.getDataFormacao() != null && !isProcessoTipoEtapaUnica(processo)) {
				throw new FacadeInfoException("Processo não pode ser Excluído pois já está formado!");
			}
			if (!processo.getCaminho().getEtapa().getTipo().equals(Etapa.PRE_PROCESSO) && listCaminhos.size() > 1) {
				throw new FacadeInfoException("O processo já foi encaminhado ao ÓRGÃO AMBIENTAL e não pode ser mais modificado.");
			} else {
				processo.setStatusProcesso(StatusProcesso.Inativo);
				processo = facadeContext.getEntityManager().merge(processo);
 				facadeContext.getEntityManager().persist(processo);
			}
	}

	private boolean temLicencaEmitida(Processo processo) {
		List<Licenca> licencasEmitidas = Licenca.findAllByProcesso(processo);
		if (licencasEmitidas != null && !licencasEmitidas.isEmpty()){
			return true;
		}return false;
	}

	private boolean isProcessoTipoEtapaUnica(Processo processo) {
		return ETAPA_UNICA.equals(processo.getCaminho().getEtapa().getNome());
	}
}
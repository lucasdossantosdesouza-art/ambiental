package br.com.nexen.florestal.facade;

import java.util.StringTokenizer;

import br.com.nexen.florestal.model.DescontoSolicitadoTMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.User;

public class FacadeAprovarDescontoTMF extends FacadeInsert {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeWarnException, FacadeErrorException, FacadeInfoException {

		/**
		 * Aprova os descontos solicitados a partir dos campos recebidos:
		 *	total: string no formato x1|x2|x3|, onde:
		 * 			- cada | separa registros diferentes a serem aprovados
		 * Os descontos terão seus status alterados para APROVADO.
		 */
 
		String listaDescontos = facadeContext.getFields().get("total").toString();
		Integer fkUserAprovacao = new Integer(facadeContext.getFields().get("pkUser").toString());
		
		if (listaDescontos != null && listaDescontos != "") {

			StringTokenizer listaValores;
			Integer pkDescontoSolicitadoTMF;

			listaValores = new StringTokenizer(listaDescontos, "|");

			while (listaValores.hasMoreTokens()) {

				pkDescontoSolicitadoTMF = new Integer(listaValores.nextToken());

				DescontoSolicitadoTMF descontoSolicitadoTMF = DescontoSolicitadoTMF.
																findByPrimaryKey(pkDescontoSolicitadoTMF);
				if (descontoSolicitadoTMF.getStatus().equals(new Integer(DescontoSolicitadoTMF.PENDENTE))){
					descontoSolicitadoTMF.setUserAprovacao(User.findByPrimaryKey(fkUserAprovacao));
					descontoSolicitadoTMF.setStatus(new Integer(DescontoSolicitadoTMF.PREAPROVADO));
					facadeContext.getRequest().setXDestiny("florestal/DescontoSolicitadoTMF/Aviso.jsp");
				}else{
					if (descontoSolicitadoTMF.getUserAprovacao().getPkUser() != null && 
							descontoSolicitadoTMF.getUserAprovacao().getPkUser().equals(fkUserAprovacao)){
						throw new FacadeInfoException(
							"Uma pessoa diferente da que realizou a pré-aprovação deve aprovar o desconto: " +
							descontoSolicitadoTMF.getTipoDescontoTMF().getNome()+".");
					}else{
						descontoSolicitadoTMF.setStatus(new Integer(DescontoSolicitadoTMF.APROVADO));
					}
				}
				descontoSolicitadoTMF = facadeContext.getEntityManager().merge(descontoSolicitadoTMF);
				facadeContext.getEntityManager().persist(descontoSolicitadoTMF);
			}
		}
	}

}

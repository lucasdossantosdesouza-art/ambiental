package br.gov.ms.imasul.siriema.mb;

import java.util.Arrays;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IEtapaBO;
import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.Etapa;
import br.gov.ms.imasul.siriema.entity.Fluxo;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class EtapaMB extends BaseMB<Etapa> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IEtapaBO etapaBO;
	
	private List<Etapa> listProximaEtapas;
	
	private List<CentroInformacao> listCentrosInformacao;
	
	public List<Etapa> getProximaEtapas(Etapa etapa) {
		try {
			listProximaEtapas = etapaBO.getProximaEtapa(etapa);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return listProximaEtapas;
	}

	public List<CentroInformacao> getCentrosInformacaoByEtapa(Etapa etapa) {
		try {
			listCentrosInformacao = etapaBO.getCentroInformacoes(etapa);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return listCentrosInformacao;
	}
	
	public List<Etapa> getEtapasFluxoCAR(){
		
		Fluxo fluxo = new Fluxo();
		
		fluxo.setPkFluxo(4);
		
		return etapaBO.findEtapasByFluxos(Arrays.asList(fluxo));
	}
	
}
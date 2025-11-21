package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.entity.TipoProcesso;
import br.gov.ms.imasul.siriema.entity.TipoProcessoTipoEmpreendimento;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
public class TipoProcessoTipoEmpreendimentoBO extends BaseNonEjbBO<TipoProcessoTipoEmpreendimento>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public TipoProcessoTipoEmpreendimentoBO() {
	}
	
	public List<TipoProcessoTipoEmpreendimento> findAllByTipoProcesso(
			TipoProcesso tipoProcesso) {
		try {
			List<TipoProcessoTipoEmpreendimento> lista = dao.<TipoProcessoTipoEmpreendimento> runNamedQuery("TipoProcessoTipoEmpreendimento.findAllByTipoProcesso")
					.setParam("tipoProcesso", tipoProcesso).getResultList(); 
			return lista; 
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public TipoProcessoTipoEmpreendimento findByProcesso(Integer idProcesso) {
		try {
			TipoProcessoTipoEmpreendimento lista = dao.<TipoProcessoTipoEmpreendimento> runNamedQuery("TipoProcessoTipoEmpreendimento.findByProcesso")
					.setParam("processo", idProcesso).getSingleResult(); 
			return lista;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

}
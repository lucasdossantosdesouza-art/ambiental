package br.gov.ms.imasul.siriema.dao;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Alternative;

import br.gov.ms.imasul.siriema.entity.TipoProcesso;
import br.gov.ms.sgi.crud.dao.BaseDAO;

/**
 *
 */
@Stateless
@LocalBean
@Alternative
public class TipoProcessoDAO extends BaseDAO {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 *
	 */
	public TipoProcessoDAO() {
		super();
	}
	
	public void deleteTipoProcessoTipoEmpreendimentoCondicionanteGerais(TipoProcesso model) {
		em.createQuery("Delete from TipoProcessoTipoEmpreendimentoCondicionanteGeral t1 "
						+ "Where t1.tipoProcessoTipoEmpreendimento.tipoProcesso = :tipoProcesso")
			.setParameter("tipoProcesso", model)
				.executeUpdate();
	}
	
	public void deleteTipoProcessoTipoEmpreendimentoDocumentos(TipoProcesso model) {
		em.createQuery("Delete from TipoProcessoTipoEmpreendimentoDocumento t1 "
				+ "Where t1.tipoProcessoTipoEmpreendimento.tipoProcesso = :tipoProcesso")
				.setParameter("tipoProcesso", model)
				.executeUpdate();
	}
	
	public void deleteProcessoEmpreendimentosDetalhamento(TipoProcesso model) {
		em.createQuery("Delete from ProcessoEmpreendimentoDetalhamento p1 "
				+ "Where p1.tipoProcessoTipoEmpreendimento.tipoProcesso = :tipoProcesso")
				.setParameter("tipoProcesso", model)
				.executeUpdate();
	}
}
			
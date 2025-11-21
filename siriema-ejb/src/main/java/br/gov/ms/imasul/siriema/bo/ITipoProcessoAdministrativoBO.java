
package br.gov.ms.imasul.siriema.bo;

import java.util.EnumSet;
import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.TipoProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.TipoProcessoAdministrativoDocumento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

/**
 *
 */
@Local
public interface ITipoProcessoAdministrativoBO extends IBaseBO<TipoProcessoAdministrativo> {
	
	public List<TipoProcessoAdministrativoDocumento> getTipoProcessoAdministrativoDocumentos(TipoProcessoAdministrativo model) throws SGIException;

	public TipoProcessoAdministrativo save(TipoProcessoAdministrativo model,
		List<TipoProcessoAdministrativoDocumento> tipoProcessoAdministrativoDocumentos) throws SGIException;

	public List<TipoProcessoAdministrativo> findByCategoria(
			EnumSet<CategoriaProcessoAdministrativo> categorias);

	public void deleteTipoProcessoAdministrativoDocumentos(
			TipoProcessoAdministrativo model) throws SGIException;

	void isValidLimiteOficio(TipoProcessoAdministrativo model)throws SGIWarnException;

	TipoProcessoAdministrativo findTipoProcessoBySigla(String sigla) throws SGIException;
	
}
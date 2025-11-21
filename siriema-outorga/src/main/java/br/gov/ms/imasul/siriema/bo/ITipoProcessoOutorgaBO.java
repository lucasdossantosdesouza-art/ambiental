
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ITipoProcessoOutorgaBO extends IBaseBO<TipoProcessoOutorga> {
	
	public List<ConfiguracaoUsoOutorga> getConfiguracaoUsoOutorgas(TipoProcessoOutorga model) throws SGIException;

	public List<GrupoPontoOutorga> getGrupoPontoOutorgas(TipoProcessoOutorga model) throws SGIException;

	public List<TipoProcessoOutorgaDocumento> getTipoProcessoOutorgaDocumentos(TipoProcessoOutorga model) throws SGIException;

	public List<Documento> getDocumentos(TipoProcessoOutorga model) throws SGIException;
	
	public List<ConfiguracaoOutorgaPonto> getConfiguracaoOutorgaPontos(TipoProcessoOutorga model) throws SGIException;

	public List<TipoPontoInterferencia> getTipoPontoInterferencias(TipoProcessoOutorga model) throws SGIException;
	
	public TipoProcessoOutorga save(TipoProcessoOutorga model,
			List<ConfiguracaoUsoOutorga> configuracaoUsoOutorgas,
			List<GrupoPontoOutorga> grupoPontoOutorgas,
			List<TipoProcessoOutorgaDocumento> tipoProcessoOutorgaDocumentos,
			List<ConfiguracaoOutorgaPonto> configuracaoOutorgaPontos,
			List<DependenciaTipoProcessoOutorga> dependenciasTipoProcessoOutorga,
			List<TipoProcessoCondicionanteGeralOutorga> listTipoProcessoCondicionanteGeralOutorga) throws SGIException;

	public List<DependenciaTipoProcessoOutorga> getDependenciasTipoProcessoOutorga(TipoProcessoOutorga model) throws SGIException;

	public List<TipoProcessoCondicionanteGeralOutorga> getTipoProcessoCondicionanteGeralOutorgas(
			TipoProcessoOutorga model) throws SGIException;

	public boolean tipoProcessoPossuiDependencia(TipoProcessoAdministrativo tipoProcesso);

	public TipoProcessoOutorga findTipoProcessoBySigla(String sigla) throws SGIException;

	public TipoProcessoOutorga findTipoProcessoTransferenciaOutorga() throws SGIException;
}
			
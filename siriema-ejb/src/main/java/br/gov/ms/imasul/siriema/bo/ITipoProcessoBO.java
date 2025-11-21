package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.ReferenciaLegal;
import br.gov.ms.imasul.siriema.entity.Relatorio;
import br.gov.ms.imasul.siriema.entity.TipoEmpreendimento;
import br.gov.ms.imasul.siriema.entity.TipoProcesso;
import br.gov.ms.imasul.siriema.entity.TipoProcessoDocumento;
import br.gov.ms.imasul.siriema.entity.TipoProcessoReferenciaLegal;
import br.gov.ms.imasul.siriema.entity.TipoProcessoReport;
import br.gov.ms.imasul.siriema.entity.TipoProcessoTipoEmpreendimento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ITipoProcessoBO extends IBaseBO<TipoProcesso> {
	
	public List<TipoProcessoDocumento> getTipoProcessoDocumentos(TipoProcesso model) throws SGIException;
	
	public List<Documento> getDocumentos(TipoProcesso model) throws SGIException;
	
	public List<TipoProcessoReport> getTipoProcessoReports(TipoProcesso model) throws SGIException;

	public List<Relatorio> getReports(TipoProcesso model) throws SGIException;
	
	public List<TipoProcessoReferenciaLegal> getTipoProcessoReferenciaLegais(TipoProcesso model) throws SGIException;

	public List<ReferenciaLegal> getReferenciaLegais(TipoProcesso model) throws SGIException;
	
	public List<TipoProcessoTipoEmpreendimento> getTipoProcessoTipoEmpreendimentos(TipoProcesso model) throws SGIException;

	public List<TipoEmpreendimento> getTipoEmpreendimentos(TipoProcesso model) throws SGIException;
	
	public TipoProcesso save(TipoProcesso model,
			List<TipoProcessoReport> tipoProcessoReports,
			List<TipoProcessoReferenciaLegal> tipoProcessoReferenciaLegais,
			List<TipoProcessoDocumento> tipoProcessoDocumentos,
			List<TipoProcessoTipoEmpreendimento> tipoProcessoTipoEmpreendimentos) throws SGIException;
	
	public TipoProcesso save(
			TipoProcesso model,
			List<TipoProcessoDocumento> tipoProcessoDocumentos) throws SGIException;
	
}
			
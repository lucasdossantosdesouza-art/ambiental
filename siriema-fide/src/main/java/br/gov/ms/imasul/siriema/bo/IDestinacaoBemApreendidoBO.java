package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.BemApreendido;
import br.gov.ms.imasul.siriema.entity.DestinacaoBemApreendido;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IDestinacaoBemApreendidoBO extends IBaseBO<DestinacaoBemApreendido> {
	
	public List<DestinacaoBemApreendido> getOrderedList() throws SGIException;
	
	Double getQuantidadeDoadaByBemApreendido(BemApreendido bemApre) throws SGIException;
	
	public DestinacaoBemApreendido cancelarDestinacao(DestinacaoBemApreendido model) throws SGIException;
	
	public List<DestinacaoBemApreendido> findFiltered(Class<DestinacaoBemApreendido> clazz, Map<String, Object> filters);
	
	public DestinacaoBemApreendido save(DestinacaoBemApreendido model) throws SGIException;
	
}
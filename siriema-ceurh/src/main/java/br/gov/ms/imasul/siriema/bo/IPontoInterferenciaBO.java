package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.PontoInterferencia;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;

/**
 * 
 * @author dbsilva
 *
 */

@Local
public interface IPontoInterferenciaBO extends IBaseBO<PontoInterferencia>{
	public Integer modPontoInterferenciaGIS(boolean ativo, Integer projecao, String longitude, String latitude, String numero);
	public Integer insertPontoInterferenciaGIS(PontoInterferencia model, String numero, boolean ativo)  throws SGIErrorException;
	public String getPontoInterferenciaWKT(PontoInterferencia model);
	public Integer addPontoInterferenciaGIS(boolean ativo, String projecao,
			String wkt, String numero);
	Boolean ativarDesativarPontoInterferencia(PontoInterferencia pontoInterferencia, boolean ativarDesativar);
		
}

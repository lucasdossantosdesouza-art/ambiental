package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.IBaseEntity;

public interface IBlocoDetalhamento extends IBaseEntity {
	
	public Licenca getLicenca();

	public void setLicenca(Licenca licenca);
					
	public Processo getProcesso();

	public void setProcesso(Processo processo);
}

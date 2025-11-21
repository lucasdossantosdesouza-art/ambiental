package br.gov.ms.imasul.siriema.wrapper;

import java.util.List;

public class ProcessoLicencaWrapper {

	private List<LicencaWrapper> licencaWrappers;
	
	public ProcessoLicencaWrapper(){
		
	}
	
	
	public ProcessoLicencaWrapper(List<LicencaWrapper> licencas){
		this.licencaWrappers = licencas;
	}

	public List<LicencaWrapper> getLicencas() {
		return licencaWrappers;
	}

	public void setLicencas(List<LicencaWrapper> licencas) {
		this.licencaWrappers = licencas;
	}
	
	
}

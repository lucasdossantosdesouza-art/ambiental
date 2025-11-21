package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.entity.Sistema;

public class ModuloRequestDTO {

	private String name;

	private String code;

	private String description;

	private Sistema system;
	private Short active = 1;


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Sistema getSystem() {
		return system;
	}

	public void setSystem(Sistema system) {
		this.system = system;
	}

	public Short getActive() {
		return active;
	}

	public void setActive(Short active) {
		this.active = active;
	}
}

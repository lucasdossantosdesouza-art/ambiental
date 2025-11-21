package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;
import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.apache.commons.lang.builder.HashCodeBuilder;

import javax.persistence.*;

public class AreaImovelLicenciamentoRequestDTO {

	private Integer id;

	/**
	 * Área total georeferenciada da Reserva Legal em hectare (ha).
	 */
	private Double area = 0.0d;

	/**
	 * Define a largura de certas propriedades, Cursos dágua por por exemplo.
	 */
	private Double largura = 0.0d;

	@Enumerated(EnumType.ORDINAL)
	private ClasseAreaImovel classe;

	@Enumerated(EnumType.ORDINAL)
	private GrupoAreaImovel grupo;


	public Double getArea() {
		return area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	public Double getLargura() {
		return largura;
	}

	public void setLargura(Double largura) {
		this.largura = largura;
	}

	public ClasseAreaImovel getClasse() {
		return classe;
	}

	public void setClasse(ClasseAreaImovel classe) {
		this.classe = classe;
	}

	public GrupoAreaImovel getGrupo() {
		return grupo;
	}

	public void setGrupo(GrupoAreaImovel grupo) {
		this.grupo = grupo;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
		
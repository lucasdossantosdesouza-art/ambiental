package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os modelos de Pendência de um processo Administrativo
 */
@Entity
@Table(name = "f_ModeloPendencia")
public class ModeloPendencia extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Descrição.
	 */
	private String descricao;
		
	/**
	 * Categoria do Modelo de pendencia
	 */
	@Column(name = "categoriaProcessoAdministrativo_id")
	@Enumerated(EnumType.ORDINAL)
	private CategoriaProcessoAdministrativo categoriaProcessoAdministrativo;
				
	/**
	 * 
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
	/**
	 * 
	 */
	public CategoriaProcessoAdministrativo getCategoriaProcessoAdministrativo() {
		return this.categoriaProcessoAdministrativo;
	}

	/**
	 * 
	 */
	public void setCategoriaProcessoAdministrativo(CategoriaProcessoAdministrativo categoriaProcessoAdministrativo) {
		this.categoriaProcessoAdministrativo = categoriaProcessoAdministrativo;
	}
					
}
		
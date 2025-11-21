package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Grupo de Parâmetros definidos como os agrupamentos
 * de um ou mais Parâmetros de Monitoramento para fins específicos, como a
 * composição de um índice ou procedimentos de coleta similares.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "GrupoParametro.findAllByNome", query = "SELECT a from GrupoParametro a Where a.nome = :nome"),
	@NamedQuery(name = "GrupoParametro.findAllByNomeAndMatriz", query = "SELECT a from GrupoParametro a Where a.nome = :nome And a.matriz = :matriz")
}) 
@Table(name = "f_GrupoParametro")
public class GrupoParametro extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Grupo de Parâmetros.
	 */
	private String nome;

	/**
	 * Matriz de referência do Grupo de Parâmetro.
	 */
	@JoinColumn(name = "matriz_id")
	@ManyToOne(targetEntity = Matriz.class)
	private Matriz matriz;

	/**
	 * 
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * 
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * 
	 */
	public Matriz getMatriz() {
		return this.matriz;
	}

	/**
	 * 
	 */
	public void setMatriz(Matriz matriz) {
		this.matriz = matriz;
	}

	/**
	 * Entidade que representa os Parâmetros de Monitoramento, definidos como os
	 * diversos aspectos ou características que podem ser analisados para os
	 * Pontos de Monitoramento.
	 */
	@OneToMany(mappedBy = "grupoParametro", cascade = { CascadeType.PERSIST,
			CascadeType.REMOVE })
	private List<GrupoParametroMonitoramento> parametroMonitoramentos = new ArrayList<GrupoParametroMonitoramento>();

	/**
	 * 
	 */
	public List<GrupoParametroMonitoramento> getParametroMonitoramentos() {
		return parametroMonitoramentos;
	}

}

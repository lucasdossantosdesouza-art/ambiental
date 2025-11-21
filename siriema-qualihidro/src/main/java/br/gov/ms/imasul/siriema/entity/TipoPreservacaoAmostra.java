package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Tipos de Preservação a que uma Amostra pode ser
 * submetida para sua conservação.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "TipoPreservacaoAmostra.findAllByParametroMonitoramento", query = "SELECT a FROM TipoPreservacaoAmostra a, ParametroMonitoramentoTipoPreservacao b WHERE b.tipoPreservacaoAmostra = a AND b.parametroMonitoramento = :parametroMonitoramento ORDER BY a.nome")
})
@Table(name = "f_TipoPreservacaoAmostra")
@Unique(attributes = "nome", message = "Já existe um Tipo de Preservação com o mesmo nome.")
public class TipoPreservacaoAmostra extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Tipo de Preservação.
	 */
	private String nome;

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

}
		
package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Recipientes para armazenamento das Amostras.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "RecipienteAmostra.findAllByParametroMonitoramento", query = "SELECT a FROM RecipienteAmostra a, ParametroMonitoramentoRecipiente b WHERE b.recipienteAmostra = a AND b.parametroMonitoramento = :parametroMonitoramento ORDER BY a.nome")
})
@Table(name = "f_RecipienteAmostra")
@Unique(attributes = "nome", message = "Já existe um Recipiente com o mesmo nome.")
public class RecipienteAmostra extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome do Recipiente.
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
		
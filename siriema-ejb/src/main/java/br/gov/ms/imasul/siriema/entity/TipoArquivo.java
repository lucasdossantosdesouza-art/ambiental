package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.Pattern;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

/**
 * Entidade que representa os Tipos de Arquivo a serem entregues como Documentos pelo ÓRGÃO AMBIENTAL quando no cadastro de uma Pessoa, um Imóvel, um Empreendimento ou um Processo
 */
@Entity
@Table(name = "f_TipoArquivo")
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class TipoArquivo extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome do Tipo de Arquivo;
	 */
	private String nome;
		
	/**
	 * Extensão que corresponde ao tipo de arquivo
	 */
	@Pattern(regexp="[\\w]{0,25}" ,message="Extensão invalida. A extensão do arquivo não pode conter os seguintes caracteres: . / ? < > \\ : * | ")
	private String extensao;
		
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
	public String getExtensao() {
		return this.extensao;
	}

	/**
	 * 
	 */
	public void setExtensao(String extensao) {
		this.extensao = extensao;
	}
		
}
		